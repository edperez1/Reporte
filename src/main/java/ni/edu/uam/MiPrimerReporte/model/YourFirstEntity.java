package ni.edu.uam.MiPrimerReporte.model;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class YourFirstEntity {
    @Column(length=50) @Required
    String description;

    LocalDate date;

    BigDecimal amount;
}
