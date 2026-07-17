package com.nettom.ace.ucmdb.domain.service.common;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.Group;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.service.GroupService;

public class GroupServerCsvHandler extends ServerCsvHandler {

	private GroupService groupService;

	public GroupServerCsvHandler(Attribute[] attribute, String versionId, GroupService groupService) {
		super(attribute, versionId);

		this.groupService = groupService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String name = valueTab[0];
				String color = valueTab[1];
				String lineWidth = valueTab[2];
				String lineStroke = valueTab[3];

				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;

				if (groupService.findByDescriptionAndVersionId(name, versionId) == null)
					try {
						testGroup(name, color);
					} catch (UcmdbException e) {
						isOk = false;
						message.append(e.getMessage());
						addError(e.getMessage(), NeTypes.GROUP, e.getCat());
					}

				result = isOk && test(name, color, message);

				if (!result && isOk)
					addError("ucmdb.error.handler.group.exist", Category.NE_AlREADY_EXIST, _lineNumber, name);

				if (result == true) {
					List<String> group = new ArrayList<String>();
					group.add(0, name);
					group.add(1, color);
					group.add(2, lineWidth);
					group.add(3, lineStroke);
					lineList.add(group);
				}
			} catch (Exception e) {
				getLogger().error(e.toString());
			}
		}
	}

	@Override
	public void endDocument() {
		if (lineList.size() != 0) {
			try {
				for (int i = 0; i < lineList.size(); i++) {
					List<String> link = lineList.get(i);
					if (link != null) {
						Group group = groupService.findByDescriptionAndVersionId(link.get(0), versionId);

						try {
							String name = "";
							String generatedId = "";
							String groupColor = link.get(1);
							Color color;
							try {
								String[] colors = groupColor.split("_");
								color = new Color(Integer.valueOf(colors[0]), Integer.valueOf(colors[1]),
										Integer.valueOf(colors[2]));
							} catch (Exception e) {
								addError("ucmdb.error.handler.group.color", Category.MISSING_DATA, link.get(0));
								continue;
							}

							Group savedObject;

							if(group == null)
								group = new Group();
							
							group.setDescription(link.get(0));
							group.setColor(Group.toStringFromColor(color));
							group.setVersionId(versionId);
							group.setLineStroke(Integer.valueOf(link.get(3)));
							group.setLineWidth(Integer.valueOf(link.get(2)));

//							if (group == null)
							savedObject = groupService.saveGroup(group, versionId);
//							else
//								savedObject = editNetworkService.updateGroup(link.get(0), link.get(0), color,
//										Integer.valueOf(link.get(2)), Integer.valueOf(link.get(3)), versionId);

							if (savedObject != null) {
								generatedId = savedObject.getID_NPT();
								name = savedObject.getName();
							}
						} catch (UcmdbException e) {
							addError(e.getMessage(), NeTypes.GROUP, e.getCat());
						}
					}
				}

				trafficManager.processAfterDimension(result, versionId);
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void testGroup(String name, String color) throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getText("exception.group.missing.data");
		boolean added = true;
		if (name == null || name.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}

		if (name != null && name.length() > 100) {
			message = UcmdbI18nManager.getText("exception.group.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (color == null || color.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("exception.group.fillColor");
			cat = Category.MISSING_DATA;
			added = false;
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
	}
}