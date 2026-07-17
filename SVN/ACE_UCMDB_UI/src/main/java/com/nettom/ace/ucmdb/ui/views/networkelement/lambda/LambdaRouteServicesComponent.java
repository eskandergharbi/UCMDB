package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import static com.nettom.ace.ucmdb.ui.UcmdbConstantUtils.getSelectedVersionId;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class LambdaRouteServicesComponent extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	private final String lambdaRouteId;
	private final String versionId;
	private InvLambdaRoute lambdaRoute;
	private Grid<LambdaService> servicesGrid;

	public LambdaRouteServicesComponent(String lambdaRouteId) {
		this.lambdaRouteId = lambdaRouteId;
		this.versionId = getSelectedVersionId();
		loadLambdaRoute();
		buildLayout();
	}

	private void loadLambdaRoute() {
		if (lambdaRouteId == null || versionId == null) {
			return;
		}
		lambdaRoute = UcmdbServices.getInstance()
				.getInvLambdaRouteService()
				.findByIdAndVersionId(lambdaRouteId, versionId);
	}

	private void buildLayout() {
		setSizeFull();
		setPadding(true);
		setSpacing(true);

		if (lambdaRoute == null) {
			add(new Span(getTranslation("ucmdb.view.lambda.route.not.found")));
			return;
		}

		add(buildHeader());
		add(buildServicesGrid());
	}

	private HorizontalLayout buildHeader() {
		HorizontalLayout header = new HorizontalLayout();
		header.setWidthFull();
		header.setAlignItems(Alignment.CENTER);
		header.setJustifyContentMode(JustifyContentMode.BETWEEN);

		H4 title = new H4(getTranslation("ucmdb.view.lambda.route.services"));

		Button addServiceButton = new Button(getTranslation("ucmdb.view.add.service"), VaadinIcon.PLUS.create());
		addServiceButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		addServiceButton.addClickListener(e -> openAddServiceDialog());

		header.add(title, addServiceButton);
		return header;
	}

	private VerticalLayout buildServicesGrid() {
		VerticalLayout gridLayout = new VerticalLayout();
		gridLayout.setSizeFull();
		gridLayout.setPadding(false);
		gridLayout.setSpacing(false);

		servicesGrid = new Grid<>(LambdaService.class, false);
		servicesGrid.setSizeFull();

		servicesGrid.addColumn(LambdaService::getName)
				.setHeader(getTranslation("ucmdb.view.service.name"))
				.setSortable(true)
				.setAutoWidth(true);

		servicesGrid.addColumn(LambdaService::getLambda)
				.setHeader(getTranslation("ucmdb.view.lambda"))
				.setSortable(true)
				.setAutoWidth(true);

		servicesGrid.addColumn(service -> {
			if (service.getStartNodeId() == null) {
				return "-";
			}
			return UcmdbServices.getInstance().getInvWdmService()
					.findNodeNameById(service.getStartNodeId(), versionId);
		}).setHeader(getTranslation("ucmdb.view.start.node")).setAutoWidth(true);

		servicesGrid.addColumn(service -> {
			if (service.getEndNodeId() == null) {
				return "-";
			}
			return UcmdbServices.getInstance().getInvWdmService()
					.findNodeNameById(service.getEndNodeId(), versionId);
		}).setHeader(getTranslation("ucmdb.view.end.node")).setAutoWidth(true);

		servicesGrid.addComponentColumn(service -> {
			Button viewButton = new Button(VaadinIcon.EYE.create());
			viewButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
			viewButton.addClickListener(e -> navigateToService(service));
			return viewButton;
		}).setHeader("").setWidth("80px").setFlexGrow(0);

		loadServices();

		gridLayout.add(servicesGrid);
		return gridLayout;
	}

	private void loadServices() {
		if (lambdaRoute == null || lambdaRoute.getId() == null) {
			return;
		}

		List<LambdaService> services = UcmdbServices.getInstance()
				.getLambdaServiceService()
				.findContainingLambdaRoute(lambdaRoute.getId());

		servicesGrid.setItems(services);
	}

	private void openAddServiceDialog() {
		AddLambdaServiceDialog dialog = new AddLambdaServiceDialog(lambdaRoute, versionId, this::loadServices);
		dialog.open();
	}

	private void navigateToService(LambdaService service) {
		UcmdbUIUtils.navigateToEditForm(service.getName(), AppRouteConstant.INV_LAMBDA_SERVICE);
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
}
