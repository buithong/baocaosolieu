package com.CSDL_Huyen.Controller.HeThong;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.CSDL_Huyen.Common.ModelPage;
import com.CSDL_Huyen.Dto.ChucVuDto;
import com.CSDL_Huyen.Dto.VaiTroDto;
import com.CSDL_Huyen.HeThong.Repository.HeThongQuyenRepository;
import com.CSDL_Huyen.HeThong.Repository.HeThongVaiTroRepository;
import com.CSDL_Huyen.Models.HeThong_ChucVu;
import com.CSDL_Huyen.Models.HeThong_Quyen;
import com.CSDL_Huyen.Models.HeThong_VaiTro;
import com.CSDL_Huyen.Payload.PagedResponse;
import com.CSDL_Huyen.Ulti.AppConstants;
import com.CSDL_Huyen.Ulti.CommonUtils;

@RestController
@RequestMapping("/api/hethong")
public class VaiTroController {

	@Autowired
	HeThongVaiTroRepository heThongVaiTroRepository;
	@Autowired
	HeThongQuyenRepository heThongQuyenRepository;

	@Autowired
	private CommonUtils cmut;

	@PostMapping("/vaitro/create")
	public ResponseEntity<?> addVaiTro(@RequestBody VaiTroDto vtDto) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			HeThong_VaiTro vt = new HeThong_VaiTro();
			vt.setIsHoatDong(vtDto.getIsHoatDong());
			vt.setMaVaiTro(vtDto.getMaVaiTro());
			vt.setParentVaiTro(vtDto.getParentVaiTro());
			vt.setTenVaiTro(vtDto.getTenVaiTro());
			Boolean existTenVT = heThongVaiTroRepository.existsByTenVaiTro(vtDto.getTenVaiTro());
			if (existTenVT) {
				return ResponseEntity.badRequest().body("exist TenVaiTro");
			}
			if (vtDto.getQuyens() != null) {
				Optional<HeThong_Quyen> quyenOptional = heThongQuyenRepository.findById(vtDto.getQuyens());
				if (quyenOptional.isEmpty()) {
					return ResponseEntity.badRequest().body("quyen is not found");
				}
				HeThong_Quyen q = quyenOptional.get();
				vt.getQuyens().add(q);
			}
			heThongVaiTroRepository.save(vt);
			return ResponseEntity.ok(HttpStatus.CREATED);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}

	@PutMapping("/vaitro/update/{id}")
	public ResponseEntity<?> updateVaiTro(@RequestBody VaiTroDto vtDto, @PathVariable("id") Long id) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			Optional<HeThong_VaiTro> vtOptional = heThongVaiTroRepository.findById(id);
			if (vtOptional.isEmpty()) {
				return ResponseEntity.notFound().build();
			}
			HeThong_VaiTro vt = vtOptional.get();
			vt.setIsHoatDong(vtDto.getIsHoatDong());
			vt.setMaVaiTro(vtDto.getMaVaiTro());
			vt.setParentVaiTro(vtDto.getParentVaiTro());
			vt.setTenVaiTro(vtDto.getTenVaiTro());
			Boolean existTenVT = heThongVaiTroRepository.existsByIdNotAndTenVaiTro(id, vtDto.getTenVaiTro());
			if (existTenVT) {
				return ResponseEntity.badRequest().body("exist TenVaiTro");
			}
			if (vtDto.getQuyens() != null) {
				Optional<HeThong_Quyen> quyenOptional = heThongQuyenRepository.findById(vtDto.getQuyens());
				if (quyenOptional.isEmpty()) {
					return ResponseEntity.badRequest().body("quyen is not found");
				}
				HeThong_Quyen q = quyenOptional.get();
				vt.getQuyens().clear();
				vt.getQuyens().add(q);
			}
			HeThong_VaiTro vtsave = heThongVaiTroRepository.save(vt);
			return ResponseEntity.ok(vtsave);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}

	@GetMapping("/vaitro/{id}")
	public ResponseEntity<?> getVaiTro(@PathVariable("id") Long id) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		Optional<HeThong_VaiTro> find = heThongVaiTroRepository.findById(id);
		if (find.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok().body(find.get());
	}

	@DeleteMapping("/vaitro/delete/{id}")
	public ResponseEntity<?> deleteVaiTro(@PathVariable("id") Long id) {
		try {
			Optional<HeThong_VaiTro> find = heThongVaiTroRepository.findById(id);
			if (find.isEmpty()) {
				return ResponseEntity.notFound().build();
			}
			heThongVaiTroRepository.deleteVaiTroAndRelations(id);
			return ResponseEntity.ok().body("Delete VaiTro Success");
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}

	@GetMapping("/vaitro")
	public ResponseEntity<PagedResponse<HeThong_VaiTro>> getVaiTroPage(
			@RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(value = "size", defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
			@RequestParam(value = "properties_sort", defaultValue = AppConstants.DEFAULT_PROPERTIES_SORT) String properties_sort,
			@RequestParam(value = "type_sort", defaultValue = AppConstants.DEFAULT_TYPE_SORT) String type_sort,
			@RequestParam(defaultValue = "") String tenVaiTro, @RequestParam(defaultValue = "") String maVaiTro) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return ResponseEntity.status(HttpStatus.OK).body(PagedResponse.empty("FORBIDEN"));
		}
		try {
			Pageable pageable = createPageable(page, size, properties_sort, type_sort);
			Page<HeThong_VaiTro> pagevaitro = queryPage(tenVaiTro, maVaiTro, pageable);
			if (pagevaitro.isEmpty() && page > 0) {
				int lastPage = Math.max(0, pagevaitro.getTotalPages() - 1);
				pageable = createPageable(lastPage, size, properties_sort, type_sort);
				pagevaitro = queryPage(tenVaiTro, maVaiTro, pageable);
			}
			List<HeThong_VaiTro> lstResponses = pagevaitro.getContent();
			PagedResponse<HeThong_VaiTro> pagedResponse = new PagedResponse<>(lstResponses, pagevaitro.getNumber(),
					pagevaitro.getSize(), pagevaitro.getTotalElements(), pagevaitro.getTotalPages(),
					pagevaitro.isLast(), "ok");
			return ResponseEntity.ok(pagedResponse);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(PagedResponse.empty("Internal Server Error: " + e.getMessage()));
		}
	}

	private Pageable createPageable(int page, int size, String properties_sort, String type_sort) {
		return PageRequest.of(Math.max(0, page), size, Sort.by(Sort.Direction.fromString(type_sort), properties_sort));
	}

	private Page<HeThong_VaiTro> queryPage(String tenVaiTro, String maVaiTro, Pageable pageable) {
		if (tenVaiTro.isEmpty() && maVaiTro.isEmpty()) {
			return heThongVaiTroRepository.findAll(pageable);
		} else if (!tenVaiTro.isEmpty() && maVaiTro.isEmpty()) {
			return heThongVaiTroRepository.findByTenVaiTroContainingIgnoreCase(tenVaiTro, pageable);
		} else if (tenVaiTro.isEmpty() && !maVaiTro.isEmpty()) {
			return heThongVaiTroRepository.findByMaVaiTroContainingIgnoreCase(maVaiTro, pageable);
		} else {
			return heThongVaiTroRepository.findByTenVaiTroContainingIgnoreCaseAndMaVaiTroContainingIgnoreCase(tenVaiTro,
					maVaiTro, pageable);
		}
	}
}
