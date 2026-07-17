package com.nettom.ace.ucmdb.ui.views.container.nodesroutescontainer;

import java.util.List;

import com.nettom.ace.ucmdb.domain.dto.MfsRouteExportDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportBtsDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportCircuitDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportCircuitTrafficDto;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TRLINKROUTES, layout = InventoryLayout.class)
public class TrLinkRoutesReportContainer extends ContentContainer<Bts>{

	private static final long serialVersionUID = 1L;
	
	
	Checkbox physConf = new Checkbox("With Physical Configuration");
	Checkbox tributaries = new Checkbox("With Tributaries");
	ComboBox<InvTransmissionLink> trLinks = new ComboBox<InvTransmissionLink>();
	Button btngenerate = new Button("generate");
	Div gridContainer = null;
	Tabs gridTab = null;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new Div());
		trLinks.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchTransmissionLinks(UcmdbConstantUtils.getSelectedVersionId()));
		trLinks.setItemLabelGenerator(item -> item.getObjectId());
		
		btngenerate.addClickListener(e-> {
			boolean withTributaries = tributaries.getValue();
			boolean withConfiguration = physConf.getValue();
			
			List<DimNode> nodes = (List<DimNode>) UcmdbServiceProvider.getInstance().getTrafficManager().getTrafficNodesPassByTransmissionLink(trLinks.getValue().getId(), UcmdbConstantUtils.getSelectedVersionId());
			
			List<RouteExportBtsDto> btsdto =  UcmdbServiceProvider.getInstance().getRouteExportService().getBtsExportedRouteByTrLink(nodes, UcmdbConstantUtils.getSelectedVersionId(), withTributaries, withConfiguration);
			List<MfsRouteExportDto> mfsdto =  UcmdbServiceProvider.getInstance().getRouteExportService().getMfsExportedRouteByTrLink(nodes, UcmdbConstantUtils.getSelectedVersionId(), withTributaries, withConfiguration);
			List<RouteExportCircuitTrafficDto> ctdto = UcmdbServiceProvider.getInstance().getRouteExportService().getCircuitExportedRouteByTrLink(nodes, UcmdbConstantUtils.getSelectedVersionId(), withTributaries, withConfiguration);
			List<RouteExportCircuitDto> cdto = UcmdbServiceProvider.getInstance().getRouteExportService().getNodeCircuitExportedRouteByTrLink(nodes, UcmdbConstantUtils.getSelectedVersionId(), withTributaries, withConfiguration);
			
			Tab btsTab = new Tab("Bts");
			Tab mfsTab = new Tab("Mfs");
			Tab ctTab = new Tab("Circuit Traffic");
			Tab cTab = new Tab("Circuit");
			
			NodeRoutesBtsGrid btsgrid = null;
			NodeRoutesCircuitTrafficGrid ctgrid= null;
			NodeRouteCircuitGrid cgrid= null;
			NodeRouteMfsGrid mfsgrid = null;
		
			boolean visible = true;	
			
			if(gridTab == null) {
				gridTab = new Tabs();
				add(gridTab);
			} else {
				gridTab.removeAll();
			}
			
			if (gridContainer == null)
			{
				gridContainer = new Div();
				add(gridContainer);
				gridContainer.setHeightFull();
				gridContainer.setWidthFull();
			} else {
				gridContainer.removeAll();
			}
			
			if (!btsdto.isEmpty()) {
				
				btsgrid = new NodeRoutesBtsGrid(btsdto, withTributaries, withConfiguration);	
				btsgrid.setVisible(false);
				gridContainer.add(btsgrid);
				gridTab.add(btsTab);
				if(visible) {
					btsgrid.setVisible(true);
					visible = false;
				}
			}
			
			if (!mfsdto.isEmpty()) {
				mfsgrid = new NodeRouteMfsGrid(mfsdto, withTributaries, withConfiguration);
				
				mfsgrid.setVisible(false);
				gridContainer.add(mfsgrid);
				gridTab.add(mfsTab);
				if(visible) {
					mfsgrid.setVisible(true);
					visible = false;
				}
			}
			
			if (!ctdto.isEmpty()) {
				ctgrid = new NodeRoutesCircuitTrafficGrid(ctdto, withTributaries, withConfiguration);
				ctgrid.setVisible(false);
				gridContainer.add(ctgrid);
				if(visible) {
					ctgrid.setVisible(true);
					visible = false;
				}
				gridTab.add(ctTab);
			}
			
			if (!cdto.isEmpty()) {
				cgrid = new NodeRouteCircuitGrid(cdto, withTributaries, withConfiguration);
				cgrid.setVisible(false);
				gridContainer.add(cgrid);
				if(visible) {
					cgrid.setVisible(true);
					visible = false;
				}
				gridTab.add(cTab);
			}
			
			NodeRoutesBtsGrid btsgrid2 = btsgrid;
			NodeRoutesCircuitTrafficGrid ctgrid2= ctgrid;
			NodeRouteCircuitGrid cgrid2= cgrid;
			NodeRouteMfsGrid mfsgrid2 = mfsgrid;
			
			gridTab.addSelectedChangeListener(t -> {
				
				Tab selectedTab = t.getSelectedTab();
				
				if (btsgrid2 != null) btsgrid2.setVisible(btsTab == selectedTab);
				if (mfsgrid2 != null) mfsgrid2.setVisible(mfsTab == selectedTab);
				if (ctgrid2 != null) ctgrid2.setVisible(ctTab == selectedTab);
				if (cgrid2 != null) cgrid2.setVisible(cTab == selectedTab);
			});
			
			
		});
		
		
		add(new HorizontalLayout(trLinks, physConf, tributaries, btngenerate));
	}
}
