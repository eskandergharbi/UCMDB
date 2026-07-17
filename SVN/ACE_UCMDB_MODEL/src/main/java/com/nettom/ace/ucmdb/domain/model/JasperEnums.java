package com.nettom.ace.ucmdb.domain.model;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.treenode.IconNode.NODES;

public class JasperEnums {

	public enum JasperReportCategory {

		Unknown(-1), HistoricalTrafficTrend(1), tranmissionKPI(2), GroupedTrafficTrend(3), ForecastTrafficTend(4),
		TrafficTrend(5), KPI(6), POC(7), RanSite(8), Utilization(9), PmDashboard(10), Opex(11),
		DimensionningTrafficTrend(12), RanSiteTopTraffic(13);

		private int value;

		private JasperReportCategory(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static JasperReportCategory fromInt(int value) {
			switch (value) {
			case 1:
				return HistoricalTrafficTrend;
			case 2:
				return tranmissionKPI;
			case 3:
				return GroupedTrafficTrend;
			case 4:
				return ForecastTrafficTend;
			case 5:
				return TrafficTrend;
			case 6:
				return KPI;
			case 7:
				return POC;
			case 8:
				return RanSite;
			case 9:
				return Utilization;
			case 10:
				return PmDashboard;
			case 11:
				return Opex;
			case 12:
				return DimensionningTrafficTrend;
			case 13:
				return RanSiteTopTraffic;
			default:
				return Unknown;
			}
		}

		public String toString() {
			switch (this) {
			case HistoricalTrafficTrend:
				return "HIS_TRA_TREND";

			case tranmissionKPI:
				return "KPI";

			case GroupedTrafficTrend:
				return "GROUPED";

			case ForecastTrafficTend:
				return "FORECAST_TRAFFIC_TREND";

			case TrafficTrend:
				return "Traffic_Trend";

			case KPI:
				return "KPI";

			case POC:
				return "POC_Reports_1";

			case RanSite:
				return "RAN_Site_Reports";

			case Utilization:
				return "Utilization_Report";

			case PmDashboard:
				return "PM_Dashboard";
			case Opex:
				return "OPEX";
			case DimensionningTrafficTrend:
				return "DIM_TRA_TREND";
			case RanSiteTopTraffic:
				return "TOP_TEN";
			default:
				return "Unknown";
			}
		}

		public String getResourceUi() {
			switch (this) {
			case ForecastTrafficTend:
				break;
			case GroupedTrafficTrend:
				break;
			case HistoricalTrafficTrend:
				break;
			case KPI:
				break;
			case POC:
				return "/public/VF_UK/Reports/POC_Reports_1";
			case RanSite:
				return "/public/VF_UK/Reports/RAN_Site_Reports";
			case TrafficTrend:
				break;
			case Unknown:
				break;
			case Utilization:
				return "/public/VF_UK/Reports/Utilization_Report";
			case tranmissionKPI:
				break;
			case PmDashboard:
				break;
			case Opex:
				return "/public/VF_UK/Reports/OPEX";
			default:
				break;

			}
			return null;

		}
	}

	public enum JasperReportName {

		Unknown(-1), RanSiteReport(1), TwoGSiteReport(2), ThreeGSiteReport(3), fourGSiteReport(4), NodeBUtilization(5),
		ENodeBUtilization(6), RouterUtilization(7), PocSites(8), BEPSites(9), BEP1Router(10), SelfBuiltTransmission(11),
		NonePocConnectedTrLinks(12), DualTrxLink(13), MwPathReport(14), IUBUtilizationWeekPerCity(15),
		IUBUtilizationWeekPerTXMedium(16), IUBUtilizationWeekPerVendor(17), TotalNodeBPerWeekCity(18),
		TotalNodePerWeekDemandR(19), TotalNodebPerWeekIUBR(20), TotalNodeBPercOfUsage(21),
		TotalNodebPerWeekVendorTxCapacity(22), OpexForcastChart(23), OpexTxMediumForcastChart(24),
		OpexGlobalFrocastChart(25), RanSiteReportV1X(26), TwoGSiteReportV1X(27), ThreeGSiteReportV1X(28),
		fourGSiteReportV1X(29), NodeBUtilizationV1X(30), ENodeBUtilizationV1X(31), RouterUtilizationV1X(32),
		DualTrxLinkV1X(33), ENodebUtilizationWeekPerCity(34), TotalENodeBPerWeekCity(35), TotalENodePerWeekDemandR(36),
		TotalENodebPerWeekIUBR(37), TotalENodeBPercOfUsage(38), TotalENodebPerWeekVendorTxCapacity(39),
		ENodeBUtilizationWeekPerTXMedium(40), ENodeBUtilizationWeekPerVendor(41), SelfBuiltTransmissionChart(42);

		private int value;

		private JasperReportName(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static JasperReportName fromInt(int value) {
			switch (value) {
			case 1:
				return RanSiteReport;
			case 2:
				return TwoGSiteReport;
			case 3:
				return ThreeGSiteReport;
			case 4:
				return fourGSiteReport;
			case 5:
				return NodeBUtilization;
			case 6:
				return ENodeBUtilization;
			case 7:
				return RouterUtilization;
			case 8:
				return PocSites;
			case 9:
				return BEPSites;
			case 10:
				return BEP1Router;
			case 11:
				return SelfBuiltTransmission;
			case 12:
				return NonePocConnectedTrLinks;
			case 13:
				return DualTrxLink;
			case 14:
				return MwPathReport;
			case 15:
				return IUBUtilizationWeekPerCity;
			case 16:
				return IUBUtilizationWeekPerTXMedium;
			case 17:
				return IUBUtilizationWeekPerVendor;
			case 18:
				return TotalNodeBPerWeekCity;
			case 19:
				return TotalNodePerWeekDemandR;
			case 20:
				return TotalNodebPerWeekIUBR;
			case 21:
				return TotalNodeBPercOfUsage;
			case 22:
				return TotalNodebPerWeekVendorTxCapacity;
			case 23:
				return OpexForcastChart;
			case 24:
				return OpexTxMediumForcastChart;
			case 25:
				return OpexGlobalFrocastChart;
			case 26:
				return RanSiteReportV1X;
			case 27:
				return TwoGSiteReportV1X;
			case 28:
				return ThreeGSiteReportV1X;
			case 29:
				return fourGSiteReportV1X;
			case 30:
				return NodeBUtilizationV1X;
			case 31:
				return ENodeBUtilizationV1X;
			case 32:
				return RouterUtilizationV1X;
			case 33:
				return DualTrxLinkV1X;
			case 34:
				return ENodebUtilizationWeekPerCity;
			case 35:
				return TotalENodeBPerWeekCity;
			case 36:
				return TotalENodePerWeekDemandR;
			case 37:
				return TotalENodebPerWeekIUBR;
			case 38:
				return TotalENodeBPercOfUsage;
			case 39:
				return TotalENodebPerWeekVendorTxCapacity;
			case 40:
				return ENodeBUtilizationWeekPerTXMedium;
			case 41:
				return ENodeBUtilizationWeekPerVendor;
			case 42:
				return SelfBuiltTransmissionChart;
			default:
				return Unknown;
			}
		}

		public String toString() {
			switch (this) {
			case RanSiteReport:
				return "Ran Site Report";
			case TwoGSiteReport:
				return "GSM Report";
			case ThreeGSiteReport:
				return "3G Report";
			case fourGSiteReport:
				return "4G Report";
			case NodeBUtilization:
				return "NodeB Utilization Report";
			case ENodeBUtilization:
				return "ENodeB Utilization Report";
			case RouterUtilization:
				return "Router Utilization Report";
			case PocSites:
				return "Export POC Sites Report";
			case BEPSites:
				return "Export BEP site Report";
			case BEP1Router:
				return "Export BEP1 Router Report";
			case SelfBuiltTransmission:
				return "Self Built Transmission Report";
			case NonePocConnectedTrLinks:
				return "Export NONE Poc Site Connected TrLinks Report";
			case DualTrxLink:
				return "Dual Transmission Links Report";
			case MwPathReport:
				return "MW Path Report";
			case IUBUtilizationWeekPerCity:
				return "IUB Utilization Week X (Per City)";
			case IUBUtilizationWeekPerTXMedium:
				return "IUB Utilization per TX Medium";
			case IUBUtilizationWeekPerVendor:
				return "Total Nodeb Per Week And Per Vendor";
			case TotalNodeBPerWeekCity:
				return "Total NodeB Per Week And Per City";
			case TotalNodePerWeekDemandR:
				return "Total NodeB Per Week and Per Capacity Range";
			case TotalNodebPerWeekIUBR:
				return "Total NodeB Per Week and Per IUB Range";
			case TotalNodeBPercOfUsage:
				return "NodeB Percentage of usage during all years";
			case TotalNodebPerWeekVendorTxCapacity:
				return "Total NodeB Per Week X Per Vendor And Per Tx Capacity Range";
			case OpexForcastChart:
				return "OPEX Forecasted Report";
			case OpexTxMediumForcastChart:
				return "Tx Medium Forecasted Report";
			case OpexGlobalFrocastChart:
				return "Global OPEX Forecasted Report";
			case RanSiteReportV1X:
				return "RAN Sites Report (1.x)";
			case TwoGSiteReportV1X:
				return "GSM RAN Sites Report (1.x)";
			case ThreeGSiteReportV1X:
				return "3G RAN Sites Report (1.x)";
			case fourGSiteReportV1X:
				return "4G RAN Sites Report (1.x)";
			case NodeBUtilizationV1X:
				return "NodeB Utilization Report (1.x)";
			case ENodeBUtilizationV1X:
				return "ENodeB Utilization Report (1.x)";
			case RouterUtilizationV1X:
				return "Router Utilization Report (1.x)";
			case DualTrxLinkV1X:
				return "Dual Transmission Sites Report (1.x)";
			case ENodebUtilizationWeekPerCity:
				return "ENodeb Utilization Week X (Per City)";
			case TotalENodeBPerWeekCity:
				return "Total ENodeB Per Week And Per City";
			case TotalENodePerWeekDemandR:
				return "Total ENodeB Per Week and Per Capacity Range";
			case TotalENodebPerWeekIUBR:
				return "Total ENodeB Per Week and Per IUB Range";
			case TotalENodeBPercOfUsage:
				return "ENodeB Percentage of usage during all years";
			case TotalENodebPerWeekVendorTxCapacity:
				return "Total ENodeB Per Week X Per Vendor And Per Tx Capacity Range";
			case ENodeBUtilizationWeekPerTXMedium:
				return "ENodeB Utilization per TX Medium";
			case ENodeBUtilizationWeekPerVendor:
				return "Total ENodeB Per Week And Per Vendor";
			case SelfBuiltTransmissionChart:
				return "Self Built Transmission Chart";

			default:
				return "Unknown";
			}
		}

		public String jasperName() {
			switch (this) {
			case RanSiteReport:
				return "RAN_Sites_REPORT";
			case TwoGSiteReport:
				return "GSM_REPORT";
			case ThreeGSiteReport:
				return "3G_REPORT";
			case fourGSiteReport:
				return "4G_REPORT";
			case NodeBUtilization:
				return "NodeB_Utilization_R";
			case ENodeBUtilization:
				return "ENodeB_Utilization_R";
			case RouterUtilization:
				return "Router_Utilization_Q";
			case PocSites:
				return "Export_POC_Sites_Report_R";
			case BEPSites:
				return "Export_BEP_site_Report_R";
			case BEP1Router:
				return "Export_BEP1_Router_Report_R";
			case SelfBuiltTransmission:
				return "Self_Built_Transmission_Report_R";
			case NonePocConnectedTrLinks:
				return "Non_Poc_Site_Connected_TrLink_R";
			case DualTrxLink:
				return "KPI_DUAL_TRX_MEDIUM_R";
			case MwPathReport:
				return "KPI_MW_Report_Table_R";
			case IUBUtilizationWeekPerCity:
				return "IUB_UTIL_WITH_CITY_CHART";
			case IUBUtilizationWeekPerTXMedium:
				return "IUB_UTIL_CITY_AND_TXMEDIUM_CHART";
			case IUBUtilizationWeekPerVendor:
				return "IUB_UTIL_WITH_SUPPLIER_REPORT";
			case TotalNodeBPerWeekCity:
				return "TOTAL_NODEB_PER_WEEK_CITY_REPORT";
			case TotalNodePerWeekDemandR:
				return "TOTAL_NODEB_PER_WEEK_DEMANDR_REPORT";
			case TotalNodebPerWeekIUBR:
				return "TOTAL_NODEB_PER_WEEK_IUB_AD_Report";
			case TotalNodeBPercOfUsage:
				return "NODEB_PERCENTAGE_OF_USAGE_REPORT";
			case TotalNodebPerWeekVendorTxCapacity:
				return "TOTAL_NODEB_PER_WEEK_VENDOR_TXCAPACITY_REPORT";
			case OpexForcastChart:
				return "OPEX_Forecasted_CHART";
			case OpexTxMediumForcastChart:
				return "Tx_Medium_Forecasted_Report";
			case OpexGlobalFrocastChart:
				return "Global_OPEX_Forecasted_CHART";
			case RanSiteReportV1X:
				return "RAN_SITES_REPORT_1x_R";
			case TwoGSiteReportV1X:
				return "GSM_RAN_SITES_REPORT_1x_R";
			case ThreeGSiteReportV1X:
				return "3G_RAN_SITES_REPORT_1x_R";
			case fourGSiteReportV1X:
				return "4G_RAN_SITES_REPORT_1x_R";
			case NodeBUtilizationV1X:
				return "NodeB_Utilization_Report_1x_R";
			case ENodeBUtilizationV1X:
				return "ENodeB_Utilization_Report_1x_R";
			case RouterUtilizationV1X:
				return "Router_Utilization_Report_1x_R";
			case DualTrxLinkV1X:
				return "Dual_Transmission_SITES_REPORT_1x_R";
			case ENodebUtilizationWeekPerCity:
				return "ENODEB_WITH_CITY_CHART";
			case TotalENodeBPerWeekCity:
				return "TOTAL_ENODEB_PER_WEEK_CITY_REPORT";
			case TotalENodePerWeekDemandR:
				return "TOTAL_ENODEB_PER_WEEK_DEMANDR_REPORT";
			case TotalENodebPerWeekIUBR:
				return "TOTAL_ENODEB_PER_WEEK_IUB_AD_Report";
			case TotalENodeBPercOfUsage:
				return "ENODEB_PERCENTAGE_OF_USAGE_REPORT";
			case TotalENodebPerWeekVendorTxCapacity:
				return "TOTAL_ENODEB_PER_WEEK_VENDOR_TXCAPACITY_REPORT";
			case ENodeBUtilizationWeekPerTXMedium:
				return "ENODEB_UTIL_CITY_AND_TXMEDIUM_CHART";
			case ENodeBUtilizationWeekPerVendor:
				return "ENODEB_UTIL_WITH_SUPPLIER_REPORT";
			case SelfBuiltTransmissionChart:
				return "Self_Built_Transmission_Chart_R";
			default:
				return "Unknown";
			}
		}
	}

