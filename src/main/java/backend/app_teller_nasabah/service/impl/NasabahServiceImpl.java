package backend.app_teller_nasabah.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import backend.app_teller_nasabah.entity.Nasabah;
import backend.app_teller_nasabah.model.NasabahRequest;
import backend.app_teller_nasabah.model.NasabahResponse;
import backend.app_teller_nasabah.repository.NasabahRepository;
import backend.app_teller_nasabah.service.NasabahAuditService;
import backend.app_teller_nasabah.service.NasabahService;
import backend.app_teller_nasabah.service.ValidationService;
import jakarta.transaction.Transactional;

@Service
public class NasabahServiceImpl implements NasabahService {
	@Autowired
	private NasabahRepository nasabahRepository;
	
	@Autowired
	private ValidationService validationService;
	
	@Autowired
	private NasabahAuditService nasabahAuditService;

	private final String UPLOAD_DIR = "uploads/";

	@Override
	@Transactional
	public NasabahResponse create(NasabahRequest request, MultipartFile file) throws IOException {

	    validationService.validate(request);

	    if (nasabahRepository.existsByNoNik(request.getNoNik())) {
	        throw new ResponseStatusException( HttpStatus.BAD_REQUEST, "NIK has been registered");
	    }

	    String originalFileName = file.getOriginalFilename();
	    String extension = "";
	    if (originalFileName != null && originalFileName.contains(".")) {
	        extension = originalFileName.substring(originalFileName.lastIndexOf("."));
	    }

	    String fileName = UUID.randomUUID() + extension;

	    Path uploadDir = Paths.get(UPLOAD_DIR);
	    Files.createDirectories(uploadDir);

	    Path filePath = uploadDir.resolve(fileName);
	    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

	    Nasabah nasabah = new Nasabah();
	    nasabah.setNoNik(request.getNoNik());
	    nasabah.setNamaNasabah(request.getNamaNasabah());
	    nasabah.setAlamatNasabah(request.getAlamatNasabah());
	    nasabah.setNikUploadPath(UPLOAD_DIR+fileName);

	    nasabahRepository.save(nasabah);
	    
	    nasabahAuditService.logAudit(nasabah.getNoNik(),"CREATE",null,nasabah);
	    return toNasabahResponse(nasabah);
	}
	
	private NasabahResponse toNasabahResponse(Nasabah nasabah) {
		return NasabahResponse.builder()
				.noNik(nasabah.getNoNik())
				.namaNasabah(nasabah.getNamaNasabah())
				.alamatNasabah(nasabah.getAlamatNasabah())
				.nikUploadPath(nasabah.getNikUploadPath())
				.build();
	}


	@Override
	public List<NasabahResponse> findAll() {
		
		List<Nasabah> listNasabah = nasabahRepository.findAll();
		return listNasabah.stream().map(this::toNasabahResponse).toList();
	}

	@Override
	public NasabahResponse findByIdentityNumber(String identityNumber) {
		Nasabah nasabah = nasabahRepository.findByNoNik(identityNumber);
		if(nasabah == null) {
			throw new ResponseStatusException( HttpStatus.BAD_REQUEST, "NIK not found");
		}
		return toNasabahResponse(nasabah);
	}

	@Override
	@Transactional
	public NasabahResponse update(NasabahRequest request, MultipartFile file) throws IOException {

	    Nasabah nasabah = nasabahRepository.findByNoNik(request.getNoNik());
	    if (nasabah == null) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "NIK not found");
	    }

	    Nasabah oldDataNasabahForAudit = new Nasabah(nasabah.getId(),
	    		nasabah.getNoNik(),
	    		nasabah.getNamaNasabah(),
	    		nasabah.getAlamatNasabah(),
	    		nasabah.getNikUploadPath()
	    );

	    // Update fields
	    nasabah.setNamaNasabah(request.getNamaNasabah());
	    nasabah.setAlamatNasabah(request.getAlamatNasabah());

	    if (file != null && !file.isEmpty()) {
	        deleteFile(nasabah.getNikUploadPath());
	        String newFileName = saveFile(file);
	        nasabah.setNikUploadPath(UPLOAD_DIR+newFileName);
	    }

	    nasabahRepository.save(nasabah);

	    // Log audit
	    nasabahAuditService.logAudit(nasabah.getNoNik(), "UPDATE", oldDataNasabahForAudit, nasabah);

	    return toNasabahResponse(nasabah);
	}

	@Override
	@Transactional
	public void delete(String noNik) throws IOException {
		Nasabah nasabah = nasabahRepository.findByNoNik(noNik);
		if(nasabah == null) {
			throw new ResponseStatusException( HttpStatus.BAD_REQUEST, "NIK not found");
		}
		deleteFile(nasabah.getNikUploadPath());
		nasabahRepository.delete(nasabah);
		nasabahAuditService.logAudit(nasabah.getNoNik(),"DELETE",nasabah,null);
	}

	private String saveFile(MultipartFile file) throws IOException {

		Files.createDirectories(Paths.get(UPLOAD_DIR));
		String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
		Path path = Paths.get(UPLOAD_DIR + fileName);
		Files.write(path, file.getBytes());

		return fileName;
	}

	private void deleteFile(String filePathFromDb) throws IOException {
	    String fileName = Paths.get(filePathFromDb).getFileName().toString();
	    Path path = Paths.get(UPLOAD_DIR).resolve(fileName).toAbsolutePath().normalize();
	    Files.deleteIfExists(path);
	}


}
