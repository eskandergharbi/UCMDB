CREATE OR REPLACE VIEW AUTO_DEDUCED_RING_VW AS 
SELECT
    ring.name AS RING_NAME,
    ring.LANCAPACITY,
    ring.INSERTEDBY,
	ring.INSERTDATE,
	ring.CHANGEDBY,
	ring.CHANGEDATE,
	ring.VERSIONID,
	ring.SUBNETSTATUS,
	ring.RINGID AS autodeducedringid,
	ring.EXTERNAL_CODE,
    TransmissionLink.name AS TRANSMISSION_LINK,
    TransmissionLink.NODE1ID AS NODE1,
    TransmissionLink.NODE2ID AS NODE2,
    TransmissionLink.E1CAPACITY,
    TransmissionLink.OBJECTID,
    TransmissionLink.TRLINKID,
	nep.name AS net_status,
	TRAFFICUNIT.TRAFFICTYPE,
	TRAFFICUNIT.TRAFFICID,
	TRAFFICUNIT.TRAFFICNAME
    
FROM ring

LEFT JOIN TransmissionLink   ON TransmissionLink.TRLINKID = ring.RINGID
LEFT JOIN NepStatus    nep ON nep.id = ring.net_status
LEFT JOIN TRAFFICUNIT  ON TRAFFICUNIT.TRAFFICID = TransmissionLink.TRLINKID;