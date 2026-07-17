package com.nettom.ace.ucmdb.domain.service.network;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.OntType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.OntTypeCategory;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.ONT;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.QONT;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.domain.repository.network.OntRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementDumpService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.PointTemplateElementsService;
import com.nettom.ace.ucmdb.domain.service.SiteComponentService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.OntTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class OntService extends NetworkElementService<ONT, String, OntRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private OntTypeService ontTypeService;

	@Transactional
	public ONT saveOnt(InvOnt entity, String versionId, boolean csvImport) throws UcmdbException {
		ONT ont = null;
		if (entity.getId() != null) {
			ont = versionService.getONT(versionId, entity.getId());
			validateNameAndObjectId(entity, versionId);

			if (ont == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found", "ONT"));
		} else {
			validateNameAndObjectId(entity, versionId);
			entity.setId(getIdStatic());
		}

		if (entity.getName() != null && entity.getName().length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.less.characters"));

		if (entity.getObjectId() != null && entity.getObjectId().length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ONT", "ucmdb.exception.id.less.characters"));

		Site site = versionService.getSite(versionId, entity.getSiteId());
		if (site == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ONT", "ucmdb.exception.site.notFound"));
		}

		OntType opticalOntType = ontTypeService.loadById(entity.getTypeId());

		if(ont == null)
			ont = new ONT();
		if (site != null)
			ont.setSite(site.getId());
		ont.setId(entity.getId());
		ont.setType(opticalOntType.getId());
		ont.setName(entity.getName());
		ont.setObjectId(entity.getObjectId());
		ont.setVersionId(versionId);
		ont.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		if(entity.getNetStatus()!=null) {
		netStatusService.setStatus(ont.getNptView(), entity.getInvNetStatus(),
				entity.toONT().getNptView().getProvisionedDate());
		}
		if (entity.getExcCode() != null && !entity.getExcCode().trim().isEmpty())
			ont.setExchangeCode(entity.getExcCode());

		return save(ont);
	}

	@Transactional
	public void deleteOnt(InvOnt node) throws UcmdbException {
		ONT ont = null;
		if (node != null)
			ont = loadById(node.getId());
		if (ont != null) {
			historyDeletedItemService.considerItem(ont);
			warehouseHistoryTrackerService.considerItem(ont);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, ont.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(ont.getId());
			elementAdditionalInfoService.deleteElementAdditionalInfo(ont, ont.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(ont.getVersionId(), ont.getId());
			siteComponentService.saveSiteComponent(ont, ont.getVersionId());
			delete(ont);
		}
	}
	
	public List<ONT> findOntByVersionId(String versionId){
		return getRepository().findFoCableByVersionId(versionId);
	}
	@ToBeImplemented
	public ONT getONTByObjectId(String versionId,String neId) throws UcmdbException {
		return null;
	}

	public String getOntByName(String ontName, String versionId) {
		try {
		return findAnyMatching(QONT.oNT.name.eq(ontName)
				.and(QONT.oNT.versionId.eq(versionId))).stream().findFirst().orElseGet(null).getObjectId();
		}
		catch(Exception e)
		{
			throw e;
		}
	}
	public void createNewOnt(String objectId, String name, String siteObjectId, String type, String versionId, String userName, String exchange) throws UcmdbException{
		try
		{
			ONT ont = new ONT();
			ont.setVersionId(versionId);
			ont.setObjectId(objectId);
			Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(siteObjectId, versionId);
			ont.setSite(site.getId());
			ont.setExchangeCode(exchange);
			ont.setName(name);
			ont = createNewBONT(ont, false, type, versionId);
		}
		catch(Exception e)
		{
			throw e;
		}
	}
	public ONT createNewBONT(ONT ont, boolean isCsvImport, String type ,String versionId) throws UcmdbException {
		if(type != null && ont != null && ont.getObjectId() != null)
		{
			OntType ontType = ontTypeService.findOntTypeByName(type);
			if(ontType == null)
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.ont.undefined.type", type));
				throw e;
			}
			ont.setType(ontType.getId());
			return createBONT(ont,isCsvImport, versionId);
		}
		else
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.fields"));
			throw e;
		}
	}
	public ONT createBONT(ONT ont, boolean csvImport,String versionId) throws UcmdbException {
		if(ont != null && versionId != null && ont.getSite() != null && ont.getNptView() != null && ont.getObjectId() != null && ont.getName() != null)
		{
			Site site = versionService.getSite(versionId,ont.getSite());
			
			// test the object data
			testOnt(ont.getObjectId(), ont.getName(), site, versionId,!csvImport);
			
			// Check the type
			OntType ontType = ontTypeService.loadById(ont.getType());
			if(ontType == null)
			{
				String type = ont.getType() == null ? "" : ont.getType();
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.ont.undefined.type", type));
				throw e;
			}
			
			if(ontType != null &&  OntTypeCategory.BONT.equals(OntTypeCategory.valueOf(ontType.getCategory())) && (ont.getExchangeCode() == null || ont.getExchangeCode().isEmpty()))
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.exchange.missing.mandatoryFields", ontType));
				throw e;
			}
			InvOnt entity=new InvOnt();
		entity.setId(ont.getId());
		entity.setVersionId(versionId);
		entity.setObjectId(ont.getObjectId());
		entity.setName(ont.getName());
		entity.setSiteId(ont.getSite());
		entity.setTypeId(ont.getType());
		if(ont.getNetStatus()!=null) {
		NetStatus status =UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(ont.getNetStatus());
		entity.setInvNetStatus(status );
		}
		entity.setExcCode(ont.getExchangeCode());

			
		/*	// add piece
			OntPiece ontPiece = new OntPiece();
			ontPiece.setId(generateId());
			ontPiece.setName(ont.getName());
			ontPiece.setObjectId(ont.getObjectId());
			ontPiece.setOnt(ontView);
			Set<OntPiece> pieces = new HashSet<OntPiece>();
			pieces.add(ontPiece);
			ontView.setPieces(pieces);
			
			ONT ontBean = ontView;//new ONT(versionId, ontView.getId());
			ontBean.setVersionId(versionId);
			ontBean.setSite(site);
			ontBean.setType(ontType);
			ontBean.setExchangeCode(ont.getExchangeCode());
			
			VersionUpdateManager.getInstance().addOnt(versionId, ontBean);
			
			VersionUpdateManager.getInstance().addNode(versionId, ontBean.getNptView());
			VersionUpdateManager.getInstance().addNode(versionId, pieces.iterator().next());
			getAddPersister().addOnt(ontBean)
			useTemplateAndSave(ontBean, versionId);
			*/
			return saveOnt(entity,versionId,false);
		}
		else
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.fields"));
			throw e;
		}
	}
	public void testOnt(String objectId, String name, Site aSite, String versionId,boolean testNameAndId) throws UcmdbException {
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.duplicated.data", name)+"\n";
		boolean added = true;
		if(name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId")+"\n";
			added = false;
		}
		if (testNameAndId) 
		{
			if (countAnyMatching(QONT.oNT.versionId.eq(versionId).and(QONT.oNT.name.eq(name).and(QONT.oNT.objectId.eq(objectId))))>0) 
			{
				message += UcmdbI18nManager.getTextParam("ucmdb.exception.ont.same.nameOrId", objectId, name)+"\n";
				added = false;
			}
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.ONT)+"\n";
			added = false;
		}
		else if( versionService.getSite(versionId, aSite.getId()) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.ONT)+"\n";
			added = false;
		}
		
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.name.less.characters");
			added = false;
		}
		if(objectId != null && objectId.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.id.less.characters");
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
		
			throw e;
		}
	}
	public void editBont(String bontId, String name, String siteName, String exc, String type, String userName, String versionId) throws UcmdbException{
		try
		{
			InvOnt ont = UcmdbServiceProvider
					.getInstance().getInvOntService().findByNameAndVersionId(name, versionId);
			Site site = UcmdbServiceProvider
					.getInstance().getSiteService().findByNameAndVersionId(siteName, versionId);
			ont.setName(name);
			ont.setSiteId(site.getId());
			ont.setObjectId(bontId);
			ont.setExcCode(exc);
			ont.setVersionId(versionId);
		editONT(ont, type, false, versionId);
		}
		catch(Exception e)
		{
		
			throw e;
		}
	}
	public ONT editONT(InvOnt ontBean, String type, boolean csvImport, String versionId) throws UcmdbException {
		if(type != null && ontBean != null && ontBean.getObjectId() != null)
		{
			OntType ontType = ontTypeService.findOntTypeByName(type);
			if(ontType == null)
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.ontType.undefined.ont", type, ontBean.getObjectId()));
				throw e;
			}
			ontBean.setType(ontType);
			return saveOnt(ontBean,  versionId,csvImport);
		}
		else
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.missing.fields"));
			throw e;
		}
	}

	public void editONT(String objectId, String fdhCode, String apCode, String g3eFid, String featureType, String glat,
			String glong, String size, String governorate, String wilayat, String town, String jobState,
			String userName, String versionId) throws UcmdbException{
		Odf ftp = UcmdbServiceProvider.getInstance().getOdfService().findByObjectIdAndVersionId(objectId, versionId);
		if(ftp == null)
			throw new UcmdbException("FTP not found");
		if(size == null)
		{
			String apSize = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getAdditionalInfoValue(ftp.getParentId(), "Size", userName , versionId);
			size = apSize != null && !apSize.isEmpty() ? apSize : "0";
		}
		try {
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().saveAdditionalInfo(userName, 
					ftp.getID_NPT(), ElementType.Odf, g3eFid, featureType, null, glat, glong, size, governorate, wilayat, town, jobState,versionId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}