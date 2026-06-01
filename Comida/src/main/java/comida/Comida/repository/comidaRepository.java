package comida.Comida.repository;

import comida.Comida.model.Comida;
import org.springframework.data.jpa.repository.JpaRepository;

public interface comidaRepository extends JpaRepository<Comida, Long>{
}
