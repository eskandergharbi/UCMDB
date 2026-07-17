package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.ExtendedAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpExtendedAccessList;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvAccessListRecord;
import com.nettom.ace.ucmdb.domain.repository.ExtendedAccessListRepository;

@Service
public class ExtendedAccessListService
		extends UcmdbGenericEntityService<ExtendedAccessList, String, ExtendedAccessListRepository> {

	@Transactional
	public void saveExtendedAccessLists(InvAccessListRecord extendedAccessList) throws UcmdbException, UcmdbWarning {
		InvNode node = versionService.findByVersionIdAndNodeId(extendedAccessList.getVersionId(),
				extendedAccessList.getNodeId());

		if (node == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.node.not.found", node));

		StringBuffer msg = new StringBuffer();
		boolean isIpExtended = true;
		boolean isAny = false, isDestAny = false;

		isAny = extendedAccessList.getIsAny();
		isDestAny = extendedAccessList.getIsDestAny();

		if (extendedAccessList.getIdentifier() == null || extendedAccessList.getIdentifier().isEmpty())
			msg.append(
					UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.identifier.not.found", node.getName()));

		if (extendedAccessList.getSequence() == null)
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.sequence.not.found", "AccessList",
					node.getName(), extendedAccessList.getIdentifier()));

		if (!(extendedAccessList.toIpExtendedAccessList() instanceof IpExtendedAccessList)) {
			isIpExtended = false;
			if (!versionService.isIntegerFormat(extendedAccessList.getIdentifier()))
				msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.identifier.should.be.integer",
						extendedAccessList.getIdentifier(), "Extended", node.getName()));
		}

		if (!isAny) {
			if (extendedAccessList.getSrcIp() == null || extendedAccessList.getSrcIp().isEmpty()
					|| extendedAccessList.getSrcIp().equals("0.0.0.0"))
				msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.src.ip.not.found", node.getName(),
						extendedAccessList.getIdentifier()));

			if (extendedAccessList.getSrcMask() == null || extendedAccessList.getSrcMask().isEmpty()
					|| extendedAccessList.getSrcMask().equals("0.0.0.0"))
				msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.src.mask.not.found",
						node.getName(), extendedAccessList.getIdentifier()));
		}

		if (!isDestAny) {
			if (extendedAccessList.getDestIp() == null || extendedAccessList.getDestIp().isEmpty()
					|| extendedAccessList.getDestIp().equals("0.0.0.0"))
				msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.dest.ip.not.found",
						node.getName(), extendedAccessList.getIdentifier()));

			if (extendedAccessList.getDestMask() == null || extendedAccessList.getDestMask().isEmpty()
					|| extendedAccessList.getDestMask().equals("0.0.0.0"))
				msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.dest.mask.not.found",
						node.getName(), extendedAccessList.getIdentifier()));
		}

		if (extendedAccessList.getStatus() == null)
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.status.not.found", "AccessList",
					node.getName(), extendedAccessList.getIdentifier()));

		if (extendedAccessList.getAction() == null)
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.action.not.found", "AccessList",
					node.getName(), extendedAccessList.getIdentifier()));

		if (extendedAccessList.getProtocol() == null || extendedAccessList.getProtocol().isEmpty())
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.protocol.not.found", node.getName(),
					extendedAccessList.getIdentifier()));

		ExtendedAccessList extendedAccessListToSave = null;

		if (extendedAccessList.getId() != null
				&& !extendedAccessList.getId().toLowerCase().contains(node.getObjectId().toLowerCase()))
			extendedAccessListToSave = extendedAccessList.toIpExtendedAccessList();
		else {
			if (isIpExtended)
				extendedAccessListToSave = new IpExtendedAccessList();
			else
				extendedAccessListToSave = new ExtendedAccessList();
			extendedAccessListToSave.setId(getIdStatic());
		}

		extendedAccessListToSave.setIdentifier(extendedAccessList.getIdentifier());
		extendedAccessListToSave.setSequence(extendedAccessList.getSequence());
		extendedAccessListToSave.setSrcIp(extendedAccessList.getSrcIp());
		extendedAccessListToSave.setSrcMask(extendedAccessList.getSrcMask());
		extendedAccessListToSave.setAny(extendedAccessList.getIsAny());
		extendedAccessListToSave.setAction(extendedAccessList.getAction());
		extendedAccessListToSave.setDescription(extendedAccessList.getDescription());
		extendedAccessListToSave.setNodeId(extendedAccessList.getNodeId());
		extendedAccessListToSave.setStatus(extendedAccessList.getStatus());
		extendedAccessListToSave.setVersionId(extendedAccessList.getVersionId());
		extendedAccessListToSave.setProtocol(extendedAccessList.getProtocol());
		extendedAccessListToSave.setDestAny(extendedAccessList.getIsDestAny());
		extendedAccessListToSave.setSrcCompareTool(ComparisonTool.valueOf(extendedAccessList.getSrcCompareTool()));
		extendedAccessListToSave.setSrcPort(extendedAccessList.getSrcPort());
		extendedAccessListToSave.setDestIp(extendedAccessList.getDestIp());
		extendedAccessListToSave.setDestMask(extendedAccessList.getDestMask());
		extendedAccessListToSave.setDestCompareTool(ComparisonTool.valueOf(extendedAccessList.getDestCompareTool()));
		extendedAccessListToSave.setDestPort(extendedAccessList.getDestPort());
		extendedAccessListToSave.setLog(extendedAccessList.getLog());
		extendedAccessListToSave.setOptions(extendedAccessList.getOptions());
		
		save(extendedAccessListToSave);

		if (msg.length() != 0)
			throw new UcmdbWarning(msg.toString());
	}
}
