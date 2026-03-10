package pe.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pe.models.HouseDTO;
import pe.utils.DBUtils;

public class HouseDAO {

    public List<HouseDTO> searchHousesByName(String searchName) throws SQLException, ClassNotFoundException {
        List<HouseDTO> houses = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;

        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                String sql = "SELECT id, name, description, price, size, status "
                        + "FROM tblHouse "
                        + "WHERE name LIKE ? AND status = 1";
                ptm = conn.prepareStatement(sql);
                ptm.setString(1, "%" + searchName + "%");
                rs = ptm.executeQuery();

                while (rs.next()) {
                    String id = rs.getString("id");
                    String name = rs.getString("name");
                    String description = rs.getString("description");
                    float price = rs.getFloat("price");
                    float size = rs.getFloat("size");
                    boolean status = rs.getBoolean("status");

                    HouseDTO house = new HouseDTO(id, name, description, price, size, status);
                    houses.add(house);
                    System.out.println("Found house: " + id + ", " + name); // Debug log
                }
            }
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (ptm != null) {
                ptm.close();
            }
            if (conn != null) {
                conn.close();
            }
        }

        return houses;
    }

    public HouseDTO getHouseById(String id) throws SQLException, ClassNotFoundException {
        HouseDTO house = null;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;

        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                String sql = "SELECT id, name, description, price, size, status "
                        + "FROM tblHouse "
                        + "WHERE id = ?";
                ptm = conn.prepareStatement(sql);
                ptm.setString(1, id);
                rs = ptm.executeQuery();

                if (rs.next()) {
                    String name = rs.getString("name");
                    String description = rs.getString("description");
                    float price = rs.getFloat("price");
                    float size = rs.getFloat("size");
                    boolean status = rs.getBoolean("status");

                    house = new HouseDTO(id, name, description, price, size, status);
                }
            }
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (ptm != null) {
                ptm.close();
            }
            if (conn != null) {
                conn.close();
            }
        }

        return house;
    }

    public boolean updateHouse(HouseDTO house) throws SQLException, ClassNotFoundException {
        boolean result = false;
        Connection conn = null;
        PreparedStatement ptm = null;

        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                String sql = "UPDATE tblHouse "
                        + "SET name = ?, description = ?, price = ?, size = ? "
                        + "WHERE id = ?";
                ptm = conn.prepareStatement(sql);
                ptm.setString(1, house.getName());
                ptm.setString(2, house.getDescription());
                ptm.setFloat(3, house.getPrice());
                ptm.setFloat(4, house.getSize());
                ptm.setString(5, house.getId());

                result = ptm.executeUpdate() > 0;
            }
        } finally {
            if (ptm != null) {
                ptm.close();
            }
            if (conn != null) {
                conn.close();
            }
        }

        return result;
    }

    public List<HouseDTO> getAllHouses() throws Exception {
        List<HouseDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM tblHouse WHERE status = 1";
        try (Connection conn = DBUtils.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new HouseDTO(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getFloat("price"),
                        rs.getFloat("size"),
                        rs.getBoolean("status")
                ));
            }
        }
        return list;
    }

    public HouseDTO getHouseById(int id) throws Exception {
        HouseDTO house = null;
        String sql = "SELECT id, name, description, price, size FROM Houses WHERE id = ?";
        try (Connection conn = DBUtils.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    house = new HouseDTO();
                    house.setId(rs.getString("id"));
                    house.setName(rs.getString("name"));
                    house.setDescription(rs.getString("description"));
                    house.setPrice((float) rs.getDouble("price"));
                    house.setSize((float) rs.getDouble("size"));
                }
            }
        } catch (Exception e) {
            throw e;
        }
        return house;
    }
}