	public enum JasperResourceType {

		Unknown(-1), Folder(1), Report(2);

		private int value;

		private JasperResourceType(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static JasperResourceType fromInt(int value) {

			switch (value) {
			case 1:
				return Folder;
			case 2:
				return Report;
			default:
				return Unknown;
			}
		}

		public String toString() {

			switch (this) {
			case Folder:
				return "Folder";
			case Report:
				return "Report";
			default:
				return "Unknown";
			}
		}

		public static JasperResourceType getEnumFromString(String value) {
			if (value.equals("folder")) {
				return Folder;
			} else if (value.equals("reportUnit")) {
				return Report;
			} else {
				return Unknown;
			}
		}
	}

	public enum TimeDimension {

		Unknown(-1), Hourly(1), Daily(2), Weekly(3), Monthly(4), Quarterly(5), Yearly(6), BySeason(7), Custom(8),
		SelectedHour(9);

		private int value;

		private TimeDimension(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static TimeDimension fromInt(int value) {

			switch (value) {
			case 1:
				return Hourly;
			case 2:
				return Daily;
			case 3:
				return Weekly;
			case 4:
				return Monthly;
			case 5:
				return Quarterly;
			case 6:
				return Yearly;
			case 7:
				return BySeason;
			case 8:
				return Custom;
			case 9:
				return SelectedHour;
			default:
				return Unknown;
			}
		}

		public String toString() {

			switch (this) {
			case Hourly:
				return "Hourly";
			case Daily:
				return "Daily";
			case Weekly:
				return "Weekly";
			case Monthly:
				return "Monthly";
			case Quarterly:
				return "Quarterly";
			case Yearly:
				return "Yearly";
			case BySeason:
				return "By Season";
			case Custom:
				return "Custom";
			case SelectedHour:
				return "Selected Hour";
			default:
				return "Unknown";
			}
		}

		public String toShortString() {

			switch (this) {
			case Hourly:
				return "H";
			case Daily:
				return "D";
			case Weekly:
				return "W";
			case Monthly:
				return "M";
			case Quarterly:
				return "Q";
			case Yearly:
				return "Y";
			case BySeason:
				return "S";
			case SelectedHour:
				return "SH";
			case Custom:
				return "FILTERED";
			default:
				return "Unknown";
			}
		}
	}

	public enum StoppingCriteria {
		BestFit, SufficientFit, Unknow;

		public static StoppingCriteria fromInt(int value) {
			switch (value) {
			case 1:
				return BestFit;
			case 2:
				return SufficientFit;
			default:
				return Unknow;
			}
		}

		public String toString() {
			switch (this) {
			case BestFit:
				return "BestFit";
			case SufficientFit:
				return "SufficientFit";
			default:
				return "Unknow";
			}
		}
	}

	public enum AggregationType {

		Unknown(-1), Average(1), Maximun(2), Minimum(3);

		private int value;

		private AggregationType(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static AggregationType fromInt(int value) {

			switch (value) {
			case 1:
				return Average;
			case 2:
				return Maximun;
			case 3:
				return Minimum;
			default:
				return Unknown;
			}
		}

		public String toString() {

			switch (this) {
			case Average:
				return "Average";
			case Maximun:
				return "Peak";
			case Minimum:
				return "Minimum";
			default:
				return "Unknown";
			}
		}

		public String toShortString() {

			switch (this) {
			case Average:
				return "AVG";
			case Maximun:
				return "MAX";
			case Minimum:
				return "MIN";
			default:
				return "Unknown";
			}
		}

		public String toColumnName() {

			switch (this) {
			case Average:
				return "AVG_VALUE";
			case Maximun:
				return "MAX_VALUE";
			case Minimum:
				return "MIN_VALUE";
			default:
				return "Unknown";
			}
		}

	}

	public enum ForecastCurveKind {
		Unknown(-1), Actual(1), Forecasted(2), Threshold(3), Exhausted(4), Theoretical_capacity(5);

		private int value;

		private ForecastCurveKind(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static ForecastCurveKind fromInt(int value) {

			switch (value) {
			case 1:
				return Actual;
			case 2:
				return Forecasted;
			case 3:
				return Threshold;
			case 4:
				return Exhausted;
			case 5:
				return Theoretical_capacity;
			default:
				return Unknown;
			}
		}

		public String toString() {

			switch (this) {
			case Actual:
				return "Actual traffic";
			case Forecasted:
				return "Forecasted traffic";
			case Threshold:
				return "Threshold";
			case Exhausted:
				return "Exhausted";
			case Theoretical_capacity:
				return "Theoretical capacity";
			default:
				return "Unknown";
			}
		}
	}

	public enum ForecastDataKind {
		Unknown(-1), PMTraffic(1), StatisticalDim(2);

		private int value;

		private ForecastDataKind(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static ForecastDataKind fromInt(int value) {

			switch (value) {
			case 1:
				return PMTraffic;
			case 2:
				return StatisticalDim;
			default:
				return Unknown;
			}
		}

		public String toString() {

			switch (this) {
			case PMTraffic:
				return "PM_READING";
			case StatisticalDim:
				return "DIM_READING";
			default:
				return "Unknown";
			}
		}
	}

	public enum JasperReportDisplayMode {

		Unknown(-1), Chart(1), CrossTable(2), Table(3), Dashboard(4), Custom(5);

		private int value;

