package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.util.HashSet;
import java.util.Set;
import java.util.Vector;

import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;

public class QosConfigurationEnums {

	public static final String SPLIT_SEPERATOR = "#";
	public static final String DISPLAY_SEPERATOR = ",";
	public static final String DISPLAY_SPACE = " ";

	public static final String COMMAND_KEY_CARCIR = "CARCIR";

	public static final String PARAMETER_KEY_CIR_VALUE = "CIRVALUE";
	public static final String PARAMETER_KEY_PIR_VALUE = "PIRVALUE";
	public static final String PARAMETER_KEY_CBS_VALUE = "CBSVALUE";
	public static final String PARAMETER_KEY_PBS_VALUE = "PBSVALUE";
	public static final String PARAMETER_KEY_GREEN_COLOR = "GREENCOLOR";
	public static final String PARAMETER_KEY_RED_COLOR = "REDCOLOR";
	public static final String PARAMETER_KEY_POLICY_YELLOW_COLOR = "YELLOWCOLOR";
	public static final String PARAMETER_KEY_POLICY_GREEN_TYPE = "GREENTYPE";
	public static final String PARAMETER_KEY_POLICY_RED_TYPE = "REDTYPE";
	public static final String PARAMETER_KEY_POLICY_YELLOW_TYPE = "YELLOWTYPE";
	public static final String PARAMETER_KEY_POLICY_GREEN_CLASS = "GREENCLASS";
	public static final String PARAMETER_KEY_POLICY_RED_CLASS = "REDCLASS";
	public static final String PARAMETER_KEY_POLICY_YELLOW_CLASS = "YELLOWCLASS";

	public enum ParameterType {
		integer, string, bool, stringCollection;
	}

	public enum LogicalOperator {
		OR("or"), AND("and"), matchAny("match-any"), matchAll("match-all"), empty("");

		private String value;

		private LogicalOperator(String value) {
			this.value = value;
		}

		public String toString() {
			return this.value;
		}

		public static Vector<LogicalOperator> getLogicalOperatorByManufacturer(ManufacturerValue manufacturer) {
			Vector<LogicalOperator> result = new Vector<LogicalOperator>();
			switch (manufacturer) {
			case Huawei:
				result.add(OR);
				result.add(AND);
				break;
			case Cisco:
				result.add(matchAny);
				result.add(matchAll);
				break;
			default:
				break;
			}
			return result;
		}

		public static LogicalOperator getEnumValue(String value) {
			if (value != null) {
				if (value.equals("or"))
					return OR;
				else if (value.equals("and"))
					return AND;
				else if (value.equals("match-any"))
					return matchAny;
				else if (value.equals("match-all"))
					return matchAll;
				else
					return empty;
			} else
				return empty;
		}
	}

	public enum Protocol {

		classifier, behavior, policy, classMap, policyMap, allProtocol, neConfiguration;

		public Set<Protocol> getProtocolsByManufacturer(ManufacturerValue manufacturer) {
			Set<Protocol> result = new HashSet<Protocol>();
			switch (manufacturer) {
			case Cisco:
				result.add(classMap);
				result.add(policyMap);
				break;
			case Huawei:
				result.add(classifier);
				result.add(behavior);
				result.add(policy);
				break;
			default:
				break;
			}
			return result;
		}
	}

	public enum Layer {
		LinkLayer("link-layer"), AllLayer("all-layer"), MplsLayer("mpls-layer");

		private String value;

		private Layer(String value) {
			this.value = value;
		}

		public String toString() {
			return value;
		}
	}

	public enum HuaweiDirection {
		inbound, outbound
	};

	public enum CiscoDirection {
		input, output
	};

	public enum OsType {
		IOS("IOS"), IOSXR("IOS-XR"), IOSXE("IOS-XE"), NEXUS("Nexus"), VRP("VRP"), TIMOS("TiMOS");

		private String value;

		private OsType(String value) {
			this.value = value;
		}

		public String toString() {
			return this.value;
		}

		public static Set<OsType> getOsTypesByManufacturer(ManufacturerValue manufacturer) {
			Set<OsType> result = new HashSet<OsType>();
			switch (manufacturer) {
			case Cisco:
				result.add(IOSXR);
				result.add(IOSXE);
				result.add(NEXUS);
				result.add(IOS);
				break;
			case Huawei:
				result.add(VRP);
				break;
			case ALU:
				result.add(TIMOS);
				break;
			default:
				result.add(IOSXR);
				result.add(IOSXE);
				result.add(NEXUS);
				result.add(IOS);
				result.add(VRP);
				result.add(TIMOS);
				break;
			}
			return result;
		}

		public ManufacturerValue getManufacturer() {
			switch (this) {
			case IOSXR:
				return ManufacturerValue.Cisco;
			case IOSXE:
				return ManufacturerValue.Cisco;
			case NEXUS:
				return ManufacturerValue.Cisco;
			case IOS:
				return ManufacturerValue.Cisco;
			case VRP:
				return ManufacturerValue.Huawei;
			case TIMOS:
				return ManufacturerValue.ALU;

			}
			return null;
		}

		public boolean isScriptGenerationSupported() {
			return this == VRP;
		}

	}

}
