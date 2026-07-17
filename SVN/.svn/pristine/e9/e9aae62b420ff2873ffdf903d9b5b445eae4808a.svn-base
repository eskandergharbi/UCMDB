package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableToOspPathwayMappingService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;

public class FOCableServerCsvHandler extends ServerCsvHandler {

	private FoCableService foCableService;
	private FoCableTypeService foCableTypeService;
	private FoCableToOspPathwayMappingService foCableToOspPathwayMappingService;
	private OspPathwayService ospPathwayService;

	private static final Log log = LogFactory.getLog(FOCableServerCsvHandler.class);
	private static final int FOCABLE_NAME = 0;
	private static final int FOCABLE_INSTALL_DATE = 1;
	private static final int FOCABLE_OPERATOR = 2;
	private static final int FOCABLE_WORKORDER = 3;
	private static final int FOCABLE_INNER_DUCT = 4;
	private static final int FOCABLE_TYPE = 5;

	private Map<String, OspPathway> pathways;

	public FOCableServerCsvHandler(Attribute[] attribute, String versionId, FoCableService foCableService,
			FoCableTypeService foCableTypeService, OspPathwayService ospPathwayService,
			FoCableToOspPathwayMappingService foCableToOspPathwayMappingService) {
		super(attribute, versionId);
		this.foCableService = foCableService;
		this.foCableTypeService = foCableTypeService;
		this.foCableToOspPathwayMappingService = foCableToOspPathwayMappingService;
		this.ospPathwayService = ospPathwayService;
		fillOSPPathways();
	}

