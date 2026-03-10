/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import java.util.Date;

/**
 *
 * @author Admin
 */
public class Instructors {
    private String InstructorID;
    private String InstructorName;
    private Date BirthDate;
    private boolean Gender;
    private Subjects Subjects;

    public Instructors() {
    }

    public Instructors(String InstructorID, String InstructorName, Date BirthDate, boolean Gender, Subjects Subjects) {
        this.InstructorID = InstructorID;
        this.InstructorName = InstructorName;
        this.BirthDate = BirthDate;
        this.Gender = Gender;
        this.Subjects = Subjects;
    }

    public String getInstructorID() {
        return InstructorID;
    }

    public void setInstructorID(String InstructorID) {
        this.InstructorID = InstructorID;
    }

    public String getInstructorName() {
        return InstructorName;
    }

    public void setInstructorName(String InstructorName) {
        this.InstructorName = InstructorName;
    }

    public Date getBirthDate() {
        return BirthDate;
    }

    public void setBirthDate(Date BirthDate) {
        this.BirthDate = BirthDate;
    }

    public boolean isGender() {
        return Gender;
    }

    public void setGender(boolean Gender) {
        this.Gender = Gender;
    }

    public Subjects getSubjects() {
        return Subjects;
    }

    public void setSubjects(Subjects Subject) {
        this.Subjects = Subject;
    }

    @Override
    public String toString() {
        return "Instructors{" + "InstructorID=" + InstructorID + ", InstructorName=" + InstructorName + ", BirthDate=" + BirthDate + ", Gender=" + Gender + ", Subjects=" + Subjects + '}';
    }

   
    
}
