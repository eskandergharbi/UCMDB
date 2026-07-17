package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.ipManagement.NgoossIpManagement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNgooss;
import com.nettom.ace.ucmdb.domain.repository.view.InvNgoossRepository;
import com.nettom.ace.ucmdb.domain.service.NgoossIpManagementService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Transactional(readOnly = true)
@Service
public class InvNgoossService extends UcmdbGenericEntityService<InvNgooss, String, InvNgoossRepository> {

	@Autowired
	private NgoossIpManagementService ngoossService;

	@Override
	@Transactional
	public InvNgooss save(InvNgooss entity) {
		NgoossIpManagement ngooss = new NgoossIpManagement();
		if (entity.getId() != null) {
			ngooss = ngoossService.loadById(entity.getId());
		} else {
			ngooss.setId(getIdStatic());
		}
		ngooss.setRipePrefix(entity.getRipePrefix());
		ngooss.setOmanTelPrefix(entity.getOmanTelPrefix());
		ngooss.setSubnetsAssignment(entity.getSubnetsAssignment());
		ngooss.setDetailSubnet(entity.getDetailSubnets());
		ngooss.setSubNetStatus(entity.getSubNetStatus());
		ngooss.setServiceCategory(entity.getServicecategory());
		ngooss.setDevice(entity.getDevice());
		ngooss.setIpType(entity.getIptype());
		ngooss.setNodeDetails(entity.getNodedetails());
		ngooss.setAdslNumber(entity.getAdslNumber());
		ngooss.setSiteId(entity.getSite());
		ngooss.setCustomerAccountNo(entity.getCustomeraccountnumber());
		ngooss.setCustomerName(entity.getCustomername());
		ngooss.setBandwidth(entity.getBandwidth());
		ngooss.setBandwidthUnit(entity.getBandwidthUnit());
		ngooss.setCustomerEmail(entity.getCustomeremail());
		ngooss.setMsanName(entity.getMsanname());
		ngooss.setMsanManagementIp(entity.getMsanmanagip());
		ngooss.setMsanPort(entity.getMsanport());
		ngooss.setServiceVlan(entity.getServicevlan());
		ngooss.setInnerVlan(entity.getInnervlan());
		ngooss.setInterfaceType(entity.getInterfacee());
		ngooss.setUpdateDate(entity.getUpdate());
		ngooss.setAssignedBy(entity.getAssignedby());
		ngooss.setRemark1(entity.getRemark1());
		ngooss.setRemark2(entity.getRemark2());

		ngoossService._validateNgoossIpManagementFields(ngooss);
		ngoossService._validateNgoossIpUniqueness(ngooss);
		ngoossService.save(ngooss);
		// if(1==1)throw new RuntimeException() ;
		return entity;
	}

	@Override
	@Transactional
	public void delete(InvNgooss entity) {
		ngoossService.deleteById(entity.getId());
	}

}
