package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.rsvp.RsvpDestination;
import com.nettom.ace.ucmdb.domain.repository.version.RsvpDestinationRepository;

@Service
public class RsvpDestinationService
		extends UcmdbGenericEntityService<RsvpDestination, String, RsvpDestinationRepository> {

	public List<RsvpDestination> findByRouterAndVersionId(String router, String versionId) {
		return getRepository().findByRouterAndVersionId(router, versionId);
	}

	public RsvpDestination findByVersionIdAndId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId, id);
	}

	public RsvpDestination findByVersionIdAndElementId(String versionId, String nodeID) {
		// TODO Auto-generated method stub
		return null;
	}

	public RsvpDestination saveRsvpDestination(String destinationId, String versionId) throws UcmdbException {
		Router rForSite = versionService.getRouter(versionId, destinationId);
	
		if (rForSite == null) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.destination.node.notFound"));
			e.setCat(Category.MISSING_NODE);
			throw e;
		}

		RsvpDestination rsvpDest = new RsvpDestination(getIdStatic());
		rsvpDest.setName(rForSite.getName() + "Rsvp");
		rsvpDest.setObjectId(rForSite.getName() + "Rsvp");
		rsvpDest.setParentNode(TrafficNode.ROUTER);
		rsvpDest.setRouter(rForSite.getId());
		rsvpDest.setVersionId(versionId);
		
		RsvpDestination rsvpDestination = rsvpDest;
		rsvpDestination.setVersionId(versionId);
		rsvpDestination.setSite(rForSite.getSite());

//		rsvpDestination.setSite(rForSite.getSite());
//
//		getAddPersister().addRsvpDestination(rsvpDestination);
//		getVersionRegistry().getRsvpDestinationRepository().load(region.getID_NPT(), rsvpDestination);
//		VersionUpdateManager.getInstance().addRsvpDestination(regionId, rsvpDestination);
//		VersionUpdateManager.getInstance().addNode(regionId, rsvpDestination);
		
		save(rsvpDestination);
		return rsvpDestination;
	}
}
