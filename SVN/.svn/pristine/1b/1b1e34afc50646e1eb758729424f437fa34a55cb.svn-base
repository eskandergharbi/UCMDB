package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.LeasedLineCatalog;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.LeasedLineOfferedCapacity;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TransmissionLinkType;
import com.nettom.ace.ucmdb.domain.repository.catalog.LeasedLineOfferedCapacityRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class LeasedLineOfferedCapacityService
		extends UcmdbGenericEntityService<LeasedLineOfferedCapacity, String, LeasedLineOfferedCapacityRepository> {

	@Autowired
	private TransmissionLinkTypeService transmissionLinkTypeService;
	@Autowired
	private NpsCatalogService npsCatalogService;

	public LeasedLineOfferedCapacity saveLeasedLineOfferedCapacity(
			LeasedLineOfferedCapacity leasedLineOfferedCapacityBean) throws UcmdbException, UcmdbWarning {

		TransmissionLinkType currentInstance = versionService
				.getTrLinkTypeById(leasedLineOfferedCapacityBean.getID_NPT());
		versionService.checkUpdateTransmossionLinkTypeConstraint(currentInstance, leasedLineOfferedCapacityBean);

		if (currentInstance == null)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.element.does.not.exist"));

		boolean tecnhmologyModified = !versionService.compare(currentInstance.getTransmissionTechnology(),
				leasedLineOfferedCapacityBean.getTransmissionTechnology());
		boolean modeModified = !versionService.compare(currentInstance.getTransmissionMode(),
				leasedLineOfferedCapacityBean.getTransmissionMode());
		boolean capacityModified = !versionService.compare(currentInstance.getCapacity(),
				leasedLineOfferedCapacityBean.getCapacity());
		boolean e1CapacityModified = !versionService.compare(currentInstance.getMaxE1Capacity(),
				leasedLineOfferedCapacityBean.getMaxE1Capacity());
		boolean congestionThresholdModified = !versionService.compare(currentInstance.hasEthToMlppp(),
				leasedLineOfferedCapacityBean.hasEthToMlppp());
		boolean updateName = !versionService.compare(currentInstance.getName(),
				leasedLineOfferedCapacityBean.getName());
		boolean ethToMlpppModified = !versionService.compare(currentInstance.hasEthToMlppp(),
				leasedLineOfferedCapacityBean.hasEthToMlppp());

		StringBuffer warningMessage = new StringBuffer();

		LeasedLineOfferedCapacity leasedLineTypeBean2 = null;
		leasedLineTypeBean2 = save(leasedLineOfferedCapacityBean);

		if (updateName)
			versionService.modifyTrLinkTypeName(currentInstance, leasedLineOfferedCapacityBean.getName());

		try {
			UcmdbServiceProvider.getInstance().getTransmissionLinkService().updateTransmissionLinkTypeInstances(
					currentInstance.getID_NPT(), tecnhmologyModified, modeModified, capacityModified,
					e1CapacityModified, congestionThresholdModified, ethToMlpppModified);
		} catch (UcmdbWarning e) {
			warningMessage.append(e.getMessage()).append("\n");
		}

		TransmissionLinkType transmissionLinkType = ((LeasedLineOfferedCapacity) currentInstance);

		transmissionLinkTypeService.save(transmissionLinkType);

		if (warningMessage.length() > 0)
			throw new UcmdbWarning(warningMessage.toString(), leasedLineTypeBean2);

		return leasedLineTypeBean2;
	}

	public LeasedLineOfferedCapacity createLeasedLineOfferedCapacity(String lslLineCatalogId, LinkType linkType)
			throws UcmdbException {

		LeasedLineCatalog leasedLine = null;

		LeasedLineCatalog leasedLineCatalogBean = null;

		if (lslLineCatalogId != null)
			leasedLineCatalogBean = UcmdbServiceProvider.getInstance().getLeasedLineCatalogService()
					.loadById(lslLineCatalogId);

		if (leasedLineCatalogBean != null)
			leasedLine = leasedLineCatalogBean;
		LeasedLineOfferedCapacity leasedLineOfferedCapacity = new LeasedLineOfferedCapacity();
		leasedLineOfferedCapacity.setId(getIdStatic());
		leasedLineOfferedCapacity.setName("Leased Line Offered Capacity # " + System.currentTimeMillis());
//		leasedLineOfferedCapacity.setCatalogId(getCatalog().getId());
		leasedLineOfferedCapacity.setLeasedLineCatalog(leasedLine);
		leasedLine.getLeasedLineOfferedCapacities().add(leasedLineOfferedCapacity);
		leasedLineOfferedCapacity.setLinkType(linkType);
//		leasedLineOfferedCapacity.setCatalogId(npsCatalogService.find.getId());
		leasedLineOfferedCapacity.setLeasedLineCatalog(leasedLineCatalogBean);
		LeasedLineOfferedCapacity leasedLineOfferedCapacityBean = leasedLineOfferedCapacity;
		leasedLineCatalogBean.getLeasedLineOfferedCapacities().add(leasedLineOfferedCapacityBean);
		
		save(leasedLineOfferedCapacityBean);

		return leasedLineOfferedCapacityBean;
	}
}
