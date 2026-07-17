package com.nettom.ace.ucmdb.domain.service.zone;

import org.springframework.stereotype.Service;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.zone.AreaLevel;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QAreaLevel;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsArea;
import com.nettom.ace.ucmdb.domain.repository.zone.AreaLevelRepository;
import com.nettom.ace.ucmdb.domain.service.FollowedEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;


@Service
public class AreaLevelService extends FollowedEntityService<AreaLevel, String, AreaLevelRepository> {
	
	
	
	public NpsArea getAreaByLevel(Integer level, NpsZone zone) throws UcmdbException {
		if (level == null || level <= 0 || zone == null || zone.getArea() == null)
			return null;	try {
			NpsArea currentArea = UcmdbServiceProvider.getInstance()
				.getNpsAreaService()
				.findAnyMatching(QNpsArea.npsArea.id.eq(zone.getArea()))
				.stream()
				.findFirst()
				.orElse(null);

			if (currentArea == null)
				return null;

			for (int i = 1; i < level; i++) {
				String parentAreaId = currentArea.getParentAreaId();
				if (parentAreaId == null)
					return null;

				currentArea = UcmdbServiceProvider.getInstance()
					.getNpsAreaService()
					.findAnyMatching(QNpsArea.npsArea.id.eq(parentAreaId))
					.stream()
					.findFirst()
					.orElse(null);

				if (currentArea == null)
					return null;
			}

			return currentArea;

		} catch (Exception e) {
			throw new UcmdbException("Error while getting area by level: " + e.getMessage(), e);
		}
	}


	public AreaLevel getAreaLevelByLevelNumber(Integer levelNumber) throws UcmdbException {
		if(levelNumber==null)
			throw new UcmdbException(I18nManager.getTextParam("general.exception.missing.input", "Area Level number"));
		try{
			return	findAnyMatching(QAreaLevel.areaLevel.levelNumber.eq(levelNumber))
					.stream()
					.findFirst()
					.orElse(null);
		}catch (Exception e) {
			throw new UcmdbException("Error while getting area level by level Number "+e.getMessage());
		}
	}
	
}
