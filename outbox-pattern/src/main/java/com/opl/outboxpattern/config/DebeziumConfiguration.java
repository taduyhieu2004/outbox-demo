package com.opl.outboxpattern.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;
import java.io.IOException;

@Configuration
public class DebeziumConfiguration {

  @Bean
  public io.debezium.config.Configuration postgresConnector() throws IOException {
    File offsetStorageTempFile = File.createTempFile("offsets_", ".dat");
    return io.debezium.config.Configuration.create()
          .with("name", "sbd-postgres")
          .with("connector.class", "io.debezium.connector.postgresql.PostgresConnector")
          .with("offset.storage", "org.apache.kafka.connect.storage.FileOffsetBackingStore")
          .with("offset.storage.file.filename", offsetStorageTempFile.getAbsolutePath())
          .with("offset.flush.interval.ms", "60000")
          .with("max.queue.size", "8192")
          .with("max.batch.size", "2048")
          .with("topic.prefix","d")
          .with("database.hostname", "localhost")
          .with("database.port", "5432")
          .with("database.user", "postgres")
          .with("database.password", "hieu112004")
          .with("database.dbname", "test1")
          .with("table.whitelist", "public.user_outbox")
          .with("plugin.name", "pgoutput")
          .build();
  }

}

