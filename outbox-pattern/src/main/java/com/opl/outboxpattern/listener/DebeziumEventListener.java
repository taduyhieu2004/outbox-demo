package com.opl.outboxpattern.listener;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.opl.outboxpattern.entity.UserOutboxLog;
import io.debezium.config.Configuration;
import io.debezium.embedded.Connect;
import io.debezium.engine.DebeziumEngine;
import io.debezium.engine.RecordChangeEvent;
import io.debezium.engine.format.ChangeEventFormat;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.connect.data.Struct;
import org.apache.kafka.connect.source.SourceRecord;
import org.json.JSONObject;
import org.springframework.stereotype.Component;

import java.io.IOException;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Component
public class DebeziumEventListener {
  private final Executor executor;
  private final DebeziumEngine<RecordChangeEvent<SourceRecord>> debeziumEngine;
  private final ObjectMapper objectMapper;

  public DebeziumEventListener(Configuration postgresConnector, ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
    this.executor = Executors.newSingleThreadExecutor();
    ;
    this.debeziumEngine =
          DebeziumEngine.create(ChangeEventFormat.of(Connect.class))
                .using(postgresConnector.asProperties())
                .notifying(this::handleChangeEvent)
                .build();

  }

  private void handleChangeEvent(RecordChangeEvent<SourceRecord> sourceRecordRecordChangeEvent) {
    final SourceRecord sourceRecord = sourceRecordRecordChangeEvent.record();
    final Struct sourceRecordKey = (Struct) sourceRecord.key();
    final Struct sourceRecordValue = (Struct) sourceRecord.value();

    log.info("SourceRecord:  " + sourceRecord);
    log.info("SourceRecordKey : {}", sourceRecordKey);
    log.info("SourceRecordValue : {}", sourceRecordValue);

    var source = sourceRecordValue.get("after").toString();

    source = source.replaceFirst("^Struct", "");
    source = source.replaceFirst("\\{", "");
    source = source.substring(0, source.length() -1);
    log.info("Source: " + source);

    source = convertToJSONFormat( source);
    log.info("Source: " + source);

    try {
      UserOutboxLog userOutboxLog = objectMapper.readValue(source, UserOutboxLog.class);
      log.info("UserOutboxLog: " + userOutboxLog);
    } catch (JsonProcessingException e) {
      throw new RuntimeException(e);
    }

  }

  public static String convertToJSONFormat(String input) {
    // Bước 1: Thay thế dấu = bằng dấu :
    input = input.replace('=', ':');

    // Bước 2: Thêm dấu nháy kép cho các khóa và giá trị chuỗi
    Pattern pattern = Pattern.compile("(\\w+):([^,{}]+)");
    Matcher matcher = pattern.matcher(input);
    StringBuffer sb = new StringBuffer();

    while (matcher.find()) {
      String key = matcher.group(1);
      String value = matcher.group(2).trim();

      if (value.matches("\\d+")) {
        // Nếu giá trị là số
        matcher.appendReplacement(sb, "\"" + key + "\":" + value);
      } else if (value.startsWith("{") && value.endsWith("}")) {
        // Nếu giá trị là một object JSON
        matcher.appendReplacement(sb, "\"" + key + "\": \"" + value + "\"");
      } else {
        // Các trường hợp còn lại
        matcher.appendReplacement(sb, "\"" + key + "\":\"" + value + "\"");
      }
    }
    matcher.appendTail(sb);

    // Bước 3: Thêm dấu ngoặc nhọn ở đầu và cuối
    String jsonString = "{" + sb.toString() + "}";

    // Bước 4: Kiểm tra và trả về chuỗi JSON hợp lệ
    try {
      JSONObject jsonObject = new JSONObject(jsonString);
      return jsonObject.toString(4); // Trả về chuỗi JSON đẹp
    } catch (Exception e) {
      return "Invalid JSON: " + e.getMessage();
    }
  }

  @PostConstruct
  private void start() {
    log.info("Starting");
    this.executor.execute(debeziumEngine);
  }

  @PreDestroy
  private void stop() throws IOException {
    log.info("Stop");
    if (this.debeziumEngine != null) {
      this.debeziumEngine.close();
    }
  }
}
