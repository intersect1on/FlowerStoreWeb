package flowerstore.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Data @NoArgsConstructor @AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private List<Item> items;
    private Status status = Status.CREATED;

    public enum Status { CREATED, PAID, DELIVERED, FAILED }

    public double getTotal() {
        if (items == null) return 0.0;
        return items.stream()
                .mapToDouble(it -> it.getFlower().getPrice() * it.getQuantity())
                .sum();
    }
}