		private JasperReportDisplayMode(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static JasperReportDisplayMode fromInt(int value) {

			switch (value) {
			case 1:
				return Chart;
			case 2:
				return CrossTable;
			case 3:
				return Table;
			case 4:
				return Dashboard;
			case 5:
				return Custom;
			default:
				return Unknown;
			}
		}

		public String toShortString() {

			switch (this) {
			case Chart:
				return "CHART";
			case CrossTable:
				return "Crosstab";
			case Table:
				return "Table";
			case Dashboard:
				return "Dashboard";
			case Custom:
				return "Custom";
			default:
				return "Unknown";
			}
		}

		public String toShortString2() {

			switch (this) {
			case Chart:
				return "CHART";
			case CrossTable:
				return "Cross";
			case Table:
				return "Table";
			case Dashboard:
				return "Dashboard";
			case Custom:
				return "Custom";
			default:
				return "Unknown";
			}
		}

		public String toString() {

			switch (this) {
			case Chart:
				return "Chart";
			case CrossTable:
				return "Cross table";
			case Table:
				return "Table";
			case Dashboard:
				return "Dashboard";
			case Custom:
				return "Custom";
			default:
				return "Unknown";
			}
		}

	}

	public enum JasperReportTimeDimension {

		Unknown(-1), per15Minutes(0), Hourly(1), Daily(2), Weekly(3), Monthly(4), Quarterly(5), Yearly(6), Custom(7),
		per5Minutes(8);

		private int value;

		private JasperReportTimeDimension(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static JasperReportTimeDimension fromInt(int value) {

			switch (value) {
			case 0:
				return per15Minutes;
			case 1:
				return Hourly;
			case 2:
				return Daily;
			case 3:
				return Weekly;
			case 4:
				return Monthly;
			case 5:
				return Quarterly;
			case 6:
				return Yearly;
			case 7:
				return Custom;
			case 8:
				return per5Minutes;
			default:
				return Unknown;
			}
		}

		public String toString() {

			switch (this) {
			case per5Minutes:
				return "5 minutes";
			case per15Minutes:
				return "15 Minutes";
			case Hourly:
				return "Hourly";
			case Daily:
				return "Daily";
			case Weekly:
				return "Weekly";
			case Monthly:
				return "Monthly";
			case Quarterly:
				return "Quarterly";
			case Yearly:
				return "Yearly";
			case Custom:
				return "Custom";
			default:
				return "Unknown";
			}
		}

		public String toShortString() {

			switch (this) {
			case per5Minutes:
				return "5 minutes";
			case per15Minutes:
				return "15 minutes";
			case Hourly:
				return "H";
			case Daily:
				return "D";
			case Weekly:
				return "W";
			case Monthly:
				return "M";
			case Quarterly:
				return "Q";
			case Yearly:
				return "Y";
			case Custom:
				return "FILTERED";
			default:
				return "Unknown";
			}
		}
	}

	public enum NodeCounterType {

		Unknown(-1), Erlang(1), Throughput(2);

		private int value;

		private NodeCounterType(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static NodeCounterType fromInt(int value) {

			switch (value) {
			case 1:
				return Erlang;
			case 2:
				return Throughput;
			default:
				return Unknown;
			}
		}

		public String toString() {

			switch (this) {
			case Erlang:
				return "Erlang";
			case Throughput:
				return "Throughput";
			default:
				return "Unknown";
			}
		}

		public String toShortString() {

			switch (this) {
			case Erlang:
				return "ERLA";
			case Throughput:
				return "THROU";
			default:
				return "Unknown";
			}
		}

		public static NodeCounterType fromNodeTrafficType(NodeTrafficType trafficType) {
			switch (trafficType) {
			case Erlang:
				return Erlang;
			case ThroughputUL:
			case ThroughputULKbps:
			case ThroughputULMbps:
			case ThroughputDL:
			case ThroughputDLKbps:
			case ThroughputDLMbps:
				return Throughput;
			default:
				return Unknown;
			}
		}
	}

	public enum ForecastElementType {

		Unknown(-1), BTS(1), BSC(2), RNC(3), NODEB(4), ENODEB(5), CELL_2G(6), CELL_3G(7), CELL_4G(8), SRAN(9), IDU(10),
		ROUTER(11), ROUTER_PORT(12), IDU_PORT(13), MISC_TRAFFIC(14), ZONE(15), REGION(16), NODE(17), ADM(18),
		ADM_PORT(19);

		private int value;

		private ForecastElementType(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static ForecastElementType fromInt(int value) {

			switch (value) {
			case 1:
				return BTS;
			case 2:
				return BSC;
			case 3:
				return RNC;
			case 4:
				return NODEB;
			case 5:
				return ENODEB;
			case 6:
				return CELL_2G;
			case 7:
				return CELL_3G;
			case 8:
				return CELL_4G;
			case 9:
				return SRAN;
			case 10:
				return IDU;
			case 11:
				return ROUTER;
			case 12:
				return ROUTER_PORT;
			case 13:
				return IDU_PORT;
			case 14:
				return MISC_TRAFFIC;
			case 15:
				return ZONE;
			case 16:
				return REGION;
			case 17:
				return NODE;
			case 18:
				return ADM;
			case 19:
				return ADM_PORT;
			default:
				return Unknown;
			}
		}

		public static NODES fromForecastElementType(ForecastElementType forecastElementType) {
			switch (forecastElementType) {
			case BSC:
				return NODES.BSC;
			case BTS:
				return NODES.BTS;
			case RNC:
				return NODES.RNC;
			case NODEB:
				return NODES.NodeB;
			case ENODEB:
				return NODES.eNodeB;
			case CELL_2G:
				return NODES.GSMCell;
			case CELL_3G:
				return NODES.UMTSCell;
			case CELL_4G:
				return NODES.LTECell;
			case SRAN:
				return NODES.RAN_BS;
			case MISC_TRAFFIC:
				return NODES.MISC_Traffic;
			default:
				break;
			}

			return null;
		}

		public static ForecastElementType fromNODES(NODES nodeType) {
			switch (nodeType) {
			case BSC:
				return BSC;
			case BTS:
				return BTS;
			case RNC:
				return RNC;
			case NodeB:
				return NODEB;
			case eNodeB:
				return ENODEB;
			case GSMCell:
				return CELL_2G;
			case UMTSCell:
				return CELL_3G;
			case LTECell:
				return CELL_4G;
			case RAN_BS:
				return SRAN;
			case MISC_Traffic:
				return MISC_TRAFFIC;
			default:
				break;
			}

			return null;
		}

		public NODES toNodes() {
			return fromForecastElementType(this);
		}

		public String toString() {

			switch (this) {
			case BTS:
				return "BTS";
			case BSC:
				return "BSC";
			case RNC:
				return "RNC";
			case NODEB:
				return "NODEB";
			case ENODEB:
				return "ENODEB";
			case CELL_2G:
				return "CELL_2G";
			case CELL_3G:
				return "CELL_3G";
			case CELL_4G:
				return "CELL_4G";
			case SRAN:
				return "SRAN";
			case IDU:
				return "IDU";
			case ROUTER:
				return "ROUTER";
			case ROUTER_PORT:
				return "ROUTER_PORT";
			case IDU_PORT:
				return "IDU Port";
			case MISC_TRAFFIC:
				return "MISC_TRAFFIC";
			case ZONE:
				return "ZONE";
			case REGION:
				return "REGION";
			case NODE:
				return "NODE";
			case ADM:
				return "ADM";
			case ADM_PORT:
				return "ADM_PORT";
			default:
				return "Unknown";
			}
		}

		public String toCustomString() {

			switch (this) {
			case BTS:
				return "BTS";
			case BSC:
				return "BSC";
			case RNC:
				return "RNC";
			case NODEB:
				return "NODEB";
			case ENODEB:
				return "ENODEB";
			case CELL_2G:
				return "2G_CELL";
			case CELL_3G:
				return "3G_CELL";
			case CELL_4G:
				return "4G_CELL";
			case SRAN:
				return "SRAN";
			case IDU:
				return "IDU";
			case ROUTER:
				return "ROUTER";
			case ROUTER_PORT:
				return "ROUTER_PORT";
			case IDU_PORT:
				return "IDU_PORT";
			case MISC_TRAFFIC:
				return "MISC_TRAFFIC";
			case ZONE:
				return "ZONE";
			case REGION:
				return "REGION";
			case NODE:
				return "NODE";
			case ADM:
				return "ADM";
			case ADM_PORT:
				return "ADM_PORT";
			default:
				return "Unknown";
			}
		}

		public static ForecastElementType fromPossibleNodeType(PossibleNodeType type) {
			switch (type) {
			case BSC:
				return BSC;
			case BTS:
				return BTS;
			case RNC:
				return RNC;
			case NodeB:
				return NODEB;
			case eNodeB:
				return ENODEB;
			case RanBs:
				return SRAN;
			case ThreeGCell:
				return CELL_3G;
			case GSM_CELL:
				return CELL_2G;
			case LTE_CELL:
				return CELL_4G;
			case MiscTraffic:
				return MISC_TRAFFIC;
			case IDU:
				return IDU;
			case Router:
				return ROUTER;
			case ADM:
				return ADM;
			default:
				break;
			}
			return null;
		}
	}

	public enum JasperParameterType {

		Unknown(-1), nodeName(1), startDate(2), endDate(3), dueDate(4);

		private int value;

		private JasperParameterType(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static JasperParameterType fromInt(int value) {

			switch (value) {
			case 1:
				return nodeName;
			case 2:
				return startDate;
			case 3:
				return endDate;
			case 4:
				return dueDate;
			default:
				return Unknown;
			}
		}

		public String toString() {

			switch (this) {
			case nodeName:
				return "nodeName";
			case startDate:
				return "startDate";
			case endDate:
				return "endDate";
			case dueDate:
				return "dueDate";
			default:
				return "Unknown";
			}
		}
	}

	public enum KpiReportCategory {

		Unknown(-1), RanSite(1), MwPath(2), PocSite(3), PocSiteIP(4), NetworkNode(5), PocSiteWithTrx(6),
		TailFeederTrx(7), TailFeederTrxWithDemands(8);

		private int value;

