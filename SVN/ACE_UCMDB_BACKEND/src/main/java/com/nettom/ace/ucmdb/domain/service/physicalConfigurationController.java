package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nettom.ace.ucmdb.domain.dto.CabinetTypeDTO;
import com.nettom.ace.ucmdb.domain.dto.PhysicalConfigurationDTO;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeBService;

//controller for test
@RestController
@RequestMapping("/api/test")
public class physicalConfigurationController {
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private InvNodeBService invNodeBService;
	@GetMapping("/{id}/{display}")
    public List<CabinetTypeDTO> getProductById(@PathVariable String id,@PathVariable String display) {
        return physicalConfigurationService.findAcceptableCabinetTypeByEquipementModel(display, id)
                ;
    }
	@GetMapping("/{id}")
    public PhysicalConfigurationDTO getyId(@PathVariable String id) {
		InvNodeB nodeB = invNodeBService.findByObjectIdAndVersionId("UM01300", "9E124DFD89424097B6C882675E905911");
        return physicalConfigurationService.fetchPhysicalConfigurationByNode(nodeB)
                ;
    }
}
