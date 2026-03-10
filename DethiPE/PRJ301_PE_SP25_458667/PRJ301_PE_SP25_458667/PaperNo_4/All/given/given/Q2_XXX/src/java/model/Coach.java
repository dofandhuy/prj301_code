package model;



public class Coach {
    private String code;
    private String name;
    private String position;
    private int experience;

    public Coach(String code, String name, String position, int experience) {
        this.code = code;
        this.name = name;
        this.position = position;
        this.experience = experience;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public int getExperience() {
        return experience;
    }
}
