package com.nettom.ace.ucmdb.utils;


import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.domain.dto.NamingRulesParmaters;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NamingRules;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.IduTypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.RouterTypeCategory;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.enums.NamingRuleCounterOrder;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveNode;
import com.nettom.ace.ucmdb.domain.model.patterns.AlphabeticalLettersSingleton;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.validation.BeanConverter;


public class NamingConventionsUtilities {
	private static Pattern pattern = Pattern.compile("((s\\(.*\\)|counter|alphaCounter|siteName|siteID|type|class|parentName|parentID|parentNeName|parentNeID|zone|region|l1region|l2region|l3region|l4region|l5region|regionAbbr|lregionAbbr|l2regionAbbr|l3regionAbbr|l4regionAbbr|l5regionAbbr|Element ID|L|Exchange)<>)*(s\\(.*\\)|counter|alphaCounter|siteName|siteID|type|class|parentName|parentID|parentNeName|parentNeID|zone|region|l1region|l2region|l3region|l4region|l5region|regionAbbr|l1regionAbbr|l2regionAbbr|l3regionAbbr|l4regionAbbr|l5regionAbbr|Element ID|Exchange)");
	private static Pattern site_Pattern = Pattern.compile("((s\\(.*\\)|counter|alphaCounter|class|zone|region|l1region|l2region|l3region|l4region|l5region|regionAbbr|l1regionAbbr|l2regionAbbr|l3regionAbbr|l4regionAbbr|l5regionAbbr|Element ID)<>)*(s\\(.*\\)|counter|alphaCounter|class|zone|region|l1region|l2region|l3region|l4region|l5region|regionAbbr|l1regionAbbr|l2regionAbbr|l3regionAbbr|l4regionAbbr|l5regionAbbr|Element ID)");
	private static Pattern freeTextPattern = Pattern.compile("s\\((.*)\\)");
	public static final String SITENAME =  "siteName";
	public static final String SITEID =  "siteID";
	public static final String TYPE = "type";
	public static final String CLASS_TYPE = "class";
	public static final String PARENT_NAME = "parentName";
	public static final String PARENT_ID = "parentID";
	public static final String PARENT_NE_NAME = "parentNeName";
	public static final String PARENT_NE_ID = "parentNeID";
	public static final String ZONE = "zone";
	public static final String REGION = "region";
	public static final String ID = "Element ID";
	public static final String COUNTER = "counter";
	public static final String ALPHA_COUNTER = "alphaCounter";
	public static final String SEPARATOR = "";
	public static final String REGION_ABBR = "regionAbbr";
	public static final String PREFIX = "L";
	public static final String DEFAULT_SEPARATOR="<>";
	public static final String EXCHANGE="Exchange";
	
	
	/**
	 * @param namingPattern
	 *            : the naming pattern entered by the user
	 * @return true if the pattern respect contains: site, zone, counter or s(some user input) seperated by <> e.g.: zone<>site<>s(test)<>counter s(8609)<>site<>counter etc.....
	 */
	public static void validateNamingRulePattern(String equipmentModel,String namingPattern) throws UcmdbException{
//		if(!namingPattern.contains(COUNTER))
//			throw new NptException(I18nManager.getText("error.namingRule.unique.counter"));
//			
		if(namingPattern == null || namingPattern.trim().isEmpty())
			throw new UcmdbException(I18nManager.getText("error.namingRule.empty.rule"));
		
		
		if(equipmentModel.equals(PossibleNodeType.Site.toString()))
		{
			
			Matcher matcher = site_Pattern.matcher(namingPattern);
			if(!matcher.matches())
				throw new UcmdbException(I18nManager.getTextParam("error.namingRule.invalid.siteRule", namingPattern));
		}
		else
		{
		Matcher matcher = pattern.matcher(namingPattern);
		if(!matcher.matches())
			throw new UcmdbException(I18nManager.getTextParam("error.namingRule.invalid.rule", namingPattern));
		}
	}
	
