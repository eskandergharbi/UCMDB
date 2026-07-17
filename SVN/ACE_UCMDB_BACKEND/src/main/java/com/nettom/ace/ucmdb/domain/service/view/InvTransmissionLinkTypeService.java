package com.nettom.ace.ucmdb.domain.service.view;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.repository.view.InvTransmissionLinkTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvTransmissionLinkTypeService extends UcmdbGenericEntityService<InvTransmissionLinkType, String, InvTransmissionLinkTypeRepository> {
	public List<InvTransmissionLinkType > fillLinkTypes(String dtype,String radioLinkProperties,String trLinkType,boolean isConfigurable) {
		List<InvTransmissionLinkType >linkTypes = new ArrayList<>();
		if(dtype!=null)
			linkTypes = findAnyMatching(QInvTransmissionLinkType
						.invTransmissionLinkType
						.dtype.eq(dtype)

						);
if(linkTypes==null)
	linkTypes=new ArrayList<>();
		boolean isNonLeasedLine = true;
		if(!radioLinkProperties.equals("Non Leased Line"))
			isNonLeasedLine = false;
		boolean useMwType = false, useElectricalOrFiberType = false;
		InvTransmissionLinkType invTransmissionLinkType = null;
		if(trLinkType!=null) {
			invTransmissionLinkType=loadById(trLinkType);

		}

		if(trLinkType != null && invTransmissionLinkType!=null && invTransmissionLinkType.getLinkType().equals(LinkType.MW))
			useMwType = true;
		else if(trLinkType != null && (invTransmissionLinkType!=null && (invTransmissionLinkType.getLinkType().equals(LinkType.Electrical) || invTransmissionLinkType.getLinkType().equals(LinkType.FiberOptic))))
			useElectricalOrFiberType = true;
		List<InvTransmissionLinkType> mwLinks = new ArrayList<InvTransmissionLinkType>();
		List<InvTransmissionLinkType> electricalLinks = new ArrayList<InvTransmissionLinkType>();
		List<InvTransmissionLinkType> foLinks = new ArrayList<InvTransmissionLinkType>();
		List<InvTransmissionLinkType> links = new ArrayList<InvTransmissionLinkType>();
		for (InvTransmissionLinkType type : linkTypes)
		{
			if(type.getMediumType() == LinkType.MW && !useElectricalOrFiberType)
				mwLinks.add(type);
			if(type.getMediumType() == LinkType.Electrical && !useMwType)
				electricalLinks.add(type);
			if(type.getMediumType() == LinkType.FiberOptic && !useMwType)
				foLinks.add(type);

		}


		if(foLinks.size() > 0 && isConfigurable)
		{
			links.addAll(foLinks);

		}

		if(mwLinks.size() > 0)
		{
			links.addAll(mwLinks);

		}

		if(electricalLinks.size() > 0 && isConfigurable)
		{
			links.addAll(electricalLinks);

		}
		if(links==null)
			links=new ArrayList<>();
		return links;
	}
}
