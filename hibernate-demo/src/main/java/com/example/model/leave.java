@Entity
class Employee {
    @Id @GeneratedValue int id;

    @ManyToOne Manager manager;

    @OneToMany(mappedBy="employee")
    List<LeaveRequest> leaves = new ArrayList<>();
}

@Entity
class Manager {
    @Id @GeneratedValue int id;

    @OneToMany(mappedBy="manager")
    List<Employee> employees = new ArrayList<>();
}

@Entity
class LeaveRequest {
    @Id @GeneratedValue int id;

    @ManyToOne Employee employee;

    String status;
}