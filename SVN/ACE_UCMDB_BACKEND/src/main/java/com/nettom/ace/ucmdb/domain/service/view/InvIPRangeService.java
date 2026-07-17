package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPRange;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIPRange;
import com.nettom.ace.ucmdb.domain.repository.view.InvIPRangeRepository;
import com.nettom.ace.ucmdb.domain.service.IPRangeService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
@Transactional(readOnly = true)
public class InvIPRangeService extends UcmdbGenericEntityService<InvIPRange, String, InvIPRangeRepository> {
	@Autowired
	private IPRangeService ipRangeService;

	@Override
	@Transactional
	public InvIPRange save(InvIPRange invIPRange) {
		IPRange ipdata = new IPRange();
		if (invIPRange.getId() != null) {
			ipdata = ipRangeService.loadById(invIPRange.getId());
		} else {
			ipdata.setId(getIdStatic());
		}
		ipdata.setFromIP(invIPRange.getFromIp());
		ipdata.setToIP(invIPRange.getToIp());
		ipdata.setMask(invIPRange.getMask());
		ipdata.setDescription(invIPRange.getDescription());
		ipdata.setRequester(invIPRange.getRequester());
		ipdata.setAssignedBy(invIPRange.getAssignedBy());
		ipdata.setZone(invIPRange.getZoneId());
		ipdata.setSite(invIPRange.getSiteId());
		ipdata.setDate(invIPRange.getIpRangeDate());
		ipdata.setRangeStatus(invIPRange.getRangeStatus());
		if(invIPRange.getRole() != null)
			ipdata.setRole(invIPRange.getRole());
		ipdata.setVersionId(invIPRange.getVersionId());

		try {
			ipRangeService._validateIPRangeFields(ipdata, invIPRange);
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
		
		ipRangeService.save(ipdata);
		return invIPRange;
	}

	@Override
	@Transactional
	public void delete(InvIPRange invIPRange) {
		ipRangeService.deleteById(invIPRange.getId());
	}
}
