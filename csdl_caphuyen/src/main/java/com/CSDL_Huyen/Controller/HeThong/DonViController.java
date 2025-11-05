package com.CSDL_Huyen.Controller.HeThong;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CSDL_Huyen.HeThong.Repository.HeThongDonviRepository;
import com.CSDL_Huyen.HeThong.Repository.HeThongNguoiDungRepository;
import com.CSDL_Huyen.Models.HeThong_DonVi;
import com.CSDL_Huyen.Models.HeThong_NguoiDung;
import com.CSDL_Huyen.Service.HeThong.DonViService;
import com.CSDL_Huyen.Ulti.CommonUtils;

@RestController
@RequestMapping("/api/hethong")
public class DonViController {

	@Autowired
	HeThongDonviRepository donviRepository;
	@Autowired
	HeThongNguoiDungRepository nguoiDungRepository;
	@Autowired
	private DonViService donViService;
	@Autowired
	private CommonUtils cmut;
	
	@GetMapping("/donvi/{id}")
	public ResponseEntity<?> getDonVi(@PathVariable("id") Long id){
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			Optional<HeThong_DonVi> find = donviRepository.findById(id);
			if(find.isEmpty()) {
				return ResponseEntity.notFound().build();
			}
			return ResponseEntity.ok().body(find.get());
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
		
	}
	
	@DeleteMapping("/donvi/delete/{id}")
	public ResponseEntity<?> deleteQuyen(@PathVariable("id") Long id){
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			Optional<HeThong_DonVi> find = donviRepository.findById(id);
			if(find.isEmpty()) {
				return ResponseEntity.notFound().build();
			}
			List<HeThong_NguoiDung>  findDonViByNguoiDung = nguoiDungRepository.findByHeThongDonVi_Id(id);

			if(findDonViByNguoiDung.size()>1) {
				return ResponseEntity.ok().body("DonVi has NguoiDung binding");
			}
			donviRepository.deleteById(id);
			return ResponseEntity.ok().body("Delete success");
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}	
	}
	
	@PostMapping("/donvi/create")
	public ResponseEntity<?> createDonVi(@Validated @RequestBody HeThong_DonVi htdv ) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		Boolean exists = donviRepository.existsByMaDinhDanh(htdv.getMaDinhDanh());
		if(exists) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("MaDinhDanh exists");
		}
		Optional<HeThong_DonVi> ktdonvi = donviRepository.findByTenDonViAndParentId(htdv.getTenDonVi(),htdv.getParentId());
		if (ktdonvi.isPresent()) {
			return ResponseEntity.badRequest().body("Tendonvi And ParenID have existed");
		}
		donviRepository.save(htdv);
		return new ResponseEntity<>(HttpStatus.CREATED);
	}
	
	@PutMapping("/donvi/update/{id}")
	public ResponseEntity<?> updateDonVi(@Validated @RequestBody HeThong_DonVi htdv, @PathVariable("id") Long id ) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		Optional<HeThong_DonVi> find = donviRepository.findById(id);
		if (find.isPresent()) {
			Boolean exists = donviRepository.existsByMaDinhDanhAndIdNot(htdv.getMaDinhDanh(), id);
			if(exists) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("MaDinhDanh exists");
			}
			Optional<HeThong_DonVi> ktdonvi = donviRepository.findByIdNotAndTenDonViAndParentId(id,
					htdv.getTenDonVi(), htdv.getParentId());
			if (ktdonvi.isPresent()) {
				return ResponseEntity.badRequest().body("Tendonvi And ParenID have existed");
			}
			HeThong_DonVi existingDonVi = find.get();
		    existingDonVi.setMaDinhDanh(htdv.getMaDinhDanh());
		    existingDonVi.setTenDonVi(htdv.getTenDonVi());
		    existingDonVi.setParentId(htdv.getParentId());
		    existingDonVi.setIsBanTiepDan(htdv.getIsBanTiepDan());
		    existingDonVi.setIsDonVi(htdv.getIsDonVi());
		    existingDonVi.setIsNoiVu(htdv.getIsNoiVu());
		    existingDonVi.setIsSuDung(htdv.getIsSuDung());
		    existingDonVi.setLevel(htdv.getLevel());
		    existingDonVi.setMaHuyen(htdv.getMaHuyen());
		    existingDonVi.setThuTu(htdv.getThuTu());
		    existingDonVi.setCap(htdv.getCap());
			donviRepository.save(existingDonVi);
			return ResponseEntity.ok().body("Update Success");
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping("donvi/gettree")
	public ResponseEntity<?> getTree() {	
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		return ResponseEntity.ok(donViService.getTree());
	}
	
}
