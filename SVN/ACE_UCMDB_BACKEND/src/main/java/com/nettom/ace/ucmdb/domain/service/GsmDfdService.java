package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ddf.DdfCabinet;
import com.nettom.ace.ucmdb.domain.model.ddf.Magazine;
import com.nettom.ace.ucmdb.domain.model.ddf.QDdfCabinet;
import com.nettom.ace.ucmdb.domain.model.ddf.QMagazine;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmDfd;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QGsmDfd;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDdf;
import com.nettom.ace.ucmdb.domain.repository.version.GsmDfdRepository;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class GsmDfdService extends NetworkElementService<GsmDfd, String, GsmDfdRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;

	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private MagazineService magazineService;
	public void deleteDfd(InvDdf node) throws UcmdbException {


		GsmDfd dfd = null;
		if (node != null)
			dfd = loadById(node.getId());
		if (dfd != null) {
			historyDeletedItemService.considerItem(dfd.getNptView());
			warehouseHistoryTrackerService.considerItem(dfd);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(dfd, dfd.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, dfd.getVersionId());
			trafficManager.deleteLevel1Link(dfd, dfd.getVersionId());
			List<DdfCabinet> ddfCabinets = UcmdbServiceProvider.getInstance().getDdfCabinetService().findAnyMatching(QDdfCabinet.ddfCabinet.ddfId.isNotNull().and(QDdfCabinet.ddfCabinet.ddfId.eq(dfd.getId())));
			for (DdfCabinet cabinet : ddfCabinets)
			{

				List<Magazine> magazines = magazineService.findAnyMatching(QMagazine.magazine.cabinet.eq(cabinet.getId()));
				for (Magazine magazine : magazines)
					magazineService.deleteDdfMagazine(magazine.getId(), dfd.getID_NPT(), dfd.getId());

				UcmdbServiceProvider.getInstance().getDdfCabinetService().deleteDdfCabinet(cabinet.getId(), dfd.getID_NPT(), dfd.getVersionId());
			}
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, dfd.getVersionId());
			elementAdditionalInfoService.deleteElementAdditionalInfo(dfd, dfd.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(dfd.getId(), dfd.getVersionId());

			pointTemplateElementsService.deleteRelatedPointTemplateElements(dfd.getID_NPT());
			delete(dfd);
		}
		else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}
	public GsmDfd findBySiteAndVersionId(String siteId, String versionId) {
		return getJPAQueryFactory().selectFrom(QGsmDfd.gsmDfd).where(QGsmDfd.gsmDfd.site.eq(siteId).and(QGsmDfd.gsmDfd.versionId.eq(versionId))).fetchFirst();
	}
}
