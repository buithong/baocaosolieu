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
import com.CSDL_Huyen.HeThong.Repository.HeThongChucVuRepository;
import com.CSDL_Huyen.Models.HeThong_ChucVu;
import com.CSDL_Huyen.Models.HeThong_NguoiDung;
import com.CSDL_Huyen.Payload.ApiResponse;
import com.CSDL_Huyen.Payload.PagedResponse;
import com.CSDL_Huyen.Ulti.AppConstants;
import com.CSDL_Huyen.Ulti.CommonUtils;

@RestController
@RequestMapping("/api/hethong")
public class ChucVuController {

	@Autowired
	private HeThongChucVuRepository ht_cvRepository;

	@Autowired
	private CommonUtils cmut;

	@PostMapping("/chucvu/create")
	public ResponseEntity<?> addChucVu(@RequestBody ChucVuDto cvDto) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			HeThong_ChucVu htcv = new HeThong_ChucVu();
			htcv.setIsChuyenTrach(cvDto.getIsChuyenTrach());
			htcv.setIsLanhDao(cvDto.getIsLanhDao());
			htcv.setIsSuDung(cvDto.getIsSuDung());
			htcv.setMaChucVu(cvDto.getMaChucVu());
			htcv.setTenChucVu(cvDto.getTenchucVu());
			htcv.setThuTu(cvDto.getThuTu());
			if (ht_cvRepository.existsByTenChucVu(cvDto.getTenchucVu())) {
				return new ResponseEntity(new ApiResponse(false, " TenChucVu is already taken!"),
						HttpStatus.BAD_REQUEST);
			}
			ht_cvRepository.save(htcv);
			return ResponseEntity.ok(new ApiResponse(true, "ChucVu created successfully"));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}

	@PutMapping("/chucvu/update/{id}")
	public ResponseEntity<?> updateChucVu(@RequestBody ChucVuDto cvDto, @PathVariable("id") Long id) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			Optional<HeThong_ChucVu> find = ht_cvRepository.findById(id);
			if (find.isEmpty()) {
				return ResponseEntity.notFound().build();
			}
			HeThong_ChucVu htcv = find.get();
			htcv.setIsChuyenTrach(cvDto.getIsChuyenTrach());
			htcv.setIsLanhDao(cvDto.getIsLanhDao());
			htcv.setIsSuDung(cvDto.getIsSuDung());
			htcv.setMaChucVu(cvDto.getMaChucVu());
			htcv.setTenChucVu(cvDto.getTenchucVu());
			htcv.setThuTu(cvDto.getThuTu());
			if (ht_cvRepository.existsByTenChucVuAndIdNot(cvDto.getTenchucVu(), id)) {
				return new ResponseEntity(new ApiResponse(false, " TenChucVu is already taken!"),
						HttpStatus.BAD_REQUEST);
			}
			HeThong_ChucVu shtcv = ht_cvRepository.save(htcv);
			return ResponseEntity.ok().body(shtcv);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}

	@GetMapping("/chucvu/{id}")
	public ResponseEntity<?> getNguoiDung(@PathVariable("id") Long id) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			Optional<HeThong_ChucVu> find = ht_cvRepository.findById(id);
			if (find.isPresent()) {
				return new ResponseEntity<>(find.get(), HttpStatus.OK);
			} else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}

	@DeleteMapping("/chucvu/delete/{id}")
	public ResponseEntity<String> deleteChucVu(@PathVariable("id") Long id) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			Optional<HeThong_ChucVu> findid = ht_cvRepository.findById(id);
			if (!findid.isPresent()) {
				return ResponseEntity.notFound().build();
			}
			ht_cvRepository.deleteChucVuAndRelations(id);
			Optional<HeThong_ChucVu> find = ht_cvRepository.findById(id);
			if (!find.isPresent()) {
				return ResponseEntity.badRequest().body("DELETE Fail!");
			}
			return ResponseEntity.ok("DELETE Success!");
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
		}
	}

	@GetMapping("/chucvu")
	public ResponseEntity<PagedResponse<HeThong_ChucVu>> getChucVuPage(
			@RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(value = "size", defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
			@RequestParam(value = "properties_sort", defaultValue = AppConstants.DEFAULT_PROPERTIES_SORT) String properties_sort,
			@RequestParam(value = "type_sort", defaultValue = AppConstants.DEFAULT_TYPE_SORT) String type_sort,
			@RequestParam(defaultValue = "") String tenChucVu,
			@RequestParam(defaultValue = "") String maChucVu) {
		
		try {
			if (!cmut.checkVaiTro("ADMIN")) {
				return ResponseEntity.status(HttpStatus.OK).body(PagedResponse.empty("FORBIDEN"));
			}
			Pageable pageable = createPageable(page, size, properties_sort, type_sort);
			Page<HeThong_ChucVu> pagechucvu = queryPage(tenChucVu, maChucVu, pageable);
			if (pagechucvu.isEmpty() && page > 0) {
				int lastPage = Math.max(0, pagechucvu.getTotalPages() - 1);
				pageable = createPageable(lastPage, size, properties_sort, type_sort);
				pagechucvu = queryPage(tenChucVu, maChucVu, pageable);
			}
			List<HeThong_ChucVu> lstResponses = pagechucvu.getContent();

			// Tạo phản hồi có phân trang
			PagedResponse<HeThong_ChucVu> pagedResponse = new PagedResponse<>(lstResponses, pagechucvu.getNumber(),
					pagechucvu.getSize(), pagechucvu.getTotalElements(), pagechucvu.getTotalPages(), pagechucvu.isLast(), "ok");

			// Trả về phản hồi thành công
			return ResponseEntity.ok(pagedResponse);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(PagedResponse.empty("Internal Server Error: " + e.getMessage()));
		}
	}

	private Pageable createPageable(int page, int size, String properties_sort, String type_sort) {
		return PageRequest.of(Math.max(0, page), size, Sort.by(Sort.Direction.fromString(type_sort), properties_sort));
	}

	private Page<HeThong_ChucVu> queryPage(String tenChucVu, String maChucVu, Pageable pageable) {
		if (tenChucVu.isEmpty() && maChucVu.isEmpty()) {
			return ht_cvRepository.findAll(pageable);
		} else if (!tenChucVu.isEmpty() && maChucVu.isEmpty()) {
			return ht_cvRepository.findByTenChucVuContainingIgnoreCase(tenChucVu, pageable);
		} else if (tenChucVu.isEmpty() && !maChucVu.isEmpty()) {
			return ht_cvRepository.findByMaChucVuContainingIgnoreCase(maChucVu, pageable);
		} else {
			return ht_cvRepository.findByTenChucVuContainingIgnoreCaseAndMaChucVuContainingIgnoreCase(tenChucVu,
					maChucVu, pageable);
		}
	}
}
