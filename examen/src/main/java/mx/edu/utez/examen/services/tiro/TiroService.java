package mx.edu.utez.examen.services.tiro;


import mx.edu.utez.examen.models.jugador.BeanJugador;
import mx.edu.utez.examen.models.jugador.JugadorRepository;
import mx.edu.utez.examen.models.partida.BeanPartida;
import mx.edu.utez.examen.models.partida.Estado;
import mx.edu.utez.examen.models.partida.PartidaRepository;
import mx.edu.utez.examen.models.tiro.BeanTiro;
import mx.edu.utez.examen.models.tiro.TiroRepository;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class TiroService {
    private JugadorRepository jugadorRepository;
    private PartidaRepository partidaRepository;
    private TiroRepository tiroRepository;


    public TiroService(JugadorRepository jugadorRepository, PartidaRepository partidaRepository, TiroRepository tiroRepository) {
        this.jugadorRepository = jugadorRepository;
        this.partidaRepository = partidaRepository;
        this.tiroRepository = tiroRepository;
    }
    public BeanTiro realizarTiro(int partidadId){
        BeanPartida partida = partidaRepository.findById(partidadId).orElseThrow();
        BeanTiro tiro = new BeanTiro();
        Random random = new Random();
        int min =0;
        int max= 6;

        for (int i = 0; i < 2 ; i++){
            tiro.setSuma(random.nextInt(max-min +1) + min);

        }
        boolean Esganador = true;
        boolean NoEsganador = false;
        if (tiro.getSuma() == 7 || tiro.getSuma() == 11){
            tiro.setEsGanador(Esganador);
            partida.setEstado(Estado.FINALIZADA);
        }

        else if (tiro.getSuma() == 2 || tiro.getSuma() == 3 || tiro.getSuma() == 12){
            tiro.setEsGanador(NoEsganador);
            partida.setEstado(Estado.FINALIZADA);

        }
        tiro.setBeanPartida(partida);
        partida.setId(partidadId);
        return tiroRepository.save(tiro);

    }
    public BeanPartida secundariofinalizarPartidaManual(int partidaId){
        BeanPartida partida = partidaRepository.findById(partidaId).orElseThrow();
        partida.setEstado(Estado.FINALIZADA);
        return  partidaRepository.save(partida);
    }
    public BeanJugador secundariorecargarSaldo(int jugadorId, double monto){
        BeanJugador jugador = jugadorRepository.findById(jugadorId).orElseThrow();
        jugador.setId(jugadorId);
        jugador.setSaldo(monto);

        return  jugadorRepository.save(jugador);


    }
    public BeanPartida  simpleobtenerHistorialPartidas(int jugadorId){
        return partidaRepository.obtnerPorId(jugadorId);
    }
}
