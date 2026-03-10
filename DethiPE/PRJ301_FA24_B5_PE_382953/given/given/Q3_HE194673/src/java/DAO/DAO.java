/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.Instructors;
import Entity.Subjects;
import dal.DBContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class DAO extends DBContext {

    public List<Subjects> getAllSubject() {
        List<Subjects> list = new ArrayList<>();
        String sql = "SELECT e.SubjectID, e.SubjectName FROM Subjects e";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Subjects subjects = new Subjects(rs.getInt("SubjectID"), rs.getString("SubjectName"));

                list.add(subjects);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Instructors> getAllInstructors() {
        List<Instructors> list = new ArrayList<>();
        String sql = "SELECT i.InstructorID, i.InstructorName,i.BirthDate,i.Gender,s.SubjectID,s.SubjectName "
                + " FROM Instructors i JOIN Subjects s  ON i.SubjectID=s.SubjectID";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Subjects subjects = new Subjects(rs.getInt("SubjectID"), rs.getString("SubjectName"));
                Instructors inr= new Instructors(rs.getString("InstructorID"),rs.getString("InstructorName"),rs.getDate("BirthDate"),rs.getBoolean("Gender"),subjects);
                list.add(inr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public void addInstructor(Instructors ins) {
    String sql = "INSERT INTO Instructors (InstructorID, InstructorName, BirthDate, Gender, SubjectID) VALUES (?, ?, ?, ?, ?)";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setString(1, ins.getInstructorID());
        ps.setString(2, ins.getInstructorName());
        ps.setDate(3, new java.sql.Date(ins.getBirthDate().getTime()));  // Chuyển java.util.Date sang java.sql.Date
        ps.setBoolean(4, ins.isGender()); // true: male, false: female
        ps.setInt(5, ins.getSubjects().getSubjectID());
        ps.executeUpdate();
    }catch (Exception e) {
            e.printStackTrace();
        }
}
}
