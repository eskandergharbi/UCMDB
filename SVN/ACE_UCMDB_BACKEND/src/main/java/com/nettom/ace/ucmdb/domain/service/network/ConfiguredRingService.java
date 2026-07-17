package com.nettom.ace.ucmdb.domain.service.network;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.ConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.network.QConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.network.QRingLink;
import com.nettom.ace.ucmdb.domain.model.network.QRingNE;
import com.nettom.ace.ucmdb.domain.model.network.RingLink;
import com.nettom.ace.ucmdb.domain.model.network.RingNE;
import com.nettom.ace.ucmdb.domain.repository.network.ConfiguredRingRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class ConfiguredRingService extends UcmdbGenericEntityService<ConfiguredRing, String, ConfiguredRingRepository> {

	@Autowired
	private RingNEService ringNEService;
	@Autowired
	private RingLinkService ringLinkService;

	public ConfiguredRing findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}

	public ConfiguredRing findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}

	public ConfiguredRing findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}

	@Transactional(readOnly = true)
	public ConfiguredRing saveConfiguredRing(ConfiguredRing configuredRing, boolean isCsvImport) throws UcmdbException {
		if (configuredRing == null)
			return null;

		testConfiguredRing(configuredRing);

		if (configuredRing.getId() != null) {
			ConfiguredRing serverRing = findByIdAndVersionId(configuredRing.getId(), configuredRing.getVersionId());

			if (serverRing == null)
				throw new UcmdbException("Configured ring : " + configuredRing.getName() + " not found.");

			for (RingNE oldRingNe : ringNEService.findAnyMatching(QRingNE.ringNE.neId.eq(serverRing.getId())))
				ringNEService.delete(oldRingNe);

			for (RingLink oldRingLink : ringLinkService
					.findAnyMatching(QRingLink.ringLink.linkId.eq(serverRing.getId())))
				ringLinkService.delete(oldRingLink);

			configuredRing.setId(serverRing.getId());
		}

		if (findByObjectIdAndVersionId(configuredRing.getObjectId(), configuredRing.getVersionId()) != null)
			throw new UcmdbException("Configured ring : " + configuredRing.getName() + " already exist");

		if (findByNameAndVersionId(configuredRing.getName(), configuredRing.getVersionId()) != null)
			throw new UcmdbException("Configured ring : " + configuredRing.getName() + " already exist");

		configuredRing.setId(getIdStatic());

		if (ringNEService.findAnyMatching(QRingNE.ringNE.neId.eq(configuredRing.getId())) != null) {
//			Set<RingNE> ringNEs = new HashSet<>();
			for (RingNE ringNE : ringNEService.findAnyMatching(QRingNE.ringNE.neId.eq(configuredRing.getId()))) {
				ringNE.setId(getIdStatic());
				ringNE.setVersionId(configuredRing.getVersionId());
//				ringNEs.add(ringNE);
			}
			if (!isCsvImport) {
//				configuredRing.setRingNEs(ringNEs);
				if (ringNEService.findAnyMatching(QRingNE.ringNE.neId.eq(configuredRing.getId())).size() > 0) {
					List<ConfiguredRing> existingConfiguredRings = new ArrayList<>(findAnyMatching(
							QConfiguredRing.configuredRing.versionId.eq(configuredRing.getVersionId())));
					String configureRingKey = getNesKey(configuredRing.getId());
					for (ConfiguredRing existingConfiguredRing : existingConfiguredRings) {
						if (configureRingKey.equals(getNesKey(existingConfiguredRing.getId())))
							throw new UcmdbException(existingConfiguredRing.getName() + " has same Ring Nes");
					}
				}
			}
		}

		if (ringLinkService.findAnyMatching(QRingLink.ringLink.linkId.eq(configuredRing.getId())) != null) {
//			Set<RingLink> ringLinks = new HashSet<>();
			for (RingLink ringLink : ringLinkService
					.findAnyMatching(QRingLink.ringLink.linkId.eq(configuredRing.getId()))) {
				ringLink.setId(getIdStatic());
				ringLink.setVersionId(configuredRing.getVersionId());
//				ringLinks.add(ringLink);
			}
//			configuredRing.setRingLinks(ringLinks);
		}

//		VersionUpdateManager.getInstance().addConfiguredRing(configuredRing.getVersionId(), configuredRing);
//		getAddPersister().addConfiguredRing(configuredRing);

		super.save(configuredRing);

		return configuredRing;
	}

	public void testConfiguredRing(ConfiguredRing configuredRing) throws UcmdbException {

		Category cat = null;
		StringBuffer message = new StringBuffer();
		boolean isValid = true;

		Consumer<Boolean> addLine = (b) -> {
			if (!b)
				message.append("\n");
		};

		if (configuredRing.getVersionId() == null) {
			addLine.accept(isValid);
			message.append("Version should be defined");
			cat = Category.LESS_CHARACTTERS;
			isValid = false;
		}

		String objectId = configuredRing.getObjectId();
		String name = configuredRing.getName();
		if (name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty()) {
			addLine.accept(isValid);
			message.append(UcmdbI18nManager.getText("exception.configuredRing.should.have.name"));
			cat = Category.MISSING_DATA;
			isValid = false;
		}

		if (name != null && name.length() > 100) {
			addLine.accept(isValid);
			message.append(UcmdbI18nManager.getTextParam("exception.configuredRing.name.less.characters", name));
			cat = Category.LESS_CHARACTTERS;
			isValid = false;
		}

		if (objectId != null && objectId.length() > 100) {
			message.append(UcmdbI18nManager.getTextParam("exception.configuredRing.id.less.characters", objectId));
			cat = Category.LESS_CHARACTTERS;
			isValid = false;
		}

		if (!isValid) {
			UcmdbException e = new UcmdbException(message.toString());
			e.setCat(cat);
			throw e;
		}
	}

	public Map<String, ConfiguredRing> ringByNekeys(Collection<ConfiguredRing> configuredRings) {
		Map<String, ConfiguredRing> result = new HashMap<String, ConfiguredRing>();
		String nekey = null;
		for (ConfiguredRing configuredRing : configuredRings) {
			nekey = getNesKey(configuredRing.getId());
			if (nekey != null)
				result.put(nekey, configuredRing);
		}
		return result;
	}

	public String getNesKey(String configuredRingId) {
		if (ringNEService.findAnyMatching(QRingNE.ringNE.neId.eq(configuredRingId)) == null)
			return null;

		String result = "";
		ArrayList<String> nesList = new ArrayList<>();

		for (RingNE ringNE : ringNEService.findAnyMatching(QRingNE.ringNE.neId.eq(configuredRingId)))
			if (ringNE.getNeId() != null)
				nesList.add(ringNE.getNeId());

		Collections.sort(nesList);

		for (int i = 0; i < nesList.size(); i++) {
			if (i != 0)
				result += "-";
			result += nesList.get(i);
		}

		return result;
	}
}