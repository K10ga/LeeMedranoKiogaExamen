package mx.edu.utez.examen.models.jugador;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface JugadorRepository extends JpaRepository<BeanJugador, Integer> {

}
