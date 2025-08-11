package Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer")
public class Customer {
    @Id// for primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)// auto increment// auto- jpa picks best strstegy
    // sequence for custom sequences
    private int id;

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    //@Column(name = "coulmn_name",nullabale=false) for custom column name, cant be null
    //@transient- callum will not be made in the database
    //@Lob  for large data(text or binary data)
    //BigDedimal for credits

    // for full name make a class name the class embeddable, and call it as a attribute ex Fullname name; and make it embedded
    private String name;
    private String email;


    public Customer() {

    }

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public Customer(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
