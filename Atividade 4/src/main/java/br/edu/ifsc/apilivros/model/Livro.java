package br.edu.ifsc.apilivros.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "livro")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer id;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(nullable = false, unique = true, length = 20)
    private String isbn;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precoDeCusto;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precoDeVenda;

    // margem em porcentagem: 40 significa 40%
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal margemDeLucro;

    @Column(nullable = false)
    private LocalDate dataDeCadastro;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusLivro status;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "autor_id", nullable = false)
    private Autor autor;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "editora_id", nullable = false)
    private Editora editora;

    /**
     * Preco de venda = preco de custo + margem de lucro (em %), com 2 casas decimais.
     * Ex.: custo 50,00 com margem 40 -> venda 70,00.
     */
    public void calcularPrecoVenda() {
        this.precoDeCusto = precoDeCusto.setScale(2, RoundingMode.HALF_UP);
        this.margemDeLucro = margemDeLucro.setScale(2, RoundingMode.HALF_UP);
        BigDecimal fator = BigDecimal.ONE.add(margemDeLucro.divide(BigDecimal.valueOf(100)));
        this.precoDeVenda = precoDeCusto.multiply(fator).setScale(2, RoundingMode.HALF_UP);
    }
}
