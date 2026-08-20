package org.example.poofinal.Dao;

import org.example.poofinal.Models.MovementType;
import org.example.poofinal.Models.StockModel;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StockMovementDao {

    private final String url = "jdbc:postgresql://localhost:5432/stock_management";
    private final String username = System.getenv("DB_USER");
    private final String password = System.getenv("DB_PASSWORD");

    private Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, username, password);
    }

    public void save(StockModel movement) throws Exception {

        String sql = """
                INSERT INTO stock_movements
                (id, product_id, created_at, movement_type, quantity)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, movement.getId());
            statement.setString(2, movement.getProductId());
            statement.setTimestamp(
                    3,
                    Timestamp.from(movement.getCreatedAt())
            );
            statement.setString(
                    4,
                    movement.getMovementType().name()
            );
            statement.setInt(5, movement.getQuantity());

            statement.executeUpdate();
        }
    }

    public List<StockModel> findAll() throws Exception {

        String sql = """
                SELECT id, product_id, created_at,
                       movement_type, quantity
                FROM stock_movements
                ORDER BY created_at DESC
                """;

        List<StockModel> movements = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                movements.add(mapRow(resultSet));
            }
        }

        return movements;
    }

    public List<StockModel> findByType(MovementType type)
            throws Exception {

        String sql = """
                SELECT id, product_id, created_at,
                       movement_type, quantity
                FROM stock_movements
                WHERE movement_type = ?
                ORDER BY created_at DESC
                """;

        List<StockModel> movements = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, type.name());

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    movements.add(mapRow(resultSet));
                }
            }
        }

        return movements;
    }

    public List<StockModel> findByProductId(String productId)
            throws Exception {

        String sql = """
                SELECT id, product_id, created_at,
                       movement_type, quantity
                FROM stock_movements
                WHERE product_id = ?
                ORDER BY created_at DESC
                """;

        List<StockModel> movements = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, productId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    movements.add(mapRow(resultSet));
                }
            }
        }

        return movements;
    }

    public int getStock(String productId) throws Exception {

        String sql = """
                SELECT COALESCE(
                    SUM(
                        CASE
                            WHEN movement_type = 'IN' THEN quantity
                            WHEN movement_type = 'OUT' THEN -quantity
                        END
                    ),
                    0
                ) AS stock
                FROM stock_movements
                WHERE product_id = ?
                """;

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, productId);

            try (ResultSet resultSet = statement.executeQuery()) {

                resultSet.next();

                return resultSet.getInt("stock");
            }
        }
    }

    private StockModel mapRow(ResultSet resultSet)
            throws Exception {

        StockModel movement = new StockModel();

        movement.setId(resultSet.getString("id"));
        movement.setProductId(
                resultSet.getString("product_id")
        );
        movement.setCreatedAt(
                resultSet.getTimestamp("created_at").toInstant()
        );
        movement.setMovementType(
                MovementType.valueOf(
                        resultSet.getString("movement_type")
                )
        );
        movement.setQuantity(
                resultSet.getInt("quantity")
        );

        return movement;
    }
}