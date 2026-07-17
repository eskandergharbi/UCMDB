package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvLogicalInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.IPv6AddressField;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.ValidationResult;

public class DeviceManagementForm extends CommonEditForm<InvLogicalInterface> {

    private static final long serialVersionUID = 1L;

    private TextField idField, nameField, vlanField, descriptionField, gatewayV6Field, lineStateField;
    private NumberField actualDemandField, prefixField, linkLocalAddressPrefixField;
    private IpAddressField ipField, subnetMaskField, gatewayField;
    private IPv6AddressField ipV6Field, linkLocalField;
    private ComboBox<AdminStatus> adminStatusCombo;
    private ComboBox<InterfaceState> interfaceStateCombo;
    private H3 title = new H3();
    private HorizontalLayout layoutTitle = new HorizontalLayout();

    private static final String NAME = getTranslation("ucmdb.device.ip.mamagement.name");
    private static final String IP_ADDRESS = getTranslation("ucmdb.device.ip.mamagement.ip.address");
    private static final String SUBNET_MASK = getTranslation("ucmdb.device.ip.mamagement.subnet.mask");
    private static final String GATEWAY = getTranslation("ucmdb.device.ip.mamagement.gateway");
    private static final String VLAN = getTranslation("ucmdb.device.ip.mamagement.vlan");
    private static final String DESCRIPTION = getTranslation("ucmdb.device.ip.mamagement.description");
    private static final String ACTUAL_DEMAND = getTranslation("ucmdb.device.ip.mamagement.actual.demand");
    private static final String IP_V6_ADDRESS = getTranslation("ucmdb.device.ip.mamagement.ipv6.address");
    private static final String PREFIX = getTranslation("ucmdb.device.ip.mamagement.prefix");
    private static final String GATEWAY_V6 = getTranslation("ucmdb.device.ip.mamagement.gateway.v6");
    private static final String LINK_LOCAL = getTranslation("ucmdb.device.ip.mamagement.link.local");
    private static final String ROUTE_DOMAIN = getTranslation("ucmdb.device.ip.mamagement.route.domain");
    private static final String LINK_LOCAL_PREFIX = getTranslation("ucmdb.device.ip.mamagement.linklocal.prefix");
    private static final String LINE_STATE = getTranslation("ucmdb.device.ip.mamagement.line.state");
    private static final String ADMIN_STATUS = getTranslation("ucmdb.device.ip.mamagement.admin.status");
    private static final String NEW_DEVICE_IP_MANAGEMENT = getTranslation("ucmdb.device.ip.new.device.ip.mamagement");
    private static final String EDIT_DEVICE_IP_MANAGEMENT = getTranslation("ucmdb.device.ip.edit.device.ip.mamagement");
    private static final String VALIDATE_VLAN_SET_TRUNK = getTranslation("ucmdb.error.validate.vlanSetTrunk");

