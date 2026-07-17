package com.nettom.ace.ucmdb.domain.service.common;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.LeasedLineCatalog;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.LeasedLineOfferedCapacity;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.NonLeasedLineLink;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TransmissionLinkType;
import com.nettom.ace.ucmdb.domain.service.catalog.LeasedLineCatalogService;
import com.nettom.ace.ucmdb.domain.service.catalog.LeasedLineOfferedCapacityService;
import com.nettom.ace.ucmdb.domain.service.catalog.NonLeasedLineLinkService;

public class TransmissionLinkTypeServerCsvHandler extends ServerCsvHandler {

	private Class<?> clazz;

	private NonLeasedLineLinkService nonLeasedLineLinkService;
	private LeasedLineOfferedCapacityService leasedLineOfferedCapacityService;
	private LeasedLineCatalogService leasedLineCatalogService;

	public TransmissionLinkTypeServerCsvHandler(Attribute[] attribute, Class<?> clazz, String versionId) {
		super(attribute, versionId);
		this.clazz = clazz;
	}

//	protected Object getTabValue(String proName, Object value) throws ParseException {
//		if (proInfos.get(proName).getPropertyDesc().getPropertyType() == LeasedLineCatalog.class) {
//			LeasedLineCatalog leasedLineCatalogBean = new LeasedLineCatalog();
//			leasedLineCatalogBean.setName(value.toString());
//			value = leasedLineCatalogBean;
//		} else if (proInfos.get(proName).getPropertyDesc().getPropertyType() == TransmissionMode.class) {
//			return TransmissionMode.getEnum(value.toString());
//		} else if (proInfos.get(proName).getPropertyDesc().getPropertyType() == TransmissionTechnology.class) {
//			return TransmissionTechnology.getEnum(value.toString());
//		} else if (proInfos.get(proName).getPropertyDesc().getPropertyType() == LinkType.class) {
//			return LinkType.getEnum(value.toString());
//		} else if (proInfos.get(proName).getPropertyDesc().getPropertyType() == Manufacturer.class) {
//			return catalogViewService.getManufacturerTypeByName(value.toString());
//		} else
//			value = super.getTabValue(proName, value);
//
//		return value;
//	}

	private List<TransmissionLinkType> linkTypesToImport = new LinkedList<TransmissionLinkType>();

	public boolean checkValidLine(Map<String, Object> mapLine, int _lineNumber) {

		boolean result = true;

		TransmissionLinkType linkType = clazz == NonLeasedLineLink.class ? new NonLeasedLineLink()
				: new LeasedLineOfferedCapacity();
		fillFromMap(linkType, mapLine);

		try {
			if (linkType.getName() == null || linkType.getName().trim().isEmpty()) {
				addError("ucmdb.exception.line.invalid.link.type.mame", _lineNumber, String.valueOf(_lineNumber));
				result = false;
			}

			if (linkType.getMediumType() == null) {
				addError("ucmdb.exception.line.unknow.filled.medium.type", _lineNumber, String.valueOf(_lineNumber));
				result = false;
			}

			if (linkType.getTransmissionTechnology() == null) {
				addError("ucmdb.exception.line.unknow.filled.transmission.technology", _lineNumber,
						String.valueOf(_lineNumber));
				result = false;
			}

			if (linkType.getTransmissionMode() == null) {
				addError("ucmdb.exception.line.unknow.filled.transmission.mode", _lineNumber,
						String.valueOf(_lineNumber));
				result = false;
			}

			LeasedLineCatalog leasedLineCatalogBean = null;

			if (clazz == LeasedLineOfferedCapacity.class) {
				if (((LeasedLineOfferedCapacity) linkType) == null) {
					addError("ucmdb.exception.line.non.filled.leased.line.catalog", _lineNumber,
							String.valueOf(_lineNumber));
					result = false;
				} else {
					leasedLineCatalogBean = getLeasedLineCatalogByName(
							((LeasedLineOfferedCapacity) linkType).getName());
					if (leasedLineCatalogBean == null) {
						addError("ucmdb.exception.line.unknown.leased.line.catalog", _lineNumber,
								String.valueOf(_lineNumber));
						result = false;
					} else {
						((LeasedLineOfferedCapacity) linkType).setLeasedLineCatalog(leasedLineCatalogBean);
					}
				}
			}

			Float capacity = linkType.getCapacity();
			Long e1Capacity = linkType.getMaxE1Capacity();

			if (result) {
				try {
					validateTechnologyAndCapacity(linkType.getTransmissionTechnology(), linkType.getTransmissionMode(),
							capacity, e1Capacity);
				} catch (Exception e) {
					addError("ucmdb.exception.line.error", _lineNumber, String.valueOf(_lineNumber), e.getMessage());
					result = false;
				}
			}

			TransmissionLinkType existingLink = getTrLinkTypeByName(linkType.getName());
			if (existingLink != null && result) {
				linkType.setId(existingLink.getID_NPT());

				if (existingLink.getClass() != linkType.getClass()) {
					addError("ucmdb.exception.link.coudnt.changed.fromTo", _lineNumber, String.valueOf(_lineNumber),
							linkType.getName(), existingLink.getClass().getName(), linkType.getClass().getName());
					result = false;
				} else if (leasedLineCatalogBean != null && existingLink instanceof LeasedLineOfferedCapacity
						&& !leasedLineCatalogBean.equals(((LeasedLineOfferedCapacity) existingLink))) {
					addError("ucmdb.exception.link.coudnt.moved.from.existingLink.to.leasedLineCatalogBean",
							_lineNumber, String.valueOf(_lineNumber), linkType.getName(),
							((LeasedLineOfferedCapacity) existingLink).getName(), leasedLineCatalogBean.getName());
					result = false;
				}

				if (existingLink.getMediumType() != linkType.getMediumType()) {
					addError("ucmdb.exception.link.coudnt.changed.fromTo", _lineNumber, String.valueOf(_lineNumber),
							linkType.getName(), existingLink.getMediumType().toString(),
							linkType.getMediumType().toString());
					result = false;
				}
			}
		}

		catch (Exception e) {
			getLogger().error(e.getMessage(), e);
			result = false;
		}

		if (result)
			linkTypesToImport.add(linkType);

		return result;
	}

