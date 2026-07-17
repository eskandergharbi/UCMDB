package com.nettom.ace.ucmdb.ui.form.hqce;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.Binder;

public class HqCeEditComponent extends AbstractAceElementEditComponent<InvHqCeRelation> {

	private static final long serialVersionUID = 1L;
	private static final Logger logger = LoggerFactory.getLogger(HqCeEditComponent.class);

	private static final String SECTION_HQ_DETAILS = getTranslation("ucmdb.form.hqce.section.hq-details");
	private static final String SECTION_CE_DETAILS = getTranslation("ucmdb.form.hqce.section.ce-details");
	private static final String SECTION_PROBE_DETAILS = getTranslation("ucmdb.form.hqce.section.probe-details");
	private static final String SECTION_MORE_INFO = getTranslation("ucmdb.form.hqce.section.more-info");
	private static final String SECTION_WORK_ORDER = getTranslation("ucmdb.form.hqce.section.work-order");

	private HqDetailsSection hqDetailsSection;
	private CeDetailsSection ceDetailsSection;
	private ProbeDetailsSection probeDetailsSection;
	private AdditionalInfoSection additionalInfoSection;
	private WorkOrderSection workOrderSection;

	public HqCeEditComponent(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvHqCeRelationService(), elementObjectId, possibleNodeType);
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();

		initializeSections();

		addSectionDivider(SECTION_HQ_DETAILS);
		addHqFields();

		addSectionDivider(SECTION_CE_DETAILS);
		addCeFields();

		addSectionDivider(SECTION_PROBE_DETAILS);
		addProbeFields();

		addSectionDivider(SECTION_MORE_INFO);
		addAdditionalInfoFields();

		addSectionDivider(SECTION_WORK_ORDER);
		addWorkOrderFields();

		setupCrossSectionInteractions();

		elementDetailsLayout
				.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));

		return elementDetailsLayout;
	}

	private void initializeSections() {
		hqDetailsSection = new HqDetailsSection(invElementBinder, getSelectedVersionId(), editedElement);
		ceDetailsSection = new CeDetailsSection(invElementBinder, getSelectedVersionId(), editedElement);
		probeDetailsSection = new ProbeDetailsSection(invElementBinder, getSelectedVersionId(), editedElement);
		additionalInfoSection = new AdditionalInfoSection(invElementBinder);
		workOrderSection = new WorkOrderSection(invElementBinder);
	}

	private void addHqFields() {
		elementPropertiesformLayout.add(hqDetailsSection.getHqCustomerName(), hqDetailsSection.getHqName(),
				hqDetailsSection.getHqLoopbackIP(), hqDetailsSection.getHqNeId(), hqDetailsSection.getHqVendor());
	}

	private void addCeFields() {
		elementPropertiesformLayout.add(ceDetailsSection.getCeCustomerName(), ceDetailsSection.getCeName(),
				ceDetailsSection.getMonitored(), ceDetailsSection.getCeLoopbackIP(), ceDetailsSection.getCeNeId(),
				ceDetailsSection.getCeVendor(), ceDetailsSection.getCeWanIP());
	}

	private void addProbeFields() {
		elementPropertiesformLayout.add(probeDetailsSection.getProbeId(), probeDetailsSection.getProbeName(),
				probeDetailsSection.getProbeOwner(), probeDetailsSection.getRouterProbeName(),
				probeDetailsSection.getInterfaceName());
	}

	private void addAdditionalInfoFields() {
		elementPropertiesformLayout.add(additionalInfoSection.getDescription(), additionalInfoSection.getStatus());
	}

	private void addWorkOrderFields() {
		elementPropertiesformLayout.add(workOrderSection.getRequestId(), workOrderSection.getCreatedDate(),
				workOrderSection.getSubmitter(), workOrderSection.getLastModifiedBy(),
				workOrderSection.getWoStatusDescription(), workOrderSection.getLastModifiedDate());
	}

	private void setupCrossSectionInteractions() {
		hqDetailsSection.getHqName().addValueChangeListener(event -> {
			if (event.getValue() != null && event.getValue().getId() != null) {
				probeDetailsSection.updateProbeOptions(event.getValue().getId());
			}
		});

		ceDetailsSection.getCeName().addValueChangeListener(event -> {
			if (event.getValue() != null && event.getValue().getId() != null) {
				probeDetailsSection.updateInterfaceOptions(event.getValue().getId());
			}
		});
	}

	private void addSectionDivider(String labelText) {
		HorizontalLayout divider = createLabeledDivider(labelText);
		elementPropertiesformLayout.add(divider);
		elementPropertiesformLayout.setColspan(divider, 3);
	}

	private HorizontalLayout createLabeledDivider(String labelText) {
		Span label = new Span(labelText);
		label.getStyle().set("margin-right", "10px");
		label.getStyle().set("flex-grow", "0");
		label.getStyle().set("font-weight", "bold");

		Hr divider = new Hr();
		divider.getStyle().set("flex-grow", "1");

		HorizontalLayout layout = new HorizontalLayout();
		layout.setWidthFull();
		layout.setAlignItems(FlexComponent.Alignment.CENTER);
		layout.add(label, divider);

		return layout;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.HqCeRelation;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		if (editedElement == null) {
			throw new UcmdbException("No element to save");
		}
		editedElement.setVersionId(getSelectedVersionId());
		UcmdbServices.getInstance().getHqCeRelationService().saveOrUpdateHqCeRelation(editedElement);
		this.forcePageLeaving = true;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	private InvHqCeRelation createNewInvHqCeRelation() {
		InvHqCeRelation invHqCeRelation = new InvHqCeRelation();
		invHqCeRelation.setSubmitter(AuthenticationUtils.getUserName());
		invHqCeRelation.setChangedby(AuthenticationUtils.getUserName());
		return invHqCeRelation;
	}

	@Override
	protected InvHqCeRelation loadElement(String requestId) {
		try {
			if (requestId != null && !requestId.isEmpty()) {
				editedElement = UcmdbServices.getInstance().getInvHqCeRelationService().findByRequestId(requestId);

				if (editedElement == null) {
					logger.warn("No HQ-CE relation found with Request ID: {}", requestId);
					editedElement = createNewInvHqCeRelation();
				}
			} else {
				editedElement = createNewInvHqCeRelation();
				logger.info("Creating new HQ-CE relation");
			}

			invElementBinder = new Binder<>(InvHqCeRelation.class);
			invElementBinder.setBean(editedElement);

			return editedElement;
		} catch (Exception e) {
			logger.error("Error loading HQ-CE relation with Request ID: {}", requestId, e);
			return null;
		}
	}
}
