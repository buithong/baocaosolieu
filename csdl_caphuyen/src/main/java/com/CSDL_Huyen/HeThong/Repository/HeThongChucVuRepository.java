package com.CSDL_Huyen.HeThong.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.CSDL_Huyen.Models.HeThong_ChucVu;

import jakarta.transaction.Transactional;
@Repository
public interface HeThongChucVuRepository extends JpaRepository<HeThong_ChucVu, Long>{

	Page<HeThong_ChucVu> findByTenChucVuContainingIgnoreCase(@Param("tenChucVu") String tenChucVu, Pageable pageable);

	Page<HeThong_ChucVu> findByMaChucVuContainingIgnoreCase(@Param("maChucVu") String maChucVu, Pageable pageable);

	Page<HeThong_ChucVu> findByTenChucVuContainingIgnoreCaseAndMaChucVuContainingIgnoreCase(@Param("tenChucVu") String tenChucVu,@Param("maChucVu") String maChucVu, Pageable pageable);
	
	@Modifying
    @Transactional
    @Query(value = "DELETE FROM nguoidung_chucvu WHERE chucvu_id = :chucvuId; " +
                   "DELETE FROM hethong_chucvu WHERE id = :chucvuId", nativeQuery = true)
    void deleteChucVuAndRelations(@Param("chucvuId") Long chucvuId);

	boolean existsByTenChucVu(String tenchucVu);

	boolean existsByTenChucVuAndIdNot(String tenchucVu, Long id);
}
