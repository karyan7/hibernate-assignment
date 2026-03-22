@Entity
class Customer {
    @Id @GeneratedValue int id;

    @OneToMany(mappedBy="customer")
    List<Order> orders = new ArrayList<>();
}

@Entity
class Order {
    @Id @GeneratedValue int id;

    @ManyToOne Customer customer;

    @ManyToMany List<Product> products = new ArrayList<>();
}

@Entity
class Product {
    @Id @GeneratedValue int id;
}