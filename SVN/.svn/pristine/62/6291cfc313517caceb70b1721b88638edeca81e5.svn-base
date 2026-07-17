package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
public class IfMatchRouteMapCommand extends NepObject {

	private static final long serialVersionUID = 1L;

	private IfMatchCommand ifMatchCommand;
	private String routeMapId;
	private String parameter1;
	private String parameter2;
	private String description;

	public IfMatchRouteMapCommand() {

	}

	public IfMatchRouteMapCommand(String routeMapId) {
		this.routeMapId = routeMapId;
	}

	@Column(name = "IFMATCHCOMMANDID")
	@Id
	public String getId() {
		return super.getId();
	}

	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "routemapid")
	public String getRouteMapId() {
		return routeMapId;
	}

	public void setRouteMapId(String routeMapId) {
		this.routeMapId = routeMapId;
	}

	@Column(name = "IFMATCHCOMMAND")
	@Enumerated(EnumType.STRING)
	public IfMatchCommand getIfMatchCommand() {
		return ifMatchCommand;
	}

	public void setIfMatchCommand(IfMatchCommand ifMatchCommand) {
		this.ifMatchCommand = ifMatchCommand;
	}

	@Column(name = "PARAMETER1")
	public String getParameter1() {
		return parameter1;
	}

	public void setParameter1(String parameter1) {
		this.parameter1 = parameter1;
	}

	@Column(name = "PARAMETER2")
	public String getParameter2() {
		return parameter2;
	}

	public void setParameter2(String parameter2) {
		this.parameter2 = parameter2;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public enum IfMatchCommand {
		ACL, ASPATHFILTER, COMMUNITYFILTER, COST, EXTCOMMUNITYFILTER, INTERFACECMD, IP, IPPREFIX, MPLSLABEL, RDFILTER,
		ROUTETYPE, TAG, IPV6;

		@Override
		public String toString() {
			switch (this) {
			case ACL:
				return "acl";
			case ASPATHFILTER:
				return "as-path-filter";
			case COMMUNITYFILTER:
				return "community-filter";
			case COST:
				return "cost";
			case EXTCOMMUNITYFILTER:
				return "extcommunity-filter";
			case INTERFACECMD:
				return "interface";
			case IP:
				return "ip";
			case IPPREFIX:
				return "ip-prefix";
			case MPLSLABEL:
				return "mpls-label";
			case RDFILTER:
				return "rd-filter";
			case ROUTETYPE:
				return "route-type";
			case TAG:
				return "tag";
			case IPV6:
				return "ipv6";
			default:
				return "Unkown";
			}
		}

		public static IfMatchCommand valueFromString(String value) {
			if (value.equalsIgnoreCase(ACL.toString()))
				return ACL;
			if (value.equalsIgnoreCase(ASPATHFILTER.toString()))
				return ASPATHFILTER;
			if (value.equalsIgnoreCase(COMMUNITYFILTER.toString()))
				return COMMUNITYFILTER;
			if (value.equalsIgnoreCase(COST.toString()))
				return COST;
			if (value.equalsIgnoreCase(EXTCOMMUNITYFILTER.toString()))
				return EXTCOMMUNITYFILTER;
			if (value.equalsIgnoreCase(INTERFACECMD.toString()))
				return INTERFACECMD;
			if (value.equalsIgnoreCase(IP.toString()))
				return IP;
			if (value.equalsIgnoreCase(IPPREFIX.toString()))
				return IPPREFIX;
			if (value.equalsIgnoreCase(MPLSLABEL.toString()))
				return MPLSLABEL;
			if (value.equalsIgnoreCase(RDFILTER.toString()))
				return RDFILTER;
			if (value.equalsIgnoreCase(ROUTETYPE.toString()))
				return ROUTETYPE;
			if (value.equalsIgnoreCase(TAG.toString()))
				return TAG;
			if (value.equalsIgnoreCase(IPV6.toString()))
				return IPV6;
			return valueOf(value);
		}

		public boolean hasParameter1() {
			switch (this) {
			case MPLSLABEL:
				return false;
			default:
				return true;
			}
		}

		public boolean hasParameter2() {
			switch (this) {
			case IP:
				return true;
			case IPV6:
				return true;
			default:
				return false;
			}
		}
	}

	public enum RouteMapCommand {
		ACL, ASPATHFILTER, COMMUNITYFILTER, COST, EXTCOMMUNITYFILTER, INTERFACECMD, IP_GROUPADDRESSACL,
		IP_GROUPADDRESSIPPREFIX, IP_NEXTHOPACL, IP_NEXTHOPIPPREFIX, IP_ROUTESOURCEACL, IP_ROUTESOURCEIPPREFIX, IPPREFIX,
		MPLSLABEL, RDFILTER, TAG, IPV6_ADDRESS, IPV6_NEXTHOP, IPV6_ROUTESOURCE, ROUTETYPE, DESCRIPTION,
		APPLY_PREFERENCE, APPLY_LOCAL_PREFERENCE, APPLY_COST, APPLY_COMMUNITY, APPLY_COST_TYPE;
//		ROUTETYPE_EXTERNALTYPE1OR2, ROUTETYPE_EXTERNALTYPE2, ROUTETYPE_INTERNAL, ROUTETYPE_ISISLEVEL1, ROUTETYPE_ISISLEVEL2,ROUTETYPE_NSSAEXTERNALTYPE1, ROUTETYPE_NSSAEXTERNALTYPE1OR2, ROUTETYPE_NSSAEXTERNALTYPE2;

		@Override
		public String toString() {
			switch (this) {
			case ACL:
				return "if-match acl";
			case ASPATHFILTER:
				return "if-match as-path-filter";
			case COMMUNITYFILTER:
				return "if-match community-filter";
			case COST:
				return "if-match cost";
			case EXTCOMMUNITYFILTER:
				return "if-match extcommunity-filter";
			case INTERFACECMD:
				return "if-match interface";
			case IP_GROUPADDRESSACL:
				return "if-match ip group-address acl";
			case IP_GROUPADDRESSIPPREFIX:
				return "if-match ip group-address ip-prefix";
			case IP_NEXTHOPACL:
				return "if-match ip next-hop acl";
			case IP_NEXTHOPIPPREFIX:
				return "if-match ip next-hop ip-prefix";
			case IP_ROUTESOURCEACL:
				return "if-match ip route-source acl";
			case IP_ROUTESOURCEIPPREFIX:
				return "if-match ip route-source ip-prefix";
			case IPPREFIX:
				return "if-match ip-prefix";
			case MPLSLABEL:
				return "if-match mpls-label";
			case RDFILTER:
				return "if-match rd-filter";
			case ROUTETYPE:
				return "if-match route-type";
			case TAG:
				return "if-match tag";
			case IPV6_ADDRESS:
				return "if-match ipv6 address";
			case IPV6_NEXTHOP:
				return "if-match ipv6 next-hop";
			case IPV6_ROUTESOURCE:
				return "if-match ipv6 route-source";
			case DESCRIPTION:
				return "Description";
			case APPLY_PREFERENCE:
				return "Apply Preference";
			case APPLY_LOCAL_PREFERENCE:
				return "Apply Local-Preference";
			case APPLY_COST:
				return "Apply Cost";
			case APPLY_COMMUNITY:
				return "Apply community";
			case APPLY_COST_TYPE:
				return "Apply Cost-Type";
			default:
				return "Unkown";
			}
		}

		public String toStringWithoutIfMatch() {
			switch (this) {
			case ACL:
				return "acl";
			case ASPATHFILTER:
				return "as-path-filter";
			case COMMUNITYFILTER:
				return "community-filter";
			case COST:
				return "cost";
			case EXTCOMMUNITYFILTER:
				return "extcommunity-filter";
			case INTERFACECMD:
				return "interface";
			case IP_GROUPADDRESSACL:
				return "ip group-address acl";
			case IP_GROUPADDRESSIPPREFIX:
				return "ip group-address ip-prefix";
			case IP_NEXTHOPACL:
				return "ip next-hop acl";
			case IP_NEXTHOPIPPREFIX:
				return "ip next-hop ip-prefix";
			case IP_ROUTESOURCEACL:
				return "ip route-source acl";
			case IP_ROUTESOURCEIPPREFIX:
				return "ip route-source ip-prefix";
			case IPPREFIX:
				return "ip-prefix";
			case MPLSLABEL:
				return "mpls-label";
			case RDFILTER:
				return "rd-filter";
			case ROUTETYPE:
				return "route-type";
//				case ROUTETYPE_EXTERNALTYPE1OR2:
//					return "if-match route-type external-type1or2";
//				case ROUTETYPE_EXTERNALTYPE2:
//					return "if-match route-type external-type2";
//				case ROUTETYPE_INTERNAL:
//					return "if-match route-type internal";
//				case ROUTETYPE_ISISLEVEL1:
//					return "if-match route-type is-is-level-1";
//				case ROUTETYPE_ISISLEVEL2:
//					return "if-match route-type is-is-level-2";
//				case ROUTETYPE_NSSAEXTERNALTYPE1:
//					return "if-match route-type nssa-external-type1";
//				case ROUTETYPE_NSSAEXTERNALTYPE1OR2:
//					return "if-match route-type nssa-external-type1or2";
//				case ROUTETYPE_NSSAEXTERNALTYPE2:
//					return "if-match route-type nssa-external-type2";					
			case TAG:
				return "tag";
			case IPV6_ADDRESS:
				return "ipv6 address";
			case IPV6_NEXTHOP:
				return "ipv6 next-hop";
			case IPV6_ROUTESOURCE:
				return "ipv6 route-source";
			default:
				return "Unkown";
			}
		}
	}

	public enum IfMatchIpCommands {
		GROUPADDRESSACL, GROUPADDRESSIPPREFIX, NEXTHOPACL, NEXTHOPIPPREFIX, ROUTESOURCEACL, ROUTESOURCEIPPREFIX;

		@Override
		public String toString() {
			switch (this) {
			case GROUPADDRESSACL:
				return "group-address acl";
			case GROUPADDRESSIPPREFIX:
				return "group-address ip-prefix";
			case NEXTHOPACL:
				return "next-hop acl";
			case NEXTHOPIPPREFIX:
				return "next-hop ip-prefix";
			case ROUTESOURCEACL:
				return "route-source acl";
			case ROUTESOURCEIPPREFIX:
				return "route-source ip-prefix";
			default:
				return "Unkown";
			}
		}

		public static IfMatchIpCommands valueFromString(String value) {
			if (value.equalsIgnoreCase(GROUPADDRESSACL.toString()))
				return GROUPADDRESSACL;
			if (value.equalsIgnoreCase(GROUPADDRESSIPPREFIX.toString()))
				return GROUPADDRESSIPPREFIX;
			if (value.equalsIgnoreCase(NEXTHOPACL.toString()))
				return NEXTHOPACL;
			if (value.equalsIgnoreCase(NEXTHOPIPPREFIX.toString()))
				return NEXTHOPIPPREFIX;
			if (value.equalsIgnoreCase(ROUTESOURCEACL.toString()))
				return ROUTESOURCEACL;
			if (value.equalsIgnoreCase(ROUTESOURCEIPPREFIX.toString()))
				return ROUTESOURCEIPPREFIX;
			return valueOf(value);
		}

	}

	public enum IfMatchRouteTypeCommands {
		EXTERNALTYPE1, EXTERNALTYPE1OR2, EXTERNALTYPE2, INTERNAL, ISISLEVEL1, ISISLEVEL2, NSSAEXTERNALTYPE1,
		NSSAEXTERNALTYPE1OR2, NSSAEXTERNALTYPE2;

		@Override
		public String toString() {
			switch (this) {
			case EXTERNALTYPE1:
				return "external-type1";
			case EXTERNALTYPE1OR2:
				return "external-type1or2";
			case EXTERNALTYPE2:
				return "external-type2";
			case INTERNAL:
				return "internal";
			case ISISLEVEL1:
				return "is-is-level-1";
			case ISISLEVEL2:
				return "is-is-level-2";
			case NSSAEXTERNALTYPE1:
				return "nssa-external-type1";
			case NSSAEXTERNALTYPE1OR2:
				return "nssa-external-type1or2";
			case NSSAEXTERNALTYPE2:
				return "nssa-external-type2";
			default:
				return "Unkown";
			}
		}
	}

	public enum IfMatchIpv6Commands {
		ADDRESS, NEXTHOP, ROUTESOURCE;

		@Override
		public String toString() {
			switch (this) {
			case ADDRESS:
				return "address";
			case NEXTHOP:
				return "next-hop";
			case ROUTESOURCE:
				return "route-source";
			default:
				return "Unkown";
			}
		}
	}
}
