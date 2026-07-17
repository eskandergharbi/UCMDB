package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.mpls.QSupportedProtocol;
import com.nettom.ace.ucmdb.domain.model.mpls.SupportedProtocol;
import com.nettom.ace.ucmdb.domain.repository.view.SupportedProtocolRepository;

@Service
public class SupportedProtocolService
extends FollowedEntityService<SupportedProtocol, String, SupportedProtocolRepository> {

	public SupportedProtocol findByRouterTypeIdAndSupportedProtocol(String routerTypeId, SupportedProtocols tunnel) {

		return getRepository().findByRouterTypeIdAndSupportedProtocol(routerTypeId, tunnel);
	}

	public SupportedProtocol findByAdmTypeIdAndSupportedProtocol(String admTypeId,
			SupportedProtocols supportedProtocol) {

		return findAnyMatching(QSupportedProtocol.supportedProtocol1.admTypeId.eq(admTypeId)
				.and(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(supportedProtocol))).stream().findAny()
				.orElse(null);
	}

	public SupportedProtocol findByWdmTypeIdAndSupportedProtocol(String id, SupportedProtocols supportedProtocols) {
		return findAnyMatching(QSupportedProtocol.supportedProtocol1.wdmTypeId.eq(id)
				.and(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(supportedProtocols))).stream().findAny()
				.orElse(null);

	}

	public SupportedProtocol findByEthernetSwitchTypeIdAndSupportedProtocol(String ethernetSwitchTypeId,
			SupportedProtocols supportedProtocol) {

		return findAnyMatching(QSupportedProtocol.supportedProtocol1.ethernetSwitchTypeId.eq(ethernetSwitchTypeId)
				.and(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(supportedProtocol))).stream().findAny()
				.orElse(null);
	}
	public SupportedProtocol findByIduTypeIdAndSupportedProtocol(String iduTypeId,
			SupportedProtocols supportedProtocol) {

		return findAnyMatching(QSupportedProtocol.supportedProtocol1.iduTypeId.eq(iduTypeId)
				.and(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(supportedProtocol))).stream().findAny()
				.orElse(null);
	}

	public Object findByAtmSwitchTypeIdTypeIdAndSupportedProtocol(String atmSwitchTypeId,
			SupportedProtocols supportedProtocols) {
		return findAnyMatching(QSupportedProtocol.supportedProtocol1.atmSwitchTypeId.eq(atmSwitchTypeId)
				.and(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(supportedProtocols))).stream().findAny()
				.orElse(null);
	}
}