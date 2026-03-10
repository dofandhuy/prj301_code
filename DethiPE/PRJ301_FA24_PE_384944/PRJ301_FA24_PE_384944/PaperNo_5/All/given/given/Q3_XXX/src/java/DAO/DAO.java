/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import dal.DBContext;
import entity.Executions;
import entity.Types;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
/**
 *
 * @author Admin
 */
public class DAO extends DBContext{
public List<Executions> searchExecution(Integer cid, String keyword) {
    List<Executions> list = new ArrayList<>();
    String sql = "SELECT e.ExecutionID, e.InputString, e.Result, t.TypeID, t.TypeName "
               + "FROM Executions e JOIN Types t ON e.TypeID = t.TypeID ";

    if (cid != null) {
        sql += " AND e.TypeID = ?";
    }
    if (keyword != null && !keyword.trim().isEmpty()) {
        sql += " AND e.InputString LIKE ?";
    }

    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        int paramIndex = 1;
        if (cid != null) {
            ps.setInt(paramIndex++, cid);
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            ps.setString(paramIndex++, "%" + keyword + "%");
        }

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Types type = new Types(rs.getInt("TypeID"), rs.getString("TypeName"));
            Executions e = new Executions(rs.getInt("ExecutionID"), rs.getString("InputString"), rs.getInt("Result"), type);
            list.add(e);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

public List<Executions> getAllExecutions() {
    // trả về toàn bộ
    return searchExecution(null, null);
}
}