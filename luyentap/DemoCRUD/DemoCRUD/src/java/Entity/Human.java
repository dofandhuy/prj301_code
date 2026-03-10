/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import java.util.Date;

/**
 *
 * @author Ngoc Huy
 */
public class Human {
    private int humanid, typeid;
    private String humanname, humangender;
    private Date humandob;
    private HumanType humantype;

    public HumanType getHumantype() {
        return humantype;
    }

    public void setHumantype(HumanType humantype) {
        this.humantype = humantype;
    }

   
    @Override
    public String toString() {
        return "Human{" + "humanid=" + humanid + ", typeid=" + typeid + ", humanname=" + humanname + ", humangender=" + humangender + ", humandob=" + humandob + '}';
    }
 
    public int getHumanid() {
        return humanid;
    }

    public void setHumanid(int humanid) {
        this.humanid = humanid;
    }

    public int getTypeid() {
        return typeid;
    }

    public void setTypeid(int typeid) {
        this.typeid = typeid;
    }

    public String getHumanname() {
        return humanname;
    }

    public void setHumanname(String humanname) {
        this.humanname = humanname;
    }

    public String getHumangender() {
        return humangender;
    }

    public void setHumangender(String humangender) {
        this.humangender = humangender;
    }

    public Date getHumandob() {
        return humandob;
    }

    public void setHumandob(Date humandob) {
        this.humandob = humandob;
    }

   
    
    
}
