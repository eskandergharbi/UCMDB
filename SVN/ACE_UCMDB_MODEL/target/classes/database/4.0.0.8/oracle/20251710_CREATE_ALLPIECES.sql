
  CREATE OR REPLACE  VIEW ALL_PIECES ("ID", "OBJECTID", "NAME", "PARENT_ID", "PARENT_TYPE") AS 
  select bscpieceid, objectid, name, bscid, 'BSC' from bscpiece
union all
select btspieceid, objectid, name, btsid, 'BTS' from btspiece
union all
select mfspieceid, objectid,  name, mfsid, 'MFS' from mfspiece
union all
select trafficsourceid, objectid, name, null, 'MiscTraffic' from misctraffic
union all
select mscid, objectid, name, null, 'MSC' from msc
union all
select sgsnid, objectid, name, null, 'SGSN' from sgsn
union all
select trafficsourceid, objectid, name, null, 'CircuitTraffic' from circuittraffic
union all
select trafficdestinationid, objectid, name, null, 'CircuitTrafficDestination' from CircuitTrafficDestination
union all
select dfdpieceid, objectid, name, dfdid, 'DDF_GSM' from gsmdfdpiece 
union all
select dxxpieceid, objectid, name, dxxid, 'DXX' from dxxpiece
union all
select routerpieceid, objectid, name, routerid, 'ROUTER' from routerpiece
union all
select ethernetswitchpieceid, objectid, name, ethernetswitchid, 'EthernetSwitch' from ethernetswitchpiece
union all
select wdmpieceid, objectid, name, wdmid, 'WDM' from wdmpiece
union all
select idupieceid, objectid, name,iduid, 'IDU' from idupiece
union all
select xdslsplitterpieceid, objectid, name,xdslsplitterid, 'xDSl Splitter' from xdsl_Splitter_piece
union all
select smartextensionpieceid, objectid, name,smartextensionid, 'SmartExtension' from smartextensionpiece
union all
select odfpieceid, objectid, name, odfid, 'ODF' from odfpiece
union all
select atmswitchpieceid, objectid, name, atmswitchid, 'ATMSwitch' from atmswitchpiece
union all
select cloudpieceid, objectid, name,cloudid, 'Cloud' from cloudpiece
union all
select ontpieceid, objectid, name, ontid, 'ONT' from ontpiece
union all
select multitechnologyaccesspieceid, objectid, name,multitechnologyaccessid, 'Multi Technology Access' from multitechnologyaccesspiece
union all
select opticalsplitterpieceid, objectid, name,opticalsplitterid, 'Optical splitter' from opticalsplitterpiece
union all
select trafficdestinationid,objectid, name, null, 'RsvpTrafficDestination' from rsvpdestination;

