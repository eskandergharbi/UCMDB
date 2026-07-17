package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.Equipment;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.NonLeasedLineLink;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TransmissionLinkType;
import com.nettom.ace.ucmdb.domain.repository.catalog.NonLeasedLineLinkRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NonLeasedLineLinkService
		extends UcmdbGenericEntityService<NonLeasedLineLink, String, NonLeasedLineLinkRepository> {

	@Autowired
	private TransmissionLinkTypeService transmissionLinkTypeService;

	public NonLeasedLineLink saveNonLeasedLineLink(NonLeasedLineLink nonLeasedLineLinkBean, boolean isFromMw)
			throws UcmdbException, UcmdbWarning {

		TransmissionLinkType currentInstance = versionService.getTrLinkTypeById(nonLeasedLineLinkBean.getID_NPT());

		versionService.checkUpdateTransmossionLinkTypeConstraint(currentInstance, nonLeasedLineLinkBean);

		if (currentInstance == null)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.element.does.not.exist"));

		boolean tecnhmologyModified = !versionService.compare(currentInstance.getTransmissionTechnology(),
				nonLeasedLineLinkBean.getTransmissionTechnology());
		boolean modeModified = !versionService.compare(currentInstance.getTransmissionMode(),
				nonLeasedLineLinkBean.getTransmissionMode());
		boolean capacityModified = !versionService.compare(currentInstance.getCapacity(),
				nonLeasedLineLinkBean.getCapacity());
		boolean e1CapacityModified = !versionService.compare(currentInstance.getMaxE1Capacity(),
				nonLeasedLineLinkBean.getMaxE1Capacity());
		boolean congestionThresholdModified = !versionService.compare(currentInstance.hasEthToMlppp(),
				nonLeasedLineLinkBean.hasEthToMlppp());
		boolean updateName = !versionService.compare(currentInstance.getName(), nonLeasedLineLinkBean.getName());
		boolean ethToMlpppModified = !versionService.compare(currentInstance.hasEthToMlppp(),
				nonLeasedLineLinkBean.hasEthToMlppp());

		if (!currentInstance.getLinkType().equals(nonLeasedLineLinkBean.getLinkType()))
			throw new UcmdbException("Link Type could not be changed");

		StringBuffer warningMessage = new StringBuffer();

		if (nonLeasedLineLinkBean.getLinkType().equals(LinkType.MW) && !isFromMw) {
			if (nonLeasedLineLinkBean.getEquipment() != null
					&& !nonLeasedLineLinkBean.getEquipment().getIsConfigured()) {
				String capacity = findCapacity(nonLeasedLineLinkBean.getCapacity(),
						nonLeasedLineLinkBean.getMaxE1Capacity(), nonLeasedLineLinkBean.getTransmissionTechnology(),
						nonLeasedLineLinkBean.getTransmissionMode());
				nonLeasedLineLinkBean.getEquipment().setCapacity(capacity);
			}

			if (nonLeasedLineLinkBean.getEquipment() != null
					&& nonLeasedLineLinkBean.getEquipment().getIsConfigured()) {
				if (currentInstance.getTransmissionMode() != null)
					if (!currentInstance.getTransmissionMode().equals(nonLeasedLineLinkBean.getTransmissionMode())) {
						warningMessage.append(
								"TransmissionMode could not be updated for link " + currentInstance.getName() + "\n");
						nonLeasedLineLinkBean.setTransmissionMode(currentInstance.getTransmissionMode());
					}

				if (currentInstance.getTransmissionTechnology() != null)
					if (!currentInstance.getTransmissionTechnology()
							.equals(nonLeasedLineLinkBean.getTransmissionTechnology())) {
						warningMessage.append("Transmission Technology could not be updated for link "
								+ currentInstance.getName() + "\n");
						nonLeasedLineLinkBean.setTransmissionTechnology(currentInstance.getTransmissionTechnology());
					}

				if (currentInstance.getCapacity() != null)
					if (currentInstance.getCapacity().equals(nonLeasedLineLinkBean.getCapacity())
							&& !(currentInstance.getTransmissionTechnology() == TransmissionTechnology.PDH)) {
						warningMessage
								.append("Capacity could not be updated for link " + currentInstance.getName() + "\n");
						nonLeasedLineLinkBean.setCapacity(currentInstance.getCapacity());
					}

				if (currentInstance.getMaxE1Capacity() != null)
					if (!currentInstance.getMaxE1Capacity().equals(nonLeasedLineLinkBean.getMaxE1Capacity())) {
						warningMessage
								.append("E1Capacity could not be updated for link " + currentInstance.getName() + "\n");
						nonLeasedLineLinkBean.setMaxE1Capacity(currentInstance.getMaxE1Capacity());
					}

				if (currentInstance != null && currentInstance != null)
					if (currentInstance instanceof NonLeasedLineLink)
						if (!versionService.compare(((NonLeasedLineLink) currentInstance).getRange(),
								((NonLeasedLineLink) nonLeasedLineLinkBean).getRange())) {
							warningMessage
									.append("Range could not be updated for link " + currentInstance.getName() + "\n");
							((NonLeasedLineLink) nonLeasedLineLinkBean)
									.setRange(((NonLeasedLineLink) currentInstance).getRange());
						}
			}
		}

		NonLeasedLineLink nonLeasedLineLinkTypeBean2 = null;
		nonLeasedLineLinkTypeBean2 = save(nonLeasedLineLinkBean);

		if (updateName == true)
			versionService.modifyTrLinkTypeName(currentInstance, nonLeasedLineLinkBean.getName());

		try {
			UcmdbServiceProvider.getInstance().getTransmissionLinkService().updateTransmissionLinkTypeInstances(
					currentInstance.getID_NPT(), tecnhmologyModified, modeModified, capacityModified,
					e1CapacityModified, congestionThresholdModified, ethToMlpppModified);
		} catch (UcmdbWarning e) {
			warningMessage.append(e.getMessage()).append("\n");
		}

		TransmissionLinkType transmissionLinkType = ((NonLeasedLineLink) currentInstance);

		transmissionLinkTypeService.save(transmissionLinkType);

		if (warningMessage.length() > 0)
			throw new UcmdbWarning(warningMessage.toString(), nonLeasedLineLinkTypeBean2);

		return nonLeasedLineLinkTypeBean2;
	}

	protected String findCapacity(Float capacity, Long e1Capacity, TransmissionTechnology transmissionTechnology,
			TransmissionMode transmissionMode) {
		String capacityMb = "";
		if (transmissionTechnology == UserTypes.TransmissionTechnology.SDH)
			capacityMb = String.valueOf(e1Capacity * 155 / 63);
		else if (transmissionMode != null && transmissionMode.hasEthernetRole())
			capacityMb = String.valueOf(capacity);
		else
			capacityMb = String.valueOf(e1Capacity * 2048 / 1024);
		return capacityMb;
	}

	public NonLeasedLineLink createNonLeasedLineLinkTypeBean(LinkType linkType) throws UcmdbException {
		NonLeasedLineLink nonLeasedLineLink = new NonLeasedLineLink();
		nonLeasedLineLink.setId(getIdStatic());
		nonLeasedLineLink.setName("Non Leased Line Link Type # " + System.currentTimeMillis());
//		nonLeasedLineLink.setCatalogId(getCatalog().getId());

		if (linkType.equals(LinkType.MW)) {
			try {
				createUnConfiguredMwEquipment(nonLeasedLineLink);
			} catch (Exception e) {
				throw new UcmdbException("Error while generating id number: " + e.getMessage());
			}
		}

		nonLeasedLineLink.setLinkType(linkType);
		NonLeasedLineLink nonLeasedLineBean = nonLeasedLineLink;
		
		save(nonLeasedLineBean);
		return nonLeasedLineBean;
	}

	private void createUnConfiguredMwEquipment(NonLeasedLineLink nonLeasedLineLink) throws Exception {
		Equipment equipment = new Equipment();
		equipment.setTransmissionLinkType(nonLeasedLineLink);
		equipment.setDevidx(nonLeasedLineLink.getId());
//		equipment.setIdNumber(reserveId(NepLongIdGenerator.EQUIPMENT_ID_GENERATOR));
		equipment.setCapacity(findCapacity(nonLeasedLineLink.getCapacity(), nonLeasedLineLink.getMaxE1Capacity(),
				nonLeasedLineLink.getTransmissionTechnology(), nonLeasedLineLink.getTransmissionMode()));
		equipment.setIsConfigured(false);
		nonLeasedLineLink.setEquipment(equipment);
	}

//	public synchronized Long reserveId(String dataType) throws Exception {
//		List<Long> ids = reserveIds(dataType, 1);
//
//		if (!ids.isEmpty())
//			return ids.get(0);
//
//		throw new Exception("Invalid ID");
//	}
//
//	public List<Long> reserveIds(String dataType, int numIds) throws Exception {
//		String statement = "SELECT G.LAST_USED_ID FROM ID_GENERATOR G where G.GENERATOR_NAME= ?";
//		SQLQuery query = getSession().createSQLQuery(statement);
//		query.setString(0, dataType);
//		Long max = 0l;
//		Object val = query.uniqueResult();
//
//		if (val == null) {
//			val = 0;
//			query = getSession().createSQLQuery("INSERT INTO ID_GENERATOR(GENERATOR_NAME, LAST_USED_ID) VALUES(?,?)");
//			query.setString(0, dataType);
//			query.setBigDecimal(1, new BigDecimal(0));
//			query.executeUpdate();
//		}
//
//		max = val == null ? 0l : Long.valueOf(val.toString());
//
//		List<Long> ids = new ArrayList<>();
//		statement = "UPDATE ID_GENERATOR SET LAST_USED_ID = ? where generator_name = ?";
//		query = getSession().createSQLQuery(statement);
//		query.setBigDecimal(0, new BigDecimal(max + numIds));
//		query.setString(1, dataType);
//		int count = query.executeUpdate();
//	
//		if (count == 0)
//			throw new Exception("Could not reserve ID !!");
//		
//		int i = 1;
//		
//		while (i <= numIds) {
//			ids.add(max + i);
//			i++;
//		}
//		
//		return ids;
//	}
}
