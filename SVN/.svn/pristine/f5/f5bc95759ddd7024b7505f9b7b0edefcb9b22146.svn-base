package com.nettom.ace.ucmdb.domain.model.preferences;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.model.PathMw.PathMWConfiguration;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;

@Entity
@Table(name = "NEPGENERALPREFERENCES")
public class NepGeneralPreferences implements  PersistentEntity<PreferencesType>, Serializable {

	private static final long serialVersionUID = 1L;

	public enum PreferencesType {
		OnePluOneCompatibility, FrequencyDiversity, SpaceDiversity, SpaceDiversityHS, HSB, Combined2RXDiversity, Combined4RXDiversity, HSBplusSD, OnePlusZero, OnePlusOne, NplusOne, MonomodeMultiModeSFP, ProtectionPortHomogeneity, ActualDemandDisplay, ActualDemandMax, ActualDemandMin, ActualDemandAVG, MaxNbHopsForPath, MaxNbHopsForRoute, CreateDfdOnSiteCreate, SystemTimeout, SystemTimeoutUnit, MaxNbIpsForVPNTraceRoute, ReportSchedulerDateFormat, ReportSchedulerTimeFormat, IpRangeExclusion, ApplyVlanRule, IPEnableLinkCreationOnSubinterface, LatencyDisplay, PacketSize, CopperPropagationDelay,FiberPropagationDelay, MWPropagationDelay, DefaultPropagationDelay, QueuePercentageFromLink, MaxQueueSize, MwToTransportBackup, AutoConfigureLinks, ReferenceVersionName, OSPActiveNEs, IPEnableLinkCreationOnLogicalinterface,setZoneMandatoryToSite, zoneEntityLabel, country, PrivateIpRange,customerVLAN,barcodeLength,barcodeMaxLength,MNC,MCC

		,_2G_IP_Planned_Capacity,_3G_Single_Carrier_Planned_Capacity,_3G_Dual_Carrier_Planned_Capacity,_4G_FDD_Planned_Capacity,_4G_TDD_Planned_Capacity, MWLinkMaxDistance ,NAMING_RULE_COUNTER_ORDER,PublicIpMasks,PublicIncludedRange,ShapeLayer,ZoneAttribute,AreaAttribute, BarcodeAllowMultiPrinting,RouteLogicalView_PM_Counters,RouteLogicalView_PM_ReadinLevel,RouteLogicalView_PM_MoTypes,RouteLogicalView_PM_CounterValue,
		SubscriberNumberFormat, SubscriberNumberValidationMessage, ContactNumberFormat, ContactNumberValidationMessage, SubscriberCustomerIdFormat, SubscriberCustomerIdValidationMessage, AutoCreateLogicalCabinet,FnSync;

		public boolean isSystemPreferences() {
			if(this == ActualDemandDisplay || this == ActualDemandMax || this == ActualDemandAVG || this == ActualDemandMin || this == MaxNbHopsForPath || this == MaxNbHopsForRoute
					|| this == CreateDfdOnSiteCreate || this == SystemTimeout || this == SystemTimeoutUnit || this == IpRangeExclusion || this == ApplyVlanRule
					|| this == IPEnableLinkCreationOnSubinterface ||  this == IPEnableLinkCreationOnLogicalinterface || this == LatencyDisplay || this == PacketSize || this == CopperPropagationDelay || this == FiberPropagationDelay
					|| this == MWPropagationDelay || this == DefaultPropagationDelay || this == QueuePercentageFromLink || this == MaxQueueSize || this == MwToTransportBackup
					|| this == AutoConfigureLinks || this == ReferenceVersionName || this == setZoneMandatoryToSite || this == zoneEntityLabel || this == country || this == PrivateIpRange || this == PublicIpMasks|| this == PublicIncludedRange || this == customerVLAN ||this==barcodeLength || this==barcodeMaxLength || this == MNC || this == MCC || this==NAMING_RULE_COUNTER_ORDER ||this == PreferencesType.ShapeLayer || this == PreferencesType.ZoneAttribute || this == PreferencesType.AreaAttribute || this == BarcodeAllowMultiPrinting
					|| this == SubscriberNumberFormat || this == SubscriberNumberValidationMessage || this == ContactNumberFormat || this == ContactNumberValidationMessage || this == SubscriberCustomerIdFormat || this == SubscriberCustomerIdValidationMessage || this == AutoCreateLogicalCabinet || this == FnSync)
				return true;
			return false;
		}
		public boolean isMwConfiguration() {
			boolean isMwConfiguration = false;
			for (PathMWConfiguration configuration : PathMWConfiguration.values())
			{
				if(this.toString().equalsIgnoreCase(configuration.toString()))
				{
					isMwConfiguration = true;
					break;
				}
			}
			return isMwConfiguration;
		}

		public boolean isReportSchedulerPreferences() {
			if(this == ReportSchedulerDateFormat || this == ReportSchedulerTimeFormat)
				return true;
			return false;
		}

