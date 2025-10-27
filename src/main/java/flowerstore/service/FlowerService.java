package flowerstore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import flowerstore.model.Flower;
import flowerstore.repository.FlowerRepository;

@Service
public class FlowerService {
    private FlowerRepository repository;

    public FlowerService(FlowerRepository repository) {
        this.repository = repository;
    }

    public List<Flower> findAll() {
        return repository.findAll();
    }

    public void addFlower(Flower flower) {
        repository.save(flower);
    }
}
