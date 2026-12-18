package com.model;

import java.time.LocalDate;

// model class for learner_course table
// private fields + getters/setters (encapsulation)
public class LearnerCourse { // Enroll
    // has-a: Learner object instead of learner_id
    private Learner learner;
    // has-a: Course object instead of course_id
    private Course course;
    private LocalDate dateOfEnroll;
    private double amountPaid;
    private String coupon;
    private int discount;

    // default constructor
    public LearnerCourse() {
    }

    // constructor with all fields
    public LearnerCourse(Learner learner, LocalDate dateOfEnroll, Course course, double amountPaid, String coupon, int discount) {
        this.learner = learner;
        this.dateOfEnroll = dateOfEnroll;
        this.course = course;
        this.amountPaid = amountPaid;
        this.coupon = coupon;
        this.discount = discount;
    }

    // getters and setters
    public Learner getLearner() {
        return learner;
    }

    public void setLearner(Learner learner) {
        this.learner = learner;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public LocalDate getDateOfEnroll() {
        return dateOfEnroll;
    }

    public void setDateOfEnroll(LocalDate dateOfEnroll) {
        this.dateOfEnroll = dateOfEnroll;
    }

    public String getCoupon() {
        return coupon;
    }

    public void setCoupon(String coupon) {
        this.coupon = coupon;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    // toString for printing the object
    @Override
    public String toString() {
        return "LearnerCourse{" +
                "learner=" + learner +
                ", course=" + course +
                ", dateOfEnroll=" + dateOfEnroll +
                ", amountPaid=" + amountPaid +
                ", coupon='" + coupon + '\'' +
                ", discount=" + discount +
                '}';
    }
}
