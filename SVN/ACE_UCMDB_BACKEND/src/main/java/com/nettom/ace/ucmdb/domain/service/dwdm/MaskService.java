package com.nettom.ace.ucmdb.domain.service.dwdm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MaskType;
import com.nettom.ace.ucmdb.domain.model.dwdm.Mask;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMasks;
import com.nettom.ace.ucmdb.domain.repository.dwdm.MaskRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.SiteComponentService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.MaskTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;

@Service
public class MaskService extends NetworkElementService<Mask, String, MaskRepository> {

	@Autowired
	private SiteService siteService;
	@Autowired
	private MaskTypeService maskTypeService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;

	public Mask saveMask(InvMasks entity) throws UcmdbException {
		Mask maskBean = null;
		if (entity.getId() != null) {
			maskBean = versionService.getMask(entity.getVersionId(), entity.getId());

			if (maskBean == null) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
				e.setCat(Category.MISSING_OBJECT);
				throw e;
			}
		} else {
			maskBean = new Mask();
			maskBean.setId(getIdStatic());
		}
		validateNameAndObjectId(entity, entity.getVersionId());

		maskBean.setName(entity.getName());
		maskBean.setObjectId(entity.getObjectId());
		netStatusService.setStatus(maskBean.getNptView(), entity.getInvNetStatus(),
				entity.toMask().getNptView().getProvisionedDate());

		Site currentSite = versionService.getSite(entity.getVersionId(), maskBean.getSite());
		Site newSite = null;

		if (entity.getSiteId() != null && !entity.getSiteId().isEmpty())
			newSite = siteService.loadById(entity.getSiteId());

		siteService.updateSiteBean(maskBean, currentSite, newSite);

		if (newSite != null) {
			maskBean.setSite(newSite.getId());
			maskBean.setVersionId(newSite.getVersionId());
		}
		
		MaskType maskType = null;
		if(entity.getMaskType() != null && !entity.getMaskType().isEmpty())
			maskType = maskTypeService.findByName(entity.getMaskType());
		if(maskType != null)
			maskBean.setType(entity.getMaskTypeId());

		super.save(maskBean);

		return maskBean;
	}

	@Transactional
	public void deleteMask(InvMasks node) throws UcmdbException {
		Mask mask = null;
		if (node != null)
			mask = loadById(node.getId());
		if (mask != null) {
			historyDeletedItemService.considerItem(mask);
			warehouseHistoryTrackerService.considerItem(mask);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());

			elementAdditionalInfoService.deleteElementAdditionalInfo(mask, mask.getVersionId());
			delete(mask);
			siteComponentService.saveSiteComponent(mask, mask.getVersionId());
		}
	}
}
