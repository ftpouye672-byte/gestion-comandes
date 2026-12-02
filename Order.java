package sn.unchk.springboot.entity;
import jakarta.persistence.Id;
import jarkarta.persistence.GenerateValue;
import jarkarta.persistence.Entity;
import jarkarta.persistence.GenerateType;
import jarkarta.persistence.Id;
import java.time.locaDateTime;
@Entity

public class Order {
}
  @Id
  @GenerateValue(Strategy=GenerateType.IDENTITY)
private long id;

private int quantity;

private int totalPrice;
@ManyToOne

private Client client;