package domínio;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "TB_CARRO")
public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "carro_seq")
    @SequenceGenerator(name = "carro_seq", sequenceName = "seq_carro", allocationSize = 1)
    private Long id;

    @Column(name = "Codigo", length = 30, nullable = false, unique = true)
    private String codigo;

    @Column(name = "Nome", length = 50, nullable = false)
    private String nome;

    @Column(name = "Valor", nullable = false)
    private BigDecimal valor;

    @Column(name = "Ano", nullable = false)
    private Integer ano;

    @ManyToOne
    @JoinColumn(name = "id_marca_fk", foreignKey = @ForeignKey(name = "fk_marca_carro"))
    private Marca marca;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_dono_fk", foreignKey = @ForeignKey(name = "fk_dono_carro"))
    private Dono dono;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "TB_CARRO_ACESSORIO",
            joinColumns = @JoinColumn(name = "id_carro_fk"),
            inverseJoinColumns = @JoinColumn(name = "id_acessorio_fk")
    )
    private List<Acessorio> acessorios = new ArrayList<>();

    public void addAcc(Acessorio acessorio) {
        acessorios.add(acessorio);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public Dono getDono() {
        return dono;
    }

    public void setDono(Dono dono) {
        this.dono = dono;
    }

    public List<Acessorio> getAcessorios() {
        return acessorios;
    }

    public void setAcessorios(List<Acessorio> acessorios) {
        this.acessorios = acessorios;
    }


}