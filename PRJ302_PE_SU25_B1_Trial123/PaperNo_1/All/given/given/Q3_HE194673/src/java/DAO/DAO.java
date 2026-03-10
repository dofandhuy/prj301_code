/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.Instructor;
import Entity.Subject;
import dal.DBContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class DAO extends DBContext {

    public List<Subject> getAllSubjects() {
        List<Subject> list = new ArrayList<>();
        String sql = "SELECT * FROM Subjects";
        try (PreparedStatement stm = connection.prepareStatement(sql); ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                Subject s = new Subject();
                s.setSid(rs.getString("SubjectID"));
                s.setSname(rs.getString("SubjectName"));
                list.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Instructor> getInstructorsBySubject(String subjectID) {
        List<Instructor> list = new ArrayList<>();
        String sql = "SELECT i.*, s.SubjectName FROM Instructors i "
                + "JOIN Subjects s ON i.SubjectID = s.SubjectID";

        if (subjectID != null && !subjectID.equals("all")) {
            sql += " WHERE i.SubjectID = ?";
        }

        try (PreparedStatement stm = connection.prepareStatement(sql)) {
            if (subjectID != null && !subjectID.equals("all")) {
                stm.setString(1, subjectID);
            }
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Instructor i = new Instructor();
                i.setInID(rs.getString("InstructorID"));
                i.setInName(rs.getString("InstructorName"));
                i.setInDate(rs.getDate("BirthDate"));
                i.setInGender(rs.getBoolean("Gender"));

                Subject s = new Subject();
                s.setSid(rs.getString("SubjectID"));
                s.setSname(rs.getString("SubjectName"));
                i.setSubject(s);

                list.add(i);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Instructor getInstructorByCode(String code) {
        String sql = "SELECT i.*, s.SubjectName FROM Instructors i "
                + "JOIN Subjects s ON i.SubjectID = s.SubjectID WHERE i.InstructorID = ?";
        try (PreparedStatement stm = connection.prepareStatement(sql)) {
            stm.setString(1, code);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                Instructor i = new Instructor();
                i.setInID(rs.getString("InstructorID"));
                i.setInName(rs.getString("InstructorName"));
                i.setInDate(rs.getDate("BirthDate"));
                i.setInGender(rs.getBoolean("Gender"));

                Subject s = new Subject();
                s.setSid(rs.getString("SubjectID"));
                s.setSname(rs.getString("SubjectName"));
                i.setSubject(s);

                return i;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
