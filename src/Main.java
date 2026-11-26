import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class    Main {
    public static void main(String[] args) throws SQLException {
        final String URL = "jdbc:mysql://localhost/pujcovaniauticek";
        final String USER = "root";
        final String PASSWORD = "";
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                Statement stmt = conn.createStatement()) {
                System.out.println("Připojení k databázi bylo úspěšné!");

                stmt.executeUpdate("DROP TABLE IF EXISTS auta");

                String createTableSQL = " CREATE TABLE IF NOT EXISTS auta ( id_auta INT AUTO_INCREMENT PRIMARY KEY, spz VARCHAR(10) NOT NULL, znacka VARCHAR(50) NOT NULL, model VARCHAR(50) NOT NULL, rok_vyroby INT NOT NULL, najete_km DECIMAL(7,1) NOT NULL) ";
                stmt.executeUpdate(createTableSQL);
                System.out.println("Tabulka 'auta' byla vytvořena.");

                String insertSQL = """
                INSERT INTO auta (spz, znacka, model, rok_vyroby, najete_km) VALUES
                ('1AB 2345', 'Škoda', 'Octavia', 2021, 45000.0),
                ('2BC 6789', 'Škoda', 'Fabia', 2019, 82000.0),
                ('3CD 1122', 'Volkswagen', 'Golf', 2022, 25000.0),
                ('4DE 3344', 'Škoda', 'Octavia', 2018, 135000.0),
                ('5EF 5566', 'Hyundai', 'i30', 2020, 60000.0)
                """;
                stmt.executeUpdate(insertSQL);
                System.out.println("Data byla vložena.\n");

                System.out.println("--- Výsledek vyhledávání (Škoda Octavia do 100 000 km) ---");
                VyhledaniAut.vyhledejAuta(conn, "Škoda", "Octavia", 100000);

                stmt.executeUpdate("ALTER TABLE auta ADD COLUMN barva VARCHAR(30)");

                stmt.executeUpdate("UPDATE auta SET barva = 'Stříbrná' WHERE id_auta = 1");
                stmt.executeUpdate("UPDATE auta SET barva = 'Modrá' WHERE id_auta = 2");
                stmt.executeUpdate("UPDATE auta SET barva = 'Černá' WHERE id_auta = 3");
                stmt.executeUpdate("UPDATE auta SET barva = 'Bílá' WHERE id_auta = 4");
                stmt.executeUpdate("UPDATE auta SET barva = 'Červená' WHERE id_auta = 5");

                System.out.println("\n--- 2. ÚKOL: Vyhledávání s barvou (Škoda, barva Stříbrná) ---");
                VyhledaniAut.vyhledejAuta(conn, "Škoda", null, null, "Stříbrná");

            } catch (SQLException e) {
                System.err.println("Nastala chyba při práci s databází.");
                e.printStackTrace();
            }





    }
}