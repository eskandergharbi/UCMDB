package com.nettom.ace.ucmdb.domain.service.zone;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.NpsNetwork;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsArea;
import com.nettom.ace.ucmdb.domain.repository.zone.NpsAreaRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.network.NpsNetworkService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NpsAreaService extends UcmdbGenericEntityService<NpsArea, String, NpsAreaRepository> {

	@Autowired
	private NpsNetworkService npsNetworkService;
	
	public NpsArea findByLevelAndName(Integer level, String name) {
		QNpsArea npsArea = QNpsArea.npsArea;
		return getJPAQueryFactory().selectFrom(npsArea)
				.where(npsArea.areaLevel.eq(level), npsArea.name.equalsIgnoreCase(name)).fetchFirst();
	}

	public NpsArea findByParentAreaId(String parentAreaId) {
		return getRepository().findByParentAreaId(parentAreaId).orElse(null);
	}
	
	public NpsArea findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}

	public NpsArea saveArea(NpsArea npsArea, boolean isCsvImport) throws UcmdbException {

		if (npsArea.getName() == null || npsArea.getName().length() == 0)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.area.name.required"));
		if (npsArea.getName().length() > 255) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.area.name.less255.characters"));
		}

		NpsArea area = null;

		if (npsArea.getId() != null) {
			area = loadById(npsArea.getId());

			if (area != null) {

				if (!isCsvImport) {
					for (NpsArea o : findAnyMatching()) {
						if (!o.getId().equals(npsArea.getId()) && (o.getName().equalsIgnoreCase(npsArea.getName())))
							throw new UcmdbException(UcmdbI18nManager.getText("exception.area.name.used"));

						if (npsArea.getAreaLevel() != null && !npsArea.getAreaLevel().equals(area.getAreaLevel())
								&& area.getId().equals(o.getParentAreaId()))
							throw new UcmdbException(
									UcmdbI18nManager.getText("exception.import.csv.region.parent.update") + " "
											+ area.getName());
					}

					if (npsArea.getParentAreaId() != null && !npsArea.getParentAreaId().isEmpty()
							&& findByParentAreaId(npsArea.getParentAreaId()) != null)
						throw new UcmdbException(UcmdbI18nManager.getText("exception.area.parent.doesnotexist"));
				}

				if (npsArea.getName().length() > 255)
					throw new UcmdbException(UcmdbI18nManager.getText("exception.area.name.less255.characters"));

				// Disconnect related zones in case the level changes form 1 to upper level
				if (area.getAreaLevel() == 1 && npsArea.getAreaLevel() != null && npsArea.getAreaLevel() > 1)
					for (NpsZone zone : UcmdbServiceProvider.getInstance().getNpsZoneService().findAnyMatching())
						if (zone.getArea() != null)
							if (zone.getArea().equals(npsArea.getId())) {
								zone.setArea(null);
								UcmdbServiceProvider.getInstance().getNpsZoneService().save(zone, "");
							}
			}
		} else {
			if (!isCsvImport) {
				for (NpsArea area_ : findAnyMatching())
					if (area_.getName().equalsIgnoreCase(npsArea.getName()))
						throw new UcmdbException(UcmdbI18nManager.getText("exception.area.name.used"));

				if (npsArea.getParentAreaId() != null && !npsArea.getParentAreaId().isEmpty()
						&& findByParentAreaId(npsArea.getParentAreaId()) != null)
					throw new UcmdbException(UcmdbI18nManager.getText("exception.area.parent.doesnotexist"));
			}

//			area.setNetworkId(getNetwork().getId());
		}

		if(area == null) {
			area = new NpsArea();
			area.setId(getIdStatic());
			NpsNetwork network = npsNetworkService.findAny();
			area.setNetworkId(network != null ? network.getId() : null);
		}
		
		NpsArea nps = findByName(npsArea.getParentAreaId());
		
		area.setName(npsArea.getName());
		area.setAbbreviation(npsArea.getAbbreviation());
		area.setParentAreaId(nps.getId());
		area.setAreaLevel(npsArea.getAreaLevel());
		save(area);

		return area;
	}

	
	public List<NpsArea> getAreaByNameContains(String name) {
		if(name != null){
			return findAnyMatching((QNpsArea.npsArea.name.containsIgnoreCase(name)));
		}
		return null;
	}
	
	public List<NpsArea> getAreasByParentIds(Set<String> parentIds) {
		return findAnyMatching(QNpsArea.npsArea.parentAreaId.in(parentIds));
	}

	public NpsArea getAreaByNameIgnoreCase(String name) {
		if(name != null){
			
			return findAnyMatching(QNpsArea.npsArea.name.equalsIgnoreCase(name))
					.stream()
					.findFirst()
					.orElse(null);
		}
		return null;
	}
	

}
