package br.com.integrador.playgames.Model;


import jakarta.persistence.*;
import jakarta.persistence.OneToOne;
import java.time.LocalDate;

@Entity 
@Table(name = "atendimento") 
public class Atendimento {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "empresa_id", referencedColumnName = "id", nullable = false)
    private Empresa empresa;

    @OneToOne(mappedBy = "atendimento")
    private OrdemServico ordemservico; 
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id", referencedColumnName = "id", nullable = false)
    private Usuario usuario;

    @ManyToOne(optional = false)
    @JoinColumn(name = "funcionario_id", referencedColumnName = "id", nullable = false)
    private Funcionario funcionario;

    @ManyToOne(optional = false)
    @JoinColumn(name = "aparelho_id", referencedColumnName = "id", nullable = false)
    private Aparelho aparelho;

    @Column(nullable = false)
    private LocalDate recebimento;

    @Column(nullable = false)
    private String estado;
    
    @Column(nullable = false)
    private String servico;
    
    public Atendimento() {

    }

    public Atendimento(Empresa empresa,OrdemServico ordemservico, Usuario usuario, Funcionario funcionario, Aparelho aparelho, LocalDate recebimento, String estado, String servico) {
        this.empresa = empresa;
        this.ordemservico = ordemservico;
        this.usuario = usuario;
        this.funcionario = funcionario;
        this.aparelho = aparelho;
        this.recebimento = recebimento;
        this.estado = estado;
        this.servico = servico;
    }

    public Long getId() {
        return id;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public OrdemServico getOrdemServico() {
        return ordemservico;
    }

    public void setOrdemServico(OrdemServico ordemServico) {
        this.ordemservico = ordemServico;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public Aparelho getAparelho() {
        return aparelho;
    }

    public void setAparelho(Aparelho aparelho) {
        this.aparelho = aparelho;
    }

    public LocalDate getRecebimento() {
        return recebimento;
    }

    public void setRecebimento(LocalDate recebimento) {
        this.recebimento = recebimento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getServico() {
        return servico;
    }

    public void setServico(String servico) {
        this.servico = servico;
    }

}