		@Override
		public String toString() {

			switch (this)
			{
			case OnePlusZero:
				return "1+0";
			case OnePlusOne:
				return "1+1";
			case FrequencyDiversity:
				return "FrequencyDiversity";
			case SpaceDiversity:
				return "SpaceDiversity";
			case SpaceDiversityHS:
				return "SpaceDiversityHS";
			case HSB:
				return "HSB";
			case Combined2RXDiversity:
				return "Combined2RXDiversity";
			case Combined4RXDiversity:
				return "Combined4RXDiversity";
			case HSBplusSD:
				return "HSB+SD";
			case NplusOne:
				return "N+1";
			case MonomodeMultiModeSFP:
				return "Block the creation of a transmission link between monomode and multimode interfaces.";
			case ProtectionPortHomogeneity:
				return "Protection Port Homogeneity";
			case ActualDemandDisplay:
				return "Display actual demand";
			case ActualDemandMax:
				return "Max actual demand";
			case ActualDemandMin:
				return "Min actual demand";
			case ActualDemandAVG:
				return "Average actual demand";
			case MaxNbHopsForPath:
				return "Path (site) hop limit";
			case MaxNbHopsForRoute:
				return "Node hop limit";
			case CreateDfdOnSiteCreate:
				return "Create DFD Automatically";
			case SystemTimeout:
				return "System Timeout";
			case SystemTimeoutUnit:
				return "Unit";
			case MaxNbIpsForVPNTraceRoute:
				return "Ip Iterations Limit for Vpn trace route";

			case ReportSchedulerDateFormat:
				return "Date format";

			case ReportSchedulerTimeFormat:
				return "Time format";
			case IpRangeExclusion:
				return "IP Range Exclusion";
			case PrivateIpRange:
				return "Private IP Range";
			case PublicIpMasks:
				return "Public IP Masks";
			case PublicIncludedRange:
				return "Public Included Range";
			case ApplyVlanRule:
				return "Apply Vlan Rule";
			case LatencyDisplay:
				return "Display Latency";
			case PacketSize:
				return "Packet Size";
			case CopperPropagationDelay:
				return "Copper Propagation Delay";
			case FiberPropagationDelay:
				return "Fiber Propagation Delay";
			case MWPropagationDelay:
				return "MW Propagation Delay";
			case DefaultPropagationDelay:
				return "Default Propagation Delay";
			case QueuePercentageFromLink:
				return "Queue Percentage From Link";
			case MaxQueueSize:
				return "Max Queue Size";
			case OSPActiveNEs:
				return "Active NEs";
			case setZoneMandatoryToSite:
				return "Set Zone Mandatory to Site";
			case zoneEntityLabel:
				return "Zone Entity Label";
			case country:
				return "Country";
			case customerVLAN:
				return "Customer VLAN";
			case barcodeLength:
				return "Barcode Length";
			case barcodeMaxLength:
				return "barcode Max Length";
			case MNC:
				return "MNC";
			case MCC:
				return "MCC";
			case NAMING_RULE_COUNTER_ORDER:
				return "Naming Rule Counter Order";
			case ShapeLayer:
				return "Shape Layer";
			case ZoneAttribute:
				return "City";
			case AreaAttribute:
				return "Willayah";
			case RouteLogicalView_PM_Counters:
				return "PM Counters";
			case RouteLogicalView_PM_ReadinLevel:
				return "Reading Level";
			case RouteLogicalView_PM_MoTypes:
				return "MO Types";
			case RouteLogicalView_PM_CounterValue:
				return "Counter Value";
			case AutoCreateLogicalCabinet:
				return "Auto Create Logical Cabinet";
			case FnSync:
				return "FINS Sync";

			default:
				return super.toString();
			}
		}

		public String getDefaultValue() {

			switch (this)
			{
			case CreateDfdOnSiteCreate:
				return true + "";
			default:
				return "";
			}
		}

		public PreferencesValueType getPreferencesValueType() {
			switch (this)
			{
			case RouteLogicalView_PM_ReadinLevel:
			case RouteLogicalView_PM_CounterValue:
				return PreferencesValueType.EnumValue;
			case RouteLogicalView_PM_MoTypes:
				return PreferencesValueType.EnumMultipleValues;

			default:
				return PreferencesValueType.Text;
			}
		}
	}

	public enum PreferencesValueType {
		Text,EnumValue,EnumMultipleValues,Integer,Float,Regex;
	}


	private PreferencesType preferencesType;
	private String preferencesValue;

	public NepGeneralPreferences() {
	}

	public NepGeneralPreferences(PreferencesType preferencesType, String preferencesValue) {
		this.preferencesType = preferencesType;
		this.preferencesValue = preferencesValue;
	}

	@Id
	@Column(name = "preferencesType")
	public PreferencesType getPreferencesType() {
		return preferencesType;
	}


	@Override
	@Transient
	public PreferencesType getId() {
		return getPreferencesType();
	}


	public void setPreferencesType(PreferencesType preferencesType) {
		this.preferencesType = preferencesType;
	}

	@Column(name = "preferencesValue")
	public String getPreferencesValue() {
		return preferencesValue;
	}

	public void setPreferencesValue(String preferencesValue) {
		this.preferencesValue = preferencesValue;
	}



	@Column(name = "ATTRIBUTE")
	public String getAttribute() {
		return preferencesType.name();
	}

	public void setAttribute(String attribute) {
	}

	@Transient
	public static Map<PreferencesType,NepGeneralPreferences> getNepGeneralPreferencesByType(List<NepGeneralPreferences> generalPreferences){
		Map<PreferencesType,NepGeneralPreferences> res = new HashMap<PreferencesType,NepGeneralPreferences>();
		if(generalPreferences!=null && generalPreferences.size()>0){
			for (NepGeneralPreferences nepGeneralPreferences : generalPreferences) {
				res.put(nepGeneralPreferences.getPreferencesType(), nepGeneralPreferences);
			}
		}
		return res;
	}

}
