package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.repository.view.InvLogicalInterfaceRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvLogicalInterfaceService
		extends UcmdbGenericEntityService<InvLogicalInterface, String, InvLogicalInterfaceRepository> {

	public InvLogicalInterface findById(String id) {
		return getRepository().findById(id).orElse(null);
	}

	public void validateName(String id, String name, String versionId) throws UcmdbException {
		if (name == null || name.length() < 1 || "".equals(name.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.validator"));

		if (name.length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.less.characters"));

		if (nameExist(id, name.replaceAll("^ +| +$|( )+", "$1"), versionId))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.exist"));
	}

	public boolean nameExist(String id, String name, String versionId) {
		Optional<InvLogicalInterface> e = findByNameAndVersionId(name, versionId);
		if (e.isPresent())
			return !e.get().getId().equals(id);

		return false;
	}

	public Optional<InvLogicalInterface> findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNodeNameAndVersionId(name, versionId);
	}

	public boolean validateVLanId(String vlanId) {
		if (vlanId == null || vlanId.isEmpty())
			return true;
		try {
			if (vlanId.contains(",")) {
				String[] vlanIds = vlanId.split(",");
				for (int i = 0; i < vlanIds.length; i++) {
					String vlan = vlanIds[i].trim();
					if (vlan != null && !vlan.isEmpty())
						validateVlanIdRange(vlan);
				}
			} else
				validateVlanIdRange(vlanId);
		} catch (Exception e) {
			return false;
		}

		return true;
	}

	private boolean validateVlanIdRange(String vlanIdsTrunk) {
		if (vlanIdsTrunk.contains("-")) {
			String[] vlanTab = vlanIdsTrunk.split("-");
			if (vlanTab.length > 1) {
				Integer.valueOf(vlanTab[0]);
				Integer.valueOf(vlanTab[1]);
			} else
				Integer.parseInt(vlanIdsTrunk);
		} else
			Integer.parseInt(vlanIdsTrunk);

		return true;
	}

	@Override
	@Transactional
	public InvLogicalInterface save(InvLogicalInterface entity) {
		try {
			try {
				UcmdbServiceProvider.getInstance().getLogicalInterfaceService().saveDeviceManagement(entity);
			} catch (UcmdbWarning e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
		return entity;
	}

	@Transactional
	public void deletelogicalInterface(InvLogicalInterface entity) {
		UcmdbServiceProvider.getInstance().getLogicalInterfaceService().deletelogicalInterface(entity);
	}
}