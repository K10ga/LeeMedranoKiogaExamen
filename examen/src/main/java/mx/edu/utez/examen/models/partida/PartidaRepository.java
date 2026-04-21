package mx.edu.utez.examen.models.partida;

import mx.edu.utez.examen.models.jugador.BeanJugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PartidaRepository extends JpaRepository<BeanPartida, Integer> {
    @Query(value = "SELECT * FROM jugadores WHERE id = :id ", nativeQuery = true)
    BeanPartida obtnerPorId(@Param("jugadorId") int jugadorId);
}
