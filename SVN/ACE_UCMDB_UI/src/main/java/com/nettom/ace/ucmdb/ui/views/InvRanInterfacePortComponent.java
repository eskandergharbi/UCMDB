package com.nettom.ace.ucmdb.ui.views;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
import com.nettom.ace.ucmdb.domain.dto.LightSubInterface;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvSubInterface;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvIPData;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvSubInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterfacePort;
import com.nettom.ace.ucmdb.domain.model.view.logical.QInvLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.validation.BeanConverter;
import com.nettom.ace.ucmdb.domain.validation.BeanValidation;
import com.nettom.ace.ucmdb.ui.ImageConstant;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Path;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.editor.Editor;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.H5;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.function.ValueProvider;

public class InvRanInterfacePortComponent extends VerticalLayout {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;



	private static final String SUB_INTERFACE_INDEX = getTranslation("ucmdb.form.ran.interface.sub.interface.index");

	private static final String IP = getTranslation("ucmdb.form.ran.interface.ip");

	private static final String SUBNET = getTranslation("ucmdb.form.ran.interface.subnet");

	private static final String GATEWAY = getTranslation("ucmdb.form.ran.interface.gateway");

	private static final String VLAN = getTranslation("ucmdb.form.ran.interface.vlan");

	private static final String ADDITIONAL_INFORMATION = getTranslation("ucmdb.form.ran.interface.additional.information");

	private static final String IS_VIRTUAL = getTranslation("ucmdb.form.ran.interface.is.virtual");
	private static final String  LOGICAL=getTranslation("ucmdb.logical");
	private static final String PHYSICAL=getTranslation("ucmdb.physical");
	private static final String VIRTUAL=getTranslation("ucmdb.virtual");
	private static final String CHOOSE_TYPE= getTranslation("ucmdb.choose.type");

	public static final String DELETE_ITEM = getTranslation("ucmdb.view.delete.item");
	public static final String DELETE_CONFIRM_MESSAGE = getTranslation("ucmdb.view.delete.confirm.message");