	private void fillOSPPathways() {

		Collection<OspPathway> ospPathways = ospPathwayService
				.findAnyMatching(QOspPathway.ospPathway.versionId.eq(versionId));
		pathways = new LinkedHashMap<String, OspPathway>();
		for (OspPathway pathway : ospPathways) {
			pathways.put(pathway.getName(), pathway);
		}
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String foCableName = valueTab[0].trim();
				String foCableType = valueTab[1].trim();
				String ospPatways = valueTab[2].trim();

				if (foCableName == null || foCableName.length() <= 0) {
					addError("ucmdb.exception.dwdmException.foCable.missingName",
							Category.MISSING_DATA, _lineNumber);
					return;
				} else if (foCableType == null || foCableType.length() <= 0) {
					addError("ucmdb.exception.dwdmException.foCable.missingType",
							Category.MISSING_TYPE, _lineNumber, foCableName);
					return;
				} else if (ospPatways == null || ospPatways.length() <= 0) {
					addError("ucmdb.exception.dwdmException.foCable.missingPathways",
									Category.MISSING_NODE, _lineNumber, foCableName);
					return;
				}

//				if (foCableService.countAnyMatching(
//						QFoCable.foCable.versionId.eq(versionId).and(QFoCable.foCable.name.eq(foCableName))) > 0) {
//					addError("ucmdb.exception.item.already.exist",
//							Category.MISSING_TYPE, _lineNumber, foCableName));
//					return;
//				}

				Collection<String> strFOCablesType = getFoCableTypes();
				if (strFOCablesType == null || !strFOCablesType.contains(foCableType)) {
					addError("ucmdb.exception.dwdmException.foCable.typeNotFound",
							Category.MISSING_DATA, _lineNumber, foCableName, foCableType);
					return;
				}

				// check osp Pathways
				String[] ospPathwaysStr = ospPatways.split("\\;");
				if (ospPathwaysStr.length > 0) {
					// Check if OSP Pathway exist
					for (String ospPathway : ospPathwaysStr) {
						if (pathways.get(ospPathway) == null) {
								addError("ucmdb.exception.dwdmException.ospPathway.notFound",
										Category.MISSING_NODE, _lineNumber, ospPathway);
							return;
						}
					}
				}

				List<String> foCables = new ArrayList<String>();
				foCables.add(0, foCableName);
				foCables.add(1, foCableType);
				foCables.add(2, ospPatways);

				lineList.add(foCables);
			} catch (Exception e) {
				e.printStackTrace();
				log.error(e.getMessage(), e);
			}
		}

	}

	public void endDocument() {

		if (lineList.size() != 0) {
			try {
				StringBuffer message = new StringBuffer();
				for (int i = 0; i < lineList.size(); i++) {
					List<String> ospPahwayLine = lineList.get(i);

					if (ospPahwayLine != null) {
						String foCableName = ospPahwayLine.get(0);
						String foCableType = ospPahwayLine.get(1);
						String ospPathways = ospPahwayLine.get(2);

						FoCable cable = foCableService.findByNameAndVersionId(foCableName, versionId);

						if (cable == null) {
							List<OspPathway> pathways = getPathwaysFromStr(ospPathways);

							boolean organizedPathways = checkIfOspPathwaysAreOrganized(pathways, foCableName);

							if (!organizedPathways)
								continue;

							FoCableType type = foCableTypeService.findFoCableTypeByName(foCableType);

							if (type == null) {
								addError("ucmdb.exception.dwdmException.foCable.typeNotFound",
												Category.MISSING_TYPE, foCableName, foCableType);
								continue;
							}

							List<String> ospPathwaysNames = new LinkedList<String>();

							for (OspPathway pathway : pathways)
								ospPathwaysNames.add(pathway.getName());

							try {
								InvFOCable invFOCable = new InvFOCable();
								invFOCable.setName(foCableName);
								invFOCable.setType(type);
								invFOCable.setOspPathwayName(ospPathways);
								invFOCable.setInnerDuct(0);
								invFOCable.setNetStatus(getDefaultManual(PointElementType.FoCable));

								InvOspPathway invOspPathway = new InvOspPathway();

								List<InvOspPathway> invOspLst = pathways.stream().map(invOspPathway::toInvOspPathway)
										.collect(Collectors.toList());

								foCableService.saveFoCable(invFOCable, versionId, true, invOspLst);
							} catch (UcmdbException e) {
								addError("ucmdb.exception.dwdmException.foCablesaving.global",
												Category.UNSUCCESSFULLY_SAVED, foCableName);
							}

						} else {
							String[] data = new String[7];
							data[FOCABLE_NAME] = foCableName;
							data[FOCABLE_INSTALL_DATE] = null;
							data[FOCABLE_OPERATOR] = null;
							data[FOCABLE_WORKORDER] = null;
							data[FOCABLE_INNER_DUCT] = cable.getInnerDuctIndex().toString();
							data[FOCABLE_TYPE] = foCableType;

							List<OspPathway> ospPathwaysNames = null;

							// check if OSP Pathways changed
							List<OspPathway> pathways = getPathwaysFromStr(ospPathways);

							Set<String> newPathways = new LinkedHashSet<String>();
							Set<String> oldPathways = new LinkedHashSet<String>();

							for (OspPathway pathway : pathways)
								newPathways.add(pathway.getName());

							for (FoCableToOspPathwayMapping mapping : foCableToOspPathwayMappingService.findAnyMatching(
									QFoCableToOspPathwayMapping.foCableToOspPathwayMapping.foCable.eq(cable.getId())))
								oldPathways.add(mapping.getOspPathway());

							if (oldPathways.contains(newPathways)) {
								ospPathwaysNames = null;
							} else {
								boolean connected = checkIfOspPathwaysAreOrganized(pathways, foCableName);

								if (!connected)
									continue;

								ospPathwaysNames = new LinkedList<OspPathway>();

								for (OspPathway pathway : pathways)
									ospPathwaysNames.add(pathway);
							}

							try {
FoCableType type = foCableTypeService.findFoCableTypeByName(foCableType);
								
								InvFOCable invFOCable = new InvFOCable();
								invFOCable = invFOCable.toInvFOCable(cable);
								invFOCable.setType(type);
								invFOCable.setOspPathwayName(ospPathways);
								
								InvOspPathway invOspPathway = new InvOspPathway();

								List<InvOspPathway> invOspLst = pathways.stream().map(invOspPathway::toInvOspPathway)
										.collect(Collectors.toList());

								foCableService.saveFoCable(invFOCable, versionId, true, invOspLst);
							} catch (UcmdbException e) {
								addError(
										"exception.dwdmException.foCablesaving.global", Category.UNSUCCESSFULLY_SAVED, foCableName);
							}
						}
					}
				}
			} catch (Exception e) {
				log.error(e.getMessage(), e);
				throw new RuntimeException(e);
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	/**
	 * @param pathways
	 * @param foCableName
	 * @return this method return the OSP Pathways Organized.
	 * @return null in case of the OSP pathways cannot be connected and no common
	 *         sites.
	 * @throws UcmdbException
	 */
	private boolean checkIfOspPathwaysAreOrganized(List<OspPathway> pathways, String foCableName)
			throws UcmdbException {
		boolean ospPathwaysConnected = checkIfOSPPathwaysAreConnected(pathways);

		if (!ospPathwaysConnected) {
			// Try to Organize Pathways
			ospPathwaysConnected = organizeOSPPathways(pathways);

			if (!ospPathwaysConnected)
				addError("ucmdb.exception.dwdmException.ospPathway.notConnected", Category.UNKNOWN_CATEGORY, foCableName);
		}

		return ospPathwaysConnected;
	}

	/**
	 * @param pathways
	 * @return this method return true if pathways are connected.
	 */
	private boolean checkIfOSPPathwaysAreConnected(List<OspPathway> pathways) {
		// check osp Pathways

		if (pathways.size() == 1)
			return true;

		if (pathways.size() > 1) {
			// Check if OSP Pathway exist

			OspPathway previousPathway = null;

			for (OspPathway currentPathway : pathways) {
				if (currentPathway != null) {
					String site1Id = currentPathway.getSite1Id();
					String site2Id = currentPathway.getSite2Id();

					if (previousPathway != null) {
						int countCommonPoints = 0;

						if (site1Id.equals(previousPathway.getSite1Id())
								|| site1Id.equals(previousPathway.getSite2Id()))
							countCommonPoints++;

						if (site2Id.equals(previousPathway.getSite1Id())
								|| site2Id.equals(previousPathway.getSite2Id()))
							countCommonPoints++;

						if (countCommonPoints != 1)
							return false;
					}

					previousPathway = currentPathway;
				}
			}
		}

		return true;
	}

	/**
	 * @param ospPathways
	 * @return this method return a List of pathways by parsing the OSP pathways
	 *         String.
	 */
	private List<OspPathway> getPathwaysFromStr(String ospPathways) {
		List<OspPathway> organizedPathways = new LinkedList<OspPathway>();
		// check osp Pathways
		String[] ospPathwaysStr = ospPathways.split("\\;");

		if (ospPathwaysStr.length > 0) {
			// Check if OSP Pathway exist

			for (String ospPathway : ospPathwaysStr) {
				OspPathway currentPathway = pathways.get(ospPathway);
				if (currentPathway != null)
					organizedPathways.add(currentPathway);
			}
		}
		return organizedPathways;
	}

	/**
	 * @param notOrganizedPathways
	 * @return this method return the OSP Pathways Organized. if Site2-----Site3 and
	 *         Site2----Site1 and Site4-----Site3 return Site1----Site2
	 *         Site2-----Site3 Site4-----Site3
	 */
	private boolean organizeOSPPathways(List<OspPathway> notOrganizedPathways) {

		LinkedList<OspPathway> organizedPathways = new LinkedList<OspPathway>();

		// Get the First Pathway

		Map<String, Integer> siteRedundancy = new LinkedHashMap<String, Integer>();

		for (OspPathway ospPathway : notOrganizedPathways) {
			String site1Id = ospPathway.getSite1Id();
			String site2Id = ospPathway.getSite2Id();

			if (!siteRedundancy.containsKey(site1Id))
				siteRedundancy.put(site1Id, 1);
			else
				siteRedundancy.put(site1Id, siteRedundancy.get(site1Id) + 1);

			if (!siteRedundancy.containsKey(site2Id))
				siteRedundancy.put(site2Id, 1);
			else
				siteRedundancy.put(site2Id, siteRedundancy.get(site2Id) + 1);
		}

		String firstSite = null;
		String lastSite = null;

		// if Site count = 1 this site is first or last.
		for (String key : siteRedundancy.keySet()) {
			if (siteRedundancy.get(key) == 1)

				if (firstSite == null)
					firstSite = key;
				else if (lastSite == null)
					lastSite = key;
				else
					return false;

		}

		// Get the first Pathway

		OspPathway firstPathway = null;
		OspPathway lastPathway = null;

		for (OspPathway pathway : notOrganizedPathways) {
			if (pathway.getSite1Id().equals(firstSite) || pathway.getSite2Id().equals(firstSite))
				firstPathway = pathway;

			if (pathway.getSite1Id().equals(lastSite) || pathway.getSite2Id().equals(lastSite))
				lastPathway = pathway;

			if (firstPathway != null && lastPathway != null)
				break;
		}
		organizedPathways.add(firstPathway);

		String nextSiteId = null;

		if (firstPathway.getSite1Id().equals(firstSite))
			nextSiteId = firstPathway.getSite2Id();
		else if (firstPathway.getSite2Id().equals(firstSite))
			nextSiteId = firstPathway.getSite1Id();

		if (firstPathway != null && lastPathway != null && nextSiteId != null) {
			boolean found = true;

			while (found) {
				found = false;

				for (OspPathway pathway : notOrganizedPathways) {
					if (organizedPathways.contains(pathway))
						continue;

					if (pathway.getSite1Id().equals(nextSiteId)) {
						nextSiteId = pathway.getSite2Id();
						organizedPathways.add(pathway);
						found = true;
					} else if (pathway.getSite2Id().equals(nextSiteId)) {
						nextSiteId = pathway.getSite1Id();
						organizedPathways.add(pathway);
						found = true;
					}
				}
			}
		}

		if (!organizedPathways.getLast().equals(lastPathway) || organizedPathways.size() != notOrganizedPathways.size())
			return false;

		notOrganizedPathways.clear();
		notOrganizedPathways.addAll(organizedPathways);

		return true;
	}

	public Collection<String> getFoCableTypes() {

		TreeMap<String, FoCableType> typeMap = new TreeMap<String, FoCableType>();
		Collection<FoCableType> foCableTypes = foCableTypeService.findAll();
		Iterator<FoCableType> typeIterator1 = foCableTypes.iterator();
		while (typeIterator1.hasNext()) {
			FoCableType deptype = typeIterator1.next();
			if (deptype.getName() != null) {
				typeMap.put(deptype.getName(), deptype);
			}
		}
		return new ArrayList<String>(typeMap.keySet());
	}
}