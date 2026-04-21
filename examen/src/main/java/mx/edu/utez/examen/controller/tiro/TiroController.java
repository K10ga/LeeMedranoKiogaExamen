package mx.edu.utez.examen.controller.tiro;


import mx.edu.utez.examen.models.jugador.BeanJugador;
import mx.edu.utez.examen.models.partida.BeanPartida;
import mx.edu.utez.examen.models.tiro.BeanTiro;
import mx.edu.utez.examen.services.tiro.TiroService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tiros")
@CrossOrigin({"*"})
public class TiroController {
    private TiroService tiroService;

    public TiroController(TiroService tiroService) {
        this.tiroService = tiroService;
    }
    @PostMapping("/crear")
    public BeanTiro crear(@RequestBody TiroDto dto){
        return tiroService.realizarTiro(
                dto.getPartidadId()
        );
    }
    @PostMapping("/finalizar")
    public BeanPartida finalizar(@RequestBody TiroDto dto){
        return  tiroService.secundariofinalizarPartidaManual(
                dto.getPartidadId()
        );
    }
    @PostMapping("/recargar")
    public BeanJugador recargar(@RequestBody CargarSaldoDto dto){
        return  tiroService.secundariorecargarSaldo(
                dto.getJugadorId(),
                dto.getMonto()
        );

    }
    @GetMapping("{jugadorId}")
    public BeanPartida obtener(@PathVariable int jugadorId){
        return tiroService.simpleobtenerHistorialPartidas(jugadorId);
    }
}