		private KpiReportCategory(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static KpiReportCategory fromInt(int value) {

			switch (value) {
			case 1:
				return RanSite;
			case 2:
				return MwPath;
			case 3:
				return PocSite;
			case 4:
				return PocSiteIP;
			case 5:
				return NetworkNode;
			case 6:
				return PocSiteWithTrx;
			case 7:
				return TailFeederTrx;
			case 8:
				return TailFeederTrxWithDemands;
			default:
				return Unknown;
			}
		}

		public String categoryString() {
			switch (this) {
			case RanSite:
				return "RAN_SITE";
			case MwPath:
				return "MW_PATH";
			case PocSite:
				return "POC_SITE";
			case PocSiteIP:
				return "POC_SITE_IP";
			case NetworkNode:
				return "NETWORK_NODES";
			case PocSiteWithTrx:
				return "POC_SITE_WITH_TRX";
			case TailFeederTrx:
				return "TAIL_FEEDER_TRX";
			case TailFeederTrxWithDemands:
				return "TAIL_FEEDER_TRX_WITH_DEMAND";
			default:
				return "Unknown";
			}
		}

		public String toString() {
			switch (this) {
			case RanSite:
				return "RAN Site Reports";
			case MwPath:
				return "Microwave Reports";
			case PocSite:
				return "POC Site Reports";
			case PocSiteIP:
				return "POC Site IP Reports";
			case NetworkNode:
				return "Network Nodes";
			case PocSiteWithTrx:
				return "POC Site With TrLinks";
			case TailFeederTrx:
				return "Tail Feeder TrLinks";
			case TailFeederTrxWithDemands:
				return "Tail Feeder TrLinks With Demands";
			default:
				return "Unknown";
			}
		}
	}

	public enum NodeTrafficType {

		Unknown(-1), Erlang(1), ThroughputUL(2), ThroughputDL(3), GSM_CS_TRAFFIC(4), GSM_PS_TRAFFIC(5),
		GSM_SDCCH_TRAFFIC(6),
		/** Bts */
		PDCHS_PER_BTS(7), UL_PDCHS_PER_BTS(8), PDCHS_PER_CELL(9), UL_PDCHS_PER_CELL(10), TRAFFIC_PER_CELL_ERLANG(11),
		UPLK_TRAFFIC_PER_CELL_ERLANG(12), TRAFFIC_PER_BTS_ERLANG(13), UPLK_TRAFFIC_PER_BTS_ERLANG(14),
		DL_THROUGHP_UT_PER_CELL(15), UL_THROUGH_PUT_PER_CELL(16), DL_THROUGHP_UT_PER_BTS(17),
		UL_THROUGHP_UT_PER_BTS(18),
		/** Bsc */
		ERLANGS_TRAFFIC(19), MAX_THROUGHPUT(20),
		/** FourGCell */
		DL_CARRIED_PRBS(21), UL_CARRIED_PRBS(22), DL_CARRIED_THROUGHPUT(23), UL_CARRIED_THROUGHPUT(24),

		DLCS1(25), DLCS2(26), DLCS3(27), DLCS4(28), DLMSC1(29), DLMSC2(30), DLMSC3(31), DLMSC4(32), DLMSC5(33),
		DLMSC6(34), DLMSC7(35), DLMSC8(36), DLMCS9(37),

		ULCS1(38), ULCS2(39), ULCS3(40), ULCS4(41), ULMSC1(42), ULMSC2(43), ULMSC3(44), ULMSC4(45), ULMSC5(46),
		ULMSC6(47), ULMSC7(48), ULMSC8(49), ULMCS9(50),

		DL_CARRIED_POWER(51), UL_CARRIED_POWER(52), DL_PS_THROUGHPUT(53), UL_PS_THROUGHPUT(54),
		RRC_ATTCONNESTAB_CALLREEST(55), RRC_ATTCONNESTAB_DETACH(56), RRC_ATTCONNESTAB_EMGCALL(57),
		RRC_ATTCONNESTAB_IRATCCO(58), RRC_ATTCONNESTAB_IRATCELRES(59), RRC_ATTCONNESTAB_OGLWPRSIG(60),
		RRC_ATTCONNESTAB_OGHHPRSIG(61), RRC_ATTCONNESTAB_OGSUBCALL(62), RRC_ATTCONNESTAB_ORGBKGCALL(63),
		RRC_ATTCONNESTAB_ORGCONVCALL(64), RRC_ATTCONNESTAB_ORGERCALL(65), RRC_ATTCONNESTAB_ORGSTRCALL(66),
		RRC_ATTCONNESTAB_REG(67), RRC_ATTCONNESTAB_TMBKGCALL(68), RRC_ATTCONNESTAB_TMCONVCALL(69),
		RRC_ATTCONNESTAB_TMHHPRSIG(70), RRC_ATTCONNESTAB_TMLWPRSIG(71), RRC_ATTCONNESTAB_TMERCALL(72),
		RRC_ATTCONNESTAB_TMSTRCALL(73), RRC_ATTCONNESTAB_UNKNOWN(74), RRC_ATTCONNESTAB_MBMSREP(75),
		RRC_ATTCONNESTAB_MBMSPTP(76), VS_RRC_SetupConnEstab_Cell(77), VS_RRC_SUCCCONNESTAB_THIRD(78),
		VS_RRC_SUCCCONNESTAB_SECOND(79), VS_RRC_ATTCONNESTAB_CELL(80), RRC_SUCCCONNESTAB_SUM(81),
		DL_CARRIED_PRBS_PER_ENODEB(82), UL_CARRIED_PRBS_PER_ENODEB(83), DL_THROUGHP_UT_PER_BSC(84),
		UL_THROUGHP_UT_PER_BSC(85), R99_CODES(86), HSDPA_CODES(87), DL_CES(88), UL_CES(89), TCP(90), RTWP(91),
		ThroughputULKbps(92), ThroughputULMbps(93), ThroughputDLKbps(94), ThroughputDLMbps(95);

		private int value;

		private NodeTrafficType(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static NodeTrafficType fromInt(int value) {

			switch (value) {
			case 1:
				return Erlang;
			case 2:
				return ThroughputUL;
			case 3:
				return ThroughputDL;
			case 55:
				return RRC_ATTCONNESTAB_CALLREEST;
			case 56:
				return RRC_ATTCONNESTAB_DETACH;
			case 57:
				return RRC_ATTCONNESTAB_EMGCALL;
			case 58:
				return RRC_ATTCONNESTAB_IRATCCO;
			case 59:
				return RRC_ATTCONNESTAB_IRATCELRES;
			case 60:
				return RRC_ATTCONNESTAB_OGLWPRSIG;
			case 61:
				return RRC_ATTCONNESTAB_OGHHPRSIG;
			case 62:
				return RRC_ATTCONNESTAB_OGSUBCALL;
			case 63:
				return RRC_ATTCONNESTAB_ORGBKGCALL;
			case 64:
				return RRC_ATTCONNESTAB_ORGCONVCALL;
			case 65:
				return RRC_ATTCONNESTAB_ORGERCALL;
			case 66:
				return RRC_ATTCONNESTAB_ORGSTRCALL;
			case 67:
				return RRC_ATTCONNESTAB_REG;
			case 68:
				return RRC_ATTCONNESTAB_TMBKGCALL;
			case 69:
				return RRC_ATTCONNESTAB_TMCONVCALL;
			case 70:
				return RRC_ATTCONNESTAB_TMHHPRSIG;
			case 71:
				return RRC_ATTCONNESTAB_TMLWPRSIG;
			case 72:
				return RRC_ATTCONNESTAB_TMERCALL;
			case 73:
				return RRC_ATTCONNESTAB_TMSTRCALL;
			case 74:
				return RRC_ATTCONNESTAB_UNKNOWN;
			case 75:
				return RRC_ATTCONNESTAB_MBMSREP;
			case 76:
				return RRC_ATTCONNESTAB_MBMSPTP;
			case 77:
				return VS_RRC_SetupConnEstab_Cell;
			case 78:
				return VS_RRC_SUCCCONNESTAB_THIRD;
			case 79:
				return VS_RRC_SUCCCONNESTAB_SECOND;
			case 80:
				return VS_RRC_ATTCONNESTAB_CELL;
			case 81:
				return RRC_SUCCCONNESTAB_SUM;
			default:
				return Unknown;
			}
		}

		public String toString() {

			switch (this) {
			case Erlang:
				return "CS Erlang";
			case ThroughputUL:
				return "UL PS Throughput (bps)";
			case ThroughputULKbps:
				return "UL PS Throughput (kbps)";
			case ThroughputULMbps:
				return "UL PS Throughput (mbps)";
			case ThroughputDL:
				return "DL PS Throughput (bps)";
			case ThroughputDLKbps:
				return "DL PS Throughput (kbps)";
			case ThroughputDLMbps:
				return "DL PS Throughput (mbps)";
			case GSM_CS_TRAFFIC:
				return "CS Traffic";
			case GSM_PS_TRAFFIC:
				return "PS Traffic";
			case GSM_SDCCH_TRAFFIC:
				return "SDCCH Traffic";
			case RRC_ATTCONNESTAB_CALLREEST:
				return "RRC_ATTCONNESTAB_CALLREEST";
			case RRC_ATTCONNESTAB_DETACH:
				return "RRC_ATTCONNESTAB_DETACH";
			case RRC_ATTCONNESTAB_EMGCALL:
				return "RRC_ATTCONNESTAB_EMGCALL";
			case RRC_ATTCONNESTAB_IRATCCO:
				return "RRC_ATTCONNESTAB_IRATCCO";
			case RRC_ATTCONNESTAB_IRATCELRES:
				return "RRC_ATTCONNESTAB_IRATCELRES";
			case RRC_ATTCONNESTAB_OGLWPRSIG:
				return "RRC_ATTCONNESTAB_OGLWPRSIG";
			case RRC_ATTCONNESTAB_OGHHPRSIG:
				return "RRC_ATTCONNESTAB_OGHHPRSIG";
			case RRC_ATTCONNESTAB_OGSUBCALL:
				return "RRC_ATTCONNESTAB_OGSUBCALL";
			case RRC_ATTCONNESTAB_ORGBKGCALL:
				return "RRC_ATTCONNESTAB_ORGBKGCALL";
			case RRC_ATTCONNESTAB_ORGCONVCALL:
				return "RRC_ATTCONNESTAB_ORGCONVCALL";
			case RRC_ATTCONNESTAB_ORGERCALL:
				return "RRC_ATTCONNESTAB_ORGINTERCALL";
			case RRC_ATTCONNESTAB_ORGSTRCALL:
				return "RRC_ATTCONNESTAB_ORGSTRCALL";
			case RRC_ATTCONNESTAB_REG:
				return "RRC_ATTCONNESTAB_REG";
			case RRC_ATTCONNESTAB_TMBKGCALL:
				return "RRC_ATTCONNESTAB_TMBKGCALL";
			case RRC_ATTCONNESTAB_TMCONVCALL:
				return "RRC_ATTCONNESTAB_TMCONVCALL";
			case RRC_ATTCONNESTAB_TMHHPRSIG:
				return "RRC_ATTCONNESTAB_TMHHPRSIG";
			case RRC_ATTCONNESTAB_TMLWPRSIG:
				return "RRC_ATTCONNESTAB_TMLWPRSIG";
			case RRC_ATTCONNESTAB_TMERCALL:
				return "RRC_ATTCONNESTAB_TMINTERCALL";
			case RRC_ATTCONNESTAB_TMSTRCALL:
				return "RRC_ATTCONNESTAB_TMSTRCALL";
			case RRC_ATTCONNESTAB_UNKNOWN:
				return "RRC_ATTCONNESTAB_UNKNOWN";
			case RRC_ATTCONNESTAB_MBMSREP:
				return "RRC_ATTCONNESTAB_MBMSREP";
			case RRC_ATTCONNESTAB_MBMSPTP:
				return "RRC_ATTCONNESTAB_MBMSPTP";
			case VS_RRC_SetupConnEstab_Cell:
				return "VS.RRC.SetupConnEstab.Cell";
			case VS_RRC_SUCCCONNESTAB_THIRD:
				return "VS_RRC_SUCCCONNESTAB_THIRD";
			case VS_RRC_SUCCCONNESTAB_SECOND:
				return "VS_RRC_SUCCCONNESTAB_SECOND";
			case VS_RRC_ATTCONNESTAB_CELL:
				return "VS_RRC_ATTCONNESTAB_CELL";
			case RRC_SUCCCONNESTAB_SUM:
				return "RRC_SUCCCONNESTAB_SUM";
			case ERLANGS_TRAFFIC:
				return "CS Traffic";

			case PDCHS_PER_BTS:
			case PDCHS_PER_CELL:
				return "PS Traffic";

			case TRAFFIC_PER_CELL_ERLANG:
			case TRAFFIC_PER_BTS_ERLANG:
				return "CS Traffic";

			case DL_THROUGHP_UT_PER_CELL:
			case DL_THROUGHP_UT_PER_BTS:
			case DL_THROUGHP_UT_PER_BSC:
				return "DL PS Throughput (bps)";

			case UL_THROUGH_PUT_PER_CELL:
			case UL_THROUGHP_UT_PER_BTS:
			case UL_THROUGHP_UT_PER_BSC:
				return "UL PS Throughput (bps)";

			case DL_CARRIED_PRBS:
			case DL_CARRIED_PRBS_PER_ENODEB:
				return "Avg DL PRBs";

			case UL_CARRIED_PRBS:
			case UL_CARRIED_PRBS_PER_ENODEB:
				return "Avg UL PRBs";

			case DL_CARRIED_THROUGHPUT:
				return "DL PS Throughput (bps)";

			case UL_CARRIED_THROUGHPUT:
				return "UL PS Throughput (bps)";

			case DL_CARRIED_POWER:
				return "Avg DL Transmit Power";
			case R99_CODES:
			case HSDPA_CODES:
			case DL_CES:
			case UL_CES:
			case TCP:
			case RTWP:
			case DL_PS_THROUGHPUT:
			case UL_PS_THROUGHPUT:
				return super.toString();

			default:
				return "Unknown";
			}
		}

		public String toShortString() {

			switch (this) {
			case Erlang:
				return "ERLA";
			case ThroughputUL:
				return "THROU_UL";
			case ThroughputDL:
				return "THROU_DL";
			default:
				return "Unknown";
			}
		}

	}

