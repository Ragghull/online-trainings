package com.model;

// model class for review table
// private fields + getters/setters (encapsulation)
public class Review {
    private long id;
    private double rating;
    private String reviewText;
    // has-a: Learner object instead of learner_id
    private Learner learner;
    // has-a: Course object instead of course_id
    private Course course;

    // default constructor
    public Review() {
    }

    // constructor with all fields
    public Review(long id, double rating, String reviewText, Learner learner, Course course) {
        this.id = id;
        this.rating = rating;
        this.reviewText = reviewText;
        this.learner = learner;
        this.course = course;
    }

    // getters and setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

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

    // toString for printing the object
    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", rating=" + rating +
                ", reviewText='" + reviewText + '\'' +
                ", learner=" + learner +
                ", course=" + course +
                '}';
    }
}
