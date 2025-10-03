package com.codegym.model;

public class Class {
    private int id;
    private String class_name;

    public Class() {
    }

    public Class(int id, String class_name) {
        this.id = id;
        this.class_name = class_name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClass_name() {
        return class_name;
    }

    public void setClass_name(String class_name) {
        this.class_name = class_name;
    }

    @Override
    public String toString() {
        return "Class{" +
                "id=" + id +
                ", class_name='" + class_name + '\'' +
                '}';
    }
}
