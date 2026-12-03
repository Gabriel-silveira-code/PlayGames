package br.com.integrador.playgames.Model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "ordem_servico")
public class OrdemServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "atendimento_id", referencedColumnName = "id", nullable = false, unique = true)
    private Atendimento atendimento;

    @Column(nullable = false)
    private LocalDate abertura;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 100)
    private TipoStatus status;

    @Column(length = 2000)
    private String diagnostico;

    public OrdemServico() {

    }

    public OrdemServico(Atendimento atendimento, LocalDate abertura, TipoStatus status) {
        this.atendimento = atendimento;
        this.abertura = abertura;
        this.status = status;
    }

    public OrdemServico(Atendimento atendimento, LocalDate abertura, TipoStatus status, String diagnostico) {
        this(atendimento, abertura, status);
        this.diagnostico = diagnostico;
    }

    public Long getId() {
        return id;
    }

    public Atendimento getAtendimento() {
        return atendimento;
    }

    public void setAtendimento(Atendimento atendimento) {
        this.atendimento = atendimento;
    }

    public LocalDate getAbertura() {
        return abertura;
    }

    public void setAbertura(LocalDate abertura) {
        this.abertura = abertura;
    }

    public TipoStatus getStatus() {
        return status;
    }

    public void setStatus(TipoStatus status) {
        this.status = status;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

}
