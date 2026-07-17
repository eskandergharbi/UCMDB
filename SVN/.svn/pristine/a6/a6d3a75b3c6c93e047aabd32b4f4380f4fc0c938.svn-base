package com.nettom.ace.ucmdb.ui.common;

import com.vaadin.flow.component.customfield.CustomField;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IPv6AddressField extends CustomField<String> {

	private final TextField ipv6Field;
	private final IntegerField prefixField;
	private boolean showPrefix = false;

	private static final int MAX_UNSIGNED_SHORT = 0xffff;
	private static final int BASE_16 = 16;
	private static final long serialVersionUID = -919201640201914789L;
	private static final int IPV6_MAX_HEX_GROUPS = 8;
	private static final int IPV6_MAX_HEX_DIGITS_PER_GROUP = 4;

	public IPv6AddressField() {
		ipv6Field = new TextField();
		configureIPv6Field(ipv6Field);

		prefixField = new IntegerField();
		configurePrefixField(prefixField);

		updateLayout();
	}

	public IPv6AddressField(String label) {
		this();
		setLabel(label);
	}

	private void configureIPv6Field(TextField field) {
		field.setWidthFull();
		field.setPlaceholder("Enter IPv6 Address");
		field.getStyle().set("text-align", "center");
		field.addValueChangeListener(e -> validateField());
	}

	private void configurePrefixField(IntegerField field) {
		field.setMin(0);
		field.setMax(128);
		field.setMaxWidth("60px");
		field.getStyle().set("border", "none");
		field.getStyle().set("border-radius", "0px");
		field.getStyle().set("text-align", "center");
		field.getStyle().set("margin", "0");
		field.setPlaceholder("Prefix");
		field.addValueChangeListener(e -> validateField());
	}

	private Label createSlashLabel() {
		Label slash = new Label("/");
		slash.getStyle().set("font-size", "18px");
		slash.getStyle().set("border", "none");
		slash.getStyle().set("margin", "0");
		return slash;
	}

	private void updateLayout() {
		HorizontalLayout layout = new HorizontalLayout(ipv6Field);
		if (showPrefix) {
			layout.add(createSlashLabel(), prefixField);
		}
		add(layout);
	}

	@Override
	protected String generateModelValue() {
		StringBuilder sb = new StringBuilder(ipv6Field.getValue());
		if (showPrefix) {
			sb.append("/").append(prefixField.getValue() != null ? prefixField.getValue() : "0");
		}
		return sb.toString();
	}

	@Override
	protected void setPresentationValue(String newValue) {
		if (newValue != null) {
			String[] parts = newValue.split("/");
			ipv6Field.setValue(parts[0]);
			if (parts.length > 1 && showPrefix) {
				prefixField.setValue(Integer.parseInt(parts[1]));
			} else {
				prefixField.clear();
			}
		} else {
			ipv6Field.clear();
			prefixField.clear();
		}
		validateField();
	}

	public void setShowPrefix(boolean showPrefix) {
		this.showPrefix = showPrefix;
		updateLayout();
		validateField(); 
	}

	private void validateField() {
		String ipAddress = ipv6Field.getValue();
		Integer prefix = prefixField.getValue();

		boolean isValid = true;
		String errorMessage = "";

		if (!isValidInet6Address(ipAddress) && !ipAddress.isEmpty()) {
			isValid = false;
			errorMessage = "Invalid IPv6 address format.";
		}

		if (showPrefix) {
			if (prefix == null) {
				isValid = false;
				errorMessage += " Prefix is required.";
			} else if (prefix < 0 || prefix > 128) {
				isValid = false;
				errorMessage += " IPv6 Prefix must be between 0 and 128.";
			}
		}

		if (isValid) {
			ipv6Field.setInvalid(false);
			ipv6Field.setErrorMessage(null);
			prefixField.setInvalid(false);
			prefixField.setErrorMessage(null);
		} else {
			ipv6Field.setInvalid(true);
			ipv6Field.setErrorMessage(errorMessage);
			if (showPrefix) {
				prefixField.setInvalid(true);
			} else {
				prefixField.setInvalid(false);
			}
			prefixField.setErrorMessage(null);
		}
	}

	private boolean isValidInet6Address(String inet6Address) {
		boolean containsCompressedZeroes = inet6Address.contains("::");
		if (containsCompressedZeroes && (inet6Address.indexOf("::") != inet6Address.lastIndexOf("::"))) {
			return false;
		}
		if ((inet6Address.startsWith(":") && !inet6Address.startsWith("::"))
				|| (inet6Address.endsWith(":") && !inet6Address.endsWith("::"))) {
			return false;
		}
		String[] octets = inet6Address.split(":");
		if (containsCompressedZeroes) {
			List<String> octetList = new ArrayList<>(Arrays.asList(octets));
			if (inet6Address.endsWith("::")) {
				octetList.add("");
			} else if (inet6Address.startsWith("::") && !octetList.isEmpty()) {
				octetList.remove(0);
			}
			octets = octetList.toArray(new String[0]);
		}
		if (octets.length > IPV6_MAX_HEX_GROUPS) {
			return false;
		}
		int validOctets = 0;
		int emptyOctets = 0;
		for (int index = 0; index < octets.length; index++) {
			String octet = octets[index];
			if (octet.length() == 0) {
				emptyOctets++;
				if (emptyOctets > 1) {
					return false;
				}
			} else {
				emptyOctets = 0;
				if (index == octets.length - 1 && octet.contains(".")) {
					if (!isValidInet4Address(octet)) {
						return false;
					}
					validOctets += 2;
					continue;
				}
				if (octet.length() > IPV6_MAX_HEX_DIGITS_PER_GROUP) {
					return false;
				}
				int octetInt;
				try {
					octetInt = Integer.parseInt(octet, BASE_16);
				} catch (NumberFormatException e) {
					return false;
				}
				if (octetInt < 0 || octetInt > MAX_UNSIGNED_SHORT) {
					return false;
				}
			}
			validOctets++;
		}
		if (validOctets > IPV6_MAX_HEX_GROUPS || (validOctets < IPV6_MAX_HEX_GROUPS && !containsCompressedZeroes)) {
			return false;
		}
		return true;
	}

	public boolean isValidInet4Address(String inet4Address) {
		String[] segments = inet4Address.split("\\.");
		if (segments.length != 4) {
			return false;
		}

		for (String segment : segments) {
			if (segment.isEmpty()) {
				return false;
			}

			int segmentValue;
			try {
				segmentValue = Integer.parseInt(segment);
			} catch (NumberFormatException e) {
				return false;
			}

			if (segmentValue < 0 || segmentValue > 255) {
				return false;
			}

			if (segment.length() > 1 && segment.startsWith("0")) {
				return false;
			}
		}

		return true;
	}
}
