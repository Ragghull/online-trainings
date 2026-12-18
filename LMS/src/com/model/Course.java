package com.model;

// model class for course table
// private fields + getters/setters (encapsulation)
public class Course {
    private long id;
    private String name;
    private double fee;
    // has-a: Instructor object instead of instructor_id
    private Instructor instructor;
    // has-a: Department object instead of department_id
    private Department department;

    // default constructor
    public Course() {
    }

    // constructor with all fields
    public Course(long id, String name, double fee, Instructor instructor, Department department) {
        this.id = id;
        this.name = name;
        this.fee = fee;
        this.instructor = instructor;
        this.department = department;
    }

    // getters and setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    // toString for printing the object
    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", fee=" + fee +
                ", instructor=" + instructor +
                ", department=" + department +
                '}';
    }
}
