package mx.edu.utez.examen.controller.partida;


import mx.edu.utez.examen.models.partida.BeanPartida;
import mx.edu.utez.examen.services.partida.PartidaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/partidas")
public class PartidadController {
    private PartidaService partidaService;

    public PartidadController(PartidaService partidaService) {
        this.partidaService = partidaService;
    }

    @PostMapping("/crear")
    public BeanPartida crear(@RequestBody PartidadDto dto){
        return  partidaService.principaliniciarPartida(
                dto.getJugadorId(),
                dto.getApuesta()
        );
    }
}
