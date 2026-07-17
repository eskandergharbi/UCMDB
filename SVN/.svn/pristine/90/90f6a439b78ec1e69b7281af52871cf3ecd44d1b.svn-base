package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.zone.AreaLevel;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsArea;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.service.zone.AreaLevelService;
import com.nettom.ace.ucmdb.domain.service.zone.NpsAreaService;

public class RegionsServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(RegionsServerCsvHandler.class);

	private List<NpsArea> toImpotAreas;
	private Set<String> upperNames;
	Map<String, AreaLevel> areaLevelsByUpperName;

	private AreaLevelService areaLevelService;
	private NpsAreaService npsAreaService;

	public RegionsServerCsvHandler(Attribute[] attributes, String versionId, AreaLevelService areaLevelService,
			NpsAreaService npsAreaService) {
		super(attributes, versionId);
		upperNames = new HashSet<>();
		toImpotAreas = new ArrayList<>();
		this.areaLevelService = areaLevelService;
		this.npsAreaService = npsAreaService;
	}

	@Override
	public void startDocument() {
		super.startDocument();
		try {
			areaLevelsByUpperName = AreaLevel.getAreaLevelsByUpperName(areaLevelService.findAnyMatching());
		} catch (Exception e) {
			throw new RuntimeException(
					UcmdbI18nManager.getText("ucmdb.error.while.loading.area.levels") + e.getMessage());
		}
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if (valueTab != null) {
			try {
				String name = NptUtils.trimAll(valueTab[0]);
				String abbreviation = NptUtils.trimAll(valueTab[1]);
				String level = NptUtils.trimAll(valueTab[2]);
				String parent = NptUtils.trimAll(valueTab[3]);
				boolean isOk = true;

				try {
					testRegions(name, abbreviation, level, parent);
				} catch (UcmdbException e) {
					isOk = false;
					addError(e.getMessage(), Category.INVALID_FORMAT, _lineNumber);
				}
				if (name != null && name.length() >= 255) {
					isOk = false;
					addError("ucmdb.error.general.import.max.region.name.at.line", Category.VALIDATION_FAILED,
							_lineNumber, String.valueOf(_lineNumber));
				}
				if (upperNames.contains(name.toUpperCase())) {
					isOk = false;
					addError("ucmdb.general.exception.error.saving.name.exist.at.line", Category.INVALID_FORMAT,
							_lineNumber, String.valueOf(_lineNumber));
				}

				if (level != null && !areaLevelsByUpperName.containsKey(level.toUpperCase())) {
					isOk = false;
					addError("ucmdb.general.exception.error.invalid.level.at.line", Category.INVALID_FORMAT,
							_lineNumber, level, String.valueOf(_lineNumber));
				}
				if (isOk) {
					upperNames.add(name.toUpperCase());
					NpsArea parentArea = npsAreaService.loadById(parent);
					toImpotAreas.add(new NpsArea(name, abbreviation, parent,
							areaLevelsByUpperName.get(level.toUpperCase()).getLevelNumber()));
				}
			} catch (Exception e) {
				log.error(e);
			}
		}
	}

	@Override
	public void endDocument() {
		if (toImpotAreas.size() != 0) {

			try {
				sortAreaImportRowsBylevelsDesc();
				List<Integer> areaLevelsNumbers = AreaLevel
						.getAreaLevelsNumbers(new ArrayList<>(areaLevelsByUpperName.values()));
				Collections.sort(areaLevelsNumbers);
				int highestAreaLevelNumber = areaLevelsNumbers.get(areaLevelsNumbers.size() - 1);
				Collection<NpsArea> areas = npsAreaService.findAnyMatching();
				Map<String, NpsArea> areasByUpperName = NpsArea.getAreasByUpperName(areas);
				Set<String> parentsIds = new HashSet<>();

				for (NpsArea npsArea : npsAreaService.findAnyMatching(
						QNpsArea.npsArea.parentAreaId.isNotNull().and(QNpsArea.npsArea.parentAreaId.isNotEmpty())))
					parentsIds.add(npsArea.getParentAreaId());

				NpsArea parentArea;
				NpsArea areaToAdd;
				NpsArea createdArea;
				for (NpsArea area : toImpotAreas) {
					parentArea = null;
					createdArea = null;
					if (area.getParentAreaId() != null && !area.getParentAreaId().isEmpty()) {
						if (area.getAreaLevel() == highestAreaLevelNumber) {
							addError("ucmdb.exception.import.csv.region.highestLevel", Category.INVALID_FORMAT,
									area.getParentAreaId());
						} else {
							parentArea = areasByUpperName.get(area.getParentAreaId().toUpperCase());
							if (parentArea == null) {
								addError("ucmdb.general.exception.error.invalid.parent.name", Category.INVALID_FORMAT,
										area.getParentAreaId());
							} else if (area.getAreaLevel() != (parentArea.getAreaLevel() - 1)) {
								addError("ucmdb.exception.import.csv.region.parentLevel", Category.INVALID_FORMAT,
										parentArea.getName(), area.getName());
								continue;
							}
						}
					}

					areaToAdd = areasByUpperName.get(area.getName().toUpperCase());
					if (areaToAdd == null) {
//						createdArea = createArea(area.getName(), area.getAbbreviation(),
//								parentArea != null ? parentArea.getId() : null, area.getAreaLevel(), true);
						createdArea = npsAreaService.saveArea(area, true);
						areasByUpperName.put(createdArea.getName().toUpperCase(), createdArea);
						if (createdArea.getParentAreaId() != null && !createdArea.getParentAreaId().isEmpty())
							parentsIds.add(createdArea.getParentAreaId());
						continue;
					}
					if (parentsIds.contains(areaToAdd.getId()) && (areaToAdd.getAreaLevel() != area.getAreaLevel())) {
//						buffer.append(I18nManager.getText("exception.import.csv.region.parent.update") + " "
//								+ area.getName() + "\n");
						addError("ucmdb.exception.import.csv.region.parent.update", Category.INVALID_FORMAT,
								area.getName());
						continue;
					}
					npsAreaService.saveArea(area, true);
					if (area.getParentAreaId() != null && !area.getParentAreaId().isEmpty())
						parentsIds.add(area.getParentAreaId());
				}
			} catch (Exception e) {
				log.error(e);
				throw new RuntimeException(e);
			}

		}
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private void sortAreaImportRowsBylevelsDesc() {
		Collections.sort(toImpotAreas, new Comparator<NpsArea>() {
			@Override
			public int compare(NpsArea area1, NpsArea area2) {
				if (area1 != null && area2 != null)
					return area2.getAreaLevel().compareTo(area1.getAreaLevel());
				return 0;
			}
		});
	}

	public void testRegions(String name, String abbreviation, String level, String parent) throws UcmdbException {

		String message = "";
		message += "\n";
		boolean added = true;
		Category categoryType = Category.MANDATORY_FIELD_MISSING;

		if (name == null || name.trim().isEmpty()) {
			message += UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory",
					UcmdbI18nManager.getText("npt.conf.zone.name")) + " ";
			added = false;
		}

		if (level == null || level.trim().isEmpty()) {
			message += UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory",
					UcmdbI18nManager.getText("ucmdb.conf.import.region.level")) + " ";
			added = false;
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message, NeTypes.REGION, categoryType);
			throw e;
		}
	}
}