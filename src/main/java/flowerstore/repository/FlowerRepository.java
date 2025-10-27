package flowerstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import flowerstore.model.Flower;

public interface FlowerRepository extends JpaRepository<Flower, Long> {
}