	public enum KpiReportReference {

		// Unknown(-1), ref463(1),ref462(2),ref369(3), ref373(4),
		// ref374(5),ref394(6),ref445E(7),ref445P(8),ref446E(9),ref446P(10),ref447E(11),ref447P(12),ref450(13),ref454(14),ref457(15),ref456(16),ref459(17),ref464(18);
		Unknown(-1), ref462(1), ref394(2), ref445E(3), ref445P(4), ref446E(5), ref446P(6), ref447E(7), ref447P(8),
		ref450(9), ref454(10), ref457(11), ref456(12), ref459(13), ref464(14), ref372(15), ref373(16), ref374(17),
		ref377(18), ref380(19), ref385(20), ref388(21), ref393(22), ref396(23), ref398(24), ref400(25), ref401(26),
		ref451(27), ref453(28), ref455(29), ref458(30), ref463(31), ref1976(32), ref2025(33), ref118_01(34),
		ref118_10B(35), ref118_02(36), ref118_12(37), ref1779(38), ref376(39), ref371(40), ref369(41);

		private int value;

		private KpiReportReference(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static KpiReportReference fromInt(int value) {

			switch (value) {
			case 1:
				return ref462;
			case 2:
				return ref394;
			case 3:
				return ref445E;
			case 4:
				return ref445P;
			case 5:
				return ref446E;
			case 6:
				return ref446P;
			case 7:
				return ref447E;
			case 8:
				return ref447P;
			case 9:
				return ref450;
			case 10:
				return ref454;
			case 11:
				return ref457;
			case 12:
				return ref456;
			case 13:
				return ref459;
			case 14:
				return ref464;
			case 15:
				return ref372;
			case 16:
				return ref373;
			case 17:
				return ref374;
			case 18:
				return ref377;
			case 19:
				return ref380;
			case 20:
				return ref385;
			case 21:
				return ref388;
			case 22:
				return ref393;
			case 23:
				return ref396;
			case 24:
				return ref398;
			case 25:
				return ref400;
			case 26:
				return ref401;
			case 27:
				return ref451;
			case 28:
				return ref453;
			case 29:
				return ref455;
			case 30:
				return ref458;
			case 31:
				return ref463;
			case 32:
				return ref1976;
			case 33:
				return ref2025;
			case 34:
				return ref118_01;
			case 35:
				return ref118_10B;
			case 36:
				return ref118_02;
			case 37:
				return ref118_12;
			case 38:
				return ref1779;
			case 39:
				return ref376;
			case 40:
				return ref371;
			case 41:
				return ref369;
			default:
				return Unknown;
			}
		}

		public String kpiNumber() {
			switch (this) {
			case ref462:
				return "462";
			case ref394:
				return "394";
			case ref445E:
				return "Executed_445";
			case ref445P:
				return "Planned_445";
			case ref446E:
				return "Executed_446";
			case ref446P:
				return "Planned_446";
			case ref447E:
				return "Executed_447";
			case ref447P:
				return "Planned_447";
			case ref450:
				return "450";
			case ref454:
				return "454";
			case ref457:
				return "457";
			case ref456:
				return "456";
			case ref459:
				return "459";
			case ref464:
				return "464";
			case ref372:
				return "372";
			case ref373:
				return "373";
			case ref374:
				return "374";
			case ref377:
				return "377";
			case ref380:
				return "380";
			case ref385:
				return "385";
			case ref388:
				return "388";
			case ref393:
				return "393";
			case ref396:
				return "396";
			case ref398:
				return "398";
			case ref400:
				return "400";
			case ref401:
				return "401";
			case ref451:
				return "451";
			case ref453:
				return "453";
			case ref455:
				return "455";
			case ref458:
				return "458";
			case ref463:
				return "463";
			case ref1976:
				return "1976";
			case ref2025:
				return "2025";
			case ref118_01:
				return "118_01";
			case ref118_10B:
				return "118_10B";
			case ref118_02:
				return "118_02";
			case ref118_12:
				return "118_12";
			case ref1779:
				return "1779";
			case ref376:
				return "376";
			case ref371:
				return "371";
			case ref369:
				return "369";
			default:
				return "Unknown";
			}
		}

		public String toString() {
			switch (this) {
			case ref462:
				return "TTRM 462 POC1 SITES (AGGREGATION SITES HOSTING BSC/RNC) # CUM";
			case ref394:
				return "TTRM 394 Total Links using BEP2.0 #Cum";
			case ref445E:
				return "TTRM 445 POC3 SITES WITH BEP1.0 (IP/MPLS) # CUM_excuted";
			case ref445P:
				return "TTRM 445 POC3 SITES WITH BEP1.0 (IP/MPLS) # CUM_planned";
			case ref446E:
				return "TTRM 446 POC2 SITES WITH BEP1.0 (IP/MPLS) # CUM_excuted";
			case ref446P:
				return "TTRM 446 POC2 SITES WITH BEP1.0 (IP/MPLS) # CUM_planned";
			case ref447E:
				return "TTRM 447 POC1 SITES WITH BEP1.0 (IP/MPLS) # CUM_excuted";
			case ref447P:
				return "TTRM 447 POC1 SITES WITH BEP1.0 (IP/MPLS) # CUM_planned";
			case ref450:
				return "TTRM 450 TOTAL BEP1 NODES # CUM";
			case ref454:
				return "TTRM 454 POC3 SITES # CUM";
			case ref457:
				return "TTRM 457 POC2 SITES # CUM";
			case ref456:
				return "TTRM 456 THEREOF POC3 SITES WITH BEP2 (MW ETHER.) # CUM";
			case ref459:
				return "TTRM 459 THEREOF POC2 SITES WITH BEP2.0 (MW ETHERNET) # CUM";
			case ref464:
				return "TTRM 464 THEREOF POC1 SITES WITH BEP2.0 (MW ETHERNET) # CUM";
			case ref372:
				return "TTRM 372 Total RAN sites by legacy transmission";
			case ref373:
				return "TTRM 373 RAN SITES CONN. BY LEGACY MW ONLY";
			case ref374:
				return "TTRM 374 RAN SITES CONN. BY MW PDH RADIO ONLY (EXCL. ETH) # CUM";
			case ref377:
				return "TTRM 377 RAN SITES CONN. BY (FIBRE) LEASED LINES OR COMBINATION #";
			case ref380:
				return "TTRM 380 LL E1 equivalent in Access Tx # Cum";
			case ref385:
				return "TTRM 385 TOTAL LINKS USING MW LEGACY # CUM";
			case ref388:
				return "TTRM 388 RAN SITES CONN. BY MW SDH RADIO ONLY (EXCL. ETH) #CUM";
			case ref393:
				return "TTRM 393 RAN sites conn. via MW Ether. radio (BEP 2.0 PDH only) #";
			case ref396:
				return "TTRM 396 MW BEP 2.0 radio link upgrade (remains BEP2.0) # Cum";
			case ref398:
				return "TTRM 398 RAN SITES CONN. BY OWN / DARK FO # CUM";
			case ref400:
				return "TTRM 400 RAN sites conn. by Managed Eth. (Fibre) # Cum";
			case ref401:
				return "TTRM 401 RAN sites conn. by Managed Eth. (Non Fibre) # Cum";
			case ref451:
				return "TTRM 451 TOTAL ATM NODES # CUM";
			case ref453:
				return "TTRM 453 REGIONAL BACKHAUL SELF-BUILD %";
			case ref455:
				return "TTRM 455 thereof PoC3 sites conn. by Fibre (own/Dark) # Cum";
			case ref458:
				return "TTRM 458 THEREOF POC 2 SITES CONN. BY FIBRE (OWN/DARK) # CUM";
			case ref463:
				return "TTRM 463 THEREOF POC1 SITES CONN. BY FIBRE (OWN/DARK) # CUM";
			case ref1976:
				return "TTRM 1976 RAN SITES CONN. BY (NON-FIBRE) LEASED LINES OR COMBINATION # CUM";
			case ref2025:
				return "TTRM 2025 TOTAL SDH NODES IN BACKHAUL # CUM";
			case ref118_01:
				return "TTRM 118-01 - TOTAL NUMBER OF REPORTING (ETHERNET) POINT TO POINT TAIL LINKS";
			case ref118_10B:
				return "TTRM 118-10B - TOTAL NUMBER OF POINT TO POINT ETHERNET FEEDER LINKS (REP)";
			case ref118_02:
				return "TTRM 118-02 - Total Ethernet Tail Capacity in DL (Mbps)_Mbit/s (TTRF_2361)";
			case ref118_12:
				return "TTRM 118-12 - Total Ethernet Feeder Capacity in DL (Mbps)_Mbit/s (TTRF_2364)";
			case ref1779:
				return "TTRM 1779 RAN sites conn. by MW Ether. (BEP 2.0 Ether/Hybrid) # Cum";
			case ref376:
				return "TTRM_376_RAN sites conn. by legacy MW (PDH, Point to Multip., Leg. Ether.)_# Cum";
			case ref371:
				return "TTRM 371 End-to-End TX Self Build %";
			case ref369:
				return "";
			default:
				return "Unknown";
			}
		}
	}

