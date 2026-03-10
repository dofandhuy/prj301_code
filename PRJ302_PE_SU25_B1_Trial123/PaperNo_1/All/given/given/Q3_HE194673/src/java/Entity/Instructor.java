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
public class Instructor {
    private String inID;
    private String InName;
    private Date InDate;
    private boolean inGender;
    private Subject subject;

    public Instructor() {
    }

    public Instructor(String inID, String InName, Date InDate, boolean inGender, Subject subject) {
        this.inID = inID;
        this.InName = InName;
        this.InDate = InDate;
        this.inGender = inGender;
        this.subject = subject;
    }

    public String getInID() {
        return inID;
    }

    public void setInID(String inID) {
        this.inID = inID;
    }

    public String getInName() {
        return InName;
    }

    public void setInName(String InName) {
        this.InName = InName;
    }

    public Date getInDate() {
        return InDate;
    }

    public void setInDate(Date InDate) {
        this.InDate = InDate;
    }

    public boolean isInGender() {
        return inGender;
    }

    public void setInGender(boolean inGender) {
        this.inGender = inGender;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }
    
}
