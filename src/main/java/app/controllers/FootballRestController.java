package app.controllers;

import app.entities.FootballEntity;
import app.repositories.FootballRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Football Department", description = "REST API for managing football equipment inventory")
@RestController
@RequestMapping("/api/rest/football")
@CrossOrigin(origins = "*")
public class FootballRestController {

    private final FootballRepository repository;

    public FootballRestController(FootballRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    @Operation(summary = "Get all football items")
    public List<FootballEntity> all() {
        return repository.findAll();
    }

    @PostMapping
    @Operation(summary = "Create a new football item")
    public FootballEntity newFootballItem(@RequestBody FootballEntity newItem) {
        return repository.save(newItem);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a football item by ID")
    public FootballEntity one(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new FootballNotFoundException(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a football item or create if not exists")
    public FootballEntity replaceFootballItem(@RequestBody FootballEntity newItem, @PathVariable Long id) {
        return repository.findById(id)
                .map(item -> {
                    // Update ProductEntity fields
                    item.setPrice(newItem.getPrice());
                    item.setQuantity(newItem.getQuantity());

                    // Update SportEquipmentEntity fields
                    item.setBrand(newItem.getBrand());
                    item.setCondition(newItem.getCondition());

                    // Update FootballEntity specific fields
                    item.setSize(newItem.getSize());
                    item.setMaterial(newItem.getMaterial());

                    return repository.save(item);
                })
                .orElseGet(() -> {
                    newItem.setId(id);
                    return repository.save(newItem);
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a football item by ID")
    public void deleteFootballItem(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new FootballNotFoundException(id);
        }
        repository.deleteById(id);
    }
}