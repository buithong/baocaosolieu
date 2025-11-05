package com.CSDL_Huyen.Service.HeThong;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CSDL_Huyen.HeThong.Repository.HeThongDonviRepository;
import com.CSDL_Huyen.Models.HeThong_DonVi;

@Service
public class DonViService {
	@Autowired
	private HeThongDonviRepository heThongDonviRepository;

	public List<HeThong_DonVi> getTree() {
		List<HeThong_DonVi> allNodes = heThongDonviRepository.findAllByOrderByThuTuAsc();
		List<HeThong_DonVi> rootNodes = new ArrayList<>();
		for (HeThong_DonVi node : allNodes) {
			if (node.getParentId() == null || node.getParentId() == 0) {
				rootNodes.add(node);
				addChildren(node, allNodes);
			}
		}
		return rootNodes;
	}

	private void addChildren(HeThong_DonVi parentNode, List<HeThong_DonVi> allNodes) {
		if (parentNode.getChildren() == null) {
			parentNode.setChildren(new ArrayList<>());
		}
		for (HeThong_DonVi node : allNodes) {
			if (parentNode.getId().equals(node.getParentId())) {
				parentNode.getChildren().add(node);
				addChildren(node, allNodes);
			}
		}
	}
}
