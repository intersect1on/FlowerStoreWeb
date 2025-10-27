package flowerstore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Entity @Table
public class Flower {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double sepalLength;
    private FlowerColor color;
    private double price;
    private FlowerType flowerType;
    
    public Flower(final Flower flowerParam) {
        this.sepalLength = flowerParam.sepalLength;
        this.color = flowerParam.color;
        this.price = flowerParam.price;
        this.flowerType = flowerParam.flowerType;
    }
}
