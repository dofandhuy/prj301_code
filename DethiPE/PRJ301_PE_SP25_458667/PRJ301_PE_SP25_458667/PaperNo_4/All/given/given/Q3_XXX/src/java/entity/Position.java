package entity;

public class Position {
    private String positionID;
    private String positionName;
    private int type;

    public Position() {
    }

    public Position(String positionID, String positionName, int type) {
        this.positionID = positionID;
        this.positionName = positionName;
        this.type = type;
    }

    public String getPositionID() {
        return positionID;
    }

    public void setPositionID(String positionID) {
        this.positionID = positionID;
    }

    public String getPositionName() {
        return positionName;
    }

    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
    
    
}