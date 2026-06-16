package app.controllers;

import app.entities.MagazineEntity;
import app.repositories.MagazineRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Magazine Management", description = "REST API for managing magazines")
@RestController
@RequestMapping("/api/rest/magazines")
@CrossOrigin(origins = "*")
public class MagazineRestController {

    private final MagazineRepository repository;

    // Constructor injection (FIXED)
    public MagazineRestController(MagazineRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    @Operation(summary = "Get all magazines")
    public List<MagazineEntity> all() {
        return repository.findAll();
    }

    @PostMapping
    @Operation(summary = "Create a new magazine")
    public MagazineEntity newMagazine(@RequestBody MagazineEntity newMagazine) {
        return repository.save(newMagazine);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a magazine by ID")
    public MagazineEntity one(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new MagazineNotFoundException(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a magazine or create if not exists")
    public MagazineEntity replaceMagazine(@RequestBody MagazineEntity newMagazine, @PathVariable Long id) {
        return repository.findById(id)
                .map(magazine -> {
                    magazine.setTitle(newMagazine.getTitle());
                    magazine.setPrice(newMagazine.getPrice());
                    magazine.setCopies(newMagazine.getCopies());
                    return repository.save(magazine);
                })
                .orElseGet(() -> {
                    newMagazine.setId(id);
                    return repository.save(newMagazine);
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a magazine by ID")
    public void deleteMagazine(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new MagazineNotFoundException(id);
        }
        repository.deleteById(id);
    }
}