	public static final String DELETE_BTN = getTranslation("ucmdb.view.btn.delete");
	public static final String CANCEL_BTN = getTranslation("ucmdb.ui.page.button.cancel");
	public static final String DELETE_MESSAGE = getTranslation("ucmdb.view.delete-item");
	static final String CONFIRM_BUTTON = getTranslation("ace.ucmdb.form.button.save");
	protected static final String BUTTON_CANCEL = getTranslation("ace.ucmdb.form.button.cancel");
	protected static final String SAVE_CHANGE_BUTTON = getTranslation("ace.ucmdb.form.button.save.change");
	private Grid<InvRanInterfacePort> portGrid;
	private MultiComboBox<String> chooseType;
	private ComboBox<LightNodeInterface>  physicalPortCombo;
	public ComboBox<LightNodeInterface> logicalPortCombo;
	private ComboBox<LightSubInterface> subInterfaceLogCombo;
	private ComboBox<LightSubInterface> subInterfacePhyCombo;
	private FormLayout form ;
	private H5 title;
	private List<InvRanInterfacePort> interfacePorts;
	private String participantId;
	private InvNetworkElement networkElement;
	private String invNodeId;
	private PossibleNodeType nodeType;
	private RanInterfaceTransmissionTechnology technology;
	private boolean isPhysicalExist=false;
	private boolean isVirtualExist=false;
	private Button	newBtnPhysicalPort;
	private Button	newBtnLogicalPort;
	private Button	newBtnSubPhysicalPort;
	private Button	newBtnSubLogicalPort;
	public InvRanInterfacePortComponent(String physicalName,String subPhysicalName,String logicalName,String titleS,String subLogicalName,String participantId,InvNetworkElement networkElement,RanInterfaceTransmissionTechnology technology,String invNodeId,PossibleNodeType nodeType ) {
		super();
		this.title=new H5(titleS);
		this.participantId=participantId;
		this.invNodeId=invNodeId;
		this.networkElement=networkElement;
		this.nodeType=nodeType;
		isPhysicalExist=false;
		isVirtualExist=false;
		/*if (PossibleNodeType.SRanController.equals(nodeType) || PossibleNodeType.RanBs.equals(nodeType))  {
			if(invNodeId!=null) {
				this.networkElement  = UcmdbServices.getInstance().getInvNetworkElementService().
						findAnyMatching(QInvNetworkElement.invNetworkElement.versionId
								.eq(UcmdbConstantUtils.getSelectedVersionId())
								.and(QInvNetworkElement.invNetworkElement.id.eq(invNodeId))).stream().findFirst().orElse(null);
				if(this.networkElement ==null) {
					this.invNodeId=null;
					this.participantId=null;}

			}
		}else {
			if(nodeId!=null) {
				this.networkElement  = UcmdbServices.getInstance().getInvNetworkElementService().
						findAnyMatching(QInvNetworkElement.invNetworkElement.versionId
								.eq(UcmdbConstantUtils.getSelectedVersionId())
								.and(QInvNetworkElement.invNetworkElement.id.eq(nodeId))).stream().findFirst().orElse(null);
				if(this.networkElement ==null) {
					this.nodeId=null;
					this.participantId=null;}

			}}*/

		this.technology=technology;

		form = new FormLayout();

		form.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		form.add(title,3);
		physicalPortCombo=new ComboBox<LightNodeInterface>(physicalName);
		newBtnPhysicalPort = new Button("", VaadinIcon.PLUS.create());
		FormLayout form1 = new FormLayout();
		form1.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		HorizontalLayout hl1=new HorizontalLayout();
		hl1.setAlignItems(Alignment.BASELINE);
		hl1.add(newBtnPhysicalPort);

		form1.add(physicalPortCombo,hl1);
		subInterfacePhyCombo = new ComboBox<LightSubInterface>(subPhysicalName);
		newBtnSubPhysicalPort = new Button("", VaadinIcon.PLUS.create());
		FormLayout form2 = new FormLayout();
		form2.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		HorizontalLayout hl=new HorizontalLayout();
		hl.setAlignItems(Alignment.BASELINE);
		hl.add(newBtnSubPhysicalPort);
		form2.add(subInterfacePhyCombo,hl);

		logicalPortCombo = new ComboBox<LightNodeInterface>(logicalName);
		newBtnLogicalPort = new Button("", VaadinIcon.PLUS.create());
		FormLayout form3 = new FormLayout();
		form3.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		HorizontalLayout hl3=new HorizontalLayout();
		hl3.setAlignItems(Alignment.BASELINE);
		hl3.add(newBtnLogicalPort);
		form3.add(logicalPortCombo,hl3);

		subInterfaceLogCombo = new ComboBox<LightSubInterface>(subLogicalName);
		newBtnSubLogicalPort = new Button("", VaadinIcon.PLUS.create());
		FormLayout form4 = new FormLayout();
		form4.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		HorizontalLayout hl4=new HorizontalLayout();
		hl4.setAlignItems(Alignment.BASELINE);
		hl4.add(newBtnSubLogicalPort);
		form4.add(subInterfaceLogCombo,hl4);
		portGrid=new Grid<InvRanInterfacePort>();
		form1.getStyle().set("visibility", "hidden");
		form2.getStyle().set("visibility", "hidden");
		form3.getStyle().set("visibility", "hidden");
		form4.getStyle().set("visibility", "hidden");
		chooseType = new MultiComboBox<String>(CHOOSE_TYPE);
		chooseType.setItems(Arrays.asList(PHYSICAL,LOGICAL));
		chooseType.addValueChangeListener(listener->{
			if(chooseType.getValue().contains(LOGICAL)) {
				form3.getStyle().set("visibility", "visible");
				form4.getStyle().set("visibility", "visible");

			}else {
				form3.getStyle().set("visibility", "hidden");
				form4.getStyle().set("visibility", "hidden");
			}
			if(chooseType.getValue().contains(PHYSICAL)) {
				form1.getStyle().set("visibility", "visible");
				form2.getStyle().set("visibility", "visible");

			}else{
				form1.getStyle().set("visibility", "hidden");
				form2.getStyle().set("visibility", "hidden");
			}
		});
		fillPorts();
		fillLogicalPort();
		fillPhysicalPortCombo() ;
		buildPortsGrid();
		form.add(chooseType,form1,form3);
		TextField text= new TextField();
		text.setEnabled(false);
		form.add(text,form2,form4 );
		form.add(portGrid,3);
		physicalPortCombo.addValueChangeListener(listener ->{
			fillSubPhysicalCombo();
		});
		newBtnPhysicalPort.addClickListener(listener->{
			showPhysicalConfigurationInvNode(physicalPortCombo.getValue());


		});
		newBtnSubPhysicalPort.addClickListener(listener->{
			InvSubInterface invSubInterface = UcmdbServiceProvider.getInstance().getInvSubInterfaceService().loadById(subInterfacePhyCombo.getValue().getId());
			showPhysicalConfigurationInvSub(invSubInterface);




		});
		logicalPortCombo.addValueChangeListener(listener->{

			fillSubLogicalCombo();
		});
		newBtnLogicalPort.addClickListener(listener->{

			InvLogicalInterface invLogicalInterface = UcmdbServiceProvider.getInstance().getInvLogicalInterfaceService()
					.loadById(logicalPortCombo.getValue().getId());

			int rowIndex = getRanLogicalInterfacePortByPortKey(logicalPortCombo.getValue().getInterfaceName(), null);
			if(rowIndex >= 0)
				updateRanVirtualInterfacePortRow(rowIndex, invLogicalInterface, null);
			else
				createNewRow(invLogicalInterface, null);


		});

		newBtnSubLogicalPort.addClickListener(listener->{
			InvSubInterface invSubInterface = UcmdbServiceProvider.getInstance().getInvSubInterfaceService().loadById(subInterfaceLogCombo.getValue().getId());

			String interfaceName = invSubInterface.getInterfaceName();
			Integer subInterfaceIndex = invSubInterface.getSubInterfaceIndex();//unique
			InvLogicalInterface invLogicalInterface = UcmdbServices.getInstance()
					.getInvLogicalInterfaceService()
					.loadById(subInterfaceLogCombo.getValue().getNodeInterfaceId());
			int rowIndex = getRanLogicalInterfacePortByPortKey(interfaceName, subInterfaceIndex);
			if(rowIndex >= 0)
				updateRanVirtualInterfacePortRow(rowIndex, invLogicalInterface, subInterfaceIndex);
			else
				createNewRow(invLogicalInterface, subInterfaceIndex);


		});

		add(form);
	}





