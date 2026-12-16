package cat.dam.habitatges.model;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "certificats")
public class CertificatEnergetic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_registre", nullable = false, unique = true)
    private String numeroRegistre;

    @Column(nullable = false, length = 1)
    private String qualificacio;
    private double consum;
    private double emissions;

    @Column(name = "data_emissio", nullable = false)
    private LocalDate dataEmissio;

    @Column(name = "data_caducitat", nullable = false)
    private LocalDate dataCaducitat;

    public CertificatEnergetic() {
    }

    public CertificatEnergetic(String numeroRegistre,
                           String qualificacio,
                           double consum, double emissions,
                           LocalDate dataEmissio,
                           LocalDate dataCaducitat) {

        this.numeroRegistre = numeroRegistre;
        this.qualificacio = qualificacio;
        this.consum = consum;
        this.emissions = emissions;
        this.dataEmissio = dataEmissio;
        this.dataCaducitat = dataCaducitat;
    }
}