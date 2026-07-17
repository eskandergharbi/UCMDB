package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.view.network.InvDhcpIp;
import com.nettom.ace.ucmdb.domain.service.view.InvDhcpIpService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.validator.RegexpValidator;

public class InvDhcpEditForm extends CommonEditForm<InvDhcpIp> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String IPAGG1 = getTranslation("ucmdb.view.edit.invDhcp.ipagg1");
	private static final String IPAGG2 = getTranslation("ucmdb.view.edit.invDhcp.ipagg2");
	private static final String SUBNETS = getTranslation("ucmdb.view.edit.invDhcp.subnets");
	private static final String SERVICEORREGIONAL = getTranslation("ucmdb.view.edit.invDhcp.serviceorregional");
	private static final String REMARK = getTranslation("ucmdb.view.edit.invDhcp.remark");
	
	private final IpAddressField ipAgg1;
	private final IpAddressField ipAgg2;
	private final IpAddressField subnets;
	private final TextField serviceOrRegional;
	private final TextField remark;

	public InvDhcpEditForm(InvDhcpIpService service) {
		super();
		HorizontalLayout headerLayout = new HorizontalLayout();
		headerLayout.setAlignItems(Alignment.CENTER);
		headerLayout.setWidthFull();

		Image image = new Image("images/costumer.png", "InvDhcpIp-logo");
		image.setHeight("40px");
		image.setWidth("40px");

		H4 title = new H4("DHCP edit");
		title.getStyle().set("margin", "0 15px");
		title.getStyle().set("font-size", "24px");
		title.getStyle().set("font-weight", "bold");

		ipAgg1 = new IpAddressField(IPAGG1);
		ipAgg2 = new IpAddressField(IPAGG2);
		subnets = new IpAddressField(SUBNETS);
		serviceOrRegional = new TextField(SERVICEORREGIONAL);
		remark = new TextField(REMARK);

		headerLayout.add(image, title);

		setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1), new FormLayout.ResponsiveStep("600px", 2));
		add(ipAgg1, ipAgg2);
		add(subnets, serviceOrRegional);
		add(remark);

		binder.forField(ipAgg1)
				.bind(InvDhcpIp::getIpAggBlock1, (InvDhcpIp invDhcpIp, String value) -> {
					if (!"".equals(value.trim()))
						invDhcpIp.setIpAggBlock1(value.trim());
				});

		binder.forField(ipAgg2)
				.bind(InvDhcpIp::getIpAggBlock2, (InvDhcpIp invDhcpIp, String value) -> {
					if (!"".equals(value.trim()))
						invDhcpIp.setIpAggBlock2(value.trim());
				});

		binder.forField(subnets)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.bind(InvDhcpIp::getSubnets, (InvDhcpIp invDhcpIp, String value) -> {
					if (!"".equals(value.trim()))
						invDhcpIp.setSubnets(value.trim());
				});

		binder.forField(serviceOrRegional).bind(InvDhcpIp::getServiceOrRegional,
				(InvDhcpIp invDhcpIp, String value) -> {
					if (!"".equals(value.trim()))
						invDhcpIp.setServiceOrRegional(value.trim());
				});

		binder.forField(remark).bind(InvDhcpIp::getRemark, (InvDhcpIp invDhcpIp, String value) -> {
			if (!"".equals(value.trim()))
				invDhcpIp.setRemark(value.trim());
		});
	}
}
