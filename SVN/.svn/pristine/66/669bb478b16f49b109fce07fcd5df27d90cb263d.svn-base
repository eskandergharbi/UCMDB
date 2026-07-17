package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import javax.transaction.Transactional;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTransmissionLink;
import com.nettom.ace.ucmdb.domain.service.view.InvTransmissionLinkService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.TransmissionCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.QueryParameters;

public class InvTransmissionLinkView extends GenericEntityCrudView<InvTransmissionLink, String> {

	private static final long serialVersionUID = 1L;

	private String exportPermission;
	public static final String NEW_TRLINK = getTranslation("ucmdb.view.trLink.new");
	public NepObject element;
	public InvTransmissionLinkView(InvTransmissionLinkService service, PossibleNodeType possibleNodeType,
			String elementObjectId) {
		super(QInvTransmissionLink.invTransmissionLink, service,PossibleNodeType.trlink,UcmdbServices.getInstance().getTransmissionLinkLayerService());

		StringPath versionId = QInvTransmissionLink.invTransmissionLink.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
//		StringPath fromSite = QInvTransmissionLink.invTransmissionLink.fromSite;
//		StringPath toSite = QInvTransmissionLink.invTransmissionLink.toSite;
//		Predicate q = filters.addFilter(fromSite, fromSite.ne(toSite));
//		dataProvider.setFilter(q);

		exportPermission = UcmdbActionConst.getConnectionsPermissions(possibleNodeType).get("export");
		exportItem(exportPermission);
		element = null;
		if (elementObjectId != null) {
			element = UcmdbServices.getInstance().getVersionService().loadNepObject(possibleNodeType,
					elementObjectId, getSelectedVersionId());
			String elementId = "";
			if (element != null) {
				elementId = element.getId();
				if (PossibleNodeType.Site.equals(possibleNodeType)) {
					Predicate predicate = QInvTransmissionLink.invTransmissionLink.fromSiteId.eq(elementId)
							.or(QInvTransmissionLink.invTransmissionLink.toSiteId.eq(elementId));
					dataProvider.setFilter(predicate);

				} else if (UcmdbServices.getInstance().getVersionService().isNetworkNode(possibleNodeType)) {
					Predicate predicate = QInvTransmissionLink.invTransmissionLink.node1Id.eq(elementId)

							.or(QInvTransmissionLink.invTransmissionLink.node2Id.eq(elementId));

					dataProvider.setFilter(predicate);
				}
			}
		}

		dataProvider.refreshAll();
		setDataProvider(dataProvider);
	}

	public InvTransmissionLinkView(InvTransmissionLinkService service, Predicate... predicates) {
		super(QInvTransmissionLink.invTransmissionLink, service,PossibleNodeType.trlink);

		StringPath versionId = QInvTransmissionLink.invTransmissionLink.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		StringPath fromSite = QInvTransmissionLink.invTransmissionLink.fromSite;
		StringPath toSite = QInvTransmissionLink.invTransmissionLink.toSite;
		Predicate q = filters.addFilter(fromSite, fromSite.ne(toSite));
		dataProvider.setFilter(q);

		for (Predicate predicate : predicates)
			dataProvider.setFilter(predicate);

		dataProvider.refreshAll();
		setDataProvider(dataProvider);
	}

	@Override
	public void addEditColumn(Consumer<InvTransmissionLink> editAction) {
		this.getGrid().addComponentColumn(invTransmissionLink -> {
			HorizontalLayout actions = new HorizontalLayout();

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_TRANSMISSION_LINK);
			editButton.addClickListener(e -> {
				editAction.accept(invTransmissionLink);
			});

			actions.add(editButton);
			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_TRANSMISSION_LINK);
		}, (element) -> {
			delete(element);
		});

		super.setupGrid();

		addLocaleDateColumn(InvTransmissionLink::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvTransmissionLink.invTransmissionLink.insertdate);
		addColumn(InvTransmissionLink::getInsertBy, "insertBy", UcmdbConstant.INSERTED_BY,
				QInvTransmissionLink.invTransmissionLink.insertBy);
		addLocaleDateColumn(InvTransmissionLink::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvTransmissionLink.invTransmissionLink.changedate);
		addColumn(InvTransmissionLink::getChangedby, "changedby", UcmdbConstant.UPDATED_BY,
				QInvTransmissionLink.invTransmissionLink.changedby);
		addLocaleDateColumn(InvTransmissionLink::getProvisionedDate, "provisionedDate",
				UcmdbConstant.PROVISIONED_DATE, UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvTransmissionLink.invTransmissionLink.provisionedDate);
	}

	@Transactional
	private void delete(InvTransmissionLink node) {
		try {
			UcmdbServices.getInstance().getTransmissionLinkService().deleteTrLink(node, getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting Transmission Link", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_TRLINK);
		newBtn.setId("ADD_TRLINK");
		newBtn.addClickListener(element -> {
			Map<String, List<String>> parameters = new HashMap<String, List<String>>();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			if(this.element != null && this.element instanceof InvNode) {
				InvNode node = (InvNode) this.element;
				if(node.getObjectId() != null)
					parameters.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(node.getObjectId(), AppConst.ELEMENT_ID)));
			}
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_TRANSMISSION_LINK_GENERAL, param);
		});

		addToolbarButton(newBtn);
		addImportCsvButton(TransmissionCsvImportContainer.class);
		super.addButtons();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TRANSMISSION_LINK_SHOW_REPORT);
	}
}
