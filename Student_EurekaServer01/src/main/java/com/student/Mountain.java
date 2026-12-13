package com.student;

public class Mountain {
    private Long id;
    private String name;
    private int height;
    private String firstAscent;

    public Mountain() {}

    public Mountain(Long id, String name, int height) {
        this.id = id;
        this.name = name;
        this.height = height;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }

    public String getFirstAscent() { return firstAscent; }
    public void setFirstAscent(String firstAscent) { this.firstAscent = firstAscent; }
}