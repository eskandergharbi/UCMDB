package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRouter;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.rsvp.QRsvp;
import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.model.rsvp.RsvpDestination;
import com.nettom.ace.ucmdb.domain.repository.version.RsvpRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class RsvpService extends UcmdbGenericEntityService<Rsvp, String, RsvpRepository> {

	@Autowired
	private VpnService vpnService;
	@Autowired
	private RsvpDestinationService rsvpDestinationService;

	public List<Rsvp> findByRouterAndVersionId(String router, String versionId) {

		return getRepository().findByRouterAndVersionId(router, versionId);
	}

	public List<RsvpDestination> findByIdsAndRouter(List<String> ids, String router) {

		return getRepository().findByIdInAndRouter(ids, router);
	}

	public Rsvp findByVersionIdAndId(String versionId, String id) {

		return getRepository().findByVersionIdAndId(versionId, id);
	}

	public List<Rsvp> findByVersionIdAndName(String versionId, String id) {

		return getRepository().findByVersionIdAndName(versionId, id);
	}

	public Rsvp findByVersionIdAndElementId(String versionId, String elementId) {
		return getRepository().findByVersionIdAndId(versionId, elementId);
	}

	public Rsvp findByVersionIdAndObjectId(String versionId, String objectId) {
		return getRepository().findByVersionIdAndObjectId(versionId, objectId).orElse(null);
	}

	public void saveRsvp(Rsvp entity, String versionId) throws UcmdbException {
		float capacity = 0;
		Rsvp aRsvpBean = findByVersionIdAndObjectId(versionId, entity.getObjectId());

		if (aRsvpBean == null) {
			aRsvpBean = new Rsvp();
			aRsvpBean.setId(getIdStatic());
			aRsvpBean.setObjectId(entity.getObjectId());
			aRsvpBean.setFlowType(entity.getFlowType());
			aRsvpBean.setFlowLoad(entity.getFlowLoad());
			aRsvpBean.setName(entity.getObjectId());
			aRsvpBean.setDestination(entity.getDestination());
			aRsvpBean.setRouter(entity.getRouter());
			aRsvpBean.setVersionId(versionId);
		}

		boolean shouldRedimension = false;
		String name = aRsvpBean.getObjectId();

		if (aRsvpBean.getVpnId() != null && aRsvpBean.getVpnId().isEmpty())
			for (Router r : UcmdbServiceProvider.getInstance().getRouterService()
					.findAnyMatching(QRouter.router.versionId.eq(versionId))) {
				for (Rsvp rs : findAnyMatching(
						QRsvp.rsvp.versionId.eq(versionId).and(QRsvp.rsvp.router.eq(r.getId())))) {
					if (rs.getName() != null)
						if (rs.getName().equals(name) && !rs.getID_NPT().equals(entity.getId())) {
							UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("npt.conf.rsvp.identifier")
									+ (r.getID_NPT().equals(aRsvpBean.getRouter())
											? UcmdbI18nManager.getText("npt.conf.same.router")
											: UcmdbI18nManager.getText("npt.conf.router") + r.getName()));
							e.setCat(Category.SAME_DATA);
							throw e;
						}
				}
			}

		float alloce1s = 0;

		try {
			alloce1s = Float.parseFloat(String.valueOf(entity.getFlowLoad()));
		} catch (NumberFormatException e) {
			System.out.println(e);
		}

		capacity = aRsvpBean.getFlowLoad();
		UserDemandsTrafficTypes trafficType = aRsvpBean.getFlowType();

		aRsvpBean.setName(entity.getObjectId());
		aRsvpBean.setFlowLoad(alloce1s);
		aRsvpBean.setFlowType(UserDemandsTrafficTypes.fromInt(Integer.parseInt(entity.getFlowType().toInt() + "")));

		Router routerBean = versionService.getRouter(versionId, aRsvpBean.getRouter());

		if (routerBean != null) {
			aRsvpBean.setSite(routerBean.getSite());
			aRsvpBean.setRouter(routerBean.getId());
		} else {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.parent.router.notFound"));
			e.setCat(Category.MISSING_NETWORK_ELEMENT);
			throw e;
		}

		RsvpDestination dest = versionService.getRsvpDestByNodeId(versionId, entity.getRouter());

		if (dest == null)
			dest = rsvpDestinationService.saveRsvpDestination(entity.getRouter(), versionId);

		if (dest != null && aRsvpBean.getParentTelecomComponent() != null) {
			if (!dest.getID_NPT().equals(aRsvpBean.getParentTelecomComponent())) {
				shouldRedimension = true;
//					result.addTraffic(routingManager.deleteRoute(aRsvpBean, aRsvpBean.getID_NPT(), versionId));
			}
		} else {
			shouldRedimension = true;
//				result.addTraffic(routingManager.deleteRoute(aRsvpBean, aRsvpBean.getID_NPT(), versionId));
		}
		aRsvpBean.setDestination(dest.getId());
		aRsvpBean.setObjectId(entity.getObjectId());

		Vpn vpn = null;

		if (entity.getVpnId() != null) {
			vpn = vpnService.findByVersionIdAndVpnId(versionId, entity.getVpnId());

			if (vpn == null) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.object.notFound"));
				e.setCat(Category.MISSING_OBJECT);
				throw e;
			}

			aRsvpBean.setVpnId(vpn.getId());
			vpnService.save(vpn);
		}

//		if (aRsvpBean == null) {
//			aRsvpBean.setObjectId(entity.getObjectId());
//			aRsvpBean.setFlowType(entity.getFlowType());
//			aRsvpBean.setFlowLoad(entity.getFlowLoad());
//			aRsvpBean.setName(entity.getObjectId());
//			aRsvpBean.setDestination(entity.getDestination());
//			aRsvpBean.setRouter(entity.getRouter());
//			aRsvpBean.setVersionId(versionId);
//			aRsvpBean.setSite(routerBean.getSite());
//		}

		UcmdbServiceProvider.getInstance().getRouterService().save(routerBean);

		save(aRsvpBean);
	}
}
