package com.CSDL_Huyen.HeThong.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestHeader;

import com.CSDL_Huyen.Models.HeThong_NguoiDung;
import com.CSDL_Huyen.Models.HeThong_VaiTro;
import com.nimbusds.oauth2.sdk.http.HTTPRequest;

import aj.org.objectweb.asm.commons.Method;

@Repository
public interface HeThongNguoiDungRepository extends JpaRepository<HeThong_NguoiDung, Long> {
	HeThong_NguoiDung findByEmails(String email);

	List<HeThong_NguoiDung> findAll();

	boolean existsByEmails(String email);

	boolean existsByEmailsAndIdNot(String email, Long id);
	
	@Query("SELECT nd FROM HeThong_NguoiDung nd " +
		       "LEFT JOIN nd.vaiTros vt " +
		       "LEFT JOIN nd.chucVus cv " +
		       "LEFT JOIN nd.heThongDonVi dv " +
		       "WHERE " +
		       "(:keyword IS NULL OR " +
		       "(LOWER(nd.emails) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		       "LOWER(nd.hoVaTen) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		       "LOWER(nd.userName) LIKE LOWER(CONCAT('%', :keyword, '%')))) " +
		       "AND (:vaiTroId IS NULL OR vt.id = :vaiTroId) " +
		       "AND (:chucVuId IS NULL OR cv.id = :chucVuId) " +
		       "AND (:donViId IS NULL OR dv.id = :donViId)")
		Page<HeThong_NguoiDung> findNguoidung(@Param("keyword") String keyword, 
		                                      @Param("vaiTroId") Long vaiTroId,
		                                      @Param("chucVuId") Long chucVuId, 
		                                      @Param("donViId") Long donViId, 
		                                      Pageable pageable);


			 List<HeThong_NguoiDung> findByHeThongDonVi_Id(Long id);

			Set<HeThong_VaiTro> findByHoVaTenContainingIgnoreCase(String keyword);

}
