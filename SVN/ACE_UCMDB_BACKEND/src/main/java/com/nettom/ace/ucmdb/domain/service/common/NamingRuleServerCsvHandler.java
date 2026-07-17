package com.nettom.ace.ucmdb.domain.service.common;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.NamingRuleCounterSize;
import com.nettom.ace.ucmdb.domain.model.NamingRules;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveCatalog;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveCatalog;
import com.nettom.ace.ucmdb.domain.repository.version.CategoryService;
import com.nettom.ace.ucmdb.domain.service.NamingRuleCounterSizeService;
import com.nettom.ace.ucmdb.domain.service.NamingRulesService;
import com.nettom.ace.ucmdb.domain.service.network.passiveelement.PassiveCatalogService;

public class NamingRuleServerCsvHandler extends ServerCsvHandler {

	private Map<String, NamingRules> equipmentRules;
	private Map<String, Integer> namingRuleCounterSizeMap;

	private NamingRuleCounterSizeService namingRuleCounterSizeService;
	private PassiveCatalogService passiveCatalogService;
	private CategoryService categoryService;
	private NamingRulesService namingRulesService;

	public NamingRuleServerCsvHandler(Attribute[] attributes, String versionId, CategoryService categoryService,
			PassiveCatalogService passiveCatalogService, NamingRuleCounterSizeService namingRuleCounterSizeService,
			NamingRulesService namingRulesService) {
		super(attributes, versionId);
		equipmentRules = new HashMap<String, NamingRules>();
		namingRuleCounterSizeMap = new HashMap<>();
		this.namingRuleCounterSizeService = namingRuleCounterSizeService;
		this.passiveCatalogService = passiveCatalogService;
		this.categoryService = categoryService;
		this.namingRulesService = namingRulesService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			String nodetype = valueTab[0].trim();
			String type = valueTab[1].trim();
			String rule = valueTab[2].trim();

			boolean result = true;

			if (PossibleNodeType.PASSIVENODE.equals(PossibleNodeType.valueOfType(nodetype))) {
				PassiveCatalog catalog = getPassiveCatalogByName(type);
				if (catalog == null) {
					addError("exception.nodetype.notFound", Category.UNKNOWN_CATEGORY, _lineNumber);
					result = false;
				}
			} else {
				if (!PossibleNodeType.Site.toString().equals(nodetype)) {
					Collection<NodeType> types = versionService
							.getNodeTypeBeanByType(PossibleNodeType.valueOfType(nodetype));
					NodeType nodeTypeBean = null;
					for (NodeType oType : types)
						if (oType.getName().equals(type))
							nodeTypeBean = oType;

					if (nodeTypeBean == null) {
						addError("exception.nodetype.notFound", Category.UNKNOWN_CATEGORY, _lineNumber);
						result = false;
					}
				}
			}
			if (rule.isEmpty()) {
				addError("exception.rule.notFound", Category.UNKNOWN_CATEGORY, _lineNumber);
				result = false;
			}
			if (result) {
				NamingRules namingRule = new NamingRules();
				namingRule.setNodeType(PossibleNodeType.valueOfType(nodetype));
				namingRule.setNameRule(rule);
				namingRule.setEquipmentModel(type);
				equipmentRules.put(namingRule.getKey(), namingRule);
			}
		}
	}

	@Override
	public void endDocument() {
		if (equipmentRules.size() != 0) {
			try {
				List<NamingRuleCounterSize> namingRuleCounterSizeList = namingRuleCounterSizeService.findAnyMatching();

				if (namingRuleCounterSizeList != null && !namingRuleCounterSizeList.isEmpty()) {
					for (NamingRuleCounterSize counterSizeMapping : namingRuleCounterSizeList)
						namingRuleCounterSizeMap.put(counterSizeMapping.getNodeType().toString(),
								counterSizeMapping.getCounterSize());
				}

				for (String key : equipmentRules.keySet()) {
					NamingRules namingRules = equipmentRules.get(key);
					if (namingRuleCounterSizeMap.containsKey(namingRules.getNodeType()))
						equipmentRules.get(key)
								.setCounterLength(namingRuleCounterSizeMap.get(namingRules.getNodeType()));
				}
				namingRulesService.saveNamingRules(equipmentRules);
			} catch (UcmdbException e) {
				addError(e.getMessage(), e.getCat());
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public PassiveCatalog getPassiveCatalogByName(String name) {
		List<PassiveCatalog> res = passiveCatalogService
				.findAnyMatching(QPassiveCatalog.passiveCatalog.name.equalsIgnoreCase(name));
		if (res != null && !res.isEmpty())
			for (PassiveCatalog passiveCatalog : res)
				if (categoryService.loadById(passiveCatalog.getCategory()) != null)
					if (passiveCatalog.getCategory() != null && CategoryType.CATALOG
							.equals(categoryService.loadById(passiveCatalog.getCategory()).getType()))
						return passiveCatalog;

		return null;
	}
}