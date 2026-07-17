package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableToOspPathwayMappingService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;

public class CopperCableServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(FOCableServerCsvHandler.class);

	private Map<String, OspPathway> pathways;

	private OspPathwayService ospPathwayService;
	private CopperCableTypeService copperCableTypeService;
	private CopperCableService copperCableService;
	private CopperCableToOspPathwayMappingService copperCableToOspPathwayMappingService;

	public CopperCableServerCsvHandler(Attribute[] attribute, String versionId, OspPathwayService ospPathwayService,
			CopperCableTypeService copperCableTypeService, CopperCableService copperCableService,
			CopperCableToOspPathwayMappingService copperCableToOspPathwayMappingService) {
		super(attribute, versionId);
		this.ospPathwayService = ospPathwayService;
		this.copperCableTypeService = copperCableTypeService;
		this.copperCableService = copperCableService;
		this.copperCableToOspPathwayMappingService = copperCableToOspPathwayMappingService;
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
				String copperCableName = valueTab[0].trim();
				String copperCableType = valueTab[1].trim();
				String ospPatways = valueTab[2].trim();

				if (copperCableName == null || copperCableName.length() <= 0) {
					addError("ucmdb.exception.copper.cable.missing.name",
							Category.MISSING_DATA, _lineNumber);
					return;
				} else if (copperCableType == null || copperCableType.length() <= 0) {
					addError("ucmdb.exception.missing.copper.cable.type",
							Category.MISSING_TYPE, _lineNumber, copperCableName);
					return;
				}
				if (copperCableService.countAnyMatching(QCopperCable.copperCable.versionId.eq(versionId)
						.and(QCopperCable.copperCable.name.eq(copperCableName))) > 0) {
					addError("ucmdb.exception.item.already.exist",
							Category.MISSING_TYPE, _lineNumber, copperCableName);
					return;
				}

				if (copperCableService.countAnyMatching(QCopperCable.copperCable.versionId.eq(versionId)
						.and(QCopperCable.copperCable.name.eq(copperCableName))) > 0) {
					addError("ucmdb.exception.item.already.exist",
							Category.MISSING_TYPE, _lineNumber, copperCableName);
					return;
				}
//				if (copperCableService.countAnyMatching(QCopperCable.copperCable.versionId.eq(versionId)
//						.and(QCopperCable.copperCable.name.eq(copperCableName))) > 0) {
//					addError(
//							fillErrorMessageLine("The item " + copperCableName + " is already exist", copperCableName));
//					return;
//				}

				if (copperCableTypeService.findCopperCableTypeByName(copperCableType) == null) {
					addError("ucmdb.exception.missing.copper.cable.type.for.cable",
									Category.MISSING_TYPE, _lineNumber, copperCableName);
					return;
				} else if (ospPatways == null || ospPatways.length() <= 0) {
					addError("ucmdb.exception.missing.osp.pathway.copper.cable",
							Category.MISSING_NODE, _lineNumber, copperCableName);
					return;
				}
				Collection<String> strFOCablesType = copperCableTypeService.findAll().stream()
						.map(type -> type.getName()).collect(Collectors.toList());
				if (strFOCablesType == null || !strFOCablesType.contains(copperCableType)) {
					addError("ucmdb.exception.copper.cable.type.not.found",
							Category.MISSING_TYPE, _lineNumber, copperCableName);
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
				foCables.add(0, copperCableName);
				foCables.add(1, copperCableType);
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
//				StringBuffer message = new StringBuffer();
				for (int i = 0; i < lineList.size(); i++) {
					List<String> ospPahwayLine = lineList.get(i);

					if (ospPahwayLine != null) {
						String copperCableName = ospPahwayLine.get(0);
						String copperCableType = ospPahwayLine.get(1);
						String ospPathways = ospPahwayLine.get(2);

						CopperCable cable = copperCableService.findByNameAndVersionId(copperCableName, versionId);

						if (cable == null) {
							List<OspPathway> pathways = getPathwaysFromStr(ospPathways);

							boolean organizedPathways = checkIfOspPathwaysAreOrganized(pathways, copperCableName);

							if (!organizedPathways)
								continue;

							CopperCableType type = copperCableTypeService.findCopperCableTypeByName(copperCableType);

							List<String> ospPathwaysNames = new LinkedList<String>();

							for (OspPathway pathway : pathways)
								ospPathwaysNames.add(pathway.getName());

							try {
								InvCopperCable invCopperCable = new InvCopperCable();
								invCopperCable.setName(copperCableName);
								invCopperCable.setTypeId(type.getId());
								invCopperCable.setOspPathwayName(ospPathways);
								invCopperCable.setTypeName(copperCableType);
								invCopperCable.setInnerDuct(1);
								invCopperCable.setNetStatus(getDefaultManual(PointElementType.CopperCable));
								invCopperCable.setVersionId(versionId);

								InvOspPathway invOspPathway = new InvOspPathway();

								List<InvOspPathway> invOspLst = pathways.stream().map(invOspPathway::toInvOspPathway)
										.collect(Collectors.toList());

								copperCableService.saveCopperCable(invCopperCable, true, invOspLst, versionId);
							} catch (UcmdbException e) {
								addError("ucmdb.exception.dwdmException.foCablesaving.global",
												Category.UNSUCCESSFULLY_SAVED, copperCableName);
							}

						} else {
							String[] data = new String[7];
//							data[0] = copperCableName;
//							data[1] = null;
//							data[2] = null;
//							data[3] = null;
//							data[4] = cable.getInnerDuctIndex().toString();
//							data[5] = copperCableType;

							List<String> ospPathwaysNames = null;

							// check if OSP Pathways changed
							List<OspPathway> pathways = getPathwaysFromStr(ospPathways);

							Set<String> newPathways = new LinkedHashSet<String>();
							Set<String> oldPathways = new LinkedHashSet<String>();

							for (OspPathway pathway : pathways)
								newPathways.add(pathway.getName());
							for (CopperCableToOspPathwayMapping mapping : copperCableToOspPathwayMappingService
									.findAnyMatching(
											QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.copperCable
													.eq(cable.getId())))
								oldPathways.add(mapping.getOspPathway());

							if (oldPathways.contains(newPathways)) {
								ospPathwaysNames = null;
							} else {
								boolean connected = checkIfOspPathwaysAreOrganized(pathways, copperCableName);

								if (!connected)
									continue;

								ospPathwaysNames = new LinkedList<String>();

								for (OspPathway pathway : pathways)
									ospPathwaysNames.add(pathway.getName());
							}

							try {
								InvCopperCable invCopperCable = new InvCopperCable();
								InvOspPathway invOspPathway = new InvOspPathway();

								List<InvOspPathway> invOspLst = pathways.stream().map(invOspPathway::toInvOspPathway)
										.collect(Collectors.toList());
								
								CopperCableType type = copperCableTypeService.findCopperCableTypeByName(copperCableType);
								
								invCopperCable.setName(copperCableName);
								invCopperCable.setType(type);
								invCopperCable.setId(cable.getId());
								invCopperCable.setOspPathwayName(ospPathways);
								invCopperCable.setInnerDuct(cable.getInnerDuctIndex());
								invCopperCable.setNetStatus(getDefaultManual(PointElementType.CopperCable));
								invCopperCable.setVersionId(versionId);
								
								copperCableService.saveCopperCable(invCopperCable, true,
										invOspLst, versionId);
							} catch (UcmdbException e) {
								addError("ucmdb.exception.dwdmException.foCablesaving.global",
												Category.UNSUCCESSFULLY_SAVED, copperCableName);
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
				addError("ucmdb.exception.dwdmException.ospPathway.notConnected",
						Category.UNKNOWN_CATEGORY, foCableName);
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
}