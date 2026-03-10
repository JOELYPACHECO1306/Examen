package edu.utvt.examen1.data.entitis;

import jakarta.persistence.*;

@Entity
@Table(name = "te_evaluacion")
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "estudiante_id")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "docente_id")
    private Docente docente;

    @OneToOne
    @JoinColumn(name = "cuestionario_id")
    private Cuestionario cuestionario;

    @Column(nullable = false)
    private Double puntajeFinal;

    // Constructor vacío
    public Evaluacion() {
    }

    public Evaluacion(Estudiante estudiante, Docente docente, Cuestionario cuestionario, Double puntajeFinal) {
        this.estudiante = estudiante;
        this.docente = docente;
        this.cuestionario = cuestionario;
        this.puntajeFinal = puntajeFinal;
    }

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
    }

    public Cuestionario getCuestionario() {
        return cuestionario;
    }

    public void setCuestionario(Cuestionario cuestionario) {
        this.cuestionario = cuestionario;
    }

    public Double getPuntajeFinal() {
        return puntajeFinal;
    }

    public void setPuntajeFinal(Double puntajeFinal) {
        this.puntajeFinal = puntajeFinal;
    }
}