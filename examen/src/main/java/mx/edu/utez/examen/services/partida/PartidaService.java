package mx.edu.utez.examen.services.partida;


import mx.edu.utez.examen.models.jugador.BeanJugador;
import mx.edu.utez.examen.models.jugador.JugadorRepository;
import mx.edu.utez.examen.models.partida.BeanPartida;
import mx.edu.utez.examen.models.partida.Estado;
import mx.edu.utez.examen.models.partida.PartidaRepository;
import mx.edu.utez.examen.models.tiro.BeanTiro;
import mx.edu.utez.examen.models.tiro.TiroRepository;
import org.springframework.stereotype.Service;

@Service
public class PartidaService {
    private JugadorRepository jugadorRepository;
    private PartidaRepository partidaRepository;
    private TiroRepository tiroRepository;

    public PartidaService(JugadorRepository jugadorRepository, PartidaRepository partidaRepository, TiroRepository tiroRepository) {
        this.jugadorRepository = jugadorRepository;
        this.partidaRepository = partidaRepository;
        this.tiroRepository = tiroRepository;
    }

    public BeanPartida principaliniciarPartida(int jugadorId, double apuesta ){
        BeanJugador jugador = jugadorRepository.findById(jugadorId).orElseThrow();
        BeanTiro tiro = new BeanTiro();
        BeanPartida partida = new BeanPartida();

        if(jugador.isActivo() == false){
            throw new RuntimeException("El jugador no esta activo");
        }
        if (apuesta < jugador.getSaldo()){
            throw new RuntimeException("no hay saldo suficiente");
        }
        jugador.setSaldo(jugador.getSaldo() - apuesta);
        partida.setEstado(Estado.EN_JUEGO);

        partida.setBeanJugador(jugador);

        return partidaRepository.save(partida);
    }
}