	/**
	 * The aim of this function is to generate a name based on the specified pattern
	 * 
	 * @param pattern
	 * @param site
	 * @param zone
	 * @param counter
	 * @return
	 * @throws Exception
	 *             if the pattern doesn't respect NEP naming pattern
	 */
	public static String generateName(String pattern, Map<String, Object> data) throws UcmdbException {
		
		StringBuffer sb = new StringBuffer();
		
		StringTokenizer st = new StringTokenizer(pattern, DEFAULT_SEPARATOR);
		while (st.hasMoreTokens())
		{
			String s = st.nextToken();
			if(s.toLowerCase().contains(REGION_ABBR.toLowerCase()))
				s= REGION_ABBR;
			else if(s.toLowerCase().contains(REGION.toLowerCase()))
				s= REGION;
			if(data.containsKey(s.toLowerCase()))
				sb.append(data.get(s.toLowerCase()));
			else
			{
				Matcher matcher = freeTextPattern.matcher(s);
				if(matcher.matches())
					sb.append(matcher.group(1));
			}
		}
		
		return sb.toString();
	}
	
	public static boolean validateName(String name,String model, String pattern, String site, String zone) throws UcmdbException {
		
		validateNamingRulePattern(model,pattern);
		
		StringBuffer namePattern = new StringBuffer("(?i)");
		
		String[] strings = pattern.split(DEFAULT_SEPARATOR);
		
		for (String s : strings)
		{
			if("site".equalsIgnoreCase(s))
				namePattern.append(site == null ? "" : site);
			else if("zone".equalsIgnoreCase(s))
				namePattern.append(zone == null ? "" : zone);
			else if("counter".equalsIgnoreCase(s))
				namePattern.append("\\d+");
			else
			{
				Matcher matcher = freeTextPattern.matcher(s);
				if(matcher.matches())
					namePattern.append(matcher.group(1));
			}
		}
		
		System.out.println(namePattern.toString());
		System.out.println(name);
		
		Pattern pattern2 = Pattern.compile(namePattern.toString());
		return pattern2.matcher(name).matches();
	}
	
	public static void main(String[] args) throws Exception {
		
		// System.out.println(generateName("s(8609)<>s(\"   \")<>zone<>s(\"   \")<>site", "Site 1", "Zone 1", 2));
		
		//System.out.println(validateName("MySite-CR7609-1gfgfg", "site<>s(-)<>s(CR7609)<>s(-)<>zone", "MySite", "MyZone"));
		
	}
	
	public static String generateNodeName(Collection<? extends NptObject<?>> instances , NamingRules oNamingRule , Map<String, Object> data,NamingRuleCounterOrder namingRuleCounterOrder) throws UcmdbException {
		
		validateNamingRulePattern(oNamingRule.getEquipmentModel(),oNamingRule.getNameRule());
		String [] prefixAndSuffixValues = getNamingRulePrefixAndSuffix(oNamingRule.getNameRule());
		String pref = generateName(prefixAndSuffixValues[0], data);
		pref += (!pref.isEmpty() ? SEPARATOR : "");
		String suffix =  generateName(prefixAndSuffixValues[1], data);
		suffix = (!suffix.isEmpty() ? SEPARATOR : "") + suffix;

		TreeSet<Integer> counters = _getCounters(instances, oNamingRule, pref, suffix);		
		int count  = _getCounter(namingRuleCounterOrder, counters);
		
		if(oNamingRule.getNameRule().contains(ALPHA_COUNTER))
			return pref  +NptUtils.generateStringFromInteger(count, AlphabeticalLettersSingleton.getInstance().getLettersByNumber()) +  suffix;
			
		else{
			Integer counterSize = oNamingRule.getCounterLength();
			if(String.valueOf(count).length()>counterSize)
				counterSize = String.valueOf(count).length();
			return  pref  +String.format("%0"+counterSize+"d",count)  +  suffix;
		}
	}

