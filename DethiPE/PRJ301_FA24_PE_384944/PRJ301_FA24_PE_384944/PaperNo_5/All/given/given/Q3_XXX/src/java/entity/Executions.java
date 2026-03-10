/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Admin
 */
public class Executions {
    private int ExeID;
    private String InputString;
    private int result;
    private Types type;

    public Executions() {
    }

    public Executions(int ExeID, String InputString, int result, Types type) {
        this.ExeID = ExeID;
        this.InputString = InputString;
        this.result = result;
        this.type = type;
    }

    public int getExeID() {
        return ExeID;
    }

    public void setExeID(int ExeID) {
        this.ExeID = ExeID;
    }

    public String getInputString() {
        return InputString;
    }

    public void setInputString(String InputString) {
        this.InputString = InputString;
    }

    public int getResult() {
        return result;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public Types getType() {
        return type;
    }

    public void setType(Types type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Executions{" + "ExeID=" + ExeID + ", InputString=" + InputString + ", result=" + result + ", type=" + type + '}';
    }
    
}
    
