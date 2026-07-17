package com.nettom.ace.ucmdb.domain.service.network.passiveelement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveCatalog;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveCatalog;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveNode;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvManufacturer;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.repository.network.passiveelement.PassiveCatalogRepository;
import com.nettom.ace.ucmdb.domain.repository.version.CategoryService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvManufacturerService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class PassiveCatalogService extends UcmdbGenericEntityService<PassiveCatalog, String, PassiveCatalogRepository> {

	@Autowired
	private CategoryService categoryService;
	@Autowired
	private InvManufacturerService manufacturerService;

	@Transactional
	public void savePassiveCatalog(InvPassiveElement invPassiveCatalog, String versionId) throws UcmdbException {
		
		if (invPassiveCatalog == null)
			throw new UcmdbException("Passive catalog shall not be null!");

		if (invPassiveCatalog.getName().isEmpty())
			throw new UcmdbException("Passive catalog name shall not be empty!");

		PassiveCatalog passiveCatalog = null;

		if (invPassiveCatalog.getId() != null) {
			passiveCatalog = loadById(invPassiveCatalog.getId());
			if (passiveCatalog == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "PassiveNode"));
		} else
			passiveCatalog = new PassiveCatalog(getIdStatic());

		if (invPassiveCatalog.getName().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.passive.node.name.required"));

		if (passiveCatalog != null) {
			if (!invPassiveCatalog.getName().equalsIgnoreCase(passiveCatalog.getName())) {
				PassiveCatalog existNode = findAnyMatching(
						QPassiveCatalog.passiveCatalog.name.equalsIgnoreCase(invPassiveCatalog.getName())).stream()
								.findFirst().orElse(null);

				if ((existNode != null && invPassiveCatalog.getId() == null)
						|| (existNode != null && !invPassiveCatalog.getId().equals(existNode.getId())))
					throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.passive.catalog.name.exist",
							invPassiveCatalog.getName()));

			}

			Category c = null;
			if (invPassiveCatalog.getCategoryId() == null)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.passive.node.category.exist"));

			c = categoryService.loadById(invPassiveCatalog.getCategoryId());

			if (c == null)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.passive.node.category.exist"));

			InvManufacturer manufacturer;
			if (invPassiveCatalog.getManufacturerId() != null) {
				manufacturer = manufacturerService.findById(invPassiveCatalog.getManufacturerId());
				if (manufacturer == null)
					throw new UcmdbException("Manufacturer not found " + invPassiveCatalog.getManufacturerId());
			}

			passiveCatalog.setName(invPassiveCatalog.getName());
			if (c != null && c.getId() != null)
				passiveCatalog.setCategory(c.getId());
			passiveCatalog.setManufacturer(invPassiveCatalog.getManufacturerId());

			super.save(passiveCatalog);
		}
	}

	@Transactional
	public void deletePassiveCatalog(InvPassiveElement invPassiveElement) throws UcmdbException {
		PassiveCatalog passiveCatalog = null;
		
		if (invPassiveElement != null)
			passiveCatalog = loadById(invPassiveElement.getId());
		
		if (passiveCatalog != null) {
			long passiveNodeBeans = UcmdbServiceProvider.getInstance().getPassiveElementService()
					.countAnyMatching(QPassiveNode.passiveNode.catalog.eq(invPassiveElement.getId()));
			if (passiveNodeBeans > 0)
				throw new UcmdbException("Action not allowed : the selected catalog has nodes.");
		}

		delete(passiveCatalog);
	}
	
	public PassiveCatalog findPassiveCatalogByName(String name) {
		return findAnyMatching(QPassiveCatalog.passiveCatalog.name.eq(name)).stream().findFirst().orElse(null);
	}
	
}
