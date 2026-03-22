@Entity
class Customer {
    @Id @GeneratedValue int id;

    @OneToMany(mappedBy="customer")
    List<Account> accounts = new ArrayList<>();
}

@Entity
class Account {
    @Id @GeneratedValue int id;

    @ManyToOne Customer customer;

    @OneToMany(mappedBy="account")
    List<Transaction> transactions = new ArrayList<>();
}

@Entity
class Transaction {
    @Id @GeneratedValue int id;

    @ManyToOne Account account;
}