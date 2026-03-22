@Entity
class Movie {
    @Id @GeneratedValue int id;

    @ManyToMany List<Theater> theaters = new ArrayList<>();
}

@Entity
class Theater {
    @Id @GeneratedValue int id;

    @ManyToMany(mappedBy="theaters")
    List<Movie> movies = new ArrayList<>();

    @OneToMany(mappedBy="theater")
    List<Ticket> tickets = new ArrayList<>();
}

@Entity
class Ticket {
    @Id @GeneratedValue int id;

    @ManyToOne Theater theater;
}