	public enum JasperDashboradCategory {
		Unknown(-1), Availability(1), AllCounters(2), RSL(3), G826(4), ACM(5), EthernetTraffic(6), MainDashboard(7),
		RSL_ALL(8), Connectivity(9), NSN(10);

		private int value;

		private JasperDashboradCategory(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static JasperDashboradCategory fromInt(int value) {
			switch (value) {
			case 1:
				return Availability;
			case 2:
				return AllCounters;
			case 3:
				return RSL;
			case 4:
				return G826;
			case 5:
				return ACM;
			case 6:
				return EthernetTraffic;
			case 7:
				return MainDashboard;
			case 8:
				return RSL_ALL;
			case 9:
				return Connectivity;
			case 10:
				return NSN;
			default:
				return Unknown;
			}
		}

		public String toShortString() {
			switch (this) {
			case Availability:
				return "AVAILABILITY";

			case RSL:
				return "RSL";

			case G826:
				return "G826";

			case ACM:
				return "ACM";

			case EthernetTraffic:
				return "ETHERNET";

			case AllCounters:
				return "ALL";

			case MainDashboard:
				return "MainDashboard";

			case RSL_ALL:
				return "RSL_ALL";

			case Connectivity:
				return "CONNECTIVITY";

			case NSN:
				return "NSN";

			default:
				return "Unknown";
			}
		}

		public String toString() {
			switch (this) {
			case Availability:
				return "Availability";

			case RSL:
				return "RSL";

			case G826:
				return "G.826";

			case ACM:
				return "ACM";

			case EthernetTraffic:
				return "Ethernet Traffic";

			case AllCounters:
				return "All Counters";

			case MainDashboard:
				return "Main Dashboard";

			case RSL_ALL:
				return "RSL ALL";

			case Connectivity:
				return "Connectivity";

			default:
				return "Unknown";
			}
		}
	}

	public enum ReportElementType {

		Unknown(-1), IDU(1), Link(2);

		private int value;

		private ReportElementType(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static ReportElementType fromInt(int value) {
			switch (value) {
			case 1:
				return IDU;
			case 2:
				return Link;
			default:
				return Unknown;
			}
		}

		public String toString() {
			switch (this) {
			case IDU:
				return "IDU";

			case Link:
				return "LINK";

			default:
				return "Unknown";
			}
		}
	}

	public enum PmDashboardReportKey {

		Unknown(-1), PM_DASHBOARD_MainDashboard_SUMMARY(1), PM_DASHBOARD_RSL_ALL_SUMMARY(2), RSL_IDU_H_DASHBOARD(3),
		RSL_IDU_D_DASHBOARD(4), RSL_IDU_ELEMENT_FILTERED_TABLE_R(5), RSL_LINK_D_DASHBOARD(6),
		RSL_LINK_TABLE_ASYMMETRIC_R(7), RSL_LINK_TABLE_HIGH_BER_R(8), RSL_LINK_TABLE_LOW_AVAILABILITY_R(9),
		RSL_LINK_TABLE_LOW_POWER_10_R(10), RSL_LINK_TABLE_LOW_POWER_5_R(11), RSL_IDU_TABLE_FLUCTUATING_RSL_R(12),
		G826_IDU_H_DASHBOARD(13), G826_IDU_D_DASHBOARD(14), PM_DASHBOARD_G826_SUMMARY(15),
		G826_IDU_ELEMENT_FILTERED_TABLE_R(16), G826_LINK_D_DASHBOARD(17), ACM_IDU_H_DASHBOARD(18),
		ACM_IDU_D_DASHBOARD(19), PM_DASHBOARD_ACM_SUMMARY(20), ACM_IDU_ELEMENT_FILTERED_TABLE_R(21),
		ACM_LINK_D_DASHBOARD(22), PM_DASHBOARD_ETHERNET_SUMMARY(23), ETHERNET_IDU_H_DASHBOARD(24),
		ETHERNET_IDU_D_DASHBOARD(25), ETHERNET_IDU_ELEMENT_FILTERED_TABLE_R(26), ETHERNET_LINK_D_DASHBOARD(27),
		AVAILABILITY_CONNECTIVITY(28), AVAILABILITY_SUMMARY(29), PM_DASHBOARD_CONNECTIVITY_SUMMARY(30),
		CONNECTIVITY_IDU_TABLE_ACTIVE_NE_R(31), ACM_24H_RX_TX_DASHBOARD(32), ACM_24H_TX_RX_DASHBOARD(33),
		ACM_3M_RX_TX_DASHBOARD(34), ACM_3M_TX_RX_DASHBOARD(35), ACM_24H_STATISTICS_LINK_R(36),
		ACM_3M_STATISTICS_LINK_R(37), ACM_24H_STATISTICS_DASHBOARD(38), ACM_3M_STATISTICS_DASHBOARD(39),
		PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_DAILY(40), PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_MONTHLY(41),
		PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_YEARLY(42), PM_DASHBOARD_AVAILABILITY_SRAL_XD_DAILY(43),
		PM_DASHBOARD_AVAILABILITY_SRAL_XD_MONTHLY(44), PM_DASHBOARD_AVAILABILITY_SRAL_XD_YEARLY(45),
		PM_DASHBOARD_AVAILABILITY_FPMR_DAILY(46), PM_DASHBOARD_AVAILABILITY_FPMR_MONTHLY(47),
		PM_DASHBOARD_AVAILABILITY_FPMR_YEARLY(48), PM_DASHBOARD_AVAILABILITY_FPR_DAILY(49),
		PM_DASHBOARD_AVAILABILITY_FPR_MONTHLY(50), PM_DASHBOARD_AVAILABILITY_FPR_YEARLY(51),
		PM_DASHBOARD_AVAILABILITY_200_FPH_DAILY(52), PM_DASHBOARD_AVAILABILITY_200_FPH_MONTHLY(53),
		PM_DASHBOARD_AVAILABILITY_200_FPH_YEARLY(54), PM_DASHBOARD_AVAILABILITY_800_FPH_DAILY(55),
		PM_DASHBOARD_AVAILABILITY_800_FPH_MONTHLY(56), PM_DASHBOARD_AVAILABILITY_800_FPH_YEARLY(57),
		PM_DASHBOARD_AVAILABILITY_A2200_DAILY(58), PM_DASHBOARD_AVAILABILITY_A2200_MONTHLY(59),
		PM_DASHBOARD_AVAILABILITY_A2200_YEARLY(60), RSL_LINK_H_DASHBOARD(61), G826_LINK_H_DASHBOARD(62),
		ACM_LINK_H_DASHBOARD(63), ETHERNET_LINK_H_DASHBOARD(64), PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_METROPOLIS(65),
		PM_DASHBOARD_AVAILABILITY_SRAL_XD_METROPOLIS(66), PM_DASHBOARD_AVAILABILITY_FPMR_METROPOLIS(67),
		PM_DASHBOARD_AVAILABILITY_FPR_METROPOLIS(68), PM_DASHBOARD_AVAILABILITY_200_FPH_METROPOLIS(69),
		PM_DASHBOARD_AVAILABILITY_800_FPH_METROPOLIS(70), PM_DASHBOARD_AVAILABILITY_A2200_METROPOLIS(71),
		ACM_MOST_PRODUCE_PROFILE_DASHBOARD(72), ACM_MULTIPLE_PROFILE_DASHBOARD(73),
		FLEXIMETRO_IDU_ELEMENT_H_DASHBOARD_RING(74), SRAL_XD_IDU_ELEMENT_H_DASHBOARD_RING(75),
		FPMR_IDU_ELEMENT_H_DASHBOARD_RING(76), FPR_IDU_ELEMENT_H_DASHBOARD_RING(77),
		FPH_200_IDU_ELEMENT_H_DASHBOARD_RING(78), FPH_800_IDU_ELEMENT_H_DASHBOARD_RING(79),
		A2200_IDU_ELEMENT_H_DASHBOARD_RING(80), PM_DASHBOARD_CONNECTIVITY_ACTIVE_LINK(81),
		NSN_LINK_BANDWIDTH_DASHBOARD(82), NSN_LINK_FREQUENCY_DASHBOARD(83), NSN_LINK_POWER_DASHBOARD(84),
		CONNECTIVITY_IDU_TABLE_FAILED_NE_R(85);

		private int value;

