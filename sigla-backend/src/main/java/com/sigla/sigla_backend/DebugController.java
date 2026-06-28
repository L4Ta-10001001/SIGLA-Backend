package com.sigla.sigla_backend;

import javax.sql.DataSource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.*;
import java.sql.*;

@RestController
@RequestMapping("/debug")
public class DebugController {

    private final DataSource dataSource;

    public DebugController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // 1. Test conexión DB
    @GetMapping("/db")
    public String test() throws Exception {
        try (var conn = dataSource.getConnection()) {
            return "DB OK: " + conn.getMetaData().getDatabaseProductName();
        }
    }

    // 2. Crear tabla de prueba
    @PostMapping("/create-table")
    public String createTable() throws Exception {
        String sql = """
            CREATE TABLE IF NOT EXISTS debug_test (
                id SERIAL PRIMARY KEY,
                name VARCHAR(100),
                created_at TIMESTAMP DEFAULT NOW()
            )
        """;

        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
        }

        return "Table created successfully";
    }

    // 3. Insertar dato
    @PostMapping("/insert")
    public String insert(@RequestParam String name) throws Exception {
        String sql = "INSERT INTO debug_test (name) VALUES (?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.executeUpdate();
        }

        return "Inserted: " + name;
    }

    // 4. Leer datos
    @GetMapping("/list")
    public String list() throws Exception {
        StringBuilder result = new StringBuilder();

        String sql = "SELECT * FROM debug_test ORDER BY id DESC";

        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                result.append("ID: ")
                      .append(rs.getInt("id"))
                      .append(" | Name: ")
                      .append(rs.getString("name"))
                      .append("\n");
            }
        }

        return result.toString();
    }

    // 5. Borrar tabla (opcional)
    @DeleteMapping("/drop")
    public String drop() throws Exception {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("DROP TABLE IF EXISTS debug_test");
        }

        return "Table dropped";
    }
}