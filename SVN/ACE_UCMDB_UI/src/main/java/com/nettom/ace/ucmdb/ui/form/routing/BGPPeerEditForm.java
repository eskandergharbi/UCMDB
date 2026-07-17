package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer.PeerCommand;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeerImportExport;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BgpPeerLike;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BgpUnicastPeer;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BgpVplsPeer;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder.Binding;
import com.vaadin.flow.data.provider.ListDataProvider;

public class BGPPeerEditForm<T extends NepObject & BgpPeerLike> extends CommonEditForm<T> {
//public class BGPPeerEditForm extends CommonEditForm<BGPPeer> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5845081868856455814L;
	private static final String IP_GROUP_NAME = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.ip-group-name");
	private static final String COMMAND = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.command");
	private static final String VALUE = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.value");
	private static final String IMPORT_EXPORT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.import-export");
	private Pattern ipAddressPattern = Pattern.compile("^([0-9]+)\\.([0-9]+)\\.([0-9]+)\\.([0-9]+)$");
	private Pattern singleNumberPattern = Pattern.compile("^([0-9]+)?$");
	private Pattern doubleNumberPattern = Pattern.compile("^([0-9]+)+\\.([0-9]+)$");
	private Pattern routeLimitPattern = Pattern
			.compile("^([0-9]+) (0?[0-9]{1,2}|100) (alert-only|idle-forever|idle-timeout ([0-9]+))$");
	private Pattern routeLimitPercentagePattern = Pattern.compile("^(0?[0-9]{1,2}|100)$");
	private Pattern routeLimitActionPattern = Pattern.compile("^(alert-only|idle-forever|idle-timeout ([0-9]+))$");

	private TextField ipField;
	private ComboBox<PeerCommand> commandCBox;
	private TextField valueField;
	private ComboBox<String> valueCBox, interfaceCBox, routeMapCBox, vpnCBox;
	private ComboBox<BGPPeerImportExport> importExportCBox;
	private Binding<T, String> valueBinding;

	public BGPPeerEditForm() {
		super();
		initUI();
	}

	private void initUI() {
		setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		ipField = new TextField(IP_GROUP_NAME);
		commandCBox = new ComboBox<PeerCommand>(COMMAND);
		commandCBox.setItems(BGPRoutingProtocol.getAcceptablePeerCommand());

		// valueCBOx should refer one of the 3 Combo boxes: interface, routemap pr vpn
		valueCBox = new ComboBox<String>(VALUE);
		interfaceCBox = new ComboBox<String>(VALUE);
		routeMapCBox = new ComboBox<String>(VALUE);
		vpnCBox = new ComboBox<String>(VALUE);

		valueField = new TextField(VALUE);
		valueField.setVisible(false);
		importExportCBox = new ComboBox<BGPPeerImportExport>(IMPORT_EXPORT);
		importExportCBox.setItems(BGPPeerImportExport.values());
		commandCBox.addValueChangeListener(event -> handleCommandCBoxValueChange());
		add(ipField, commandCBox, valueCBox, valueField, importExportCBox);
		configurePeerBinder();
	}

	private void configurePeerBinder() {
		getBinder().forField(ipField).asRequired()
				.withValidator(value -> validatePeerName(value), "Wrong Format: Either IP or String Without Spaces")
				.bind(t -> t.getPeer(), (t, v) -> t.setPeer(v));
		getBinder().forField(commandCBox).asRequired().bind(t -> t.getPeerCommand(), (t, v) -> t.setPeerCommand(v));
		getBinder().forField(valueCBox).bind(t -> t.getValue(), (t, v) -> t.setValue(v));
		getBinder().forField(valueField).bind(t -> t.getValue(), (t, v) -> t.setValue(v));
		getBinder().forField(importExportCBox).bind(t -> t.getPeerImportExport(), (t, v) -> t.setPeerImportExport(v));

	}

	public void setBgpPeer(BGPPeer bgpPeer, String bgpId, String vpnV4FamilyId) {
		bgpPeer.setBgpId(bgpId);
		bgpPeer.setVpnv4FamilyId(vpnV4FamilyId);
	}

	public void setVplsPeer(BgpVplsPeer bgpVplsPeer, String vplsAttributesFamilyId) {
		bgpVplsPeer.setVplsAttributesFamilyId(vplsAttributesFamilyId);
	}

