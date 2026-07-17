package com.nettom.ace.ucmdb.ui.common;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.service.NepStatusAttributeService;
import com.nettom.ace.ucmdb.domain.service.NetStatusService;
import com.nettom.ace.ucmdb.domain.service.SubNetStatusService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;

public class NetStatusComponent {

	private Map<String, NepStatusAttribute> nepStatusAttributeByNetStatusId = null;
	private NepStatusAttributeService nepStatusAttributeService;
	private SubNetStatusService subNetStatusService;
	private NetStatusService netStatusService;
	private DatePicker provisionnedDate;
	private ComboBox<NetStatus> nepStatusCombo;
	private ComboBox<SubNetStatus> subNetStatusCombo;
	private FormLayout followedAttLayout = null;
	private NetStatus currentNetStatus=null;
	private SubNetStatus currentSubNetStatus=null;
	private List<SubNetStatus> subNetStatuses=new ArrayList<>();
	public NetStatusComponent(PointElementType pointElementType, NetStatus currentNetStatus,SubNetStatus currentSubNetStatus) {
		super();
		followedAttLayout = new FormLayout();
		followedAttLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));

		nepStatusAttributeService = UcmdbServices.getInstance().getNepStatusAttributeService();
		netStatusService = UcmdbServices.getInstance().getNetStatusService();
		subNetStatusService= UcmdbServices.getInstance().getSubNetStatusService();
		nepStatusAttributeByNetStatusId = new HashMap<String, NepStatusAttribute>();
		List<NepStatusAttribute> netStatusAttributes = nepStatusAttributeService.findByElementTypeAndIsActiveAndNetStatusIsNotNull(pointElementType,
				true);
		provisionnedDate = new DatePicker(UcmdbConstant.PROVISIONNED_DATE);
		provisionnedDate.addOpenedChangeListener(listener->{
			provisionnedDate.setInvalid(false);
		});
		List<NetStatus> netStatus = netStatusService.findByNepStatusAttributeElementType(pointElementType);
		if (netStatusAttributes==null) {
			netStatusAttributes = new ArrayList<>();
		}
		for (NepStatusAttribute nepStatusAttribute : netStatusAttributes) {

			nepStatusAttributeByNetStatusId.put(nepStatusAttribute.getNepStatus(), nepStatusAttribute);
		}
		nepStatusCombo = new ComboBox<NetStatus>();
		nepStatusCombo.setLabel(UcmdbConstant.STATUS);
		nepStatusCombo.setWidthFull();
		nepStatusCombo.setItems(netStatus);

		nepStatusCombo.setItemLabelGenerator(new ItemLabelGenerator<NetStatus>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(NetStatus item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});

		subNetStatusCombo = new ComboBox<SubNetStatus>();
		subNetStatusCombo.setLabel(UcmdbConstant.SUB_STATUS);
		subNetStatusCombo.setWidthFull();
		subNetStatusCombo.setClearButtonVisible(false);
		subNetStatusCombo.setItemLabelGenerator(new ItemLabelGenerator<SubNetStatus>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(SubNetStatus item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});

		if (currentNetStatus != null) {
			this.currentNetStatus=currentNetStatus;
			nepStatusCombo.setValue(currentNetStatus);
			fillSubNetStatus();
		}
		if(currentSubNetStatus!=null) {
			this.currentSubNetStatus=currentSubNetStatus;
			subNetStatusCombo.setValue(currentSubNetStatus);
		}

		provisionnedDate.setVisible(false);

		if (currentNetStatus!=null && nepStatusAttributeByNetStatusId.containsKey(currentNetStatus.getId())) {
			NepStatusAttribute attribute = nepStatusAttributeByNetStatusId.get(currentNetStatus.getId());
			if (attribute.getHasDate()) {
				provisionnedDate.setVisible(true);

			}

		}
		nepStatusCombo.addValueChangeListener(listener -> {
			if (listener != null && listener.getValue() != null) {

				if (nepStatusAttributeByNetStatusId.containsKey(listener.getValue().getId())) {
					NepStatusAttribute attribute = nepStatusAttributeByNetStatusId.get(listener.getValue().getId());
					provisionnedDate.setVisible(attribute.getHasDate());

				}
				fillSubNetStatus();
			}
		});

	}

	private void fillSubNetStatus() {

		NetStatus selectedNetStatus = nepStatusCombo.getValue();

		if (nepStatusAttributeByNetStatusId.containsKey(selectedNetStatus.getId())) {
			NepStatusAttribute attribute = nepStatusAttributeByNetStatusId.get(selectedNetStatus.getId());
			subNetStatuses = subNetStatusService.findAllSubNetStatusByNepStatusAttribute(attribute.getId());
			if(!subNetStatuses.isEmpty()) {
				subNetStatusCombo.setVisible(true);
				subNetStatusCombo.setItems(subNetStatuses);
			}else {
				subNetStatusCombo.setVisible(false);
				subNetStatusCombo.setItems(new ArrayList<SubNetStatus>());
			}
		}

	}

	public DatePicker getProvisionnedDate() {
		return provisionnedDate;
	}

	public ComboBox<NetStatus> getNepStatusCombo() {
		return nepStatusCombo;
	}

	public ComboBox<SubNetStatus> getSubNetStatusCombo() {
		return subNetStatusCombo;
	}


	public FormLayout getFollowedAttLayout() {
		return followedAttLayout;
	}
	public NepStatusAttribute getNepStatusAttribute(NetStatus netStatus) {
		if(netStatus == null)
			return null;
		return nepStatusAttributeByNetStatusId.get(netStatus.getId());
	}
	public String netStatusComponentvalidation() {


		NepStatusAttribute currentNepStatusAttribute = getNepStatusAttribute(nepStatusCombo.getValue());
		NepStatusAttribute oldNepStatusAttribute = getNepStatusAttribute(currentNetStatus);

		if(currentNepStatusAttribute != null && currentNepStatusAttribute.getIsMandatory() && provisionnedDate.getValue() == null){
			return UcmdbConstant.PROVISIONNED_DATE_MANDATORY+nepStatusCombo.getValue().getName();
		}
		if(currentNepStatusAttribute != null && oldNepStatusAttribute != null && currentNepStatusAttribute.getHasDate() && oldNepStatusAttribute.getHasDate())
		{
			if(currentNetStatus != null && !currentNetStatus.equals(nepStatusCombo.getValue()))
				return UcmdbConstant.CHANGE_STATUS_OR_SUB_NET_STATUS;

			else if(!subNetStatuses.isEmpty() && currentSubNetStatus != null && !currentSubNetStatus.equals(subNetStatusCombo.getValue()))
				return UcmdbConstant.CHANGE_STATUS_OR_SUB_NET_STATUS;
		}
		return null;
	}

	public void refreshStatus(NetStatus invNetStatus, SubNetStatus invSubNetStatus) {

		currentNetStatus=invNetStatus;
		currentSubNetStatus=invSubNetStatus;

	}

	public NetStatus getNepStatus() {
 		return this.currentNetStatus;
	}

	public SubNetStatus getSubNetStatus() {
 		return this.currentSubNetStatus;
	}

	public LocalDateTime getProvisionnedDateValue() {
 		return LocalDateTime.of(this.provisionnedDate.getValue(),LocalTime.now() );
	}


}
