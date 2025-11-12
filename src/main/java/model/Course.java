package model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name= "course")
public class Course {
    //idcourse, description, begindate, enddate

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "courseid")
    private Integer courseid;

    @Column(name = "description", length = 127, nullable = false)
    private String description;

    @Column(name = "begindate", length = 14, nullable = false)
    private String begindate;

    @Column(name = "enddate", length = 14, nullable = false)
    private String enddate;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "courses_student",
            joinColumns = @JoinColumn(name = "courseid"),       // FK -> person.id
            inverseJoinColumns = @JoinColumn(name = "studentid") // FK -> course.id
    )
    private List<Student> students =  new ArrayList<>();


    public Integer getCourseid() {
        return courseid;
    }

    public void setCourseid(Integer courseid) {
        this.courseid = courseid;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBegindate() {
        return begindate;
    }

    public void setBegindate(String begindate) {
        this.begindate = begindate;
    }

    public String getEnddate() {
        return enddate;
    }

    public void setEnddate(String enddate) {
        this.enddate = enddate;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