    public DeviceManagementForm(InvLogicalInterfaceService service, String elementId, PossibleNodeType nodeType) {
        layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
        layoutTitle.add(title);

        idField = new TextField();
        nameField = new TextField(NAME); nameField.setWidthFull();
        ipField = new IpAddressField(IP_ADDRESS); ipField.setShowPrefix(false); ipField.setWidthFull();
        subnetMaskField = new IpAddressField(SUBNET_MASK); subnetMaskField.setShowPrefix(false); subnetMaskField.setWidthFull();
        gatewayField = new IpAddressField(GATEWAY); gatewayField.setShowPrefix(false); gatewayField.setWidthFull();
        vlanField = new TextField(VLAN); vlanField.setWidthFull();
        descriptionField = new TextField(DESCRIPTION); descriptionField.setWidthFull();
        actualDemandField = new NumberField(ACTUAL_DEMAND); actualDemandField.setWidthFull();
        linkLocalField = new IPv6AddressField(LINK_LOCAL); linkLocalField.setWidthFull();
        ipV6Field = new IPv6AddressField(IP_V6_ADDRESS); ipV6Field.setWidthFull();
        prefixField = new NumberField(PREFIX); prefixField.setWidthFull();
        linkLocalAddressPrefixField = new NumberField(ROUTE_DOMAIN); linkLocalAddressPrefixField.setWidthFull();
        gatewayV6Field = new TextField(GATEWAY_V6); gatewayV6Field.setWidthFull();
        adminStatusCombo = new ComboBox<AdminStatus>(LINK_LOCAL_PREFIX); adminStatusCombo.setItems(AdminStatus.SHUTDOWN, AdminStatus.NOSHUTDOWN); adminStatusCombo.setWidthFull();
        interfaceStateCombo = new ComboBox<InterfaceState>(ADMIN_STATUS); interfaceStateCombo.setItems(InterfaceState.UP, InterfaceState.DOWN, InterfaceState.DOWNDISABLED, InterfaceState.DOWNNOTCONNECTED, InterfaceState.DOWNMONITORING, InterfaceState.DOWNERRDISABLED, InterfaceState.DOWNFAULTY); interfaceStateCombo.setWidthFull();
        lineStateField = new TextField(LINE_STATE); lineStateField.setEnabled(false); lineStateField.setWidthFull();

     // --- BINDERS ---

        binder.forField(idField)
            .bind(
                InvLogicalInterface::getId,
                (inv, value) -> {
                    if (value != null && !value.trim().isEmpty()) {
                        inv.setId(value.trim());
                    }
                }
            );

     // ---------- NAME ----------
        binder.forField(nameField)
              .withValidator((value, context) -> {
                  if (value == null || value.trim().isEmpty()) {
                      return ValidationResult.error(getTranslation("ucmdb.error.name.required"));
                  }
                  try {
                      service.validateName(idField.getValue(), value.trim(), getSelectedVersionId());
                      return ValidationResult.ok();
                  } catch (Exception ex) {
                      return ValidationResult.error(ex.getMessage());
                  }
              })
              .bind(
                  InvLogicalInterface::getInterfaceName,
                  (inv, value) -> inv.setInterfaceName(value != null ? value.trim() : null)
              );

        /* ---------- IPv4 ---------- */

        binder.forField(ipField)
            .withValidator((value, ctx) -> {
                String ipv6 = ipV6Field.getValue();
                String linkLocal = linkLocalField.getValue();

                boolean hasIPv6 = ipv6 != null && !ipv6.trim().isEmpty()
                        && !"0000:0000:0000:0000:0000:0000:0000:0000".equals(ipv6);
                boolean hasLinkLocal = linkLocal != null && !linkLocal.trim().isEmpty()
                        && !"0000:0000:0000:0000:0000:0000:0000:0000".equals(linkLocal);

                boolean emptyIPv4 = value == null || value.trim().isEmpty() || "0.0.0.0".equals(value);

                if (emptyIPv4 && !hasIPv6 && !hasLinkLocal) {
                    return ValidationResult.error(
                            getTranslation("ucmdb.error.ipAddress.shouldBeFilled"));
                }
                return ValidationResult.ok();
            })
            .bind(InvLogicalInterface::getIpAddress,
                  InvLogicalInterface::setIpAddress);

        binder.forField(subnetMaskField)
            .withValidator((value, ctx) -> {
                String ip = ipField.getValue();
                boolean hasIPv4 = ip != null && !ip.trim().isEmpty() && !"0.0.0.0".equals(ip);

                if (hasIPv4 && (value == null || value.trim().isEmpty() || "0.0.0.0".equals(value))) {
                    return ValidationResult.error(
                            getTranslation("ucmdb.error.mask.shouldBeFilled"));
                }
                return ValidationResult.ok();
            })
            .bind(InvLogicalInterface::getMask,
                  InvLogicalInterface::setMask);

        binder.forField(gatewayField)
            .bind(InvLogicalInterface::getGateway,
                  InvLogicalInterface::setGateway);

        /* ---------- VLAN ---------- */

        binder.forField(vlanField)
            .withValidator((value, ctx) -> {
                try {
                    UcmdbServiceProvider.getInstance()
                            .getLogicalInterfaceService()
                            .validateVlanIdsSetTrunk(idField.getValue());
                    return ValidationResult.ok();
                } catch (Exception ex) {
                    return ValidationResult.error(VALIDATE_VLAN_SET_TRUNK);
                }
            })
            .bind(InvLogicalInterface::getVlanSetTrunk,
                  InvLogicalInterface::setVlanSetTrunk);

        /* ---------- Misc ---------- */

        binder.forField(descriptionField)
            .bind(InvLogicalInterface::getDescription,
                  InvLogicalInterface::setDescription);

        binder.forField(actualDemandField)
            .bind(
                inv -> inv.getActualDemandsMbps() == null
                        ? null
                        : inv.getActualDemandsMbps().doubleValue(),
                (inv, value) -> {
                    if (value != null) {
                        inv.setActualDemandsMbps(value.floatValue());
                    }
                }
            );

        /* ---------- IPv6 ---------- */

        binder.forField(ipV6Field)
            .withValidator((value, ctx) -> {
                String ipv4 = ipField.getValue();
                String linkLocal = linkLocalField.getValue();

                boolean hasIPv4 = ipv4 != null && !ipv4.trim().isEmpty() && !"0.0.0.0".equals(ipv4);
                boolean hasLinkLocal = linkLocal != null && !linkLocal.trim().isEmpty()
                        && !"0000:0000:0000:0000:0000:0000:0000:0000".equals(linkLocal);

                boolean emptyIPv6 = value == null || value.trim().isEmpty()
                        || "0000:0000:0000:0000:0000:0000:0000:0000".equals(value);

                if (emptyIPv6 && !hasIPv4 && !hasLinkLocal) {
                    return ValidationResult.error(
                            getTranslation("ucmdb.error.ipAddress.v6.shouldBeFilled"));
                }
                return ValidationResult.ok();
            })
            .bind(InvLogicalInterface::getIpAddressV6,
                  InvLogicalInterface::setIpAddressV6);

        binder.forField(prefixField)
            .withValidator((value, ctx) -> {
                String ipv6 = ipV6Field.getValue();
                boolean hasIPv6 = ipv6 != null && !ipv6.trim().isEmpty()
                        && !"0000:0000:0000:0000:0000:0000:0000:0000".equals(ipv6);

                if (hasIPv6) {
                    if (value == null) {
                        return ValidationResult.error(
                                getTranslation("ucmdb.exception.prefix.shouldBeFilled"));
                    }
                    if (value < 0 || value > 128) {
                        return ValidationResult.error(
                                getTranslation("ucmdb.exception.prefix.shouldBeBetween"));
                    }
                }
                return ValidationResult.ok();
            })
            .bind(
                inv -> inv.getPrefix() == null ? null : inv.getPrefix().doubleValue(),
                (inv, value) -> inv.setPrefix(value == null ? null : value.floatValue())
            );

        binder.forField(linkLocalField)
            .bind(InvLogicalInterface::getLinkLocalAddress,
                  InvLogicalInterface::setLinkLocalAddress);

        binder.forField(gatewayV6Field)
            .bind(InvLogicalInterface::getGatewayV6,
                  InvLogicalInterface::setGatewayV6);

        binder.forField(linkLocalAddressPrefixField)
            .bind(
                inv -> {
                    String rd = inv.getRouteDomain();
                    return (rd == null || rd.isEmpty())
                            ? null
                            : Double.valueOf(rd);
                },
                (inv, value) -> inv.setRouteDomain(
                        value == null ? null : String.valueOf(value.intValue()))
            );

        /* ---------- Status ---------- */

        binder.forField(adminStatusCombo)
            .bind(
                inv -> inv.getAdminStatus() == null
                        ? AdminStatus.NOSHUTDOWN
                        : AdminStatus.fromString(inv.getAdminStatus()),
                (inv, value) -> inv.setAdminStatus(
                        value == null
                                ? AdminStatus.NOSHUTDOWN.toString()
                                : value.toString())
            );

        binder.forField(interfaceStateCombo)
            .bind(InvLogicalInterface::getNodeState,
                  InvLogicalInterface::setNodeState);

        binder.forField(lineStateField)
            .bind(InvLogicalInterface::getId,
                  InvLogicalInterface::setId);
    }

    public void setItem(InvLogicalInterface item, String nodeId) {
        if (item.getId() == null) title.setText(NEW_DEVICE_IP_MANAGEMENT);
        else title.setText(EDIT_DEVICE_IP_MANAGEMENT);

        this.add(layoutTitle, 2);
        this.add(nameField, ipField, subnetMaskField, gatewayField, vlanField, descriptionField, actualDemandField,
                ipV6Field, prefixField, gatewayV6Field, linkLocalField, linkLocalAddressPrefixField, adminStatusCombo,
                interfaceStateCombo, lineStateField);

        item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
    }

    public InvLogicalInterface getItem(InvLogicalInterface item, String elementId) {
        return item;
    }
}
