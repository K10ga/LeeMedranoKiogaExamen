package mx.edu.utez.examen.models.tiro;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.utez.examen.models.partida.BeanPartida;

@Entity
@Table(name = "tiros")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class BeanTiro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "idPartidad")
    private BeanPartida beanPartida;

    private int valorDado1;
    private int valorDado2;

    private double suma;
    private boolean esGanador;
}
