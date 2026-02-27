package com.springtechie.courses.constants;

public enum CourseType {

    TECHNICAL("Technical"),
    MANAGEMENT("Management"),
    SOFT_SKILLS("Soft Skills");
    private final String skill;

    CourseType(String skill) {
        this.skill = skill;
    }

    public String getLabel() {
        return skill;
    }
}
