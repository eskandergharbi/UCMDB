package com.nettom.ace.ucmdb.ui.views.container.nodesroutescontainer;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.dto.RouteExportBtsDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportCircuitDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportCircuitTrafficDto;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NODESROUTES, layout = InventoryLayout.class)
public class NodeRoutesReportContainer extends ContentContainer<Bts>{
	private static final long serialVersionUID = 1L;
	
	MultiComboBox<Node> traffics = new MultiComboBox<>("Traffics");
	Checkbox physConf = new Checkbox();
	Checkbox tributaries = new Checkbox();
	ComboBox<PossibleNodeType> type = new ComboBox<>("Node Type");
	Button export = new Button("Export");
	Div gridContainer = new Div();
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new Div());
		type.setItems(PossibleNodeType.getNodeRouteTypes());
		type.setItemLabelGenerator(PossibleNodeType::toString);
	
		
		tributaries.setLabel("with tributaries");
		
		
		physConf.setLabel("with Physical Configuration");
		
		type.addValueChangeListener(e -> {
			traffics.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().getNodeRoutesTrafficComboboxProvider(UcmdbConstantUtils.getSelectedVersionId(),e.getValue()));
			
			if (e.getValue().equals(PossibleNodeType.BTS)) {
				traffics.setItemLabelGenerator(Node::getName);
			}
			else if(e.getValue().equals(PossibleNodeType.CircuitTraffic)) {
				traffics.setItemLabelGenerator(n -> ((Circuit)n).getGroupName() != null ? ((Circuit)n).getGroupName() : n.getName());
			}	
			else
				traffics.setItemLabelGenerator(n -> ((Circuit)n).getGroupName());
		});
		
		
		export.addClickListener(e -> exportData());
		HorizontalLayout hz = new HorizontalLayout();
		hz.add(type, traffics, tributaries, physConf, export);
		add(hz, gridContainer);
		hz.setAlignItems(Alignment.END);
		gridContainer.setWidthFull();
		gridContainer.setHeightFull();
	}
	
	
	 public void exportData()
	    {
		 
		 	gridContainer.removeAll();
	    	if(type.getValue() == null)
	    		return;
	    	
	    	PossibleNodeType nodeType = type.getValue();
	    	
	    	if(traffics.getValue().size() == 0)
	    	{
//	    		JOptionPane.showMessageDialog(null, "No traffic is selected");
	    		return;
	    	}
	    	
	        int totalCount = (int) traffics.getDataProvider().fetch(new Query<>()).count();
	        int selectedCount = traffics.getValue().size();
	        
			if(totalCount == selectedCount)
			{
				if(nodeType == PossibleNodeType.BTS)
				{
					List<RouteExportBtsDto> data =  UcmdbServiceProvider.getInstance().getRouteExportService().getAllBtsExportedRouteTable(
							traffics.getDataProvider().fetch(new Query<>()).map(n->(Bts)n).collect(Collectors.toList()),
							UcmdbConstantUtils.getSelectedVersionId(), tributaries.getValue(), physConf.getValue());
				
					gridContainer.add(new NodeRoutesBtsGrid(data, tributaries.getValue(), physConf.getValue()));
				}
				
				else if(nodeType == PossibleNodeType.CircuitTraffic)
				{
					List<RouteExportCircuitTrafficDto> data =  UcmdbServiceProvider.getInstance().getRouteExportService().getAllCircuitTrafficExportedRoute(
								traffics.getDataProvider().fetch(new Query<>()).map(n->(CircuitTraffic)n).collect(Collectors.toList()),
								UcmdbConstantUtils.getSelectedVersionId(), tributaries.getValue(), physConf.getValue());
					 
					gridContainer.add(new NodeRoutesCircuitTrafficGrid(data, tributaries.getValue(), physConf.getValue()));
				}
				else
				{
					List<RouteExportCircuitDto> data =  UcmdbServiceProvider.getInstance().getRouteExportService().getAllNodeCircuitExportedRouteTable(
							traffics.getDataProvider().fetch(new Query<>()).map(n->(Circuit)n).collect(Collectors.toList()), nodeType,
							UcmdbConstantUtils.getSelectedVersionId(), tributaries.getValue(), physConf.getValue());
					
					gridContainer.add(new NodeRouteCircuitGrid(data, tributaries.getValue(), physConf.getValue()));
				}
			}else
			{
				if (traffics.getValue() == null || traffics.getValue().isEmpty())
					return;
				if(nodeType == PossibleNodeType.BTS)
				{
					List<RouteExportBtsDto> data =  UcmdbServiceProvider.getInstance().getRouteExportService().getAllBtsExportedRouteTable(
							traffics.getValue().stream().map(n->(Bts)n).collect(Collectors.toList()),
							UcmdbConstantUtils.getSelectedVersionId(), tributaries.getValue(), physConf.getValue());
				
					gridContainer.add(new NodeRoutesBtsGrid(data, tributaries.getValue(), physConf.getValue()));
				}
				else if(nodeType == PossibleNodeType.CircuitTraffic)
				{
					List<CircuitTraffic> all_circuits = traffics.getDataProvider().fetch(new Query<>()).map(n->(CircuitTraffic)n).collect(Collectors.toList());
					List<CircuitTraffic> selected_circuits = traffics.getValue().stream().map(n->(CircuitTraffic)n).collect(Collectors.toList());
					List<CircuitTraffic> final_circuits = new ArrayList<>();
					final_circuits.addAll(selected_circuits);
					Set<String> groups = selected_circuits.stream().map(c->c.getGroupName()).collect(Collectors.toSet());
					
					for (CircuitTraffic c: all_circuits) {
						if (c.getGroupLabels() != null && groups.contains(c.getGroupName())) {
							if(!final_circuits.contains(c))
								final_circuits.add(c);
						}
					}
					
					List<RouteExportCircuitTrafficDto> data =  UcmdbServiceProvider.getInstance().getRouteExportService().getAllCircuitTrafficExportedRoute(
							final_circuits,
							UcmdbConstantUtils.getSelectedVersionId(), tributaries.getValue(), physConf.getValue());
				 
					gridContainer.add(new NodeRoutesCircuitTrafficGrid(data, tributaries.getValue(), physConf.getValue()));
					
//					RouteExporter.showCircuitExportedRouteTable(selectedObjects, withTributariesChk.isSelected(), withPhysicalConfigurationChk.isSelected());
				}
				else
				{
					List<Circuit> all_circuits = traffics.getDataProvider().fetch(new Query<>()).map(n->(Circuit)n).collect(Collectors.toList());
					List<Circuit> selected_circuits = traffics.getValue().stream().map(n->(Circuit)n).collect(Collectors.toList());
					List<Circuit> final_ciruits = new ArrayList<>();
					Set<String> groups = selected_circuits.stream().map(c->c.getGroupName()).collect(Collectors.toSet());
					
					for (Circuit c: all_circuits) {
						if (c.getId()!=null && c.getGroupLabels() != null && groups.contains(c.getGroupName())) {
							final_ciruits.add(c);
						}
					}
					
					List<RouteExportCircuitDto> data =  UcmdbServiceProvider.getInstance().getRouteExportService().getAllNodeCircuitExportedRouteTable(
							final_ciruits , nodeType,
							UcmdbConstantUtils.getSelectedVersionId(), tributaries.getValue(), physConf.getValue());
					
					gridContainer.add(new NodeRouteCircuitGrid(data, tributaries.getValue(), physConf.getValue()));
//					RouteExporter.showNodeCircuitExportedRouteTable(selectedObjects, nodeType, withTributariesChk.isSelected(), withPhysicalConfigurationChk.isSelected());
				}	
			}
			
//			mainFrame.dispose();
	    }
	

	@Override
	protected boolean canActivate() {
//		return SecurityUtils.isAccessGranted(UcmdbActionConst.noderou);
		return true;
	}
}