	private static int _getCounter(NamingRuleCounterOrder namingRuleCounterOrder, TreeSet<Integer> counters) {
		int count = 1 ;
		if(namingRuleCounterOrder==null || namingRuleCounterOrder.equals(NamingRuleCounterOrder.GENERATE_FROM_FIRST))
			count = NptUtils.findMissingNumber(counters);
		else if(!counters.isEmpty())
				count=counters.last()+1;
		return count;
	}

	private static TreeSet<Integer> _getCounters(Collection<? extends NptObject<?>> instances, NamingRules oNamingRule,	String pref, String suffix) {
		TreeSet<Integer> counters = new TreeSet<>();
		if(oNamingRule.getNameRule().contains(ALPHA_COUNTER)){
			TreeSet<String> alphaCounters = getAlphaCountersAssignedToElementsNode(instances, pref,suffix);
			counters = NptUtils.generateIntegersFromStrings(alphaCounters, AlphabeticalLettersSingleton.getInstance().getLettersNumbers());
		}
		else
			counters =  getCountersAssignedToElementsNode(instances, pref,suffix);
		
		return counters;
	}
//	
//	/**
//	 * get prefix and suffix for rule separated by counter
//	 * @param rule
//	 * @return String[] prefix, suffix
//	 */
	private static String[] getNamingRulePrefixAndSuffix(String rule)
	{
		String [] values = new String[] {"",""};
		String[] tokens = rule.split(COUNTER);
		if(rule.contains(ALPHA_COUNTER))
			tokens = rule.split(ALPHA_COUNTER);
		
		if(tokens.length >= 1)
			values[0] = StringUtils.removeEnd(tokens[0], DEFAULT_SEPARATOR);
		if(tokens.length >= 2)
			values[1] = StringUtils.removeStart(tokens[1], DEFAULT_SEPARATOR);
		return values;
	}
//	/**
//	 * loop all node related to node type and get all counter used for each one after
//	 * remove the prefix and suffix so the rest should be a number
//	 * @param prefix
//	 * @param suffix
//	 * @return
//	 */
	private  static TreeSet<Integer> getCountersAssignedToElementsNode(Collection<? extends NptObject<?>> instances, String prefix,String suffix)
	{
		TreeSet<Integer> counters = new TreeSet<Integer>();
		for(NptObject<?> instance: instances)
		{
			String name = null;
			String objectId=null;
			//get instance name
			if(instance instanceof Site)
				name = ((Site) instance).getObjectId();
			
			else if(instance instanceof PassiveNode){
				PassiveNode passiveNode=(PassiveNode)instance;			 
				name = passiveNode.getNptName();
				objectId=passiveNode.getNptName();
			}
				
			else if(instance instanceof TelecomNodeBean<?>){
				TelecomNodeBean<?> node=(TelecomNodeBean<?>)instance;			 
				name = node.getNptName();
				objectId=node.getObjectId();
			}
			else
				name = instance.getNptName();
			
			
			prefix=prefix.toLowerCase();
			suffix=suffix.toLowerCase();
			
			if (name!=null){
				name=name.toLowerCase();
				if(name.startsWith(prefix) && name.endsWith(suffix)) {

					//remove prefix from name
					name = StringUtils.removeStart(name, prefix);

					//remove suffix from name
					name = StringUtils.removeEnd(name, suffix);


					//check if the rest of name is numner then add to counters
					Integer counter = BeanConverter.toInteger(name);
					if(counter != null)
						counters.add(counter);
				}
			}
			if (objectId!=null){
				objectId=objectId.toLowerCase();
				if(objectId.startsWith(prefix) && objectId.endsWith(suffix)) {
					//remove prefix from name
					objectId = StringUtils.removeStart(objectId, prefix);

					//remove suffix from name
					objectId = StringUtils.removeEnd(objectId, suffix);


					//check if the rest of name is numner then add to counters
					Integer counter = BeanConverter.toInteger(objectId);
					if(counter != null)
						counters.add(counter);
				}
			}
		}
		return counters;
	}
	
