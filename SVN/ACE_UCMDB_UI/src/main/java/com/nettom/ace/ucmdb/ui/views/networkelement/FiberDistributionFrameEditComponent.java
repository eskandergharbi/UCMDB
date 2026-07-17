package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.LightNodeItemLabelGenerator;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.provider.DataProvider;

public class FiberDistributionFrameEditComponent
		extends NetworkElementEditComponent<InvFiberDistributionFrame, OdfType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3829380493964438276L;
	private TextField codeField;
	private TextField code2Field;
	private ComboBox<Exchange> exchangeField;
	private ComboBox<OspParentType> parentTypeComboBox;
	private ComboBox<LightNode> parentField;

	public FiberDistributionFrameEditComponent(String elementId, GisContext mapBuilder,
			Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvOdfService(), elementId, PossibleNodeType.ODF, mapBuilder,
				InvFiberDistributionFrame.class, queryParameters);
	}

	@Override
	protected DataProvider<OdfType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchOdfTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getOdfService().saveOdf((InvFiberDistributionFrame) this.getInvNode(),
				getSelectedVersionId(), false);
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("inv/fiber-distribution-frame/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(),
				AppRouteConstant.INV_FIBER_DISTRIBUTION_FRAME);

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.ODF;
	}

	@Override
	protected VerticalLayout getElementPropertiesLayout() {
		VerticalLayout layout = super.getElementPropertiesLayout();
		codeField = new TextField(UcmdbConstant.CODE);
		codeField.setWidthFull();
		code2Field = new TextField(UcmdbConstant.CODE2);
		code2Field.setWidthFull();
		exchangeField = new ComboBox<Exchange>(UcmdbConstant.EXCHANGE);
		exchangeField.setWidthFull();
		exchangeField.setItemLabelGenerator(new ItemLabelGenerator<Exchange>() {

			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(Exchange item) {
				if (item != null && item.getName() != null)
					return item.getName();
				return "";
			}
		});
		exchangeField.setDataProvider(
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchExchange(getSelectedVersionId()));
		parentTypeComboBox = new ComboBox<OspParentType>(UcmdbConstant.PARENTTYPE);
		parentTypeComboBox.setWidthFull();
		parentField = new ComboBox<LightNode>(UcmdbConstant.PARENT);
		parentField.setWidthFull();
		parentField.setItemLabelGenerator(new LightNodeItemLabelGenerator());
		if (this.editedElement != null && this.editedElement.getParentType() != null)
			parentTypeComboBox.setItems(this.editedElement.getParentType());
		else {
			parentTypeComboBox.setItems(new ArrayList<OspParentType>());
		}

		getInvElementBinder().forField(codeField).bind(InvFiberDistributionFrame::getCode,
				InvFiberDistributionFrame::setCode);
		getInvElementBinder().forField(code2Field).bind(InvFiberDistributionFrame::getCode2,
				InvFiberDistributionFrame::setCode2);
		getInvElementBinder().forField(exchangeField).bind(InvFiberDistributionFrame::getExchange,
				InvFiberDistributionFrame::setExchange);
		getInvElementBinder().forField(parentTypeComboBox).bind(InvFiberDistributionFrame::getParentType,
				InvFiberDistributionFrame::setParentType);

		addFieldToPropertiesLayout(codeField);
		addFieldToPropertiesLayout(code2Field);
		addFieldToPropertiesLayout(exchangeField);
		addFieldToPropertiesLayout(parentTypeComboBox);
		addFieldToPropertiesLayout(parentField);

		if (FiberDistributionCategoryType.AP.toString().equals(this.editedElement.getTypeCategory())
				|| FiberDistributionCategoryType.FTP.toString().equals(this.editedElement.getTypeCategory())) {
			parentField.setEnabled(true);
			parentTypeComboBox.setEnabled(true);
		} else {
			parentField.setEnabled(false);
			parentTypeComboBox.setEnabled(false);
			parentField.clear();
		}
		if (OspParentType.EXCHANGE.equals(parentTypeComboBox.getValue())) {
			parentField.setDataProvider(
					UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightSite(getSelectedVersionId()));
			addParentBinder();
		} else if (OspParentType.ODF.equals(parentTypeComboBox.getValue())
				|| OspParentType.AP.equals(parentTypeComboBox.getValue())) {
			parentField.setDataProvider(
					UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightOdf(getSelectedVersionId()));
			addParentBinder();
		} else if (OspParentType.OPTICALSPLITTER.equals(parentTypeComboBox.getValue())) {
			parentField.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightOpticalSplitter(getSelectedVersionId()));
			addParentBinder();
		}
		Long ospConnections = UcmdbServices.getInstance().getVersionService()
				.countOspConnectionByNode1OrNode2(getSelectedVersionId(), this.editedElement.getId());
		if (ospConnections > 0)
			exchangeField.setEnabled(false);
		return layout;
	}

	private void addParentBinder() {
		getInvElementBinder().forField(parentField).withValidator((v, c) -> {

			if (this.editedElement.getTypeCategory() != null
					&& ((FiberDistributionCategoryType.AP.equals(this.editedElement.getCategoryType())
							|| FiberDistributionCategoryType.FTP.equals(this.editedElement.getCategoryType()))
							&& (v == null)))
				return ValidationResult.error("Parent sould be filled!");

			return ValidationResult.ok();
		}).bind(InvFiberDistributionFrame::getParent, InvFiberDistributionFrame::setParent);

	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getFiberDistributionFrameLayerService().getLayerId();
	}
}
