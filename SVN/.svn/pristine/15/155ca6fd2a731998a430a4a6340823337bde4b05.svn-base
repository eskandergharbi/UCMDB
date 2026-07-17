package com.nettom.ace.ucmdb.ui.utils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jfree.util.Log;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.QueryParameters;

public class UcmdbUIUtils implements HasLogger {

	public static String getEditPath(InvOspConnection element, PossibleNodeType nodeType, String neObjectId) {
		String path = "";
		if (PossibleNodeType.MDF.equals(nodeType)) {
			return AppRouteConstant.INV_COPPER_DISTRIBUTION_PAGE_OSPCONNECTION_GENERAL;
		} else if (PossibleNodeType.ODF.equals(nodeType)) {
			return AppRouteConstant.INV_FIBER_DISTRIBUTION_PAGE_OSPCONNECTION_GENERAL;
		}
		
			path = path + "/ospconnection/general";
		return path;
	}
	public static void navigateToCreatePassiveNode(String siteObjectId) {
	    String basePath = AppRouteConstant.INV_PASSIVE_NODE;
	    String url = basePath + AppConst.GENERAL;
	    Map<String, List<String>> queryParams = new HashMap<>();
	    
	    queryParams.put(AppConst.CREATE, Arrays.asList("true"));
	    queryParams.put(AppConst.SITEID, Arrays.asList(siteObjectId));
	    
	    QueryParameters queryParameters = new QueryParameters(queryParams);
	    UcmdbUIUtils.navigate(url, queryParameters);
	}
	public static void navigateToFormPath(InvOspConnection element, PossibleNodeType nodeType, String neObjectId) {
		String path = "";
		if (PossibleNodeType.MDF.equals(nodeType)) {
			path = AppRouteConstant.INV_COPPER_DISTRIBUTION_PAGE_OSPCONNECTION_GENERAL;
		} else if (PossibleNodeType.ODF.equals(nodeType)) {
			path = AppRouteConstant.INV_FIBER_DISTRIBUTION_PAGE_OSPCONNECTION_GENERAL;
		}
		Map<String, List<String>> parameters = new HashMap<>();
		parameters.put(AppConst.ELEMENT_ID, Arrays.asList(neObjectId));
		if(element != null)
			parameters.put(AppConst.OSPCONEECTIONID, Arrays.asList(element.getId()));   
		 
		
		QueryParameters param = new QueryParameters(parameters);

		UcmdbUIUtils.navigate(path, param);
	}

	public static void navigateToEditForm(String elementId, String basePath) {
	        String url = basePath + AppConst.GENERAL;
	        Map<String, List<String>> queryParams = new HashMap<String, List<String>>();
	        queryParams.put(AppConst.ELEMENT_ID, Arrays.asList(urlEncode(elementId, AppConst.ELEMENT_ID)));
	        QueryParameters queryParameters = new QueryParameters(queryParams);
	        UcmdbUIUtils.navigate(url,queryParameters);
	}

	public static String urlDecode(String url) {
		try {
			return URLDecoder.decode(url, StandardCharsets.UTF_8.name());
		} catch (UnsupportedEncodingException e) {
			throw new RuntimeException("Failed to decode elementId: " + url, e);
 		}
	}
	
	public static String urlEncode(String paramValue, String ParamName){
		String parameterName = "parameter value";
		try {		
			if(ParamName != null)
				parameterName = ParamName;
			return URLEncoder.encode(paramValue, StandardCharsets.UTF_8.name());
		} catch (UnsupportedEncodingException e) {
			Log.error("Failed to encode [" + parameterName + "]: " + paramValue);
			e.printStackTrace();
 		}
		return null;
	}

	public static void navigateToCellEditForm(String url, String objectId, String cellName) {
		Map<String, List<String>> parameters = new HashMap<>();
		parameters.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(objectId, AppConst.ELEMENT_ID)));
		parameters.put(UcmdbConstant.CELL_NAME, Arrays.asList(UcmdbUIUtils.urlEncode(cellName, UcmdbConstant.CELL_NAME)));    
		QueryParameters param = new QueryParameters(parameters);

		UcmdbUIUtils.navigate(url , param);
		
	}	
	
	public static void navigate(String location, QueryParameters queryParameters) {
		UI.getCurrent().navigate(location, queryParameters);
    }
		
	public static void navigate(String location) {
		UI.getCurrent().navigate(location);
    }
	
	public static void navigate(Class<? extends Component> navigationTarget) {
		UI.getCurrent().navigate(navigationTarget);
    }
	
	public static void navigateParam(NavigationParam param) {
		UcmdbServices.getInstance().getUserServiceHandler().createEvent(param.getActionId());
		UI.getCurrent().navigate(param.getLocation(), param.getQueryParameters());
    }
}
