package backend.app_teller_nasabah.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NasabahResponse {
    private String noNik;
    private String namaNasabah;
    private String alamatNasabah;
    private String nikUploadPath;
}
