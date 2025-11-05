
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
import com.CSDL_Huyen.Dto.QuyenDto;
import com.CSDL_Huyen.HeThong.Repository.HeThongQuyenRepository;
import com.CSDL_Huyen.Models.HeThong_ChucVu;
import com.CSDL_Huyen.Models.HeThong_Quyen;
import com.CSDL_Huyen.Payload.PagedResponse;
import com.CSDL_Huyen.Ulti.AppConstants;
import com.CSDL_Huyen.Ulti.CommonUtils;

@RestController
@RequestMapping("/api/hethong")
public class QuyenController {
	@Autowired
	private HeThongQuyenRepository quyenRepository;

	@Autowired
	private CommonUtils cmut;
	
	@GetMapping("/quyen/{id}")
	public ResponseEntity<?> getQuyen(@PathVariable("id") Long id){
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		Optional<HeThong_Quyen> find = quyenRepository.findById(id);
		if(find.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok().body(find.get());
	}
	
	@DeleteMapping("/quyen/delete/{id}")
	public ResponseEntity<?> deleteQuyen(@PathVariable("id") Long id){
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			Optional<HeThong_Quyen> find = quyenRepository.findById(id);
			if(find.isEmpty()) {
				return ResponseEntity.notFound().build();
			}

			quyenRepository.deleteQuyenAndRelations(id);
			return ResponseEntity.ok().body("Delete success");
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}	
	}
	
	@PostMapping("/quyen/create")
	public ResponseEntity<?> addQuyen(@RequestBody QuyenDto qDto) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			HeThong_Quyen htq = new HeThong_Quyen();
			htq.setIsHoatDong(qDto.getIsHoatDong());
			htq.setMaQuyen(qDto.getMaQuyen());
			htq.setTenQuyen(qDto.getTenQuyen());
			Boolean existquyen = quyenRepository.existsByTenQuyen(qDto.getTenQuyen());
			if(existquyen) {
				return ResponseEntity.badRequest().body("TenQuyen Exist");
			}
			quyenRepository.save(htq);
			return ResponseEntity.ok(HttpStatus.CREATED);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}
	
	@PutMapping("/quyen/update/{id}")
	public ResponseEntity<?> updateQuyen(@RequestBody QuyenDto qDto,@PathVariable("id") Long id) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			Optional<HeThong_Quyen> find = quyenRepository.findById(id);
			if(find.isEmpty()) {
				return ResponseEntity.notFound().build();
			}
			HeThong_Quyen htq =  find.get();
			htq.setIsHoatDong(qDto.getIsHoatDong());
			htq.setMaQuyen(qDto.getMaQuyen());
			htq.setTenQuyen(qDto.getTenQuyen());
			Boolean existquyen = quyenRepository.existsByIdNotAndTenQuyen(id,qDto.getTenQuyen());
			if(existquyen) {
				return ResponseEntity.badRequest().body("TenQuyen Exist");
			}
			quyenRepository.save(htq);
			return ResponseEntity.ok().body("Update Success");
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}
	
	@GetMapping("/quyen")
	public ResponseEntity<PagedResponse<HeThong_Quyen>> getChucVuPage(
			@RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(value = "size", defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
			@RequestParam(value = "properties_sort", defaultValue = AppConstants.DEFAULT_PROPERTIES_SORT) String properties_sort,
			@RequestParam(value = "type_sort", defaultValue = AppConstants.DEFAULT_TYPE_SORT) String type_sort,
			@RequestParam(defaultValue = "") String tenQuyen,
			@RequestParam(defaultValue = "") String maQuyen) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return ResponseEntity.status(HttpStatus.OK).body(PagedResponse.empty("FORBIDEN"));
		}
		try {

			Pageable pageable = createPageable(page, size, properties_sort, type_sort);
			Page<HeThong_Quyen> pagequyen = queryPage(tenQuyen, maQuyen, pageable);
			if (pagequyen.isEmpty() && page > 0) {
				int lastPage = Math.max(0, pagequyen.getTotalPages() - 1);
				pageable = createPageable(lastPage, size, properties_sort, type_sort);
				pagequyen = queryPage(tenQuyen, maQuyen, pageable);
			}
			List<HeThong_Quyen> lstResponses = pagequyen.getContent();
			PagedResponse<HeThong_Quyen> pagedResponse = new PagedResponse<>(lstResponses, pagequyen.getNumber(),
					pagequyen.getSize(), pagequyen.getTotalElements(), pagequyen.getTotalPages(), pagequyen.isLast(), "ok");
			return ResponseEntity.ok(pagedResponse);
		} catch (Exception e) {
			return ResponseEntity.ok(PagedResponse.empty(e.getMessage()));
		}
	}
	
	private Pageable createPageable(int page, int size, String properties_sort, String type_sort) {
		return PageRequest.of(Math.max(0, page), size, Sort.by(Sort.Direction.fromString(type_sort), properties_sort));
	}

	private Page<HeThong_Quyen> queryPage(String tenQuyen, String maQuyen, Pageable pageable) {
		if (tenQuyen.isEmpty() && maQuyen.isEmpty()) {
			return quyenRepository.findAll(pageable);
		} else if (!tenQuyen.isEmpty() && maQuyen.isEmpty()) {
			return quyenRepository.findByTenQuyenContainingIgnoreCase(tenQuyen, pageable);
		} else if (tenQuyen.isEmpty() && !maQuyen.isEmpty()) {
			return quyenRepository.findByMaQuyenContainingIgnoreCase(maQuyen, pageable);
		} else {
			return quyenRepository.findByTenQuyenContainingIgnoreCaseAndMaQuyenContainingIgnoreCase(tenQuyen,
					maQuyen, pageable);
		}
	}
}