	private  static TreeSet<String> getAlphaCountersAssignedToElementsNode(Collection<? extends NptObject<?>> instances, String prefix,String suffix)
	{
		TreeSet<String> counters = new TreeSet<String>();
		for(NptObject<?> instance: instances)
		{
			String name = null;
			String objectId=null;
			//get instance name
			if(instance instanceof Site)
				name = ((Site) instance).getObjectId();
			
			
			else if(instance instanceof PassiveNode){
				PassiveNode passiveNode=(PassiveNode)instance;			 
				name = passiveNode.getNptName();
				objectId=passiveNode.getNptName();
			}
				
			else if(instance instanceof TelecomNodeBean<?>){
				TelecomNodeBean<?> node=(TelecomNodeBean<?>)instance;			 
				name = node.getNptName();
				objectId=node.getObjectId();
			}
			else
				name = instance.getNptName();
			
			prefix=prefix.toLowerCase();
			suffix=suffix.toLowerCase();
			
			if (name!=null){
				name=name.toLowerCase();
				if(name.startsWith(prefix) && name.endsWith(suffix)) {

					//remove prefix from name
					name = StringUtils.removeStart(name, prefix);

					//remove suffix from name
					name = StringUtils.removeEnd(name, suffix);

					counters.add(name.charAt(0)+"");
				}
			}
			if (objectId!=null){
				objectId=objectId.toLowerCase();
				if(objectId.startsWith(prefix) && objectId.endsWith(suffix)) {
					//remove prefix from name
					objectId = StringUtils.removeStart(objectId, prefix);

					//remove suffix from name
					objectId = StringUtils.removeEnd(objectId, suffix);

					counters.add(objectId.charAt(0)+"");

				}
			}
		}
		return counters;
	}
	
	public static Map<String, Object> fillDataMap(NamingRulesParmaters namingRulesParmaters) {
		
		Map<String, Object> data = new HashMap<String, Object>();
		data.put(NamingConventionsUtilities.SITENAME.toLowerCase(), namingRulesParmaters.getSiteName());
		data.put(NamingConventionsUtilities.TYPE.toLowerCase(), namingRulesParmaters.getNodeTypeName());
		data.put(NamingConventionsUtilities.PARENT_NAME.toLowerCase(), BeanConverter.toEmptyStringValue(namingRulesParmaters.getParentName()));
		data.put(NamingConventionsUtilities.PARENT_ID.toLowerCase(), BeanConverter.toEmptyStringValue(namingRulesParmaters.getParentId()));
		data.put(NamingConventionsUtilities.PARENT_NE_NAME.toLowerCase(), BeanConverter.toEmptyStringValue(namingRulesParmaters.getParentNeName()));
		data.put(NamingConventionsUtilities.PARENT_NE_ID.toLowerCase(), BeanConverter.toEmptyStringValue(namingRulesParmaters.getParentNeId()));
		data.put(NamingConventionsUtilities.SITEID.toLowerCase(), namingRulesParmaters.getSiteId());
		
		data.put(NamingConventionsUtilities.ZONE.toLowerCase(), BeanConverter.toEmptyStringValue(namingRulesParmaters.getZoneName()));
		data.put(NamingConventionsUtilities.REGION.toLowerCase(), BeanConverter.toEmptyStringValue(namingRulesParmaters.getRegionName()));
		String classType = PossibleNodeType.PASSIVENODE.equals(namingRulesParmaters.getPossibleNodeType())?namingRulesParmaters.getCategoryTypeName():namingRulesParmaters.getPossibleNodeType().toString();
		data.put(NamingConventionsUtilities.CLASS_TYPE.toLowerCase(), classType);
		data.put(NamingConventionsUtilities.ID.toLowerCase(), BeanConverter.toEmptyStringValue(namingRulesParmaters.getElementId()));
		data.put(NamingConventionsUtilities.REGION_ABBR.toLowerCase(), BeanConverter.toEmptyStringValue(namingRulesParmaters.getRegion_abbr()));
		data.put(NamingConventionsUtilities.PREFIX.toLowerCase(), getPrefix(namingRulesParmaters));
		data.put(NamingConventionsUtilities.ALPHA_COUNTER.toLowerCase(), getPrefix(namingRulesParmaters));
		data.put(NamingConventionsUtilities.EXCHANGE.toLowerCase(), BeanConverter.toEmptyStringValue(namingRulesParmaters.getExchange()));
		return data;
	}

