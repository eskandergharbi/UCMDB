package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.view.InvOspConnectionRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvOspConnectionService
		extends UcmdbGenericEntityService<InvOspConnection, String, InvOspConnectionRepository> {

	public String findElement(String elementId, OspConnectionNodeType elementType) {
		switch (elementType) {
		case FoStrand:
			return UcmdbServiceProvider.getInstance().getFoStrandService().loadById(elementId).getName() ;
		case CopperPair:
			return UcmdbServiceProvider.getInstance().getCopperPairService().getCopperPairName(elementId);

		case CoaxPair:
			return UcmdbServiceProvider.getInstance().getCoaxPairService().loadById(elementId).getName() ;

		case MdfPort:
			return UcmdbServiceProvider.getInstance().getMdfPortService().loadById(elementId).getKey();
		case OdfPort:
			return UcmdbServiceProvider.getInstance().getOdfPortService().loadById(elementId).getKey();
		case NodeInterface:
			NodeInterfaceBean port = null;
			if (!elementId.contains("-")) {
				
				 return  UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(elementId).getPortCaption();
			
			} else {
				String[] ids;
				ids = elementId.split("-");
				InvNetworkElement networkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
						.loadById(ids[0]);
				port = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.getAllInterfacesMap(networkElement.getId(), networkElement.getNodeType(),
								networkElement.getVersionId())
						.get(ids[1]);

			}
			if (port != null) {
				return port.getNodeInterfaceNameWithTechnology();
			}
		default:
			break;
		}
		return "";
	}

}