		private PmDashboardReportKey(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static PmDashboardReportKey fromInt(int value) {
			switch (value) {
			case 1:
				return PM_DASHBOARD_MainDashboard_SUMMARY;
			case 2:
				return PM_DASHBOARD_RSL_ALL_SUMMARY;
			case 3:
				return RSL_IDU_H_DASHBOARD;
			case 4:
				return RSL_IDU_D_DASHBOARD;
			case 5:
				return RSL_IDU_ELEMENT_FILTERED_TABLE_R;
			case 6:
				return RSL_LINK_D_DASHBOARD;
			case 7:
				return RSL_LINK_TABLE_ASYMMETRIC_R;
			case 8:
				return RSL_LINK_TABLE_HIGH_BER_R;
			case 9:
				return RSL_LINK_TABLE_LOW_AVAILABILITY_R;
			case 10:
				return RSL_LINK_TABLE_LOW_POWER_10_R;
			case 11:
				return RSL_LINK_TABLE_LOW_POWER_5_R;
			case 12:
				return RSL_IDU_TABLE_FLUCTUATING_RSL_R;
			case 13:
				return G826_IDU_H_DASHBOARD;
			case 14:
				return G826_IDU_D_DASHBOARD;
			case 15:
				return PM_DASHBOARD_G826_SUMMARY;
			case 16:
				return G826_IDU_ELEMENT_FILTERED_TABLE_R;
			case 17:
				return G826_LINK_D_DASHBOARD;
			case 18:
				return ACM_IDU_H_DASHBOARD;
			case 19:
				return ACM_IDU_D_DASHBOARD;
			case 20:
				return PM_DASHBOARD_ACM_SUMMARY;
			case 21:
				return ACM_IDU_ELEMENT_FILTERED_TABLE_R;
			case 22:
				return ACM_LINK_D_DASHBOARD;
			case 23:
				return PM_DASHBOARD_ETHERNET_SUMMARY;
			case 24:
				return ETHERNET_IDU_H_DASHBOARD;
			case 25:
				return ETHERNET_IDU_D_DASHBOARD;
			case 26:
				return ETHERNET_IDU_ELEMENT_FILTERED_TABLE_R;
			case 27:
				return ETHERNET_LINK_D_DASHBOARD;
			case 28:
				return AVAILABILITY_CONNECTIVITY;
			case 29:
				return AVAILABILITY_SUMMARY;
			case 30:
				return PM_DASHBOARD_CONNECTIVITY_SUMMARY;
			case 31:
				return CONNECTIVITY_IDU_TABLE_ACTIVE_NE_R;
			case 32:
				return ACM_24H_RX_TX_DASHBOARD;
			case 33:
				return ACM_24H_TX_RX_DASHBOARD;
			case 34:
				return ACM_3M_RX_TX_DASHBOARD;
			case 35:
				return ACM_3M_TX_RX_DASHBOARD;
			case 36:
				return ACM_24H_STATISTICS_LINK_R;
			case 37:
				return ACM_3M_STATISTICS_LINK_R;
			case 38:
				return ACM_24H_STATISTICS_DASHBOARD;
			case 39:
				return ACM_3M_STATISTICS_DASHBOARD;
			case 40:
				return PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_DAILY;
			case 41:
				return PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_MONTHLY;
			case 42:
				return PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_YEARLY;
			case 43:
				return PM_DASHBOARD_AVAILABILITY_SRAL_XD_DAILY;
			case 44:
				return PM_DASHBOARD_AVAILABILITY_SRAL_XD_MONTHLY;
			case 45:
				return PM_DASHBOARD_AVAILABILITY_SRAL_XD_YEARLY;
			case 46:
				return PM_DASHBOARD_AVAILABILITY_FPMR_DAILY;
			case 47:
				return PM_DASHBOARD_AVAILABILITY_FPMR_MONTHLY;
			case 48:
				return PM_DASHBOARD_AVAILABILITY_FPMR_YEARLY;
			case 49:
				return PM_DASHBOARD_AVAILABILITY_FPR_DAILY;
			case 50:
				return PM_DASHBOARD_AVAILABILITY_FPR_MONTHLY;
			case 51:
				return PM_DASHBOARD_AVAILABILITY_FPR_YEARLY;
			case 52:
				return PM_DASHBOARD_AVAILABILITY_200_FPH_DAILY;
			case 53:
				return PM_DASHBOARD_AVAILABILITY_200_FPH_MONTHLY;
			case 54:
				return PM_DASHBOARD_AVAILABILITY_200_FPH_YEARLY;
			case 55:
				return PM_DASHBOARD_AVAILABILITY_800_FPH_DAILY;
			case 56:
				return PM_DASHBOARD_AVAILABILITY_800_FPH_MONTHLY;
			case 57:
				return PM_DASHBOARD_AVAILABILITY_800_FPH_YEARLY;
			case 58:
				return PM_DASHBOARD_AVAILABILITY_A2200_DAILY;
			case 59:
				return PM_DASHBOARD_AVAILABILITY_A2200_MONTHLY;
			case 60:
				return PM_DASHBOARD_AVAILABILITY_A2200_YEARLY;
			case 61:
				return RSL_LINK_H_DASHBOARD;
			case 62:
				return G826_LINK_H_DASHBOARD;
			case 63:
				return ACM_LINK_H_DASHBOARD;
			case 64:
				return ETHERNET_LINK_H_DASHBOARD;
			case 65:
				return PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_METROPOLIS;
			case 66:
				return PM_DASHBOARD_AVAILABILITY_SRAL_XD_METROPOLIS;
			case 67:
				return PM_DASHBOARD_AVAILABILITY_FPMR_METROPOLIS;
			case 68:
				return PM_DASHBOARD_AVAILABILITY_FPR_METROPOLIS;
			case 69:
				return PM_DASHBOARD_AVAILABILITY_200_FPH_METROPOLIS;
			case 70:
				return PM_DASHBOARD_AVAILABILITY_800_FPH_METROPOLIS;
			case 71:
				return PM_DASHBOARD_AVAILABILITY_A2200_METROPOLIS;
			case 72:
				return ACM_MOST_PRODUCE_PROFILE_DASHBOARD;
			case 73:
				return ACM_MULTIPLE_PROFILE_DASHBOARD;
			case 74:
				return FLEXIMETRO_IDU_ELEMENT_H_DASHBOARD_RING;
			case 75:
				return SRAL_XD_IDU_ELEMENT_H_DASHBOARD_RING;
			case 76:
				return FPMR_IDU_ELEMENT_H_DASHBOARD_RING;
			case 77:
				return FPR_IDU_ELEMENT_H_DASHBOARD_RING;
			case 78:
				return FPH_200_IDU_ELEMENT_H_DASHBOARD_RING;
			case 79:
				return FPH_800_IDU_ELEMENT_H_DASHBOARD_RING;
			case 80:
				return A2200_IDU_ELEMENT_H_DASHBOARD_RING;
			case 81:
				return PM_DASHBOARD_CONNECTIVITY_ACTIVE_LINK;
			case 82:
				return NSN_LINK_BANDWIDTH_DASHBOARD;
			case 83:
				return NSN_LINK_FREQUENCY_DASHBOARD;
			case 84:
				return NSN_LINK_POWER_DASHBOARD;
			case 85:
				return CONNECTIVITY_IDU_TABLE_FAILED_NE_R;

			default:
				return Unknown;
			}
		}

		public String toString() {
			switch (this) {
			case PM_DASHBOARD_MainDashboard_SUMMARY:
				return "PM_DASHBOARD_MainDashboard_SUMMARY";
			case PM_DASHBOARD_RSL_ALL_SUMMARY:
				return "PM_DASHBOARD_RSL_ALL_SUMMARY";
			case RSL_IDU_H_DASHBOARD:
				return "RSL_IDU_H_DASHBOARD";
			case RSL_IDU_D_DASHBOARD:
				return "RSL_IDU_D_DASHBOARD";
			case RSL_IDU_ELEMENT_FILTERED_TABLE_R:
				return "RSL_IDU_ELEMENT_FILTERED_TABLE_R";
			case RSL_LINK_D_DASHBOARD:
				return "RSL_LINK_D_DASHBOARD";
			case RSL_LINK_TABLE_ASYMMETRIC_R:
				return "RSL_LINK_TABLE_ASYMMETRIC_R";
			case RSL_LINK_TABLE_HIGH_BER_R:
				return "RSL_LINK_TABLE_HIGH_BER_R";
			case RSL_LINK_TABLE_LOW_AVAILABILITY_R:
				return "RSL_LINK_TABLE_LOW_AVAILABILITY_R";
			case RSL_LINK_TABLE_LOW_POWER_10_R:
				return "RSL_LINK_TABLE_LOW_POWER_10_R";
			case RSL_LINK_TABLE_LOW_POWER_5_R:
				return "RSL_LINK_TABLE_LOW_POWER_5_R";
			case RSL_IDU_TABLE_FLUCTUATING_RSL_R:
				return "RSL_IDU_TABLE_FLUCTUATING_RSL_R";
			case G826_IDU_H_DASHBOARD:
				return "G826_IDU_H_DASHBOARD";
			case G826_IDU_D_DASHBOARD:
				return "G826_IDU_D_DASHBOARD";
			case PM_DASHBOARD_G826_SUMMARY:
				return "PM_DASHBOARD_G826_SUMMARY";
			case G826_IDU_ELEMENT_FILTERED_TABLE_R:
				return "G826_IDU_ELEMENT_FILTERED_TABLE_R";
			case G826_LINK_D_DASHBOARD:
				return "G826_LINK_D_DASHBOARD";
			case ACM_IDU_H_DASHBOARD:
				return "ACM_IDU_H_DASHBOARD";
			case ACM_IDU_D_DASHBOARD:
				return "ACM_IDU_D_DASHBOARD";
			case PM_DASHBOARD_ACM_SUMMARY:
				return "PM_DASHBOARD_ACM_SUMMARY";
			case ACM_IDU_ELEMENT_FILTERED_TABLE_R:
				return "ACM_IDU_ELEMENT_FILTERED_TABLE_R";
			case ACM_LINK_D_DASHBOARD:
				return "ACM_LINK_D_DASHBOARD";
			case PM_DASHBOARD_ETHERNET_SUMMARY:
				return "PM_DASHBOARD_ETHERNET_SUMMARY";
			case ETHERNET_IDU_H_DASHBOARD:
				return "ETHERNET_IDU_H_DASHBOARD";
			case ETHERNET_IDU_D_DASHBOARD:
				return "ETHERNET_IDU_D_DASHBOARD";
			case ETHERNET_IDU_ELEMENT_FILTERED_TABLE_R:
				return "ETHERNET_IDU_ELEMENT_FILTERED_TABLE_R";
			case ETHERNET_LINK_D_DASHBOARD:
				return "ETHERNET_LINK_D_DASHBOARD";
			case AVAILABILITY_CONNECTIVITY:
				return "AVAILABILITY_CONNECTIVITY";
			case AVAILABILITY_SUMMARY:
				return "AVAILABILITY_SUMMARY";
			case PM_DASHBOARD_CONNECTIVITY_SUMMARY:
				return "PM_DASHBOARD_CONNECTIVITY_SUMMARY";
			case CONNECTIVITY_IDU_TABLE_ACTIVE_NE_R:
				return "CONNECTIVITY_IDU_TABLE_ACTIVE_NE_R";
			case ACM_24H_RX_TX_DASHBOARD:
				return "ACM_24H_RX_TX_DASHBOARD";
			case ACM_24H_TX_RX_DASHBOARD:
				return "ACM_24H_TX_RX_DASHBOARD";
			case ACM_3M_RX_TX_DASHBOARD:
				return "ACM_3M_RX_TX_DASHBOARD";
			case ACM_3M_TX_RX_DASHBOARD:
				return "ACM_3M_TX_RX_DASHBOARD";
			case ACM_24H_STATISTICS_LINK_R:
				return "ACM_24H_RX_TX_REPORT";
			case ACM_3M_STATISTICS_LINK_R:
				return "ACM_3M_RX_TX_REPORT";
			case ACM_24H_STATISTICS_DASHBOARD:
				return "ACM_24H_STATISTICS_DASHBOARD";
			case ACM_3M_STATISTICS_DASHBOARD:
				return "ACM_3M_STATISTICS_DASHBOARD";
			case PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_DAILY:
				return "PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_DAILY";
			case PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_MONTHLY:
				return "PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_MONTHLY";
			case PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_YEARLY:
				return "PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_YEARLY";
			case PM_DASHBOARD_AVAILABILITY_SRAL_XD_DAILY:
				return "PM_DASHBOARD_AVAILABILITY_SRAL_XD_DAILY";
			case PM_DASHBOARD_AVAILABILITY_SRAL_XD_MONTHLY:
				return "PM_DASHBOARD_AVAILABILITY_SRAL_XD_MONTHLY";
			case PM_DASHBOARD_AVAILABILITY_SRAL_XD_YEARLY:
				return "PM_DASHBOARD_AVAILABILITY_SRAL_XD_YEARLY";
			case PM_DASHBOARD_AVAILABILITY_FPMR_DAILY:
				return "PM_DASHBOARD_AVAILABILITY_FPMR_DAILY";
			case PM_DASHBOARD_AVAILABILITY_FPMR_MONTHLY:
				return "PM_DASHBOARD_AVAILABILITY_FPMR_MONTHLY";
			case PM_DASHBOARD_AVAILABILITY_FPMR_YEARLY:
				return "PM_DASHBOARD_AVAILABILITY_FPMR_YEARLY";
			case PM_DASHBOARD_AVAILABILITY_FPR_DAILY:
				return "PM_DASHBOARD_AVAILABILITY_FPR_DAILY";
			case PM_DASHBOARD_AVAILABILITY_FPR_MONTHLY:
				return "PM_DASHBOARD_AVAILABILITY_FPR_MONTHLY";
			case PM_DASHBOARD_AVAILABILITY_FPR_YEARLY:
				return "PM_DASHBOARD_AVAILABILITY_FPR_YEARLY";
			case PM_DASHBOARD_AVAILABILITY_200_FPH_DAILY:
				return "PM_DASHBOARD_AVAILABILITY_200_FPH_DAILY";
			case PM_DASHBOARD_AVAILABILITY_200_FPH_MONTHLY:
				return "PM_DASHBOARD_AVAILABILITY_200_FPH_MONTHLY";
			case PM_DASHBOARD_AVAILABILITY_200_FPH_YEARLY:
				return "PM_DASHBOARD_AVAILABILITY_200_FPH_YEARLY";
			case PM_DASHBOARD_AVAILABILITY_800_FPH_DAILY:
				return "PM_DASHBOARD_AVAILABILITY_800_FPH_DAILY";
			case PM_DASHBOARD_AVAILABILITY_800_FPH_MONTHLY:
				return "PM_DASHBOARD_AVAILABILITY_800_FPH_MONTHLY";
			case PM_DASHBOARD_AVAILABILITY_800_FPH_YEARLY:
				return "PM_DASHBOARD_AVAILABILITY_800_FPH_YEARLY";
			case PM_DASHBOARD_AVAILABILITY_A2200_DAILY:
				return "PM_DASHBOARD_AVAILABILITY_A2200_DAILY";
			case PM_DASHBOARD_AVAILABILITY_A2200_MONTHLY:
				return "PM_DASHBOARD_AVAILABILITY_A2200_MONTHLY";
			case PM_DASHBOARD_AVAILABILITY_A2200_YEARLY:
				return "PM_DASHBOARD_AVAILABILITY_A2200_YEARLY";
			case RSL_LINK_H_DASHBOARD:
				return "RSL_LINK_H_DASHBOARD";
			case G826_LINK_H_DASHBOARD:
				return "G826_LINK_H_DASHBOARD";
			case ACM_LINK_H_DASHBOARD:
				return "ACM_LINK_H_DASHBOARD";
			case ETHERNET_LINK_H_DASHBOARD:
				return "ETHERNET_LINK_H_DASHBOARD";
			case PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_METROPOLIS:
				return "PM_DASHBOARD_AVAILABILITY_FLEXIMETRO_METROPOLIS";
			case PM_DASHBOARD_AVAILABILITY_SRAL_XD_METROPOLIS:
				return "PM_DASHBOARD_AVAILABILITY_SRAL_XD_METROPOLIS";
			case PM_DASHBOARD_AVAILABILITY_FPMR_METROPOLIS:
				return "PM_DASHBOARD_AVAILABILITY_FPMR_METROPOLIS";
			case PM_DASHBOARD_AVAILABILITY_FPR_METROPOLIS:
				return "PM_DASHBOARD_AVAILABILITY_FPR_METROPOLIS";
			case PM_DASHBOARD_AVAILABILITY_200_FPH_METROPOLIS:
				return "PM_DASHBOARD_AVAILABILITY_200_FPH_METROPOLIS";
			case PM_DASHBOARD_AVAILABILITY_800_FPH_METROPOLIS:
				return "PM_DASHBOARD_AVAILABILITY_800_FPH_METROPOLIS";
			case PM_DASHBOARD_AVAILABILITY_A2200_METROPOLIS:
				return "PM_DASHBOARD_AVAILABILITY_A2200_METROPOLIS";
			case ACM_MOST_PRODUCE_PROFILE_DASHBOARD:
				return "ACM_MOST_PRODUCE_PROFILE_DASHBOARD";
			case ACM_MULTIPLE_PROFILE_DASHBOARD:
				return "ACM_MULTIPLE_PROFILE_DASHBOARD";
			case FLEXIMETRO_IDU_ELEMENT_H_DASHBOARD_RING:
				return "FLEXIMETRO_IDU_ELEMENT_H_DASHBOARD_RING";
			case SRAL_XD_IDU_ELEMENT_H_DASHBOARD_RING:
				return "SRAL_XD_IDU_ELEMENT_H_DASHBOARD_RING";
			case FPMR_IDU_ELEMENT_H_DASHBOARD_RING:
				return "FPMR_IDU_ELEMENT_H_DASHBOARD_RING";
			case FPR_IDU_ELEMENT_H_DASHBOARD_RING:
				return "FPR_IDU_ELEMENT_H_DASHBOARD_RING";
			case FPH_200_IDU_ELEMENT_H_DASHBOARD_RING:
				return "FPH_200_IDU_ELEMENT_H_DASHBOARD_RING";
			case FPH_800_IDU_ELEMENT_H_DASHBOARD_RING:
				return "FPH_800_IDU_ELEMENT_H_DASHBOARD_RING";
			case A2200_IDU_ELEMENT_H_DASHBOARD_RING:
				return "A2200_IDU_ELEMENT_H_DASHBOARD_RING";
			case PM_DASHBOARD_CONNECTIVITY_ACTIVE_LINK:
				return "PM_DASHBOARD_CONNECTIVITY_ACTIVE_LINK";
			case NSN_LINK_BANDWIDTH_DASHBOARD:
				return "NSN_LINK_BANDWIDTH_DASHBOARD";
			case NSN_LINK_FREQUENCY_DASHBOARD:
				return "NSN_LINK_FREQUENCY_DASHBOARD";
			case NSN_LINK_POWER_DASHBOARD:
				return "NSN_LINK_POWER_DASHBOARD";
			case CONNECTIVITY_IDU_TABLE_FAILED_NE_R:
				return "CONNECTIVITY_IDU_TABLE_FAILED_NE_R";

			default:
				return "Unknown";
			}
		}
	}

