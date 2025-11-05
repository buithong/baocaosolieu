package com.CSDL_Huyen.HeThong.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.CSDL_Huyen.Models.HeThong_DonVi;

import jakarta.transaction.Transactional;

@Repository
public interface HeThongDonviRepository extends JpaRepository<HeThong_DonVi, Long>{

	Boolean existsByMaDinhDanh(String maDinhDanh);


	Optional<HeThong_DonVi> findByTenDonViAndParentId(String tenDonVi, Long parentId);

	Boolean existsByMaDinhDanhAndIdNot(String maDinhDanh, Long id);

	Optional<HeThong_DonVi> findByIdNotAndTenDonViAndParentId(Long id, String tenDonVi, Long parentId);

	List<HeThong_DonVi> findAllByOrderByThuTuAsc();

}
