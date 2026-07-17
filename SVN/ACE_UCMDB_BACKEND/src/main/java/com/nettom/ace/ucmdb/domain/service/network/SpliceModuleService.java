package com.nettom.ace.ucmdb.domain.service.network;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.SpliceModuleType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.network.QSpliceModule;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SpliceModule;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSpliceModules;
import com.nettom.ace.ucmdb.domain.repository.network.SpliceModuleRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.SpliceModuleTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class SpliceModuleService extends UcmdbGenericEntityService<SpliceModule, String, SpliceModuleRepository> {

	@Autowired
	private SpliceModuleTypeService spliceModuleTypeService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;

	public List<SpliceModule> getSpliceModulesOnSite(String versionId, String id) {
		if (id == null)
			return Collections.emptyList();
		return findAnyMatching(
				QSpliceModule.spliceModule.siteId.eq(id).and(QSpliceModule.spliceModule.versionId.eq(versionId)));
	}

	public SpliceModule saveSpliceModule(InvSpliceModules entity, boolean csImport) throws UcmdbException {

		SpliceModule cabinet = versionService.getSpliceModule(entity.getVersionId(), entity.getId());

		if (entity.getId() != null) {
			cabinet = versionService.getSpliceModule(entity.getVersionId(), entity.getId());

			if (cabinet == null)
				throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));

		} else {
			cabinet = new SpliceModule();
			cabinet.setId(getIdStatic());
		}

		Site site1 = UcmdbServiceProvider.getInstance().getSiteService().findByIdAndVersionId(entity.getSiteId(),
				entity.getVersionId());
		String name = cabinet.getName();

		if (!csImport) {
			if (!entity.getName().equals(name))
				testSpliceModule(entity.getName(), site1, entity.getVersionId());

		}
		if (entity.getName() != null && entity.getName().length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.ofd.cabinet.name.less.characters"));

		cabinet.setName(entity.getName());
		cabinet.setSiteId(site1.getId());

		netStatusService.setStatus(cabinet.getNptView(), entity.getInvNetStatus(),
				entity.toSpliceModule().getNptView().getProvisionedDate());

		SpliceModuleType lrtype = spliceModuleTypeService.loadById(entity.getSpliceModuleTypeId());

		if (lrtype == null)
			throw new UcmdbException("Failed to save Fiber inteconnection module. No type was assigned");

		cabinet.setType(lrtype.getId());
		cabinet.setVersionId(entity.getVersionId());

		super.save(cabinet);

		return cabinet;
	}

	public void testSpliceModule(String name, Site site1, String versionId) throws UcmdbException {
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.fiberInterConModule.missing.data", name);
		boolean added = true;
		if (name == null || name.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			added = false;
		}

		SpliceModule spliceModule = findByNameAndVersionId(name, versionId);
		if (spliceModule != null && !spliceModule.getId().equalsIgnoreCase(spliceModule.getId())) {
//		if (findByNameAndVersionId(name, versionId) == null) {
			message += UcmdbI18nManager.getText("exception.fiberInterConModule.samename.exist");
			added = false;
		}

		if (site1 == null) {
			message += UcmdbI18nManager.getText("exception.site.isnotvalid");
			added = false;

		} else if (UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId,
				site1.getID_NPT()) == null) {
			message += UcmdbI18nManager.getText("exception.fiberInterConModule.site.notexist");
			added = false;
		}

		if (name != null && name.length() > 255) {
			message = UcmdbI18nManager.getText("exception.fiberInterCon.name.less.characters");
			added = false;
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			throw e;
		}
	}

	public SpliceModule findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}

	@Transactional
	public void deleteSpliceModule(InvSpliceModules entity) throws UcmdbException {
		SpliceModule spliceModule = versionService.getSpliceModule(entity.getVersionId(), entity.getId());

		if (spliceModule == null)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));

		if (spliceModule.getOspConnections() != null && spliceModule.getOspConnections().size() > 0)
			throw new UcmdbException("Please Remove Fusions Before Deleting Splice Tray !");

		if (spliceModule != null) {
			historyDeletedItemService.considerItem(spliceModule);
			warehouseHistoryTrackerService.considerItem(spliceModule);
			decomissionedItemService.considerDeleteNode(entity, entity.getVersionId());

			elementAdditionalInfoService.deleteElementAdditionalInfo(spliceModule, spliceModule.getVersionId());
			delete(spliceModule);
//			siteComponentService.saveSiteComponent(spliceModule, spliceModule.getVersionId());
		}
	}
	public SpliceModule findByVersionIdAndElementId(String versionId, String elementId) {
		return getRepository().findByVersionIdAndId(versionId, elementId);
	}
	@ToBeImplemented
	public SpliceModule findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException {
		return null;
	}
}
