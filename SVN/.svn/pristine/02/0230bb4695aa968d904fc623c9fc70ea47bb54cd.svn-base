package com.nettom.ace.ucmdb.domain.service;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.SystemTimeoutUnit;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.zone.AreaLevel;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;
import com.nettom.ace.ucmdb.domain.model.preferences.QNepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.repository.version.NepGeneralPreferencesRepository;
import com.nettom.ace.ucmdb.domain.validation.BeanValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NepGeneralPreferencesService
		extends UcmdbGenericEntityService<NepGeneralPreferences, String, NepGeneralPreferencesRepository> {

	@Value("${nep.googlemap.center-latitude}")
	private String defaultLatitude;

	@Value("${nep.googlemap.center-longitude}")
	private String defaultLongitude;

	public String getZoneLabelFromPreferences() {
		String zoneLbl = "Zone";
		NepGeneralPreferences nepGeneralPreferences = getRepository()
				.findByPreferencesType(PreferencesType.zoneEntityLabel);
		if (nepGeneralPreferences != null && nepGeneralPreferences.getPreferencesValue() != null)
			zoneLbl = nepGeneralPreferences.getPreferencesValue();
		return zoneLbl;
	}

	public NepGeneralPreferences findByPreferencesType(PreferencesType preferencesType) {
		return getRepository().findByPreferencesType(preferencesType);
	}

	public Double getDefaultLatitude() {
		return Double.parseDouble(defaultLatitude);
	}

	public Double getDefaultLongitude() {
		return Double.parseDouble(defaultLongitude);
	}

	public boolean getOnePluOneCompatibilityPreferences() {
		return countAnyMatching(
				QNepGeneralPreferences.nepGeneralPreferences.preferencesType.eq(PreferencesType.OnePluOneCompatibility)
						.and(QNepGeneralPreferences.nepGeneralPreferences.preferencesValue.eq("true"))) > 0;
	}

	public List<NepGeneralPreferences> getMwConfigurationsSettings() {
		List<NepGeneralPreferences> retVal = new ArrayList<NepGeneralPreferences>();
		for (NepGeneralPreferences preferences : findAll()) {
			if (preferences.getPreferencesType().isMwConfiguration()) {
				retVal.add(preferences);
			}
		}
		return retVal;
	}

	public void saveNepGeneralPreferences(List<NepGeneralPreferences> nepGeneralPreferences) throws UcmdbException {
		StringBuffer errorMsg = new StringBuffer();
		for (NepGeneralPreferences preference : nepGeneralPreferences) {
			if (preference.getPreferencesType() == null) {
				errorMsg.append(UcmdbI18nManager.getText("exception.preferences.type.could.not.be.null"));
				continue;
			}
			if (preference.getPreferencesValue() == null) {
				errorMsg.append(UcmdbI18nManager.getText("exception.preferences.value.could.not.be.null"));
				continue;
			}

			save(preference);
		}
	}

	public void prepareTimeout() {
		NepGeneralPreferences timeoutpref = findByPreferencesType(PreferencesType.SystemTimeout);
		NepGeneralPreferences timeoutprefUnit = findByPreferencesType(PreferencesType.SystemTimeoutUnit);

		if (timeoutpref != null && timeoutpref.getPreferencesValue() != null) {
			try {
				long timeoutDur = Long.parseLong(timeoutpref.getPreferencesValue());
				SystemTimeoutUnit timeoutUnit = SystemTimeoutUnit.valueOf(timeoutprefUnit.getPreferencesValue());
				long timeoutDuration = timeoutDur;

				if (timeoutUnit == SystemTimeoutUnit.Hour)
					timeoutDuration *= 60 * 60 * 1000;
				else
					timeoutDuration *= 60 * 1000;

//				sessionTimeOutThread = new SessionTimeOutThread(timeoutDuration);
			} catch (Exception e) {
			}
		}
	}

	public void autoAssignDefaultZoneToSites() throws UcmdbException {
		NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService().getDefaultZone();
		boolean mandatory = false;
		NepGeneralPreferences pref = findByPreferencesType(PreferencesType.setZoneMandatoryToSite);

		if (pref != null)
			mandatory = BeanValidation.toBoolean(pref.getPreferencesValue());

		if (zone != null && mandatory) {
			for (Version version : versionService.findAnyMatching()) {
//				VersionService versionService = NepServices.getVersionService();
				String versionId = version.getID_NPT();
				List<String> siteIds = new ArrayList<String>();

				for (Site site : versionService.getSites(versionId))
					if (site.getZone() == null)
						siteIds.add(site.getID_NPT());

				addSitesToZone(siteIds, zone.getID_NPT(), version.getID_NPT());
			}
		}
	}

	public void addSitesToZone(List<String> sitesIds, String zoneId, String versionId) {

		NpsZone zone = zoneId != null ? UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(zoneId) : null;

		for (String siteId : sitesIds) {
			Site site = UcmdbServiceProvider.getInstance().getSiteService().findByIdAndVersionId(siteId, versionId);
			if (site != null)
				site.setZone(zone.getId());
		}
	}

	public void updateAreaLevels(List<AreaLevel> areaLevels) throws UcmdbException {
		try {
			_validateAreaLevels(areaLevels);

			for (AreaLevel areaLevel : areaLevels)
				UcmdbServiceProvider.getInstance().getAreaLevelService().save(areaLevel);

		} catch (Exception e) {
			throw new UcmdbException("Error while saving AreaLevels " + e.getMessage());
		}
	}

	protected void _validateAreaLevels(List<AreaLevel> areaLevels) throws UcmdbException {

		if (areaLevels == null || areaLevels.isEmpty())
			throw new UcmdbException("Area levels cannot be not or empty");

		Set<String> names = new HashSet<String>();
		Set<Integer> levels = new HashSet<Integer>();

		Date changeDate = new Date();

		for (AreaLevel areaLevel : areaLevels) {
			if (areaLevel.getName() == null || areaLevel.getName().isEmpty())
				throw new UcmdbException("Name cannot by null or empty");

			if (areaLevel.getId() == null || areaLevel.getId().isEmpty())
				throw new UcmdbException("Id cannot by null or empty for area level " + areaLevel.getName());

			if (areaLevel.getLevelNumber() == null || areaLevel.getLevelNumber() < 0)
				throw new UcmdbException("Level cannot by null or negative for area level " + areaLevel.getName());

			if (names.contains(areaLevel.getName()))
				throw new UcmdbException("Two areas cannot have same name " + areaLevel.getName());

			if (levels.contains(areaLevel.getLevelNumber()))
				throw new UcmdbException("Two areas cannot have same level " + areaLevel.getLevelNumber());

			areaLevel.setChangedate(changeDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());

			names.add(areaLevel.getName());
			levels.add(areaLevel.getLevelNumber());
		}
	}
	
	public String getCountry() {
	    QNepGeneralPreferences pref = QNepGeneralPreferences.nepGeneralPreferences;

	    Collection<NepGeneralPreferences> prefs =findAnyMatching(
	        pref.preferencesType.eq(PreferencesType.country)
	    );

	    return prefs == null ? "Country" :
	        prefs.stream()
	             .map(NepGeneralPreferences::getPreferencesValue)
	             .filter(val -> val != null && !val.isEmpty())
	             .findFirst()
	             .orElse("Country");
	}


}
