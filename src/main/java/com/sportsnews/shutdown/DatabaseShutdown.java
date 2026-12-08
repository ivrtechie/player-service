package com.sportsnews.shutdown;

import javax.sql.DataSource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DatabaseShutdown {

	private static final Logger LOGGER = LogManager.getLogger(DatabaseShutdown.class);
	private final DataSource dataSource;

    @PreDestroy
    public void shutdown() throws Exception {

		LOGGER.warn("Dropping all the database object!");
        try (var connection = dataSource.getConnection();
             var statement = connection.createStatement()) {
            statement.execute("DROP ALL OBJECTS");
        }
    }
}
