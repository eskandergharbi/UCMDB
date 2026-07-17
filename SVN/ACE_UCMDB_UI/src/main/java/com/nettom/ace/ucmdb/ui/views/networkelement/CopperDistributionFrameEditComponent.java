package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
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

public class CopperDistributionFrameEditComponent
		extends NetworkElementEditComponent<InvCopperDistributionFrame, CopperDistributionFrameType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2975484651385954984L;

	private TextField codeField;
	private TextField code2Field;
	private ComboBox<Exchange> exchangeField;
	private ComboBox<OspParentType> parentTypeComboBox;
	private ComboBox<LightNode> parentField;

	public CopperDistributionFrameEditComponent(String elementId, GisContext mapBuilder,
			Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvCopperDistributionFrameService(), elementId,
				PossibleNodeType.COPPER_DISTRIBUTION_FRAME, mapBuilder, InvCopperDistributionFrame.class,
				queryParameters);
	}

	@Override
	protected DataProvider<CopperDistributionFrameType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchCopperDistributionFrameTypes();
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
		parentTypeComboBox.setItems(
				Arrays.asList(OspParentType.MSAN, OspParentType.MDU, OspParentType.MDF, OspParentType.CABINET));
		parentField = new ComboBox<LightNode>(UcmdbConstant.PARENT);
		parentField.setWidthFull();
		parentField.setItemLabelGenerator(new LightNodeItemLabelGenerator());
		if (this.editedElement != null && this.editedElement.getParentType() != null)
			parentTypeComboBox.setItems(this.editedElement.getParentType());
		else {
			parentTypeComboBox.setItems(new ArrayList<OspParentType>());
		}
		getInvElementBinder().forField(codeField).bind(InvCopperDistributionFrame::getCode,
				InvCopperDistributionFrame::setCode);
		getInvElementBinder().forField(code2Field).bind(InvCopperDistributionFrame::getCode2,
				InvCopperDistributionFrame::setCode2);
		getInvElementBinder().forField(exchangeField).bind(InvCopperDistributionFrame::getExchange,
				InvCopperDistributionFrame::setExchange);
		getInvElementBinder().forField(parentTypeComboBox).bind(InvCopperDistributionFrame::getParentType,
				InvCopperDistributionFrame::setParentType);

		addFieldsToPropertiesLayout(codeField, code2Field, exchangeField, parentTypeComboBox, parentField);

		if (OspParentType.MSAN.equals(parentTypeComboBox.getValue())) {
			parentField.setDataProvider(
					UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightMTA(getSelectedVersionId()));
			addParentBinder();
		} else if (OspParentType.MDU.equals(parentTypeComboBox.getValue())) {
			parentField.setDataProvider(
					UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightMdu(getSelectedVersionId()));
			addParentBinder();

		} else {
			parentField.setDataProvider(
					UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightMdf(getSelectedVersionId()));
			addParentBinder();
		}
		parentTypeComboBox.addValueChangeListener(listener -> {
			if (OspParentType.MSAN.equals(parentTypeComboBox.getValue())) {
				parentField.setDataProvider(
						UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightMTA(getSelectedVersionId()));
			} else if (OspParentType.MDU.equals(parentTypeComboBox.getValue())) {
				parentField.setDataProvider(
						UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightMdu(getSelectedVersionId()));

			} else {
				parentField.setDataProvider(
						UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightMdf(getSelectedVersionId()));
			}
		});
		Long ospConnections = UcmdbServices.getInstance().getVersionService()
				.countOspConnectionByNode1OrNode2(getSelectedVersionId(), this.editedElement.getId());
		if (ospConnections > 0)
			exchangeField.setEnabled(false);
		return layout;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getMdfService().saveMdf((InvCopperDistributionFrame) this.getInvNode(),
				getSelectedVersionId(), false);
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("inv/copper-distribution/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_COPPER_DISTRIBUTION);
	}

	private void addParentBinder() {
		getInvElementBinder().forField(parentField).withValidator((v, c) -> {

			if (this.editedElement.getTypeCategory() != null && !this.editedElement.getTypeCategory().isEmpty()
					&& ((CopperDistributionCategoryType.DP.equals(this.editedElement.getCategoryType()))
							&& (v == null)))
				return ValidationResult.error("Parent sould be filled!");

			return ValidationResult.ok();
		}).bind(InvCopperDistributionFrame::getParent, InvCopperDistributionFrame::setParent);

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MDF;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getCopperDistributionFrameLayerService().getLayerId();
	}
}
