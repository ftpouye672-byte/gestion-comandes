package sn.unchk.springboot.entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "product")
public class Product {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

     @Version
     private Long version;

     private String name;

     private Integer price;


     public Product() {
     }

     public Long getId() {
          return id;
     }

     public void setId(Long id) {
          this.id = id;
     }

     public Long getVersion() {
          return version;
     }

     public void setVersion(Long version) {
          this.version = version;
     }

     public String getName() {
          return name;
     }

     public void setName(String name) {
          this.name = name;
     }

     public Integer getPrice() {
          return price;
     }

     public void setPrice(Integer price) {
          this.price = price;
     }
}