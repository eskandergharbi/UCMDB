CREATE OR REPLACE VIEW SITE_COMPONENT_VW AS
SELECT
  nv.node_id,
  nv.name                                AS node_name,
  nv.node_type,
  nv.objectid,
  nv.site_objectid,
  s.siteid                                AS site_id,
  nv.model,
  nv.node_type                            AS ne_type,
  nv.parentnode                            AS parent_node,
  nv.manufacturer                          AS vendor,
  nv.status_name                           AS status,
  nv.typecategory                          AS type_category,
  z.name                                   AS area,
  a.name                                   AS area_wilayat,
  reg.name                                 AS region,
  s.onAirDate                              AS site_on_air_date,
  s.priority                               AS site_priority,
  s.longitude                              AS site_longitude,
  s.latitude                               AS site_latitude,
  s.subnetstatus,
  s.net_status,
  s.insertdate,
  s.insertedby,
  s.changedate,
  s.changedby,
  s.external_code,
  s.parentlocidx                           AS site_parentlocidx,
  s.managedBy                              AS site_managedBy,
  parent_hub_site.name                     AS parent_hub_site,
  em.family,
  nv.technology,
  nv.domain,
  nv.versionid,
  s.name                                   AS site_name,
  'Available'                              AS Nep_Ne_Availability,
  NULL                                     AS deleted_by,
  NULL                                     AS deleted_date,
  CASE WHEN nv.collocated_cnt >= 2 THEN 'YES' ELSE 'NO' END AS Co_Located
FROM (
  -- compute collocated count once per NV row; also apply the Role exclusion early
  SELECT nv_inner.*,
         COUNT(*) OVER (PARTITION BY nv_inner.siteid) AS collocated_cnt
  FROM ne_view nv_inner
  WHERE NVL(nv_inner.typecategory, nv_inner.node_type) NOT IN ('Role2G','Role3G','Role4G')AND UPPER(nv_inner.node_type) <> 'MDF' 
) nv
LEFT JOIN zone z
  ON z.zone_id = nv.zone_id
LEFT JOIN area a
  ON a.area_id = z.area_id
LEFT JOIN area reg
  ON reg.area_id = a.parent_area_id                     -- corrected parent area join
LEFT JOIN site s
  ON s.siteid = nv.siteid
LEFT JOIN site parent_hub_site
  ON parent_hub_site.siteid = s.parentHubSiteId          -- corrected parent hub join
LEFT JOIN (
  /* ensure at most one row per net_status to avoid unexpected row multiplication;
     if equipmentmodel.net_status is unique, you can replace this with equipmentmodel directly */
  SELECT net_status, MAX(family) AS family
  FROM equipmentmodel
  GROUP BY net_status
) em
  ON s.net_status = em.net_status

UNION

SELECT DISTINCT
   vertex.vertexid as node_id,
   vertex.name AS node_name,
   vt.name AS  node_type,
   vertex.name AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   null AS model,
   'PassiveCategory' AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   category.name AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
    site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM vertex sub_nv
           WHERE sub_nv.site = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM vertex

INNER JOIN site ON vertex.site = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN vertextype vt ON vertex.vertextype=vt.vertextypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN vertex parent ON vertex.vertexparent = parent.vertexid
LEFT JOIN manufacturer ON vertex.manufacturer = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN vertextype category ON vt.vertextypeid = category.vertextypeid
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status




UNION

SELECT DISTINCT

   repeater.repeaterid as node_id,
   repeater.repeatername AS node_name,
   rt.name AS  node_type,
   repeater.objectid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   rt.model AS model,
   'Repeater' AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   null AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
    site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM repeater sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM repeater

LEFT JOIN site ON repeater.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN repeatertype rt ON repeater.repeatertypeid=rt.repeatertypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN manufacturer ON rt.manufacturerid = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status


UNION

SELECT DISTINCT

   ra.radioantennaid as node_id,
   ra.radioantennaname AS node_name,
   'Radio Antenna' AS  node_type,
   ra.objectid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   rat.model AS model,
   rat.name AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   null AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
    site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM radioantenna sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM radioantenna ra

LEFT JOIN site ON ra.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN radioantennatype rat ON ra.radioantennatypeid=rat.radioantennatypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN manufacturer ON rat.manufacturerid = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status

UNION

SELECT DISTINCT

   aa.antennaarmid AS node_id,
   aa.name AS node_name,
   'Antenna Arm' AS  node_type,
   aa.objectid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   aat.model AS model,
   aat.name AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   null AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
    site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM antennaarm sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM antennaarm aa

LEFT JOIN site ON aa.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN antennaarmtype aat ON aa.antennaarmtypeid=aat.antennaarmtypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN manufacturer ON aat.manufacturerid = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status


UNION

SELECT DISTINCT

   asup.antennasupportid AS node_id,
   asup.antennasupportname AS node_name,
   'Antenna Support' AS  node_type,
   asup.objectid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   null AS model,
   asupt.name AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   null AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
    site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM antennasupport sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM antennasupport asup

LEFT JOIN site ON asup.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN antennasupporttype asupt ON asup.antennasupporttypeid=asup.antennasupporttypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN manufacturer ON asupt.manufacturerid = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status


