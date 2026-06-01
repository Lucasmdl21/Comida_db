package comida.Comida.controller;


import comida.Comida.model.Comida;
import comida.Comida.repository.comidaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/comida")
public class comidaController {

    private comidaRepository comidaRepository;

    public comidaController(comidaRepository comidaRepository) {
        this.comidaRepository = comidaRepository;
    }

    @GetMapping
    public List<Comida> findAll() {
        return comidaRepository.findAll();
    }

    @PostMapping
    public Comida save(@RequestBody Comida comida) {
        return comidaRepository.save(comida);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        comidaRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Comida update(@PathVariable Long id, @RequestBody Comida comida) {
        comida.setId(id);
        return comidaRepository.save(comida);
    }

}
