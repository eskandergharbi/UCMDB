package com.nettom.ace.ucmdb.ui.page;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.service.view.InvTransmissionLinkService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.internallinks.InvInternalLinkEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.internallinks.InvInternalLinkViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvInternalLinkPage extends InvTransmissionLinkPage {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvInternalLinkPage(InvTransmissionLinkService invTransmissionLinkService, GMapOverlay googleMapOverlay) {
		super(invTransmissionLinkService, googleMapOverlay);
		reportTab=openTab("Internal Links", InvInternalLinkViewContainer.class,false,null, UcmdbActionConst.INTERNAL_LINK_SHOW_REPORT);
 	}
 
	@Override
	protected String getReportTabTitle() {
 		return "Internal Links";
	}
 
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
 		super.beforeEnter(event);
 		Map<String, List<String>> queryParameters = event.getLocation().getQueryParameters().getParameters();
	      
        Optional<String > elementId = queryParameters.getOrDefault(AppConst.ELEMENT_ID, Collections.emptyList())
                                      .stream()
                                      .findFirst();
 		if(elementId.isPresent())
 		{
 			String decodedElementId = UcmdbUIUtils.urlDecode(elementId.get());
 			if(editTab==null || !mapTabToLink.containsKey(tabs.indexOf(editTab)))
 	 			editTab=openTab("Edit Internal Link"+" :"+ decodedElementId, InvInternalLinkEditContainer.class, true, decodedElementId, UcmdbActionConst.EDIT_INTERNAL_LINK);
 		
 		}
 		else {
 		List<String> createParam = queryParameters.get(AppConst.CREATE);
 		if(createParam!=null  && createParam.size()>0 && Boolean.parseBoolean(createParam.get(0)) )
 		{
 			if(Boolean.parseBoolean(createParam.get(0))==true) {
 				editTab=openTab("New Internal Link", InvInternalLinkEditContainer.class, true,null, UcmdbActionConst.CREATE_INTERNAL_LINK);
 			}
 		}
 		}
	}
}
