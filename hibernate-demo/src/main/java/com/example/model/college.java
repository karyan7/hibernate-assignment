@Entity
class Student {
    @Id @GeneratedValue int id;

    @ManyToMany List<Course> courses = new ArrayList<>();
}

@Entity
class Course {
    @Id @GeneratedValue int id;

    @ManyToMany(mappedBy="courses")
    List<Student> students = new ArrayList<>();

    @ManyToOne Faculty faculty;
}

@Entity
class Faculty {
    @Id @GeneratedValue int id;

    @OneToMany(mappedBy="faculty")
    List<Course> courses = new ArrayList<>();
}