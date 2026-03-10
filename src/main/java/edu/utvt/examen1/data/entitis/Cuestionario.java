package edu.utvt.examen1.data.entitis;

import jakarta.persistence.*;

@Entity
@Table(name = "te_cuestionario")
public class Cuestionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String pregunta1;

    @Column(nullable = false)
    private String pregunta2;

    @Column(nullable = false)
    private String pregunta3;

    @Column(length = 500)
    private String comentario;

    // Constructor vacío
    public Cuestionario() {
    }

    // Constructor
    public Cuestionario(String pregunta1, String pregunta2, String pregunta3, String comentario) {
        this.pregunta1 = pregunta1;
        this.pregunta2 = pregunta2;
        this.pregunta3 = pregunta3;
        this.comentario = comentario;
    }

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public String getPregunta1() {
        return pregunta1;
    }

    public void setPregunta1(String pregunta1) {
        this.pregunta1 = pregunta1;
    }

    public String getPregunta2() {
        return pregunta2;
    }

    public void setPregunta2(String pregunta2) {
        this.pregunta2 = pregunta2;
    }

    public String getPregunta3() {
        return pregunta3;
    }

    public void setPregunta3(String pregunta3) {
        this.pregunta3 = pregunta3;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}