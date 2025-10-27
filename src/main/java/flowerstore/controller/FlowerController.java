package flowerstore.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import flowerstore.model.Flower;
import flowerstore.service.FlowerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/flowers")
public class FlowerController {
    private final FlowerService service;

    public FlowerController(FlowerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Flower> getAll() {
        return service.findAll();
    }

    @PostMapping
    public void addFlower(@RequestBody Flower flower) {
        service.addFlower(flower);
    }
}