	private void fillLogicalPort() {
		if (PossibleNodeType.SRanController.equals(nodeType) || PossibleNodeType.RanBs.equals(nodeType))  {
			logicalPortCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightLogicalInterfaces(UcmdbConstantUtils.getSelectedVersionId(),
							invNodeId));
		}else {
			logicalPortCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightLogicalInterfaces(UcmdbConstantUtils.getSelectedVersionId(),
							networkElement==null?"":networkElement.getId()));
		}
		logicalPortCombo.setItemLabelGenerator(new ItemLabelGenerator<LightNodeInterface>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(LightNodeInterface item) {
				if (item != null && item.getInterfaceName() != null)
					return item.getInterfaceName();

				return "";
			}
		});
	}
	private void fillSubLogicalCombo() {

		String nodeInterfaceId=logicalPortCombo.getValue()==null?"":logicalPortCombo.getValue().getId();
		if (PossibleNodeType.SRanController.equals(nodeType) || PossibleNodeType.RanBs.equals(nodeType))  {

			subInterfaceLogCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchInvSubInterfaces(UcmdbConstantUtils.getSelectedVersionId(),
							invNodeId,nodeInterfaceId));
		}else {
			subInterfaceLogCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchInvSubInterfaces(UcmdbConstantUtils.getSelectedVersionId(),
							networkElement==null?"":networkElement.getId(),nodeInterfaceId));
		}
		subInterfaceLogCombo.setItemLabelGenerator(new ItemLabelGenerator<LightSubInterface>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(LightSubInterface item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});


	}
	private void fillPhysicalPortCombo() {
		if (PossibleNodeType.SRanController.equals(nodeType) || PossibleNodeType.RanBs.equals(nodeType))  {

			physicalPortCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightNodeInterfaces(UcmdbConstantUtils.getSelectedVersionId(),
							invNodeId));
			physicalPortCombo.setItemLabelGenerator(new ItemLabelGenerator<LightNodeInterface>() {

				private static final long serialVersionUID = 1L;

				@Override
				public String apply(LightNodeInterface item) {
					if (item != null && item.getInterfaceName() != null)
						return item.getInterfaceName();

					return "";
				}
			});
		}else {
			physicalPortCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightNodeInterfaces(UcmdbConstantUtils.getSelectedVersionId(),
							networkElement==null?"":networkElement.getId()));
			physicalPortCombo.setItemLabelGenerator(new ItemLabelGenerator<LightNodeInterface>() {

				private static final long serialVersionUID = 1L;

				@Override
				public String apply(LightNodeInterface item) {
					if (item != null && item.getInterfaceName() != null)
						return item.getInterfaceName();

					return "";
				}
			});
		}


	}
	private void fillSubPhysicalCombo() {
		String nodeInterfaceId=physicalPortCombo.getValue()==null?"":physicalPortCombo.getValue().getId();
		if (PossibleNodeType.SRanController.equals(nodeType) || PossibleNodeType.RanBs.equals(nodeType))  {

			subInterfacePhyCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchInvSubInterfaces(UcmdbConstantUtils.getSelectedVersionId(),
							invNodeId,nodeInterfaceId));
		}else {
			subInterfacePhyCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchInvSubInterfaces(UcmdbConstantUtils.getSelectedVersionId(),
							networkElement==null?"":networkElement.getId(),nodeInterfaceId));
		}
		subInterfacePhyCombo.setItemLabelGenerator(new ItemLabelGenerator<LightSubInterface>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(LightSubInterface item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});
	}
	private void fillPorts() {
		interfacePorts=UcmdbServices.getInstance().getInvRanInterfacePortService().findbyParticipantId(participantId);
		interfacePorts.forEach(inter->{
			if(inter.getDtype().equals(VIRTUAL)) {
				isVirtualExist=true;
				String bdId=inter.getPortKey();
				InvLogicalInterface invLogicalInterface = UcmdbServices.getInstance()
						.getInvLogicalInterfaceService().findAnyMatching(QInvLogicalInterface
								.invLogicalInterface.id.eq(bdId)).stream().findFirst().orElse(null);
				if(invLogicalInterface!=null)
					inter.setPortKey(invLogicalInterface.getInterfaceName());

			}else if(inter.getDtype().equals(PHYSICAL)) {
				isPhysicalExist=true;
			}
		});


		Set<String> defaultValues = new HashSet<String>();
		if(isVirtualExist)
			defaultValues.add(LOGICAL);
		if(isPhysicalExist)
			defaultValues.add(PHYSICAL);
		chooseType.setValue(defaultValues);

	}
	public void setEnabledPort(boolean isEnabled) {
		chooseType.setEnabled(isEnabled);
	}
	private void buildPortsGrid() {
		portGrid.setWidthFull();
		portGrid.addComponentColumn(item -> {
			IronIcon trashIcon = new IronIcon(ImageConstant.VAADIN, ImageConstant.TRASH_ICON);
			Button deleteButton = new Button(trashIcon);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_SMALL);
			deleteButton.getElement().setAttribute("title", getTranslation("ucmdb.view.delete.element"));


			deleteButton.addClickListener(event -> {
				Dialog deleteDialog = new Dialog();
				deleteDialog.setDraggable(true);
				deleteDialog.setCloseOnEsc(true);
				deleteDialog.setResizable(true);

				H4 title = new H4(DELETE_ITEM);

				Span confirmMessage = new Span(DELETE_CONFIRM_MESSAGE);

				Button cancel = new Button(CANCEL_BTN, event1 -> {
					deleteDialog.close();
				});

				Button confirm = new Button(DELETE_BTN, event1 -> {
					interfacePorts.remove(item);
					portGrid.getDataProvider().refreshAll();
					deleteDialog.close();
				});

				confirm.addThemeVariants(ButtonVariant.LUMO_ERROR);

				HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
				layout.setJustifyContentMode(JustifyContentMode.END);

				deleteDialog.add(title, new Paragraph(), confirmMessage, new Paragraph(), layout);
				deleteDialog.open();



			});
			return deleteButton;
		}).setFlexGrow(0);
		portGrid.setItems(interfacePorts);
		addColumn(portGrid,InvRanInterfacePort::getPortKey,"PORT_NAME",title.getText(),null);

		addColumn(portGrid,InvRanInterfacePort::getSubInterfaceIndex,"SUB_INTERFACE_INDEX",SUB_INTERFACE_INDEX,null);
		addColumn(portGrid,InvRanInterfacePort::getIp,"IP",IP,null);
		addColumn(portGrid,InvRanInterfacePort::getSubnet,"SUBNET",SUBNET,null);
		addColumn(portGrid,InvRanInterfacePort::getGateway,"GATEWAY",GATEWAY,null);
		addColumn(portGrid,  port -> isIpAsTechnology() ? port.getVlan() : null,"VLAN",VLAN,null);
		addColumn(portGrid,InvRanInterfacePort::getVirtual,"IS_VIRTUAL",IS_VIRTUAL,null);
		Grid.Column<InvRanInterfacePort> editableColumn = portGrid.addColumn(InvRanInterfacePort::getAdditionalInfo)
				.setHeader(ADDITIONAL_INFORMATION);

		Editor<InvRanInterfacePort> editor = portGrid.getEditor();
		Binder<InvRanInterfacePort> binder = new Binder<>(InvRanInterfacePort.class);
		editor.setBinder(binder);

		TextField editField = new TextField();
		binder.bind(editField, InvRanInterfacePort::getAdditionalInfo, InvRanInterfacePort::setAdditionalInfo);

		editableColumn.setEditorComponent(editField);

		portGrid.addItemDoubleClickListener(event -> {
			editor.editItem(event.getItem());
			editField.focus();
		});

		editor.addSaveListener(event -> {
			portGrid.getDataProvider().refreshItem(event.getItem());
		});

		portGrid.setHeightByRows(true);
		portGrid.setHeight("200px");
		portGrid.getElement().getStyle().set("overflow", "auto");

	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	protected <T, V> void addColumn(Grid<InvRanInterfacePort> grid,ValueProvider<InvRanInterfacePort, V> valueProvider, String columnKey,
			String columnHeader,Path<?> filterPath) {
		grid.addColumn(valueProvider)
		.setKey(columnKey).setHeader(columnHeader).setAutoWidth(true)
		.setSortable(true)
		.setResizable(true);

	}
	public void portGridRefresh(List<InvRanInterfacePort> items) {

		portGrid.setItems(items);

	}
	public List<InvRanInterfacePort> getVirtualPort(){
		return interfacePorts.stream().filter(inter->inter.getDtype().equals(VIRTUAL)).collect(Collectors.toList());
	}
	public List<InvRanInterfacePort> getPhysicalPort(){
		return interfacePorts.stream().filter(inter->inter.getDtype().equals(PHYSICAL)).collect(Collectors.toList());
	}
	public void refresh(String participantId, InvNetworkElement networkElement, String invNodeId, PossibleNodeType destinationNodeType) {
		this.participantId = participantId;
		this.networkElement  = networkElement;
		this.invNodeId=invNodeId;
		nodeType=destinationNodeType;
		fillPorts();
		chooseType.clear();
		portGrid.setItems(interfacePorts);
		fillPhysicalPortCombo();
		fillLogicalPort() ;

	}
	private boolean isIpAsTechnology() {
		return technology != null && technology.equals(RanInterfaceTransmissionTechnology.IP);
	}
	public void updateGrid() {
		// TODO to be implemented

	}
	public  Integer toInteger(Object num)
	{
		try
		{
			Integer value = BeanValidation.convertToInteger(num.toString());
			return value;
		}
		catch(Exception e)
		{
		}
		return null;
	}
	public int getRanLogicalInterfacePortByPortKey(String portKey, Integer subInterfaceIndex) {
		String portId = portKey + (subInterfaceIndex == null ? "" : "_" + subInterfaceIndex);
		for (int i = 0; i < getVirtualPort().size(); i++)
		{
			InvRanInterfacePort ranLogicalInterfacePort = getVirtualPort().get(i);
			if(ranLogicalInterfacePort.toString().equals(portId))
				return i;
		}

		return -1;
	}
	/*	public String getLogicalInterfaceName(String interfaceName)
	{
		return interfaceName.indexOf(".") == -1 ? interfaceName : interfaceName.substring(0, interfaceName.indexOf("."));
	}

	public Integer getSubInterfaceIndex(String interfaceName)
	{
		return interfaceName.indexOf(".") == -1  ? null : toInteger(interfaceName.substring(interfaceName.indexOf(".")+1));
	}*/
	public void updateRanVirtualInterfacePortRow(int rowIndex,InvLogicalInterface logicalInterface, Integer subInterfaceIndex)
	{
		if(rowIndex>=0)
		{
			InvRanInterfacePort ranLogicalInterfacePort = interfacePorts.get(rowIndex);
			if(ranLogicalInterfacePort.getDtype().equals(VIRTUAL))
			{
				updateVirtualInterfaceFromLogicalInterface( ranLogicalInterfacePort, logicalInterface, subInterfaceIndex,rowIndex);

			}
		}
	}
	private void updateVirtualInterfaceFromLogicalInterface(InvRanInterfacePort interfacePort, InvLogicalInterface logicalInterface, Integer subInterfaceIndex,int rowIndex) {

		if(subInterfaceIndex != null)
		{
			InvSubInterface subInterface = UcmdbServices.getInstance().getInvSubInterfaceService()
					.findAnyMatching(QInvSubInterface
							.invSubInterface.versionId.eq(UcmdbConstantUtils.getSelectedVersionId())
							.and(QInvSubInterface
									.invSubInterface.nodeInterfaceId.eq(logicalInterface.getId()))
							.and(QInvSubInterface.invSubInterface.subInterfaceIndex.eq(subInterfaceIndex))).stream().findFirst().orElse(null);
			if(subInterface !=null && subInterface.getIpDataId()!=null)
			{

				InvIPData invIpData = UcmdbServices.getInstance().getInvIPDataService()
						.findAnyMatching(QInvIPData
								.invIPData.versionId.eq(UcmdbConstantUtils.getSelectedVersionId())
								.and(QInvIPData
										.invIPData.id.eq(subInterface.getIpDataId()))).stream().findFirst().orElse(null);
				if(invIpData != null)
				{
					interfacePort.setIp(invIpData.getIpAddress());
					interfacePort.setSubnet(invIpData.getMask());
					interfacePort.setGateway(invIpData.getGateway());
					interfacePort.setVlan(toInteger(subInterface.getVlanId()));
				}


			}

		}
		else
		{
			if(logicalInterface.getIpDataId() != null)
			{

				InvIPData invIpData = UcmdbServices.getInstance().getInvIPDataService()
						.findAnyMatching(QInvIPData
								.invIPData.versionId.eq(UcmdbConstantUtils.getSelectedVersionId())
								.and(QInvIPData
										.invIPData.id.eq(logicalInterface.getIpDataId()))).stream().findFirst().orElse(null);

				interfacePort.setIp(invIpData.getIpAddress());
				interfacePort.setSubnet(invIpData.getMask());
				interfacePort.setGateway(invIpData.getGateway());
			}

			String vlanValue=null;
			if(logicalInterface.getVlanSetTrunk() != null  && (logicalInterface.getIsDeviceManagement() || (!logicalInterface.getVlanSetTrunk().isEmpty())))
			{
				String[] values = logicalInterface.getVlanSetTrunk().split(",");
				if(values.length>0)
					vlanValue = values[0];

			}
			else
				vlanValue = logicalInterface.getVlanId();

			if(vlanValue != null)
				interfacePort.setVlan(BeanConverter.toInteger(vlanValue));
		}

		interfacePort.setSubInterfaceIndex(subInterfaceIndex);
		interfacePort.setDtype(VIRTUAL);
		if(rowIndex!=-1) {
			interfacePorts.remove(rowIndex);
			interfacePorts.add(rowIndex, interfacePort);
		}else {
			interfacePorts.add( interfacePort);
		}
		portGridRefresh(interfacePorts);
	}
	private void createNewRow(InvLogicalInterface logicalInterface, Integer subInterfaceIndex)
	{
		InvRanInterfacePort interfacePort = new InvRanInterfacePort();
		String interfaceName = logicalInterface.getInterfaceName();
		//if(subInterfaceIndex != null)
		//	interfaceName = interfaceName.substring(0, interfaceName.indexOf("."));
		interfacePort.setPortKey(interfaceName);
		updateVirtualInterfaceFromLogicalInterface(interfacePort, logicalInterface, subInterfaceIndex,-1);


	}

	private void showPhysicalConfigurationInvSub(InvSubInterface invSubInterface ) {
		String key = "";
		Integer index = null, vlan = null;
		String ip = null, mask = null;
		String gateway = null;

		index = invSubInterface.getSubInterfaceIndex();
		if(invSubInterface.getIpDataId() != null)
		{
			InvIPData invIpData = UcmdbServices.getInstance().getInvIPDataService()
					.findAnyMatching(QInvIPData
							.invIPData.versionId.eq(UcmdbConstantUtils.getSelectedVersionId())
							.and(QInvIPData
									.invIPData.id.eq(invSubInterface.getIpDataId()))).stream().findFirst().orElse(null);

			ip = invIpData.getIpAddress();
			mask = invIpData.getMask();
			gateway = invIpData.getGateway();
			vlan = BeanConverter.toInteger(invSubInterface.getVlanId());
		}

		String name= invSubInterface.getName().substring(0, invSubInterface.getName().indexOf("."));
		String[] tokens = name.split(" ");
		if(tokens.length>=2)
			name = tokens[1];
		key = networkElement.getNodeName() + "_" + name.replace("/", "_");




		fillPhysical(key, index, vlan, ip, mask, gateway);
	}
	private void showPhysicalConfigurationInvNode(LightNodeInterface nodeInterface ) {
		InvNodeInterface invNodeInterface=UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(nodeInterface.getId());
		String key = "";
		Integer index = null, vlan = null;
		String ip = null, mask = null;
		String gateway = null;
		key = networkElement.getNodeName()+ "_"+invNodeInterface.getNodeIndex().replace("/", "_");
		if(invNodeInterface.getIpDataId() != null)

		{
			InvIPData invIpData = UcmdbServices.getInstance().getInvIPDataService()
					.findAnyMatching(QInvIPData
							.invIPData.versionId.eq(UcmdbConstantUtils.getSelectedVersionId())
							.and(QInvIPData
									.invIPData.id.eq(invNodeInterface.getIpDataId()))).stream().findFirst().orElse(null);


			ip = invIpData.getIpAddress();
			mask = invIpData.getMask();
			gateway = invIpData.getGateway();
			vlan = toInteger(invNodeInterface.getVlanId());
		}



		fillPhysical(key, index, vlan, ip, mask, gateway);
	}
	private void fillPhysical(String key, Integer index, Integer vlan, String ip, String mask, String gateway) {
		InvRanInterfacePort port = new InvRanInterfacePort();
		port.setPortKey(key);
		port.setSubInterfaceIndex(index);
		port.setIp(ip);
		port.setSubnet(mask);
		port.setGateway(gateway);
		port.setVlan(vlan);
		port.setParticipantId(participantId);
		port.setDtype(PHYSICAL);
		if(IsPortDuplicated(getPhysicalPort(), port)!=-1)
			return;
		interfacePorts.add( port);
		portGridRefresh(interfacePorts);
	}
	private int IsPortDuplicated(List<InvRanInterfacePort> ports, InvRanInterfacePort portTobeChecked)
	{
		for(int i=0;i< ports.size();i++)
		{
			if(portTobeChecked.getPortKey().equals(ports.get(i).getPortKey()))
			{
				if((ports.get(i).getSubInterfaceIndex() == null && portTobeChecked.getSubInterfaceIndex() == null) ||
						(ports.get(i).getSubInterfaceIndex() != null && portTobeChecked.getSubInterfaceIndex() != null && portTobeChecked.getSubInterfaceIndex().equals(ports.get(i).getSubInterfaceIndex())))
					return i;
			}
		}
		return -1;
	}





}
