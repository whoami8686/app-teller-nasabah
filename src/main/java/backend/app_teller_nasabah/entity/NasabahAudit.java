package backend.app_teller_nasabah.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

@Data
@Entity
@Builder
@Table(name="teller_nasabah_audit")
public class NasabahAudit {
	@Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String noNik;

    @Column(nullable = false)
    private String action; 

    @Column(columnDefinition = "TEXT")
    private Object oldData;

    @Column(columnDefinition = "TEXT")
    private Object newData;
    
    @Column(nullable = false)
    private LocalDateTime performedAt;
    
    @Column(nullable = false)
    private String performedBy;
}
