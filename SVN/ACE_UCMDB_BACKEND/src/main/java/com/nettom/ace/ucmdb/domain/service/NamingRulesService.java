
package com.nettom.ace.ucmdb.domain.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NamingRules;
import com.nettom.ace.ucmdb.domain.model.QNamingRules;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.repository.NamingRulesRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NamingRulesService extends UcmdbGenericEntityService<NamingRules, String, NamingRulesRepository> {

	private static Pattern pattern = Pattern.compile(
			"((s\\(.*\\)|counter|alphaCounter|siteName|siteID|type|class|parentName|parentID|parentNeName|parentNeID|zone|region|l1region|l2region|l3region|l4region|l5region|regionAbbr|lregionAbbr|l2regionAbbr|l3regionAbbr|l4regionAbbr|l5regionAbbr|Element ID|L|Exchange)<>)*(s\\(.*\\)|counter|alphaCounter|siteName|siteID|type|class|parentName|parentID|parentNeName|parentNeID|zone|region|l1region|l2region|l3region|l4region|l5region|regionAbbr|l1regionAbbr|l2regionAbbr|l3regionAbbr|l4regionAbbr|l5regionAbbr|Element ID|Exchange)");
	private static Pattern site_Pattern = Pattern.compile(
			"((s\\(.*\\)|counter|alphaCounter|class|zone|region|l1region|l2region|l3region|l4region|l5region|regionAbbr|l1regionAbbr|l2regionAbbr|l3regionAbbr|l4regionAbbr|l5regionAbbr|Element ID)<>)*(s\\(.*\\)|counter|alphaCounter|class|zone|region|l1region|l2region|l3region|l4region|l5region|regionAbbr|l1regionAbbr|l2regionAbbr|l3regionAbbr|l4regionAbbr|l5regionAbbr|Element ID)");

	public void saveNamingRules(Map<String, NamingRules> equipmentNamingRule) throws UcmdbException {
		Map<String, String> equipmentErrors = new HashMap<String, String>();
		Map<String, NamingRules> mappingNamingRules = new HashMap<String, NamingRules>();

		Collection<NamingRules> namingRules = findAnyMatching();

		// Grouping server naming rules by equipment model
		if (namingRules != null)
			for (NamingRules namingRule : namingRules)
				mappingNamingRules.put(namingRule.getKey(), namingRule);

		for (String key : equipmentNamingRule.keySet()) {
			String rule = equipmentNamingRule.get(key).getNameRule();
			try {
				validateNamingRulePattern(equipmentNamingRule.get(key).getEquipmentModel(), rule);
			} catch (UcmdbException e) {
				equipmentErrors.put(key, e.getMessage());
				continue;
			}

			NamingRules namingRule = mappingNamingRules.get(key);
			if (namingRule != null) {
				// Edit
				namingRule.setNameRule(rule);
				namingRule.setCounterLength(equipmentNamingRule.get(key).getCounterLength());
			} else {
				// Add
				namingRule = new NamingRules(getIdStatic());
				NamingRules imported = equipmentNamingRule.get(key);
				namingRule.setNameRule(rule);
				namingRule.setNodeType(imported.getNodeType());
				namingRule.setEquipmentModel(imported.getEquipmentModel());
				namingRule.setCounterLength(equipmentNamingRule.get(key).getCounterLength());
			}

			save(namingRule);
		}
		if (!equipmentErrors.isEmpty()) {
			StringBuffer buffer = new StringBuffer();

			for (String equip : equipmentErrors.keySet())
				buffer.append(equip + " : " + equipmentErrors.get(equip) + "\n");
		}
	}

	public static void validateNamingRulePattern(String equipmentModel, String namingPattern) throws UcmdbException {
		if (namingPattern == null || namingPattern.trim().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("error.namingRule.empty.rule"));

		if (equipmentModel.equals(PossibleNodeType.Site.toString())) {

			Matcher matcher = site_Pattern.matcher(namingPattern);
			if (!matcher.matches())
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("error.namingRule.invalid.siteRule", namingPattern));
		} else {
			Matcher matcher = pattern.matcher(namingPattern);
			if (!matcher.matches())
				throw new UcmdbException(UcmdbI18nManager.getTextParam("error.namingRule.invalid.rule", namingPattern));
		}
	}
	
	public NamingRules getNamingRuleByModel(String model,PossibleNodeType nodeType)
	{
		return findAnyMatching(
		        QNamingRules.namingRules.equipmentModel.eq(model)
		        .and(QNamingRules.namingRules.nodeType.eq(nodeType)))
				.stream()
				.findFirst()
				.orElse(null);
		
	}
}