UNION

SELECT DISTINCT

   combiner.combinerid AS node_id,
   combiner.combinername AS node_name,
   'Combiner' AS  node_type,
   combiner.objectid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   ct.model AS model,
   ct.name AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   null AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
   site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM combiner sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM combiner

LEFT JOIN site ON combiner.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN combinertype ct ON combiner.combinertypeid=ct.combinertypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN manufacturer ON ct.manufacturerid = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status


UNION

SELECT DISTINCT

   splitter.splitterid AS node_id,
   splitter.splittername AS node_name,
   'Splitter' AS  node_type,
   splitter.objectid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   st.model AS model,
   st.name AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   null AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
   site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM splitter sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM splitter

LEFT JOIN site ON splitter.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN splittertype st ON splitter.splittertypeid=st.splittertypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN manufacturer ON st.manufacturerid = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status


UNION

SELECT DISTINCT

   feeder.feederid AS node_id,
   feeder.feedername AS node_name,
   'Feeder' AS  node_type,
   feeder.objectid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   aft.model AS model,
   aft.name AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   null AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
   site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM feeder sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM feeder

LEFT JOIN site ON feeder.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN accessories_feedertype aft ON feeder.feedertypeid=aft.feedertypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN manufacturer ON aft.manufacturerid = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status


UNION

SELECT DISTINCT

   jumper.jumperid AS node_id,
   jumper.jumpername AS node_name,
   'Jumper' AS  node_type,
   jumper.objectid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   jt.model AS model,
   jt.name AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   null AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
   site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM jumper sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM jumper

LEFT JOIN site ON jumper.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN jumpertype jt ON jumper.jumpertypeid=jt.jumpertypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN manufacturer ON jt.manufacturerid = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status


UNION

SELECT DISTINCT

   tma.tmaid AS node_id,
   tma.tmaname AS node_name,
   'TMA' AS  node_type,
   tma.objectid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   tt.model AS model,
   tt.name AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   null AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
   site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM tma sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM tma

LEFT JOIN site ON tma.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN tmatype tt ON tma.tmatypeid=tt.tmatypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN manufacturer ON tt.manufacturerid = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status


UNION

SELECT DISTINCT

   tmb.tmbid AS node_id,
   tmb.tmbname AS node_name,
   'TMB' AS  node_type,
   tmb.objectid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   tt.model AS model,
   tt.name AS ne_type,
   null AS parent_node,
   manufacturer.name AS vendor,
   nep.name AS status,
   null AS type_category,
   zone.name AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   site.priority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   site.net_status,
   site.insertdate,
   site.insertedby,
   site.changedate,
   site.changedby,
   site.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   parent_hub_site.name AS parent_hub_site,
   em.family,
   null AS technology,
   null AS domain,
   site.versionid,
   site.name AS site_name,
   'Available' AS Nep_Ne_Availability,
   null AS deleted_by,
   null AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM tmb sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM tmb

LEFT JOIN site ON tmb.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN tmbtype tt ON tmb.tmbtypeid=tt.tmbtypeid
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id
LEFT JOIN manufacturer ON tt.manufacturerid = manufacturer.manufacturerid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id
LEFT JOIN site parent_hub_site ON site.parentHubSiteId = parent_hub_site.parentHubSiteId
LEFT JOIN equipmentmodel em ON site.net_status = em.net_status


UNION

SELECT DISTINCT

   sc.sitecomponentid AS node_id,
   sc.nodename AS node_name,
   sc.nodetype AS  node_type,
   sc.nodeid AS objectid,
   site.objectid AS site_objectid,
    site.siteid as site_id,
   sc.nodetypemodel AS model,
   sc.type AS ne_type,
   sc.parentnode AS parent_node,
   sc.manufacturer AS vendor,
   sc.nepstatus AS status,
   sc.node_type_category AS type_category,
   sc.zone AS area,
   area.name AS area_wilayat,
   region.name AS region,
   site.onAirDate AS site_on_air_date,
   sc.sitepriority AS site_priority,
   site.longitude AS site_longitude,
   site.latitude AS site_latitude,
   site.subnetstatus,
   sc.net_status,
   sc.insertdate,
   sc.insertedby,
   sc.changedate,
   sc.changedby,
   sc.external_code,
   site.parentlocidx AS site_parentlocidx,
   site.managedBy AS site_managedBy,
   sc.parenthubsitename AS parent_hub_site,
   sc.family,
   null AS technology,
   null AS domain,
   sc.versionid,
   sc.sitename AS site_name,
   'Not Available' AS Nep_Ne_Availability,
   sc.deletedby AS deleted_by,
   sc.deleteddate AS deleted_date,
   CASE
       WHEN (
           SELECT COUNT(*)
           FROM sitecomponent sub_nv
           WHERE sub_nv.siteid = site.siteid
       ) >= 2 THEN 'YES'
       ELSE 'NO'
   END AS Co_Located

FROM sitecomponent sc

LEFT JOIN site ON sc.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN area ON area.area_id = zone.area_id
LEFT JOIN area region ON area.parent_area_id = region.area_id;