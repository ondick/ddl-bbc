import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VyhledaniAut {

    // Přetížená metoda pro 1. úkol (bez barvy)
    public static void vyhledejAuta(Connection conn, String znacka, String model, Integer maxKm) throws SQLException {
        vyhledejAuta(conn, znacka, model, maxKm, null);
    }

    // Hlavní metoda včetně barvy (pro 2. úkol)
    public static void vyhledejAuta(Connection conn, String znacka, String model, Integer maxKm, String barva) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM auta WHERE 1=1");
        List<Object> parametry = new ArrayList<>();

        if (znacka != null && !znacka.isEmpty()) {
            sql.append(" AND znacka = ?");
            parametry.add(znacka);
        }
        if (model != null && !model.isEmpty()) {
            sql.append(" AND model = ?");
            parametry.add(model);
        }
        if (maxKm != null) {
            sql.append(" AND najete_km <= ?");
            parametry.add(maxKm);
        }
        if (barva != null && !barva.isEmpty()) {
            sql.append(" AND barva = ?");
            parametry.add(barva);
        }

        try (PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < parametry.size(); i++) {
                pstmt.setObject(i + 1, parametry.get(i));
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                boolean nalezeno = false;
                while (rs.next()) {
                    nalezeno = true;
                    // Zjistíme, zda už v tabulce existuje sloupec barva
                    String barvaInfo = "";
                    try {
                        String b = rs.getString("barva");
                        if (b != null) barvaInfo = ", Barva: " + b;
                    } catch (SQLException ignored) {
                        // Sloupec barva ještě nebyl přidán (stav v úkolu 1)
                    }

                    System.out.printf("ID: %d | SPZ: %s | %s %s | Rok: %s | Najeto: %.1f km%s%n",
                            rs.getInt("id_auta"),
                            rs.getString("spz"),
                            rs.getString("znacka"),
                            rs.getString("model"),
                            rs.getString("rok_vyroby"), // getString funguje pro INT i VARCHAR(4)
                            rs.getDouble("najete_km"),
                            barvaInfo
                    );
                }
                if (!nalezeno) {
                    System.out.println("Žádné auto neodpovídá zadaným kritériím.");
                }
            }
        }
    }
}