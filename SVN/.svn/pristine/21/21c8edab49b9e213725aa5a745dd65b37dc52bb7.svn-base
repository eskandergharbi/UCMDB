package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveCatalog;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementAttributeTypeValue;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveNode;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveNode;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.repository.version.CategoryService;
import com.nettom.ace.ucmdb.domain.repository.version.PassiveElementRepository;
import com.nettom.ace.ucmdb.domain.service.network.passiveelement.PassiveCatalogService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.BooleanBuilder;

@Service
public class PassiveElementService extends UcmdbGenericEntityService<PassiveNode, String, PassiveElementRepository> {

	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private AttributeService attributeService;

	@Autowired
	private CategoryService categoryService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private PassiveCatalogService passiveCatalogService;
	@Autowired
	private PassiveElementStatusService passiveElementStatusService;


	public List<PassiveNode> getPassiveNodesByCategoryNameAndAttibuteValue(String passiveNodeCategory,
			CategoryType node, String passiveNodeAttributeName, String name, String versionId) {
		List<PassiveNode> passiveNodeBeans = new ArrayList<PassiveNode>();
		Attribute attribute = attributeService.getAttributeByCategoryAndName(passiveNodeCategory, node,
				passiveNodeAttributeName);
		if(attribute != null)
		return getByPassiveNodeAttributeAndValue(attribute.getId(), name, versionId);
		else return Collections.EMPTY_LIST;
	}

	private List<PassiveNode> getByPassiveNodeAttributeAndValue(String id, String name, String versionId) {
		Set<String> passiveNodeIds=getRepository().getByPassiveNodeAttributeAndValue(id,name);
		return findAnyMatching(QPassiveNode.passiveNode.id.in(passiveNodeIds)) ;
	}

	public void deletePassiveNode(PassiveNode passiveNode, String versionId) {
		historyDeletedItemService.considerItem(passiveNode);
		warehouseHistoryTrackerService.considerItem(passiveNode);

		delete(passiveNode);
		siteComponentService.saveSiteComponent(passiveNode, versionId);
	}
	@Transactional
	public void savePassiveElement(InvPassiveElement invPassiveNode, String versionId) throws UcmdbException {

		PassiveNode passiveNode = null;
		if (invPassiveNode.getId() != null) {
			passiveNode = loadById(invPassiveNode.getId());
			if (passiveNode == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "PassiveNode"));
			}
		} else {
			passiveNode = new PassiveNode(getIdStatic());
		}

		// validate node name
		if(invPassiveNode.getName().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.passive.node.name.required"));




		
			// validate node name
			
				PassiveNode existNode = findAnyMatching(
						QPassiveNode.passiveNode.name.equalsIgnoreCase(invPassiveNode.getName())
						.and(QPassiveNode.passiveNode.versionId.equalsIgnoreCase(versionId))).stream().findFirst().orElse(null);

				if(existNode!=null && !invPassiveNode.getId().equals(existNode.getId()))
					throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.passive.node.name.exist",invPassiveNode.getName()));

			

			// validate node category
			if(invPassiveNode.getCategoryId() == null)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.passive.node.category.exist"));

			Category c = categoryService.loadById(invPassiveNode.getCategoryId());
			if(c == null)
			{
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.passive.node.category.exist"));
			}

			Site s = null;
			// validate node site
			if(invPassiveNode.getSiteId() != null)
			{
				s = siteService.loadById(invPassiveNode.getSiteId());
				if(s == null)
					throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.passive.node.site.exist"));
			}
			else
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.passive.node.site.exist"));

			// validate node catalog
			PassiveCatalog catalog = null;
			if(invPassiveNode.getVertexParent() != null)
			{
				catalog =  passiveCatalogService.loadById(invPassiveNode.getVertexParent());
				if(catalog == null)
					throw new UcmdbException("ucmdb.exception.passive.node.catalog.exist");
			}
			else
				throw new UcmdbException("ucmdb.exception.passive.node.catalog.exist");

			// status
			if(invPassiveNode.getPassiveElementStatus() == null) {
				if(invPassiveNode.getId()!=null)
					passiveNode.setPassiveElementStatus(null);
				else
					passiveNode.setPassiveElementStatus(c.getPassiveElementStatusDefaultValue());
			}else
			{
				PassiveElementStatus status = passiveElementStatusService.loadById(invPassiveNode.getPassiveElementStatus());
				if(status == null)
					throw new UcmdbException("ucmdb.exception.passive.node.status.exist");
				passiveNode.setPassiveElementStatus(status.getId());
			}

			passiveNode.setName(invPassiveNode.getName());
			passiveNode.setCategory(c.getId());
			passiveNode.setSite(s.getId());
			passiveNode.setCatalog(catalog.getId());
			passiveNode.setVersionId(versionId);
			passiveNode = save(passiveNode);
			for (PassiveElementAttributeTypeValue att : invPassiveNode.getAttributes()) {
				att.getId().setElement(passiveNode.getId());
			}
			UcmdbServiceProvider.getInstance().getPassiveElementAttributeTypeValueService().saveAll(invPassiveNode.getAttributes());
		}

	
	@Transactional
	public void deletePassiveElement(InvPassiveElement invPassiveElement) throws UcmdbException {
		PassiveNode passiveElement = null;
		if (invPassiveElement != null)
			passiveElement = loadById(invPassiveElement.getId());
		if (passiveElement != null) {
			historyDeletedItemService.considerItem(passiveElement);
			warehouseHistoryTrackerService.considerItem(passiveElement);
			delete(passiveElement);
			siteComponentService.saveSiteComponent(passiveElement, invPassiveElement.getVersionId());
		} else

			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}
	
	
	public Collection<PassiveNode> getPassiveNodeOnASite(String siteId, String versionId) {
		QPassiveNode qPassiveNode = QPassiveNode.passiveNode; 
		
		BooleanBuilder predicate = new BooleanBuilder();

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qPassiveNode.versionId.equalsIgnoreCase(versionId));
		}
	
		if (siteId != null && !siteId.isEmpty()) {
			predicate.and(qPassiveNode.site.equalsIgnoreCase(versionId));
		}
		return findAnyMatching(predicate);
		
	}

	public PassiveNode getPassiveNodeById(String elementId, String versionId) {
		return findAnyMatching(QPassiveNode.passiveNode.id.eq(elementId).and(QPassiveNode.passiveNode.versionId.eq(versionId)))
				.stream().findFirst().orElse(null);
	}

	public PassiveNode findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QPassiveNode.passiveNode.versionId.eq(versionId).and(QPassiveNode.passiveNode.id.eq(elementId)))
				.stream()
				.findFirst()
				.orElse(null);
	}

	public void validateName(String id, String name, String versionId) throws UcmdbException {
		boolean exist = false;
		PassiveNode node = findAnyMatching(
				QPassiveNode.passiveNode.name.equalsIgnoreCase(name)
				.and(QPassiveNode.passiveNode.versionId.equalsIgnoreCase(versionId))).stream().findFirst().orElse(null);
		if (node != null) {
			exist = !node.getId().equals(id);
		}
		if (exist)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.name.already.exist"));

		if (name.length() > 100) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.node.name.less.characters", "PassiveNode"));
		}

	}
	

	

}
