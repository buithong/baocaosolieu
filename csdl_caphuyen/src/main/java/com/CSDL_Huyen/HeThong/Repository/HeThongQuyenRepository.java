package com.CSDL_Huyen.HeThong.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.CSDL_Huyen.Models.HeThong_Quyen;

import jakarta.transaction.Transactional;

@Repository
public interface HeThongQuyenRepository extends JpaRepository<HeThong_Quyen, Long>{

	@Modifying
	@Transactional
	@Query(value = "DELETE FROM vaitro_quyen WHERE quyen_id = :id;"
			+ "DELETE FROM hethong_quyen WHERE id = :id",nativeQuery = true)
	void deleteQuyenAndRelations(Long id);

	Page<HeThong_Quyen> findByTenQuyenContainingIgnoreCase(String tenQuyen, Pageable pageable);

	Page<HeThong_Quyen> findByMaQuyenContainingIgnoreCase(String maQuyen, Pageable pageable);

	Page<HeThong_Quyen> findByTenQuyenContainingIgnoreCaseAndMaQuyenContainingIgnoreCase(String tenQuyen,
			String maQuyen, Pageable pageable);

	Boolean existsByTenQuyen(String tenQuyen);

	Boolean existsByIdNotAndTenQuyen(Long id, String tenQuyen);

}
