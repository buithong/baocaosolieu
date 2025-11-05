package com.CSDL_Huyen.HeThong.Repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.CSDL_Huyen.Models.HeThong_VaiTro;

import jakarta.transaction.Transactional;

@Repository
public interface HeThongVaiTroRepository extends JpaRepository<HeThong_VaiTro, Long> {

	@Transactional
	@Modifying
	@Query(value = "DELETE From nguoidung_vaitro WHERE vaitro_id = :id;"
			+ "DELETE From vaitro_quyen WHERE vaitro_id = :id;"
			+ "DELETE From hethong_vaitro WHERE id = :id;", nativeQuery = true)
	void deleteVaiTroAndRelations(@Param("id") Long id);

	Page<HeThong_VaiTro> findByTenVaiTroContainingIgnoreCase(@Param("tenVaiTro")String tenVaiTro, Pageable pageable);

	Page<HeThong_VaiTro> findByMaVaiTroContainingIgnoreCase(@Param("maVaiTro")String maVaiTro, Pageable pageable);

	Page<HeThong_VaiTro> findByTenVaiTroContainingIgnoreCaseAndMaVaiTroContainingIgnoreCase(@Param("tenVaiTro")String tenVaiTro,
			@Param("maVaiTro")String maVaiTro, Pageable pageable);

	Boolean existsByTenVaiTro(String tenVaiTro);

	Boolean existsByIdNotAndTenVaiTro(Long id,String tenVaiTro);
}
