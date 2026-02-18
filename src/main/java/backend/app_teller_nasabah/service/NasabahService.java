package backend.app_teller_nasabah.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import backend.app_teller_nasabah.model.NasabahRequest;
import backend.app_teller_nasabah.model.NasabahResponse;

public interface NasabahService {
	public NasabahResponse create(NasabahRequest nasabahRequest, MultipartFile file) throws IOException;
	List<NasabahResponse> findAll();
	NasabahResponse findByIdentityNumber(String noNik);
	NasabahResponse update(NasabahRequest nasabahRequest, MultipartFile file) throws IOException;
	void delete(String noNik) throws IOException;
}
