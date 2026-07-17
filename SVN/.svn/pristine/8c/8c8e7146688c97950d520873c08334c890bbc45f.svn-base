package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayPoint;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class DwdmServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(DwdmServerCsvHandler.class);
	private OspPathwayTypeService ospPathwayTypeService;
	private Map<String, Site> opticalSites;
	private FoCableService foCableService = UcmdbServiceProvider.getInstance().getFoCableService();
	private OspPathwayService ospPathwayService = UcmdbServiceProvider.getInstance().getOspPathwayService();

	public DwdmServerCsvHandler(Attribute[] attribute, String versionId, OspPathwayTypeService ospPathwayTypeService) {
		super(attribute, versionId);
		this.ospPathwayTypeService = ospPathwayTypeService;
		fillOpticalSite();
	}

	private void fillOpticalSite() {

		Collection<Site> siteBeans = UcmdbServiceProvider.getInstance().getVersionService().getSites(versionId);
		opticalSites = new HashMap<String, Site>();
		for (Site site : siteBeans) {
			opticalSites.put(site.getObjectId(), site);
		}
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String site1 = valueTab[0].trim();
				String site2 = valueTab[1].trim();
				String name = valueTab[2].trim();
				String type = valueTab[3].trim();
				String intermediateSites = valueTab[4].trim();
				String foCableType = valueTab[5].trim();

				if (site1 == null || site1.length() <= 0) {
					addError("ucmdb.exception.dwdmException.site1",
							Category.MISSING_NODE, _lineNumber, name, site1);
				} else if (site2 == null || site2.length() <= 0) {
					addError("ucmdb.exception.dwdmException.site2",
							Category.MISSING_NODE, _lineNumber, name, site2);
				} else if (type == null || type.length() <= 0) {
					addError("ucmdb.exception.dwdmException.type.empty",
							Category.MISSING_NODE, _lineNumber, name);
				}
				if (!opticalSites.containsKey(site1)) {
					addError("ucmdb.exception.dwdmException.site.notexist",
							Category.MISSING_SITE, _lineNumber, site1);
				}
				if (!opticalSites.containsKey(site2)) {
					addError("ucmdb.exception.dwdmException.site.notexist",
							Category.MISSING_SITE, _lineNumber, site2);
				}

				boolean ok = false;
				Collection<String> strOspPahwayType = getOspPathwayTypes();
				for (String opType : strOspPahwayType) {
					if (opType.equalsIgnoreCase(type)) {
						ok = true;
						break;
					}
				}
				if (!ok) {
					addError("ucmdb.exception.dwdmException.type.notFound",
							Category.MISSING_NODE, _lineNumber, name, type);
					return;
				}

				// check coordinates
				// get the list of coordinates
				ok = true;
				String[] coordinateList = intermediateSites.split("\\)");
				if (intermediateSites.length() > 0) {
					// Check the coordinates if valid
					for (String coord : coordinateList) {
						String[] oneCoord = coord.split("\\;");
						if (oneCoord == null || oneCoord.length != 2) {
							ok = false;
							break;
						}
					}
				}

				if (!ok) {
					addError("ucmdb.exception.dwdmException.wrong.coordinate",
							Category.MISSING_NODE, _lineNumber, name);
					return;
				}
				List<String> ospPahway = new ArrayList<String>();
				ospPahway.add(0, site1);
				ospPahway.add(1, site2);
				ospPahway.add(2, type);
				ospPahway.add(3, name);
				ospPahway.add(4, intermediateSites);
				ospPahway.add(5, foCableType);
				lineList.add(ospPahway);
			} catch (Exception e) {
				e.printStackTrace();
				log.error(e.getMessage(), e);
			}
		}

	}

	public void endDocument() {

		if (lineList.size() != 0) {
			try {
				for (int i = 0; i < lineList.size(); i++) {
					List<String> ospPahwayLine = lineList.get(i);

					if (ospPahwayLine != null) {
						String site1 = ospPahwayLine.get(0);
						String site2 = ospPahwayLine.get(1);
						String type = ospPahwayLine.get(2);
						String name = ospPahwayLine.get(3);
						String intermediateSites = ospPahwayLine.get(4);
						String foCableType = ospPahwayLine.get(5);

						InvSite aSitef = UcmdbServiceProvider.getInstance().getInvSiteService()
								.findByObjectIdAndVersionId(site1, versionId);
						InvSite aSitet = UcmdbServiceProvider.getInstance().getInvSiteService()
								.findByObjectIdAndVersionId(site2, versionId);

						OspPathway ospPathway = UcmdbServiceProvider.getInstance().getOspPathwayService()
								.findByNameAndVersionId(name, versionId);
						LinkedHashSet<OspPathwayPoint> points = null;

						if (ospPathway == null) {
							points = fillPoints(intermediateSites);
							InvOspPathway invOspPathway = new InvOspPathway();
							invOspPathway.setName(name);
							invOspPathway.setOpType(type);
							invOspPathway.setCoordinates(points.toString());
							invOspPathway.setVersionId(versionId);
							invOspPathway.setInvSite1(aSitef);
							invOspPathway.setInvSite2(aSitet);
							invOspPathway.setNetStatus(getDefaultManual(PointElementType.OspPathway));
							ospPathwayService.saveOspPathway(invOspPathway, versionId, true);

							if (foCableType != null && !foCableType.isEmpty()) {
								FoCableType foType = UcmdbServiceProvider.getInstance().getFoCableTypeService()
										.findFoCableTypeByName(foCableType);

								if (foType != null)
									autoGenerateFoCable(invOspPathway, foType, site1, site2);

								else {
									addError(
											"ucmdb.exception.dwdmException.foCableTyoe.doesNotExist",
											Category.MISSING_NODE, foCableType);
								}
							}
						} else {
							points = fillPoints(intermediateSites);
							InvOspPathway invOspPathway = new InvOspPathway();
							invOspPathway.setId(ospPathway.getId());
							invOspPathway.setName(name);
							invOspPathway.setTypeName(type);
							invOspPathway.setCoordinates(points.toString());
							invOspPathway.setVersionId(versionId);
							invOspPathway.setInvSite1(aSitef);
							invOspPathway.setInvSite2(aSitet);
							invOspPathway.setNetStatus(getDefaultManual(PointElementType.OspPathway));
							ospPathwayService.saveOspPathway(invOspPathway, versionId, true);

							if (foCableType != null && !foCableType.isEmpty()) {
								FoCableType foType = UcmdbServiceProvider.getInstance().getFoCableTypeService()
										.findFoCableTypeByName(foCableType);

								Collection<InvFOCable> cables = UcmdbServiceProvider.getInstance()
										.getInvFoCableService()
										.findByVersionIdAndOspPathwayId(versionId, invOspPathway.getId());

								if (cables != null && cables.size() == 0) {
									if (foType != null)
										autoGenerateFoCable(invOspPathway, foType, site1, site2);

									else {
										addError(
												"ucmdb.exception.dwdmException.foCableTyoe.doesNotExist",
												Category.MISSING_NODE, foCableType);
									}
								}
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

	private void autoGenerateFoCable(InvOspPathway pathway, FoCableType type, String site1, String site2) {

		String name = autoGenerateFoCableName(site1, site2, pathway.getName());

		List<InvOspPathway> ospPathwaysNames = new LinkedList<InvOspPathway>();
		ospPathwaysNames.add(pathway);

		InvFOCable invFoCable = new InvFOCable();
		invFoCable.setName(name);
		invFoCable.setVersionId(versionId);
		invFoCable.setInnerDuct(0);
		invFoCable.setNetStatus(getDefaultManual(PointElementType.FoCable));
		invFoCable.setTypeName(type.getName());
		invFoCable.setTypeId(type.getId());

		try {
			foCableService.saveFoCable(invFoCable, versionId, true, ospPathwaysNames);
		} catch (UcmdbException e) {
			addError("ucmdb.exception.dwdmException.savingFocable", Category.UNKNOWN_CATEGORY);
		}
	}

	private String autoGenerateFoCableName(String site1, String site2, String ospName) {

		StringBuffer name = new StringBuffer();
		name.append("Fo_Cable_");
		name.append(site1);
		name.append("_");
		name.append(site2);
		name.append("_");
		name.append(ospName);

		return name.toString();
	}

	private LinkedHashSet<OspPathwayPoint> fillPoints(String intermediateSites) {
		LinkedHashSet<OspPathwayPoint> points = new LinkedHashSet<OspPathwayPoint>();

		if (intermediateSites.length() > 0)
			intermediateSites = intermediateSites.substring(1, intermediateSites.length() - 1);
		String[] coord = intermediateSites.split("\\)\\(");

		points = new LinkedHashSet<OspPathwayPoint>();
		if (coord.length > 1)
			for (int j = 0; j < coord.length; j++) {
				String coordString = coord[j];
				String[] xAndY = coordString.split(";");
				OspPathwayPoint point = new OspPathwayPoint(Double.parseDouble(xAndY[0]), Double.parseDouble(xAndY[1]));
				points.add(point);
			}

		return points;
	}

	public Collection<String> getOspPathwayTypes() {

		TreeMap<String, OspPathwayType> typeMap = new TreeMap<String, OspPathwayType>();
		Collection<OspPathwayType> ospPathwayTypes = ospPathwayTypeService.findAll();
		Iterator<OspPathwayType> typeIterator1 = ospPathwayTypes.iterator();
		while (typeIterator1.hasNext()) {
			OspPathwayType deptype = typeIterator1.next();
			if (deptype.getName() != null) {
				typeMap.put(deptype.getName(), deptype);
			}
		}
		return new ArrayList<String>(typeMap.keySet());
	}

}