	private static String getPrefix(NamingRulesParmaters namingRulesParmaters) {
		if(namingRulesParmaters.getPossibleNodeType()==null)
			return "";

		switch (namingRulesParmaters.getPossibleNodeType()) {
		case BTS: {
			return "G";
		}
		case NodeB: {
			return "U";
		}
		case eNodeB: {
			return "L";
		}
		case ONT: case MDU: case BSC: case RNC: case Cabinet: case MultiTechnologyAccess:{
			return "F";
		}
		
		case Router:{
			if(namingRulesParmaters.getCategoryTypeName()!=null && namingRulesParmaters.getCategoryTypeName().equals(RouterTypeCategory.BRAS_BNG.name()))
				return "F";		

			return "R";
		}
		
		case EthernetSwitch: {
			return"R";
		}
		case WDM: {
			return "D";
		}
		
		case ADM: {
			return "S";
		}
		
		case XDSL_BOX: case XDSL_SPLITTER:{
			return "H";
		}
		
		case MSC: case MSS: case MGW: case MME: case SGW: case PGW: case MFS : case SGSN: case GGSN: case HLR: case HSS: case CGP:{
			return "C";
		}
		
		case IDU:{
			if(namingRulesParmaters.getCategoryTypeName()!=null){
				if(namingRulesParmaters.getCategoryTypeName().equals(IduTypeCategory.MW_IDU.name()))
					return "M";
				else if(namingRulesParmaters.getCategoryTypeName().equals(IduTypeCategory.VSAT_IDU.name()))
					return "V";
			
			}
			 return "M";
		}
				
		default:{
			return "";
		}
		}
	}

	public static Integer getAreaLevel(String rule) {
		if(rule==null||rule.isEmpty())
			return null;
		
		if(!rule.contains(NamingConventionsUtilities.REGION_ABBR) && !rule.contains(NamingConventionsUtilities.REGION))			
			return null;
		
		Pattern levelPattern = Pattern.compile("l(\\d)"+NamingConventionsUtilities.REGION);
		Matcher matcher = levelPattern.matcher(rule);
		if(!matcher.find())
			return 1;
		
		String level = matcher.group(1);		
		
		return Integer.parseInt(level);
	}
	
	public static String getNamingRuleRegEx(NamingRulesParmaters namingRulesParmaters,String rule){
		if(namingRulesParmaters==null||rule==null)
			return null;
		Map<String, Object> map=fillDataMap(namingRulesParmaters);
		String [] dbRuleSlipted=rule.split(DEFAULT_SEPARATOR);
		String generatedpatern="";
		
		
		if(dbRuleSlipted!=null){
			for (String key : dbRuleSlipted) {
				Pattern pattern = Pattern.compile("s\\((.*)\\)");
				Matcher matcher=pattern.matcher(key);
				if(matcher.matches()){
					generatedpatern+=matcher.group(1);
				}
				else if(key.equalsIgnoreCase(COUNTER)){
					generatedpatern+="\\d+";
				}
				else{
					String paternkey=(String)map.get(key.toLowerCase());
					if(paternkey!=null){
						generatedpatern+=paternkey;
					}
				}
			}
		}

		generatedpatern=generatedpatern.replaceAll("\\(", "\\\\(");
		generatedpatern=generatedpatern.replaceAll("\\)", "\\\\)");
		generatedpatern=generatedpatern.replaceAll("\\[", "\\\\[");
		generatedpatern=generatedpatern.replaceAll("\\]", "\\\\]");
		return generatedpatern;
		
	}
	
}
