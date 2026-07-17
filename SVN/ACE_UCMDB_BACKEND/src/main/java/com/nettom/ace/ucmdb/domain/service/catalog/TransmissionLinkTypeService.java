package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TransmissionLinkType;
import com.nettom.ace.ucmdb.domain.repository.catalog.TransmissionLinkTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class TransmissionLinkTypeService
		extends UcmdbGenericEntityService<TransmissionLinkType, String, TransmissionLinkTypeRepository> {

	public boolean isStm1Link(TransmissionLinkType transmissionLinkType, Float capacity) {
		if (transmissionLinkType == null)
			return false;
		if (transmissionLinkType.getTransmissionMode() != null)
			return (transmissionLinkType.getTransmissionMode() == UserTypes.TransmissionMode.STM1) && (capacity == 1);
		return false;
	}

	public boolean isStmMoreThan1Link(TransmissionLinkType transmissionLinkType, Float capacity) {
		if (transmissionLinkType == null)
			return false;
		if (!isStm1Link(transmissionLinkType, capacity))
			if (transmissionLinkType.getTransmissionMode() != null)
				if (transmissionLinkType.getTransmissionTechnology() == UserTypes.TransmissionTechnology.SDH) {
					// SDH and not STM1
					return true;
				}
		return false;
	}

	public boolean isEthernet(TransmissionLinkType transmissionLinkType) {

		if (transmissionLinkType == null)
			return false;
		return (transmissionLinkType.isEthernetLink() || transmissionLinkType.isFCLink()
				|| transmissionLinkType.getTransmissionTechnology().equals(TransmissionTechnology.GPON));

	}

	public boolean isMicrowaveLink(String transmissionLinkTypeId) {
		if (transmissionLinkTypeId == null)
			return false;
		TransmissionLinkType transmissionLinkType = loadById(transmissionLinkTypeId);
		return transmissionLinkType != null && transmissionLinkType.getMediumType() == LinkType.MW;

	}

}
