package com.codegym.model;

public class Student {

    private int id;
    private String  student_name;
    private int theory_score;
    private int practice_score;
    private String description;
    private String evaluation;
    private int class_id;

    public Student() {}

    public Student(int id, String student_name, int theory_score, int practice_score, String description, String evaluation, int class_id) {
        this.id = id;
        this.student_name = student_name;
        this.theory_score = theory_score;
        this.practice_score = practice_score;
        this.description = description;
        this.evaluation = evaluation;
        this.class_id = class_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public int getTheory_score() {
        return theory_score;
    }

    public void setTheory_score(int theory_score) {
        this.theory_score = theory_score;
    }

    public int getPractice_score() {
        return practice_score;
    }

    public void setPractice_score(int practice_score) {
        this.practice_score = practice_score;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEvaluation() {
        return evaluation;
    }

    public void setEvaluation(String evaluation) {
        this.evaluation = evaluation;
    }

    public int getClass_id() {
        return class_id;
    }

    public void setClass_id(int class_id) {
        this.class_id = class_id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", student_name='" + student_name + '\'' +
                ", theory_score=" + theory_score +
                ", practice_score=" + practice_score +
                ", description='" + description + '\'' +
                ", evaluation='" + evaluation + '\'' +
                ", class_id=" + class_id +
                '}';
    }
}
