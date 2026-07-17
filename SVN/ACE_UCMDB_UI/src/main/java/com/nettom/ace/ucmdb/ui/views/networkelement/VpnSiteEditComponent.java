package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.QVpnRouterInstance;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid.Column;
import com.vaadin.flow.component.grid.Grid.SelectionMode;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.gridpro.GridPro;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.QueryParameters;

public class VpnSiteEditComponent extends AbstractAceElementEditComponent<InvVpn> {

	private static final long serialVersionUID = 1L;

	private GridPro<InvRouter> grid;
//	private BooleanFilters<InvRouter> portFilters = new BooleanFilters<>();
	private Button newButton;
	private List<InvRouter> routers;
	private List<String> vpnRIs;
	private ComboBox<InvRouter> combo;

	private static final String DELETE = getTranslation("nep.catalog.btn.delete");
	private static final String ROUTER_EXIST = getTranslation("ucmdb.page.tab.router.was.already.chosen");

	public VpnSiteEditComponent(String elementId, GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvVpnService(), elementId, PossibleNodeType.VPN, InvVpn.class);
	}

	@Override
	protected PointElementType getPointElementType() {
		return null;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		List<String> x = routers.stream().filter(router -> router.getName() != null).map(element -> element.getName())
				.collect(Collectors.toList());
		if (editedElement.getName() != null)
			UcmdbServices.getInstance().getVpnService().saveVpnSite(this.editedElement.toVPN(), x,
					getSelectedVersionId());
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/vpn/" + this.editedElement.getName() + "/site");
			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(this.editedElement.getName()));     
			QueryParameters param = new QueryParameters(parameters);

			UcmdbUIUtils.navigate(AppRouteConstant.INV_VPN_SITE, param);
		}
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvVpn loadElement(String name) {
		if (name != null)
			editedElement = UcmdbServices.getInstance().getInvVpnService().findByNameAndVersionId(name,
					getSelectedVersionId());
		else
			this.editedElement = new InvVpn();

		invElementBinder = new Binder<InvVpn>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();

		routers = new ArrayList<>();

		grid = new GridPro<InvRouter>();
		grid.setSizeFull();
		grid.setSelectionMode(SelectionMode.NONE);
		grid.removeAllColumns();
		grid.setHeightByRows(true);
		grid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT, GridVariant.MATERIAL_COLUMN_DIVIDERS,
				GridVariant.LUMO_ROW_STRIPES);

		newButton = new Button("", VaadinIcon.PLUS.create(), event -> createRow());
		newButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		grid.addComponentColumn(this::createDeleteButton).setWidth("50px").setFlexGrow(0).setHeader(newButton);

		if (editedElement != null && editedElement.getId() != null) {
			vpnRIs = UcmdbServices.getInstance().getVpnRouterInstanceService()
					.findAnyMatching(QVpnRouterInstance.vpnRouterInstance.versionId.eq(getSelectedVersionId())
							.and(QVpnRouterInstance.vpnRouterInstance.vpnId.eq(editedElement.getId())))
					.stream().map(element -> element.getRouterId()).collect(Collectors.toList());
		}

		if (vpnRIs != null && !vpnRIs.isEmpty())
			for (String vpnRIId : vpnRIs) {
				InvRouter invRouter = UcmdbServices.getInstance().getInvRouterService().loadById(vpnRIId);
				routers.add(invRouter);
			}

		combo = new ComboBox<InvRouter>();
		combo.setWidthFull();
		combo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchRouters(getSelectedVersionId()));

		combo.setItemLabelGenerator(new ItemLabelGenerator<InvRouter>() {

			@Override
			public String apply(InvRouter item) {
				if (item != null) {
					return item.getName();
				}
				return "";
			}
		});

		grid.addColumn(InvRouter::getObjectId).setHeader("Object Id").setKey("objectId").setAutoWidth(true);

		Column<InvRouter> rtImportColumn = grid.addColumn(new ComponentRenderer<>(router -> {
			ComboBox<InvRouter> combo = new ComboBox<>();
			combo.setWidthFull();

			combo.setDataProvider(
					UcmdbServices.getInstance().getUcmdbDataProvider().fetchRouters(getSelectedVersionId()));

			combo.setItemLabelGenerator(item -> (item != null) ? item.getName() : "");

			combo.addValueChangeListener(listener -> {
				List<String> toCheck = routers.stream().map(InvRouter::getName).collect(Collectors.toList());

				if (listener.getValue() != null) {
					InvRouter selectedRouter = listener.getValue();
					if (toCheck.contains(selectedRouter.getName()))
						NotificationManager.autoCloseableErrorNotification(ROUTER_EXIST, 3000);
					else {
						int index = routers.indexOf(router);
						if (index != -1) {
							routers.set(index, selectedRouter);
							grid.getDataProvider().refreshItem(selectedRouter);
						}

						System.out.println(routers.stream().map(InvRouter::getName).collect(Collectors.toList()));

						grid.getDataProvider().refreshAll();
					}
				}
			});

			return combo;
		})).setHeader("Name").setKey("name").setAutoWidth(true).setTextAlign(ColumnTextAlign.START);

		grid.addColumn(InvRouter::getNodeType).setHeader("Node Type").setKey("nodeType").setAutoWidth(true);
		grid.setVisible(true);
		grid.setItems(routers);

		elementPropertiesformLayout.add(new Paragraph(), 3);
		elementPropertiesformLayout.add(new Paragraph(), 3);
		elementPropertiesformLayout.add(grid, 3);

		return elementDetailsLayout;
	}

	private void createRow() {
		InvRouter newRow = new InvRouter();
		routers.add(newRow);
		grid.getDataProvider().refreshAll();
	}

	private Button createDeleteButton(InvRouter item) {
		Icon deleteIcon = VaadinIcon.TRASH.create();
		Button deleteButton = new Button(deleteIcon, click -> delete(item));
		deleteButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_ERROR);
		deleteButton.getElement().setAttribute("title", DELETE);
		return deleteButton;
	}

	private void delete(InvRouter item) {
		routers.remove(item);
		grid.getDataProvider().refreshAll();
	}
}
