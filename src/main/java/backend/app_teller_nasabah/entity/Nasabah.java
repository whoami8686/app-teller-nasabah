package backend.app_teller_nasabah.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="teller_nasabah")
public class Nasabah {
	@Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @NotBlank(message = "NIK is required")
	@Column(unique = true, nullable = false, updatable = false)
    private String noNik;
	
	@NotBlank(message = "Nama Nasabah is required")
    @Size(min = 1, message = "Nama Nasabah must be at least 1 character")
    private String namaNasabah;
	
	@NotBlank(message = "Alamat Nasabah is required")
    @Size(min = 1, message = "Alamat Nasabah must be at least 1 character")
    private String alamatNasabah;
	
	@NotBlank(message = "NIK Upload Path is required")
    @Size(min = 1, message = "NIK Upload Path must be at least 1 character")
    private String nikUploadPath;

}
