package com.model;

// model class for course_track table
// private fields + getters/setters (encapsulation)
public class CourseTrack {
    private long id;
    // has-a: Course object instead of course_id
    private Course course;
    // has-a: Track object instead of track_id
    private Track track;

    // default constructor
    public CourseTrack() {
    }

    // constructor with all fields
    public CourseTrack(long id, Course course, Track track) {
        this.id = id;
        this.course = course;
        this.track = track;
    }

    // getters and setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Track getTrack() {
        return track;
    }

    public void setTrack(Track track) {
        this.track = track;
    }

    // toString for printing the object
    @Override
    public String toString() {
        return "CourseTrack{" +
                "id=" + id +
                ", course=" + course +
                ", track=" + track +
                '}';
    }
}
