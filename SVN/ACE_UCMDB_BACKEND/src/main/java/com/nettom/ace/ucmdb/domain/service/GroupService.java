package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Group;
import com.nettom.ace.ucmdb.domain.model.QGroup;
import com.nettom.ace.ucmdb.domain.repository.GroupRepository;

@Service
public class GroupService extends UcmdbGenericEntityService<Group, String, GroupRepository> {

	public Group findByDescriptionAndVersionId(String description, String versionId) {
		return getRepository().findByDescriptionAndVersionId(description, versionId).orElse(null);
	}

	public Group saveGroup(Group group, String versionId) throws UcmdbException {
		if (group.getDescription() != null && group.getDescription().length() > 200)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.group.label.less200.characters"));

//		Group newGroup = Group.newInstance(versionId, groupLabel, color, lineWidth, lineStroke);
//		newGroup.getNptView().setId(getIdStatic());

//		if (group.getId() == null)
//			group.setId(getIdStatic());

		Group olderGrp = existingGrpLabelOrColor(group, null, versionId);

		if (olderGrp == null)
			group.setId(getIdStatic());

		save(group);

		return group;
	}

	public Group existingGrpLabelOrColor(Group newGroup, Group originalGroup, String versionId) {
		for (Group group : findAnyMatching(QGroup.group.versionId.eq(versionId))) {
			String originalGroupLabel = null;

			if (originalGroup != null)
				originalGroupLabel = originalGroup.getGroupLabel();

			if (!group.getGroupLabel().equals(originalGroupLabel))
				if ((newGroup.getGroupLabel().equals(group.getGroupLabel()))
						|| (newGroup.getGroupColor().equals(group.getGroupColor())))
					return group;
		}

		return null;
	}
}
