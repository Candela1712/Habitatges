package cat.dam.habitatges.model;

import jakarta.persistence.*;

@Entity
@Table(name = "habitatges")
public class Habitatge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "referencia_cadastral",
            nullable = false, unique = true, length = 20)
    private String referenciaCadastral;

    @Column(nullable = false, length = 150)
    private String adreca;

    @Column(nullable = false, length = 50)
    private String poblacio;

    private double superficie;

    private int habitacions;

    @Column(name = "any_construccio", nullable = false)
    private int anyConstruccio;

    @Transient
    private int antiguitat;

    @OneToOne
    @JoinColumn(name = "id_certificat",
                unique = true, nullable = true)
    private CertificatEnergetic certificat;

    public Habitatge() {
    }

    public Habitatge(String referenciaCadastral, String adreca,
                 String poblacio, double superficie,
                 int habitacions, int anyConstruccio) {

    this.referenciaCadastral = referenciaCadastral;
    this.adreca = adreca;
    this.poblacio = poblacio;
    this.superficie = superficie;
    this.habitacions = habitacions;
    this.anyConstruccio = anyConstruccio;
}
}