	public enum UnitScale {

		bps(1), Kbps(2), Mbps(3), Gbps(4);

		private int value;

		private UnitScale(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static UnitScale fromInt(int value) {

			switch (value) {
			case 1:
				return bps;
			case 2:
				return Kbps;
			case 3:
				return Mbps;
			case 4:
				return Gbps;
			default:
				return bps;
			}
		}

		public String toString() {

			switch (this) {
			case bps:
				return "bps";
			case Kbps:
				return "Kbps";
			case Mbps:
				return "Mbps";
			case Gbps:
				return "Gbps";
			default:
				return "bps";
			}
		}
	}

	public enum RanSiteReportCategory {

		dropCall(1), LinksUtilization(2), SitesTraffic(3), CongestedCells(4), SiteOnAir(5);

		private int value;

		private RanSiteReportCategory(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static RanSiteReportCategory fromInt(int value) {

			switch (value) {
			case 1:
				return dropCall;
			case 2:
				return LinksUtilization;
			case 3:
				return SitesTraffic;
			case 4:
				return CongestedCells;
			case 5:
				return SiteOnAir;
			default:
				return SiteOnAir;
			}
		}

		public String toString() {

			switch (this) {
			case dropCall:
				return "DROP_CALL";
			case LinksUtilization:
				return "UTILIZATION";
			case SitesTraffic:
				return "SITE_TRAFFIC";
			case CongestedCells:
				return "CONGESTED_CELL";
			case SiteOnAir:
				return "SITE_ON_AIRE";
			default:
				return "bps";
			}
		}
	}

}