	public void setUnicastPeer(BgpUnicastPeer bgpUnicastPeer, String unicastAttributesFamilyId) {
		bgpUnicastPeer.setUnicastAttributesFamilyId(unicastAttributesFamilyId);
	}

	public BGPPeer getBgpPeer(BGPPeer bgpPeer, String bgpId, String vpnV4FamilyId) {
		if (bgpPeer != null) {
			bgpPeer.setBgpId(bgpId);
			bgpPeer.setVpnv4FamilyId(vpnV4FamilyId);
		}
		return bgpPeer;
	}

	public BgpVplsPeer getBgpVplsPeerItem(BgpVplsPeer bgpVplsPeer, String vplsAttributesFamilyId) {
		if (bgpVplsPeer != null) {
			bgpVplsPeer.setVplsAttributesFamilyId(vplsAttributesFamilyId);
		}
		return bgpVplsPeer;
	}

	public BgpUnicastPeer getBgpUnicastPeerItem(BgpUnicastPeer bgpUnicastPeer, String unicastAttributesFamilyId) {
		if (bgpUnicastPeer != null) {
			bgpUnicastPeer.setUnicastAttributesFamilyId(unicastAttributesFamilyId);
		}
		return bgpUnicastPeer;
	}

	private boolean hasExportImport(PeerCommand command) {
		return command == PeerCommand.ROUTE_POLICY || command == PeerCommand.FILTER_POLICY
				|| command == PeerCommand.IP_PREFIX;
	}

	private boolean isValueEditable() {
		PeerCommand selected = commandCBox.getValue();
		if (selected == null) {
			return false;
		}

		return !(selected == PeerCommand.ENABLE || selected == PeerCommand.ADVERTISE_COMMUNITY
				|| selected == PeerCommand.ADVERTISE_EXT_COMMUNITY || selected == PeerCommand.NEXT_HOP_LOCAL
				|| selected == PeerCommand.PUBLIC_AS_ONLY || selected == PeerCommand.REFLECT_CLIENT
				|| selected == PeerCommand.UPE || selected == PeerCommand.NEXT_HOP_INVARIABLE);
	}

	@SuppressWarnings("unchecked")
	private void handleCommandCBoxValueChange() {

	    PeerCommand selected = commandCBox.getValue();


	    ComboBox<String> sourceCBox = null;
	    if (selected == PeerCommand.CONNECT_INTERFACE) {
	        sourceCBox = interfaceCBox;
	    } else if (selected == PeerCommand.DEFAULT_ORIGINATE_VPN_INSTANCE) {
	        sourceCBox = vpnCBox;
	    } else if (selected == PeerCommand.ROUTE_POLICY) {
	        sourceCBox = routeMapCBox;
	    }

	    if (sourceCBox != null) {
	        // --- Mode ComboBox ---
	        String previousValue = valueCBox.getValue();

	        ListDataProvider<String> dp =
	                (ListDataProvider<String>) sourceCBox.getDataProvider();
	        valueCBox.setItems(dp.getItems());

	        valueCBox.setVisible(true);
	        valueCBox.setEnabled(true);

	        valueField.setVisible(false);
	        valueField.setEnabled(false);
	        valueField.clear();

	        if (previousValue != null) {
	            valueCBox.setValue(previousValue);
	        }

	    } else {
	        // --- Mode TextField ---
	        String previousValue = valueField.getValue();

	        valueCBox.setVisible(false);
	        valueCBox.setEnabled(false);
	        valueCBox.clear();

	        boolean editable = isValueEditable();
	        valueField.setVisible(true);
	        valueField.setEnabled(editable);

	        if (editable && previousValue != null) {
	            valueField.setValue(previousValue);
	        } else {
	            valueField.clear();
	        }
	    }

	    // Import / Export
	    boolean hasExportImport = hasExportImport(selected);
	    importExportCBox.setEnabled(hasExportImport);
	    if (!hasExportImport) {
	        importExportCBox.clear();
	    }
	}

	public void fillInterfaceCBox(List<String> interfaces) {
		if (interfaces != null)
			interfaceCBox.setItems(interfaces);
	}

	public void fillRouteMapCBox(List<String> routeMaps) {
		if (routeMaps != null)
			routeMapCBox.setItems(routeMaps);
	}

