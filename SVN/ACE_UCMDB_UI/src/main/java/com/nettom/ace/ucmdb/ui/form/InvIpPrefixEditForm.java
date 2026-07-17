package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.view.network.InvIpPrefix;
import com.nettom.ace.ucmdb.domain.service.view.InvIpPrefixService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.validator.RegexpValidator;

public class InvIpPrefixEditForm extends CommonEditForm<InvIpPrefix> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String IP = getTranslation("ucmdb.view.edit.invipprefix.ip");
	private static final String PROPOSALPREFIX = getTranslation("ucmdb.view.edit.invipprefix.proposalprefix");
	private static final String DETAILPREFIX = getTranslation("ucmdb.view.edit.invipprefix.detailpref");
	private static final String USEFUL = getTranslation("ucmdb.view.edit.invipprefix.useful");
	private static final String FREESUBNET = getTranslation("ucmdb.view.edit.invipprefix.freesub");
	private static final String UPDATE = getTranslation("ucmdb.view.edit.invipprefix.update");
	private static final String DIALUP = getTranslation("ucmdb.view.edit.invipprefix.dialup");
	private static final String REMARK = getTranslation("ucmdb.view.edit.invipprefix.remark");
	
	private final IpAddressField ip;
	private final IpAddressField proposalPrefix;
	private final IpAddressField detailPrefix;
	private final TextField useful;
	private final TextField freeSubnet;
	private final DatePicker update ;
	private final TextField dialup ;
	private final TextField remark;

	public InvIpPrefixEditForm(InvIpPrefixService service) {
		super();
		HorizontalLayout headerLayout = new HorizontalLayout();
		headerLayout.setAlignItems(Alignment.CENTER);
		headerLayout.setWidthFull();

		Image image = new Image("images/costumer.png", "InvIpPrefix-logo");
		image.setHeight("40px");
		image.setWidth("40px");

		H4 title = new H4("Public IP Prefix Edit");
		title.getStyle().set("margin", "0 15px");
		title.getStyle().set("font-size", "24px");
		title.getStyle().set("font-weight", "bold");

		headerLayout.add(image, title);
		
		ip = new IpAddressField(IP);
		proposalPrefix = new IpAddressField(PROPOSALPREFIX);
		detailPrefix = new IpAddressField(DETAILPREFIX);
		useful = new TextField(USEFUL);
		freeSubnet = new TextField(FREESUBNET);
		update = new DatePicker(UPDATE);
		dialup = new TextField(DIALUP);
		remark = new TextField(REMARK);
		
		setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1), new FormLayout.ResponsiveStep("600px", 2));
		add(ip, proposalPrefix);
		add(detailPrefix, useful);
		add(freeSubnet, update);
		add(dialup, remark);

		binder.forField(ip)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.bind(InvIpPrefix::getIp, (InvIpPrefix invIpPrefix, String value) -> {
					if (!"".equals(value.trim()))
						invIpPrefix.setIp(value.trim());
			});

		binder.forField(proposalPrefix)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.bind(InvIpPrefix::getProposalPrefix, (InvIpPrefix invIpPrefix, String value) -> {
					if (!"".equals(value.trim()))
						invIpPrefix.setProposalPrefix(value.trim());
				});

		binder.forField(detailPrefix)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.bind(InvIpPrefix::getDetailPrefix, (InvIpPrefix invIpPrefix, String value) -> {
					if (!"".equals(value.trim()))
						invIpPrefix.setDetailPrefix(value.trim());
				});

		binder.forField(useful).bind(InvIpPrefix::getUseful, (InvIpPrefix invIpPrefix, String value) -> {
			if (!"".equals(value.trim()))
				invIpPrefix.setUseful(value.trim());
		});

		binder.forField(freeSubnet).bind(InvIpPrefix::getFreeSubnet, (InvIpPrefix invIpPrefix, String value) -> {
			if (!"".equals(value.trim()))
				invIpPrefix.setFreeSubnet(value.trim());
		});

		binder.forField(update)
		.withConverter(localDate -> localDate != null ? localDate.atStartOfDay() : null,
				localDateTime -> localDateTime != null ? localDateTime.toLocalDate() : null)
		.bind(InvIpPrefix::getUpdate, InvIpPrefix::setUpdate);
		
		binder.forField(dialup).bind(InvIpPrefix::getDialup, (InvIpPrefix invIpPrefix, String value) -> {
			if (!"".equals(value.trim()))
				invIpPrefix.setDialup(value.trim());
		});
		
		binder.forField(remark).bind(InvIpPrefix::getRemark, (InvIpPrefix invIpPrefix, String value) -> {
			if (!"".equals(value.trim()))
				invIpPrefix.setRemark(value.trim());
		});
	}
}
