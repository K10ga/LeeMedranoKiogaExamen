package mx.edu.utez.examen.models.partida;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.utez.examen.models.jugador.BeanJugador;

@Entity
@Table(name = "partidas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BeanPartida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String fecha;

    @Enumerated
    @Column(name = "estado")
    private Estado estado;

    @ManyToOne
    @JoinColumn(name = "jugadorId")
    private BeanJugador beanJugador;
}