	private void validateTechnologyAndCapacity(TransmissionTechnology technology, TransmissionMode transmissionMode,
			Float capacity, Long e1Capacity) throws UcmdbException {

		if (technology == TransmissionTechnology.PDH) {
			if (e1Capacity == null)
				throw new UcmdbException("E1 capacity shall be filled with PDH technology!");
		} else if (technology == TransmissionTechnology.SDH) {
			if (capacity == null)
				throw new UcmdbException(
						"Capacity shall be filled with SDH technology (capacity in " + transmissionMode + ")!");

			if (Math.round(capacity) != capacity)
				throw new UcmdbException(
						"Capacity shall be integer value with SDH technology (capacity in " + transmissionMode + ")!");
		} else if (technology == TransmissionTechnology.ETHERNET) {
			if (capacity == null)
				throw new UcmdbException("Capacity shall be filled with ETHERNET technology (capacity in Mbps)!");
		}

		else if (technology == TransmissionTechnology.HYBRID) {
			if (capacity == null)
				throw new UcmdbException("Capacity shall be filled with HYBRID technology (capacity in Mbps)!");

			if (e1Capacity == null)
				throw new UcmdbException("E1 Capacity shall be filled with HYBRID technology!");
		}
	}

	public void endDocument() {
		for (TransmissionLinkType linkType : linkTypesToImport) {
			try {
				if (linkType.getID_NPT() != null) {
					if (linkType instanceof NonLeasedLineLink)
						nonLeasedLineLinkService.saveNonLeasedLineLink((NonLeasedLineLink) linkType, false);
					else
						leasedLineOfferedCapacityService
								.saveLeasedLineOfferedCapacity((LeasedLineOfferedCapacity) linkType);
				} else {
					if (linkType instanceof NonLeasedLineLink) {
						NonLeasedLineLink newCreatedLinkType = nonLeasedLineLinkService
								.createNonLeasedLineLinkTypeBean(linkType.getMediumType());
						linkType.setId(newCreatedLinkType.getID_NPT());
						nonLeasedLineLinkService.saveNonLeasedLineLink((NonLeasedLineLink) linkType, false);
					} else {
						LeasedLineOfferedCapacity newCreatedLinkType = leasedLineOfferedCapacityService
								.createLeasedLineOfferedCapacity(((LeasedLineOfferedCapacity) linkType).getID_NPT(),
										linkType.getMediumType());
						linkType.setId(newCreatedLinkType.getID_NPT());
						leasedLineOfferedCapacityService
								.saveLeasedLineOfferedCapacity((LeasedLineOfferedCapacity) linkType);
					}
				}
			} catch (Exception e) {
				addError("ucmdb.exception.error.while.creating.updating.link", Category.ERROR_CATEGORY,
						linkType.getName(), e.getMessage());
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public <T> void fillFromMap(T nptObject, Map<String, Object> newValues) {
		BeanInfo beanInfo;
		Method method = null;
		String propertyName = null;

		try {
			beanInfo = Introspector.getBeanInfo(nptObject.getClass());
			for (PropertyDescriptor propertyDesc : beanInfo.getPropertyDescriptors()) {
				propertyName = propertyDesc.getName();
				if (!newValues.containsKey(propertyName))
					continue;
				method = propertyDesc.getWriteMethod();
//				if (method != null) {
//					if (method.getAnnotations() != null)
//						for (Annotation annotation : method.getAnnotations()) {
//							if ((annotation instanceof NEPEditable) && (!propertyDesc.getPropertyType().isPrimitive()
//									|| (propertyDesc.getPropertyType().isPrimitive()
//											&& newValues.get(propertyName) != null))) {
//								method.invoke(nptObject, newValues.get(propertyName));
//							}
//						}
//				}
			}

		} catch (Exception e) {
			getLogger().error(propertyName + " " + method.getName() + ": " + e.getMessage(), e);
		}

	}

	public TransmissionLinkType getTrLinkTypeByName(String name) {
		if (name != null) {
			Collection<NonLeasedLineLink> nonLeasedLineLinkTypes = nonLeasedLineLinkService.findAnyMatching();
			for (NonLeasedLineLink nonleasedLineLinkTypeBean : nonLeasedLineLinkTypes)
				if (name.equals(nonleasedLineLinkTypeBean.getName()))
					return nonleasedLineLinkTypeBean;

			Collection<LeasedLineOfferedCapacity> leasedLineTypes = leasedLineOfferedCapacityService.findAnyMatching();
			for (LeasedLineOfferedCapacity leasedLineTypeBean : leasedLineTypes)
				if (name.equals(leasedLineTypeBean.getName()))
					return leasedLineTypeBean;
		}

		return null;
	}

	public LeasedLineCatalog getLeasedLineCatalogByName(String leasedLineCatalogName) {
		Collection<LeasedLineCatalog> leasedLineCatalogBeans = leasedLineCatalogService.findAnyMatching();

		if (leasedLineCatalogBeans != null && leasedLineCatalogName != null)
			for (LeasedLineCatalog leasedLineCatalog : leasedLineCatalogBeans)
				if (leasedLineCatalog != null && leasedLineCatalog.getName() != null)
					if (leasedLineCatalog.getName().equals(leasedLineCatalogName))
						return leasedLineCatalog;

		return null;
	}
}