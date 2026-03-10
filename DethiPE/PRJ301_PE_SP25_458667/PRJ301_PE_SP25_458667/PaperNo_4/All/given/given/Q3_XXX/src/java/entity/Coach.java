package entity;

public class Coach {
    private String coachID;
    private String coachName;
    private int experienceYear;
    private String positionName;

    public Coach(String coachID, String coachName, int experienceYear, String positionName) {
        this.coachID = coachID;
        this.coachName = coachName;
        this.experienceYear = experienceYear;
        this.positionName = positionName;
    }

    public String getCoachID() {
        return coachID;
    }

    public void setCoachID(String coachID) {
        this.coachID = coachID;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public int getExperienceYear() {
        return experienceYear;
    }

    public void setExperienceYear(int experienceYear) {
        this.experienceYear = experienceYear;
    }

    public String getPositionName() {
        return positionName;
    }

    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }
    


    public Coach() {
    }
}