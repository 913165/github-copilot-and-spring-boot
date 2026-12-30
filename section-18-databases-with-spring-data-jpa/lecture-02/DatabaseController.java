package com.cityshop;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import javax.sql.DataSource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DatabaseController {
    private final DataSource dataSource;

    public DatabaseController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/database")
    public DatabaseInfo database() throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData info = connection.getMetaData();
            return new DatabaseInfo(info.getDatabaseProductName(),
                    info.getDatabaseProductVersion(), info.getURL());
        }
    }

    public record DatabaseInfo(String name, String version, String url) {
    }
}