	public void fillVpnCBox(List<String> vpns) {
		if (vpns != null)
			vpnCBox.setItems(vpns);
	}

	public void fillCommandCBox(PeerCommand[] commands) {
		if (commands != null)
			commandCBox.setItems(commands);
	}

	public Boolean validatePeerData(T peer) throws UcmdbException {
		try {
			// check for duplicates
			boolean isDuplicated = false;
			if (peer instanceof BGPPeer) {
				BGPPeer bgpPeer = (BGPPeer) peer;
				isDuplicated = UcmdbServiceProvider.getInstance().getBgpPeerService().isDuplicate(bgpPeer);
			} else if (peer instanceof BgpVplsPeer) {
				BgpVplsPeer vplsPeer = (BgpVplsPeer) peer;
				isDuplicated = UcmdbServiceProvider.getInstance().getBgpVplsPeerService().isDuplicate(vplsPeer);
			}else if (peer instanceof BgpUnicastPeer) {
				BgpUnicastPeer unicastPeer = (BgpUnicastPeer) peer;
				isDuplicated = UcmdbServiceProvider.getInstance().getBgpUnicastPeerService().isDuplicate(unicastPeer);
			}

			// get current command
			PeerCommand command = commandCBox.getValue();

			if (isDuplicated)
				throw new UcmdbException("The command : " + peer.getPeerCommand()
						+ " has been duplicated for the IP/Group " + peer.getPeer());

			switch (command) {
			case AS_NUMBER:
				if (!validateASNumberFormat(peer.getValue())) {
					throw new UcmdbException("Wrong Format for AS Number Command " + peer.getValue());
				}
				break;

			case GROUP:
				validateGroupCommand(peer.getValue(), peer.getPeer());
				break;

			case FILTER_POLICY:
				validateFilterPolicy(peer);
				break;

			case IP_PREFIX:
				validateIpPrefix(peer);
				break;

			case PREFERRED_VALUE:
				if (!validatePreferredValue(peer.getValue()))
					throw new UcmdbException("Wrong Format for PREFERRED_VALUE Command " + peer.getValue());
				break;

			case ROUTE_LIMIT:
				if (!validateRouteLimitValue(peer.getValue()))
					throw new UcmdbException("Wrong Format for ROUTE_LIMIT Command " + peer.getValue());
				break;
			case ALLOW_AS_LOOP:
				if (!validateNumberFormatAndLimits(peer.getValue(), 1, 10)) {
					throw new UcmdbException("Wrong Format for ALLOW_AS_LOOP Command: " + peer.getValue());
				}
				break;
			default:
				break;
			}
		} catch (Exception ex) {
			NotificationManager.autoCloseableErrorNotification(ex.getMessage(), 5000);
			return false;
		}

		return true;
	}

	private Boolean validateASNumberFormat(String asNumber) {
		Matcher asNumberMatch = singleNumberPattern.matcher(asNumber);
		if (asNumberMatch.find()) {
			try {
				int asInt = Integer.parseInt(asNumber);
				if (asInt >= 1 && asInt <= 65535)
					return true;
			} catch (NumberFormatException e) {
				return false;
			}
		}
		asNumberMatch = doubleNumberPattern.matcher(asNumber);
		if (asNumberMatch.find()) {
			String x = asNumberMatch.group(1);
			String y = asNumberMatch.group(2);
			try {
				int xInt = Integer.parseInt(x);
				int yInt = Integer.parseInt(y);
				if (xInt >= 1 && xInt <= 65535 && yInt >= 0 && yInt <= 65535)
					return true;
			} catch (NumberFormatException e) {
				return false;
			}
		}
		return false;
	}

	private boolean validatePeerName(String peer) {
		Matcher matcher = ipAddressPattern.matcher(peer);
		if (!matcher.matches())
			if (!validateStringWithoutSpaces(peer, 47))
				return false;
		return true;
	}

	private boolean validateStringWithoutSpaces(String value, int length) {
		Pattern pattern = Pattern.compile("\\s");
		Matcher matcher = pattern.matcher(value.trim());
		if (matcher.find())
			return false;
		if (value.length() > length)
			return false;
		return true;
	}

