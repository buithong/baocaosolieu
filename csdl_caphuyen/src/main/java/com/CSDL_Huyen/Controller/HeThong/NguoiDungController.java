package com.CSDL_Huyen.Controller.HeThong;

import java.util.Collections;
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

import com.CSDL_Huyen.Dto.NguoiDungDto;
import com.CSDL_Huyen.HeThong.Repository.HeThongChucVuRepository;
import com.CSDL_Huyen.HeThong.Repository.HeThongDonviRepository;
import com.CSDL_Huyen.HeThong.Repository.HeThongNguoiDungRepository;
import com.CSDL_Huyen.HeThong.Repository.HeThongVaiTroRepository;
import com.CSDL_Huyen.Models.HeThong_ChucVu;
import com.CSDL_Huyen.Models.HeThong_DonVi;
import com.CSDL_Huyen.Models.HeThong_NguoiDung;
import com.CSDL_Huyen.Models.HeThong_VaiTro;
import com.CSDL_Huyen.Payload.PagedResponse;
import com.CSDL_Huyen.Security.Service.JwtTokenService;
import com.CSDL_Huyen.Ulti.AppConstants;
import com.CSDL_Huyen.Ulti.CommonUtils;

import jakarta.servlet.http.HttpServletRequest;

@RequestMapping("/api/hethong")
@RestController
public class NguoiDungController {

	@Autowired
	private JwtTokenService jwtTokenService;
	@Autowired
	private HeThongNguoiDungRepository heThongNguoiDungRepository;
	@Autowired
	private HeThongDonviRepository heThongDonviRepository;
	@Autowired
	private HeThongVaiTroRepository heThongVaiTroRepository;
	@Autowired
	private HeThongChucVuRepository heThongChucVuRepository;
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private CommonUtils cmut;

