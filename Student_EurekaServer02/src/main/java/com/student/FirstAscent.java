package com.student;

public class FirstAscent {
    private Long id;
    private String year;
    private String climber;

    public FirstAscent() {}
    public FirstAscent(Long id, String year, String climber) {
        this.id = id;
        this.year = year;
        this.climber = climber;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }
    public String getClimber() { return climber; }
    public void setClimber(String climber) { this.climber = climber; }
}