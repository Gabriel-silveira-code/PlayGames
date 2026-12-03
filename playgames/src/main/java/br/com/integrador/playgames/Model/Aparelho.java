package br.com.integrador.playgames.Model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "aparelhos")
public class Aparelho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String marca;

    @Column(nullable = false, length = 100)
    private String modelo;

    @Column(nullable = false)
    private LocalDate lancamento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoAparelho tipo;

    public Aparelho() {

    }

    public Aparelho(String nome, String marca, String modelo, LocalDate lancamento, TipoAparelho tipo) {
        this.nome = nome;
        this.marca = marca;
        this.modelo = modelo;
        this.lancamento = lancamento;
        this.tipo = tipo;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public LocalDate getLancamento() {
        return lancamento;
    }

    public void setLancamento(LocalDate lancamento) {
        this.lancamento = lancamento;
    }

    public TipoAparelho getTipo() {
        return tipo;
    }

    public void setTipo(TipoAparelho tipo) {
        this.tipo = tipo;
    }

}
