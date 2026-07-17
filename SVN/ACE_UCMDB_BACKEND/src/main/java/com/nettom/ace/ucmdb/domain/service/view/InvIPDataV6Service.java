package com.nettom.ace.ucmdb.domain.service.view;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataV6;
import com.nettom.ace.ucmdb.domain.repository.view.InvIPDataV6Repository;
import com.nettom.ace.ucmdb.domain.service.IPDataV6Service;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.VirtualInterfaceService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
@Transactional(readOnly = true)
public class InvIPDataV6Service extends UcmdbGenericEntityService<InvIPDataV6, String, InvIPDataV6Repository> {
	@Autowired
	private IPDataV6Service ipv6Service;
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private VirtualInterfaceService virtualInterfaceService;
	
	@Override
	@Transactional
	public InvIPDataV6 save(InvIPDataV6 entity) {
		IPDataV6 ipv6 = new IPDataV6();
		if (entity.getId() != null) {
			ipv6 = ipv6Service.loadById(entity.getId());
		} else {
			String id = getIdStatic();
			ipv6.setId(id);
			entity.setId(id);
		}
		ipv6.setIpAddress(entity.getIpAddress());
		ipv6.setIpStatus(entity.getIpStatus());
		ipv6.setPrefix(entity.getPrefix());
		ipv6.setDescription(entity.getDescription());
		ipv6.setRequester(entity.getRequester());
		ipv6.setAssignedBy(entity.getAssignedBy());
		ipv6.setZoneId(entity.getZoneId());
		ipv6.setSite(entity.getSiteId());
		ipv6.setDate(entity.getIpDate());
		ipv6.setRole(entity.getRole());
		ipv6.setVersionId(entity.getVersionId());
		ipv6.setNodeId(entity.getNodeId());

		ipv6.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		try {
			ipv6Service._validateIPdataV6Fields(ipv6);
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
		ipv6Service.save(ipv6);
		return entity;
	}

	@Override
	@Transactional
	public void delete(InvIPDataV6 entity) {
		ipv6Service.deleteById(entity.getId());
	}

	public InvIPDataV6 findByIpAddressAndVersionId(String ipAddress, String versionId) {
		return getRepository().findByIpAddressAndVersionId(ipAddress, versionId);
	}

	// NOTE: the functions works assuming the passing interface in params exists
	// beforehand in db
	@Transactional
	public AbstractInterface saveIpsForInterface(InvIPDataV6 ipv6, InvIPDataV6 linkLocal,
			AbstractInterface newInterface, AbstractInterface oldInterface) {
		ipv6 = save(ipv6);
		newInterface.setIpDataV6(ipv6.getId());
		
		if(linkLocal != null) {
			linkLocal = save(linkLocal);
			newInterface.setLinkLocalAddress(linkLocal.getId());
		}
		
		// clear those refs from the old interface
		if(oldInterface != null) {
			oldInterface.setIpDataV6(null);
			oldInterface.setLinkLocalAddress(null);
			if (oldInterface instanceof NodeInterface) {
				NodeInterface nodeInterface = (NodeInterface) oldInterface;
				nodeInterfaceService.saveInterface(nodeInterface);
			} else if (oldInterface instanceof VirtualInterface) {
				VirtualInterface virtualInterface = (VirtualInterface) oldInterface;
				virtualInterfaceService.saveInterface(virtualInterface);
			}
			// then it is a logical interface
			LogicalInterface logicalInterface = (LogicalInterface) oldInterface;
			logicalInterfaceService.saveInterface(logicalInterface);
		}
		
		// save new interface
		if (newInterface instanceof NodeInterface) {
			NodeInterface nodeInterface = (NodeInterface) newInterface;
			return nodeInterfaceService.saveInterface(nodeInterface);
		} else if (newInterface instanceof VirtualInterface) {
			VirtualInterface virtualInterface = (VirtualInterface) newInterface;
			return virtualInterfaceService.saveInterface(virtualInterface);
		}
		// then it is a logical interface
		LogicalInterface logicalInterface = (LogicalInterface) newInterface;
		return logicalInterfaceService.saveInterface(logicalInterface);
	}
}
