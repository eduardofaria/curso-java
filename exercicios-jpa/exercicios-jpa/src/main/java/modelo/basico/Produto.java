package modelo.basico;

import javax.persistence.*;

@Entity
@Table(name = "produtos", schema = "curso_java")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "prod_nome", length = 200, nullable = false)
    private String nome;

    @Column(name = "prod_preco", nullable = false, precision = 11, scale = 2) //precision = casas decimais TOTAL, scale = casas decimais à direita da vírgula ex: 000000000,00
    private Double preco;

    public Produto() {
        // Precisa ter o constructor padrão, ou o JPA não consegue gerar os Objetos
    }

    public Produto(String nome, Double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}
