package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.mobinets.toolbox.ua.User;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;

public class ElementAdditionalInfoPermissionHelper {
	
	public ElementAdditionalInfoPermissionHelper(){
		
	}
	public static List<ElementAdditionalInfo> filterElementAdditionalInfo(List<ElementAdditionalInfo> allElementAddtionalInfo,User appuser) {
		if(allElementAddtionalInfo==null || appuser==null)
			return new ArrayList<>();
		List<ElementAdditionalInfo> filteredElementAddtionalInfo=new ArrayList<>();
		for (ElementAdditionalInfo elementAdditionalInfo : allElementAddtionalInfo) {
			if(!isRestrictedToView(elementAdditionalInfo.getAttribute(),appuser))
				filteredElementAddtionalInfo.add(elementAdditionalInfo);
		}
		return filteredElementAddtionalInfo ;
	}
	
	public static Set<String> filterElementAdditionalInfo(Set<String> attributes,User appuser) {
		if(attributes==null || appuser==null)
			return new HashSet<>();
		Set<String> filteredAttribute=new HashSet<String>();
		for (String attribute : attributes) {
			if(!isRestrictedToView(attribute,appuser))
				filteredAttribute.add(attribute);
		}
		return filteredAttribute ;
	}
	
	public static boolean isRestrictedToView(String attributeName,User appuser) {
		if(appuser == null || attributeName==null)
			return false;
		/*try{
			PermissionItem permissionItem = new PermissionItem(attributeName,attributeName, PermissionItemType.ELEMENTCUSTOMIZEDATTRIBUTE);
			return appuser.getPermissionCache().isRestricted(appuser.getModule(),UcmdbActionEnumConst.HIDE_ELEMENT_CUSTOMIZED_ATTRIBUTE(), permissionItem);
		}catch (Exception e) {
			LogFactory.getLog(ElementAdditionalInfoPermissionHelper.class).error("Error While Loading permissionItem "+PermissionItemType.ELEMENTCUSTOMIZEDATTRIBUTE);
			return false;
		}*/
		return true;
	}
	
	public static boolean isRestrictedToEdit(String attributeName,User appuser) {
		if(appuser == null || attributeName==null)
			return false;
		/*try{PermissionItem permissionItem = new PermissionItem(attributeName,attributeName, PermissionItemType.ELEMENTCUSTOMIZEDATTRIBUTE);
		return appuser.getPermissionCache().isRestricted(appuser.getModule(),UcmdbActionEnumConst.RESTRICT_EDIT_ELEMENT_CUSTOMIZED_ATTRIBUTE(), permissionItem);
		}catch (Exception e) {
			LogFactory.getLog(ElementAdditionalInfoPermissionHelper.class).error("Error While Loading permissionItem "+PermissionItemType.ELEMENTCUSTOMIZEDATTRIBUTE);
			return false;
		}*/
		return true;
	}
	

}
