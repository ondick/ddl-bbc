import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VyhledaniAut {
    public static void vyhledejAuta(Connection conn, String znacka, String model, Integer maxKm) throws SQLException {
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

        try (PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < parametry.size(); i++) {
                pstmt.setObject(i + 1, parametry.get(i));
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                boolean nalezeno = false;
                while (rs.next()) {
                    nalezeno = true;
                    System.out.printf("ID: %d | SPZ: %s | %s %s | Rok: %d | Najeto: %d km%n",
                            rs.getInt("id_auta"),
                            rs.getString("spz"),
                            rs.getString("znacka"),
                            rs.getString("model"),
                            rs.getInt("rok_vyroby"),
                            rs.getInt("najete_km"));
                }
                if (!nalezeno) {
                    System.out.println("Zadaným kritériím neodpovídá žádné auto.");
                }
            }
        }
    }
}
