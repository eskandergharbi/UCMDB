package com.nettom.ace.ucmdb.domain.service.common;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementAttributeTypeValue;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QAttribute;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class PassiveCatalogServerCsvHandler extends ServerCsvHandler{
	
	private Map<String, com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> attributesMap = null;
	private Map<String, PassiveElementStatus> passiveElementStatusMap = null;
	private Category category;
	private InvPassiveElement invPassiveElement;
	private static String usedDateFormat = PassiveElementAttributeTypeValue.PARAM_DATE_FORMAT;
	List<com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> attributeList;
	
	private boolean importCsv;
	private static StringBuffer buffer;
	
	public PassiveCatalogServerCsvHandler(Attribute[] attributes, String versionId, Category category) {
		super(attributes, versionId);
		this.category = category;
		invPassiveElement = UcmdbServiceProvider.getInstance().getInvPassiveElementService().findPassiveElementByCategoryNameAndCategoryId(category.getName(), category.getId());
		this.buffer = new StringBuffer();
	}
	
	@Override
	public void startDocument() {
		attributeList = UcmdbServiceProvider.getInstance().getAttributeService()
                .findAnyMatching(QAttribute.attribute.category.eq(category.getId()));
		if(attributeList != null)
			attributesMap = attributeList.stream().collect(Collectors.toMap(a -> a.getName().toLowerCase(), Function.identity(), (a1, a2) -> a1, TreeMap::new));
		else
			attributesMap = new TreeMap<>();
		
		fillPassiveElementStatusMap();
	}
	
	private void fillPassiveElementStatusMap() {

		passiveElementStatusMap = new HashMap<String, PassiveElementStatus>();
		List<PassiveElementStatus> passiveElementStatus = null;
		if (invPassiveElement != null) {
			passiveElementStatus = UcmdbServiceProvider.getInstance().getPassiveElementStatusService()
					.findAll();
			for (PassiveElementStatus status : passiveElementStatus) {
				passiveElementStatusMap.put(status.getName(), status);
			}
		}
	}

}