	private boolean validateGroupCommand(String value, String peer) throws UcmdbException {
		Matcher matcher = ipAddressPattern.matcher(peer);
		if (!matcher.matches()) {
			throw new UcmdbException("Ip/GroupName for Peer should be IP Format when Command is GROUP");
		}
		if (!validateStringWithoutSpaces(value, 47)) {
			throw new UcmdbException("Wrong Format for Value when command is GROUP");
		}
		return true;
	}

	private boolean validateFilterPolicy(T peer) throws UcmdbException {
		if (peer.getValue() != null && !peer.getValue().isEmpty()) {
			if (peer.getValue().toLowerCase().startsWith("ip-prefix")) {
				String prefix = peer.getValue().toLowerCase().replace("ip-prefix", "").replace("import", "")
						.replace("export", "");
				if (!validateStringWithoutSpaces(prefix, 169))
					throw new UcmdbException(" Wrong Format for filter policy peer");
			} else {
				String acl = peer.getValue().toLowerCase().replace("import", "").replace("export", "");
				Matcher nbMatcher = singleNumberPattern.matcher(acl);
				if (!nbMatcher.matches())
					if (!validateStringWithoutSpaces(acl, 32))
						throw new UcmdbException(" Wrong Format for filter policy peer");
			}
		}

		return true;
	}

	private boolean validateIpPrefix(T peer) throws UcmdbException {
		if (peer.getValue() != null && !peer.getValue().isEmpty()) {
			if (peer.getValue().toLowerCase().startsWith("ip-prefix")) {
				String prefix = peer.getValue().toLowerCase().replace("ip-prefix", "").replace("import", "")
						.replace("export", "");
				if (!validateStringWithoutSpaces(prefix, 169))
					throw new UcmdbException("Wrong Format");
			}
		}
		return true;
	}

	private boolean validatePreferredValue(String value) {
		Matcher matcher = singleNumberPattern.matcher(value);
		if (matcher.matches()) {
			try {
				int nb = Integer.parseInt(value);
				if (nb >= 0 && nb <= 65535)
					return true;
			} catch (NumberFormatException ex) {
				return false;
			}

		}
		return false;
	}

	private boolean validateRouteLimitValue(String value) {
		Matcher matcher = routeLimitPattern.matcher(value);
		if (matcher.matches()) {
			return true;
		} else {
			String[] strings = value.trim().split(" ");
			if (strings.length == 1) {
				Matcher m = singleNumberPattern.matcher(strings[0]);
				if (m.matches())
					return true;
			} else if (strings.length == 2) {
				Matcher m = singleNumberPattern.matcher(strings[0]);
				Matcher m1 = routeLimitPercentagePattern.matcher(strings[1]);
				if (!m1.matches())
					m1 = routeLimitActionPattern.matcher(strings[1]);
				return m.matches() && m1.matches();
			} else if (strings.length == 3 && !value.toLowerCase().contains("idle-timeout")) {
				Matcher m = singleNumberPattern.matcher(strings[0]);
				Matcher m1 = routeLimitPercentagePattern.matcher(strings[1]);
				Matcher m2 = routeLimitActionPattern.matcher(strings[2]);
				return m.matches() && m1.matches() && m2.matches();
			} else if (strings.length == 3 && value.toLowerCase().contains("idle-timeout")) {
				Matcher m = singleNumberPattern.matcher(strings[0]);
				Matcher m1 = routeLimitActionPattern.matcher(strings[1] + " " + strings[2]);
				return m.matches() && m1.matches();
			} else if (strings.length == 4 && value.toLowerCase().contains("idle-timeout")) {
				Matcher m = singleNumberPattern.matcher(strings[0]);
				Matcher m1 = routeLimitPercentagePattern.matcher(strings[1]);
				Matcher m2 = routeLimitActionPattern.matcher(strings[2] + " " + strings[3]);
				return m.matches() && m1.matches() && m2.matches();
			}
		}
		return false;
	}

	private boolean validateNumberFormatAndLimits(String value, long minValue, long maxValue) {
		if (value != null && !value.trim().isEmpty()) {
			Matcher matcher = singleNumberPattern.matcher(value);
			if (matcher.matches()) {
				try {
					Long id = Long.parseLong(value);
					if (id >= minValue && id <= maxValue)
						return true;
				} catch (NumberFormatException e) {
					return false;
				}
			}
			return false;
		}
		return true;
	}
}
