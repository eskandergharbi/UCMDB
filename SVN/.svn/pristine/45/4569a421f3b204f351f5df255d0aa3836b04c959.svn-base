package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.customer.data.element.ElementVlan;
import com.nettom.ace.ucmdb.domain.model.utils.VlanUtils;
import com.nettom.ace.ucmdb.domain.service.VlanService;

public class VLANServerCsvHandler extends ServerCsvHandler {
	
	private VlanService vlanService;

	public VLANServerCsvHandler(Attribute[] attributes, String versionId, VlanService vlanService) {
		super(attributes, versionId);
		this.vlanService = vlanService;
	}

	@Override
	public void line(Object object, int lineNumber) {
		String[] cols = new String[0];
		if (object instanceof ElementVlan) {
			cols = buildValues((ElementVlan) object);
		}
		line(cols, lineNumber);
	}

	protected String[] buildValues(ElementVlan element) {
		String[] cols = new String[7];

		cols[0] = strValue(element.getObjectId());
		cols[1] = strValue(element.getObjectType());
		cols[2] = strValue(element.getVlanId());
		cols[3] = strValue(element.getVlanLevel());
		cols[4] = strValue(element.getSubInterfaceIndex());
		cols[5] = strValue(element.getType());
		cols[6] = strValue(element.getMode());

		if (attribute == null || attribute.length == 0) {
			attribute = new Attribute[7];
			for (int i = 0; i < attribute.length; i++) {
				attribute[i] = new Attribute("");
				attribute[i].setCol(i);
			}
		}

		return cols;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				boolean result = true;
				StringBuffer message = new StringBuffer();

				String objectId = valueTab[0];
				String objectType = valueTab[1];
				String vlanId = valueTab[2];
				String vlanLevel = valueTab[3];
				String subInterfaceIndex = valueTab[4];
				String type = valueTab[5];
				String mode = valueTab[6];

				if (result == false)
					addError("ucmdb.exception.vlan.importerror", _lineNumber, message.toString());
				else {
					List<String> vlanRow = new ArrayList<String>();
					vlanRow.add(0, objectId);
					vlanRow.add(1, objectType);
					vlanRow.add(2, vlanId);
					vlanRow.add(3, vlanLevel);
					vlanRow.add(4, subInterfaceIndex);
					vlanRow.add(5, type);
					vlanRow.add(6, mode);
					lineList.add(vlanRow);
				}
			} catch (Exception e) {
				e.printStackTrace();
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
						String objectId = link.get(0);
						String objectType = link.get(1);
						String vlanId = link.get(2);
						String vlanLevel = link.get(3);
						String subInterfaceIndex = link.get(4);
						String type = link.get(5);
						String mode = link.get(6);

						Integer subIIndex = null;
						if (subInterfaceIndex != null && !subInterfaceIndex.isEmpty())
							subIIndex = Integer.valueOf(subInterfaceIndex);

						VlanUtils.validateVlanIdsSetTrunk(vlanId);

						for (Integer vlan : VlanUtils.getInterfacesVlans(null, vlanId)) {
							try {
								vlanService.assignVLanId(objectId, objectType, vlanLevel, subIIndex, vlan, type, mode, versionId);
							} catch (UcmdbException e) {
								addError(e.getMessage(), e.getCat());
							}
						}
					}
				}
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}

		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}
