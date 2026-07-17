package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.ui.common.AbstractDetailsComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.explorer.views.OspfRoutingProtocolView;
import com.nettom.ace.ucmdb.ui.explorer.views.StaticRoutingProtocolView;
import com.nettom.ace.ucmdb.ui.explorer.views.ValidRoutingTableView;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.Tabs.Orientation;
import com.vaadin.flow.data.binder.Binder;

public class MtaRoutingForm extends AbstractDetailsComponent{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7619823309443899451L;
	private static final String VALID_ROUTING_TABLE = getTranslation("ucmdb.view.mta.edit.valid-routing-table");
	private static final String STATIC_ROUTING_PROTOCOL_TABLE = getTranslation("ucmdb.view.mta.edit.static-routing-table");
	private static final String OSPF_ROUTING = getTranslation("ucmdb.view.mta.edit.ospf-routing-table");
	private static final String ISIS_ROUTING = getTranslation("ucmdb.view.mta.edit.isis-routing-table");
	
	private InvMultiTechnologyAccess editedElement;
	private Binder<InvMultiTechnologyAccess> invElementBinder;
	
	public MtaRoutingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super();
		loadElement(elementObjectId);
		setWidthFull();
		VerticalLayout routingTable = buildRoutingTbale();
		add(routingTable);
	}

	
	protected VerticalLayout buildRoutingTbale() {
		VerticalLayout routing = new VerticalLayout();
		VerticalLayout routingContent = new VerticalLayout();
		routing.setSpacing(false);
		routing.setWidthFull();
		routingContent.setWidthFull();
		routingContent.setMargin(false);
		routing.setPadding(false);
		Tabs routingTabs = new Tabs();

		Tab validRoutingTab = new Tab(VALID_ROUTING_TABLE);
		Tab staticRoutingProtocolTab = new Tab(STATIC_ROUTING_PROTOCOL_TABLE);
		Tab ospfRoutingTab = new Tab(OSPF_ROUTING);
		Tab isisRoutingTab = new Tab(ISIS_ROUTING);
		routingTabs.setOrientation(Orientation.HORIZONTAL);
		routingContent.add(buildValidRoutingComponent(editedElement));
		routingTabs.addSelectedChangeListener(event -> {
			if (event.getSelectedTab().equals(validRoutingTab)) {
				routingContent.removeAll();
				routingContent.add(buildValidRoutingComponent(editedElement));
			}else if (event.getSelectedTab().equals(staticRoutingProtocolTab)) {
				routingContent.removeAll();
				routingContent.add(buildStaticRoutingProtocolComponent(editedElement));
			}else if(event.getSelectedTab().equals(ospfRoutingTab)) {
				routingContent.removeAll();
				routingContent.add(buildOspfRoutingComponent(editedElement));
			}else if(event.getSelectedTab().equals(isisRoutingTab)) {
				routingContent.removeAll();
				routingContent.add(buildIsisRoutingComponent(editedElement));
			}
		});
		routingTabs.add(validRoutingTab,staticRoutingProtocolTab,ospfRoutingTab,isisRoutingTab);
		routing.add(routingTabs, routingContent);

		return routing;
	}
	
	private Component buildStaticRoutingProtocolComponent(InvMultiTechnologyAccess multiTechnologyAccess) {
		this.editedElement = multiTechnologyAccess;
		StaticRoutingProtocolView staticRoutingProtocolView = new StaticRoutingProtocolView(
				UcmdbServices.getInstance().getInvStaticRoutingProtocolService(), this.editedElement);
		return staticRoutingProtocolView;
	}

	private Component buildOspfRoutingComponent(InvMultiTechnologyAccess multiTechnologyAccess) {
		this.editedElement = multiTechnologyAccess;
		List<OspfRoutingProtocol> lst = UcmdbServiceProvider.getInstance().getOspfRoutingProtocolService()
				.findByNodeIdAndVersionId(editedElement.getId(), editedElement.getVersionId());
		return new OspfRoutingProtocolView(UcmdbServiceProvider.getInstance().getOspfRoutingProtocolService(), editedElement.getId());
	}
	
	private Component buildIsisRoutingComponent(InvMultiTechnologyAccess multiTechnologyAccess) {
		InvNetworkElement invNetworkElement = null;
		editedElement = multiTechnologyAccess;
		if(editedElement != null) {
			invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.findAnyMatching(QInvNetworkElement.invNetworkElement.id.eq(editedElement.getId())
					.and(QInvNetworkElement.invNetworkElement.versionId.eq(editedElement.getVersionId())))
					.stream().findFirst().orElse(null);
		}
		ISISForm isisForm = new ISISForm(invNetworkElement);
		return isisForm.getIsisLayout();
	}
	private Component buildValidRoutingComponent(InvMultiTechnologyAccess multiTechnologyAccess) {
		this.editedElement = multiTechnologyAccess;
		ValidRoutingTableView validRoutingTableView = new ValidRoutingTableView(
				UcmdbServices.getInstance().getInvValidRoutingTableService(), this.editedElement);
		return validRoutingTableView;
	}
	protected InvMultiTechnologyAccess loadElement(String elementObjectId) {

		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvMultiTechnologyAccessService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
		}
		invElementBinder = new Binder<InvMultiTechnologyAccess>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

}