	@GetMapping("/me")
	public ResponseEntity<?> getUserInfo() {
		try {
			String headerValue = request.getHeader("Authorization");
			Object user = jwtTokenService.getMe(headerValue);
			return ResponseEntity.ok().body(user);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}

	@GetMapping("/nguoidung/{id}")
	public ResponseEntity<?> getNguoiDung(@PathVariable("id") Long id) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			Optional<HeThong_NguoiDung> NguoiDungData = heThongNguoiDungRepository.findById(id);
			if (NguoiDungData.isPresent()) {
				return new ResponseEntity<>(NguoiDungData.get(), HttpStatus.OK);
			} else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}

	}

	@PostMapping("/nguoidung/create")
	public ResponseEntity<?> addUser(@RequestBody NguoiDungDto nguoiDungDTO) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		HeThong_NguoiDung nguoiDung = new HeThong_NguoiDung();
		try {
			nguoiDung.setHoVaTen(nguoiDungDTO.getHoVaTen());
			nguoiDung.setAvatar(nguoiDungDTO.getAvatar());
			nguoiDung.setDiaChi(nguoiDungDTO.getDiaChi());
			nguoiDung.setDienThoai(nguoiDungDTO.getDienThoai());
			nguoiDung.setGioiTinh(nguoiDungDTO.getGioiTinh());
			nguoiDung.setHoLot(nguoiDungDTO.getHoLot());
			nguoiDung.setIdCoQuan(nguoiDungDTO.getIdCoQuan());
			nguoiDung.setIdUser(nguoiDungDTO.getIdUser());
			nguoiDung.setIsHoatDong(nguoiDungDTO.getIsHoatDong());
			nguoiDung.setMaHuyen(nguoiDungDTO.getMaHuyen());
			nguoiDung.setUserName(nguoiDungDTO.getUserName());
			nguoiDung.setTenDonViParent(nguoiDungDTO.getTenDonViParent());
			nguoiDung.setTen(nguoiDungDTO.getTen());
			nguoiDung.setTenHuyen(nguoiDungDTO.getTenHuyen());
			if (heThongNguoiDungRepository.existsByEmails(nguoiDungDTO.getEmail())) {
				return ResponseEntity.badRequest().body("Email already exists");
			}
			nguoiDung.setEmails(nguoiDungDTO.getEmail());
			if (nguoiDungDTO.getPhongBanId() != null) {
				Optional<HeThong_DonVi> phongBanOptinal = heThongDonviRepository.findById(nguoiDungDTO.getPhongBanId());
				if (phongBanOptinal.isEmpty()) {
					return ResponseEntity.badRequest().body("phongBan is empty");
				}
				nguoiDung.setHeThongDonVi(phongBanOptinal.get());
			} else {
				return ResponseEntity.badRequest().body("phongban cannot be empty.");
			}
			if (nguoiDungDTO.getVaiTro() != null) {
				Optional<HeThong_VaiTro> vaiTroOptional = heThongVaiTroRepository.findById(nguoiDungDTO.getVaiTro());
				if (vaiTroOptional.isEmpty()) {
					return ResponseEntity.badRequest().body("vaiTro is not found");
				}
				HeThong_VaiTro vt = vaiTroOptional.get();
				nguoiDung.setVaiTros(Collections.singleton(vt));
			}
			if (nguoiDungDTO.getChucVu() != null) {
				Optional<HeThong_ChucVu> chucVuOptional = heThongChucVuRepository.findById(nguoiDungDTO.getChucVu());
				if (chucVuOptional.isEmpty()) {
					return ResponseEntity.badRequest().body("dmChucVu is not found");
				}
				HeThong_ChucVu dmcv = chucVuOptional.get();
				nguoiDung.setChucVus(Collections.singleton(dmcv));
			}
			HeThong_NguoiDung savend = heThongNguoiDungRepository.save(nguoiDung);
			return new ResponseEntity<>(savend, HttpStatus.CREATED);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Server Error: " + e.getMessage());
		}
	}

	@PutMapping("/nguoidung/update/{id}")
	public ResponseEntity<?> updateUser(@RequestBody NguoiDungDto nguoiDungDTO, @PathVariable("id") Long id) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			Optional<HeThong_NguoiDung> find = heThongNguoiDungRepository.findById(id);
			if (find.isEmpty()) {
				return ResponseEntity.notFound().build();
			}
			HeThong_NguoiDung nguoiDung = find.get();
			nguoiDung.setHoVaTen(nguoiDungDTO.getHoVaTen());
			nguoiDung.setAvatar(nguoiDungDTO.getAvatar());
			nguoiDung.setDiaChi(nguoiDungDTO.getDiaChi());
			nguoiDung.setDienThoai(nguoiDungDTO.getDienThoai());
			nguoiDung.setGioiTinh(nguoiDungDTO.getGioiTinh());
			nguoiDung.setHoLot(nguoiDungDTO.getHoLot());
			nguoiDung.setIdCoQuan(nguoiDungDTO.getIdCoQuan());
			nguoiDung.setIdUser(nguoiDungDTO.getIdUser());
			nguoiDung.setIsHoatDong(nguoiDungDTO.getIsHoatDong());
			nguoiDung.setMaHuyen(nguoiDungDTO.getMaHuyen());
			nguoiDung.setUserName(nguoiDungDTO.getUserName());
			nguoiDung.setTenDonViParent(nguoiDungDTO.getTenDonViParent());
			nguoiDung.setTen(nguoiDungDTO.getTen());
			nguoiDung.setTenHuyen(nguoiDungDTO.getTenHuyen());
			if (heThongNguoiDungRepository.existsByEmailsAndIdNot(nguoiDungDTO.getEmail(), id)) {
				return ResponseEntity.badRequest().body("Email already exists");
			}
			nguoiDung.setEmails(nguoiDungDTO.getEmail());
			if (nguoiDungDTO.getPhongBanId() != null) {
				Optional<HeThong_DonVi> phongBanOptinal = heThongDonviRepository.findById(nguoiDungDTO.getPhongBanId());
				if (phongBanOptinal.isEmpty()) {
					return ResponseEntity.badRequest().body("phongBan is empty");
				}
				nguoiDung.setHeThongDonVi(phongBanOptinal.get());
			} else {
				return ResponseEntity.badRequest().body("phongban cannot be empty.");
			}
			if (nguoiDungDTO.getVaiTro() != null) {
				Optional<HeThong_VaiTro> vaiTroOptional = heThongVaiTroRepository.findById(nguoiDungDTO.getVaiTro());
				if (vaiTroOptional.isEmpty()) {
					return ResponseEntity.badRequest().body("vaiTro is not found");
				}
				nguoiDung.getVaiTros().clear();
				HeThong_VaiTro vt = vaiTroOptional.get();
				nguoiDung.getVaiTros().add(vt);
			}
			if (nguoiDungDTO.getChucVu() != null) {
				Optional<HeThong_ChucVu> chucVuOptional = heThongChucVuRepository.findById(nguoiDungDTO.getChucVu());
				if (chucVuOptional.isEmpty()) {
					return ResponseEntity.badRequest().body("dmChucVu is not found");
				}

				HeThong_ChucVu dmcv = chucVuOptional.get();
				nguoiDung.getChucVus().clear();
				nguoiDung.getChucVus().add(dmcv);
			}
			HeThong_NguoiDung savend = heThongNguoiDungRepository.save(nguoiDung);

			return new ResponseEntity<>(savend, HttpStatus.OK);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Server Error: " + e.getMessage());
		}
	}

	@DeleteMapping("/nguoidung/delete/{id}")
	public ResponseEntity<?> deleteNguoiDung(@PathVariable("id") Long id) {
		if (!cmut.checkVaiTro("ADMIN")) {
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
		try {
			String headerValue = request.getHeader("Authorization");
			HeThong_NguoiDung user = jwtTokenService.getMe(headerValue);
			if (user.getId() == id) {
				return new ResponseEntity<>("not allowed to delete yourself", HttpStatus.BAD_REQUEST);
			}
			Optional<HeThong_NguoiDung> NguoiDungData = heThongNguoiDungRepository.findById(id);
			if (NguoiDungData.isPresent()) {
				NguoiDungData.get().setIsHoatDong(false);
				return new ResponseEntity<>("NguoiDung has been deleted!", HttpStatus.OK);
			} else {
				return new ResponseEntity<>("NguoiDung not found", HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}

	@GetMapping("/nguoidung")
	public ResponseEntity<PagedResponse<HeThong_NguoiDung>> getNguoiDung(
			@RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
			@RequestParam(value = "size", defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
			@RequestParam(value = "properties_sort", defaultValue = AppConstants.DEFAULT_PROPERTIES_SORT) String properties_sort,
			@RequestParam(value = "type_sort", defaultValue = AppConstants.DEFAULT_TYPE_SORT) String type_sort,
			@RequestParam(required = false) Long chucvuid, @RequestParam(required = false) Long donviid,
			@RequestParam(required = false) Long vaitroid,
			@RequestParam(value = "keyword", defaultValue = AppConstants.DEFAULT_KEYWORD, required = false) String keyword) {

		if (!cmut.checkVaiTro("ADMIN")) {
			return ResponseEntity.status(HttpStatus.OK).body(PagedResponse.empty("FORBIDEN"));
		}
		try {

			// Điều chỉnh giá trị page để tránh lỗi
			page = Math.max(0, page - 1);

			// Tạo đối tượng phân trang với sort
			Pageable pageable = PageRequest.of(page, size,
					Sort.by(Sort.Direction.fromString(type_sort), properties_sort));

			// Truy vấn danh sách người dùng từ cơ sở dữ liệu
			Page<HeThong_NguoiDung> userPage = heThongNguoiDungRepository.findNguoidung(keyword, vaitroid, chucvuid,
					donviid, pageable);

			// Nếu không có dữ liệu và page > 0, load lại với page cuối cùng
			if (userPage.isEmpty() && page > 0) {
				page = userPage.getTotalPages() - 1;
				pageable = PageRequest.of(Math.max(0, page), size,
						Sort.by(Sort.Direction.fromString(type_sort), properties_sort));
				userPage = heThongNguoiDungRepository.findNguoidung(keyword, vaitroid, chucvuid, donviid, pageable);
			}

			// Lấy nội dung từ trang người dùng
			List<HeThong_NguoiDung> lstResponses = userPage.getContent();

			// Tạo phản hồi có phân trang
			PagedResponse<HeThong_NguoiDung> pagedResponse = new PagedResponse<>(lstResponses, userPage.getNumber(),
					userPage.getSize(), userPage.getTotalElements(), userPage.getTotalPages(), userPage.isLast(), "ok");

			// Trả về phản hồi thành công
			return ResponseEntity.ok(pagedResponse);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(PagedResponse.empty("Internal Server Error: " + e.getMessage()));
		}
	}
}
