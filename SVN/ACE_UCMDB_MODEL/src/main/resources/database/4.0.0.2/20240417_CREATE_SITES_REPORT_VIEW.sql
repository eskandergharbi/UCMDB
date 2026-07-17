CREATE OR REPLACE VIEW inv_site_vw AS
    SELECT
        site.*,
        status.name AS status_name,
        subStatus.name as sub_status_name,
        sm.managerName as site_manager_name,
        ec.CATEGORY_NAME as category_name,
        sp.priorityName as priority_name,
        parent.name as parentHubSiteName,
        parent.ObjectID as parentHubSiteObjectId,
        swa.WAREHOUSE_OBJECT_ID as WarehouseObjectId,
        swa.WAREHOUSE_NAME as warehouseName,
        zone.name as npsZoneName,
        zone.area_id as AREA_ID,
        area.name as wilayah,
        areaParent.name as governorate,
        demarcationType.demarcationtypeid,
        demarcationType.demarcationtypename
        
    FROM
        site      site
        LEFT JOIN nepstatus status ON site.net_status = status.id
        LEFT JOIN SUBNETSTATUS subStatus ON site.SUBNETSTATUS = subStatus.id
        LEFT JOIN SiteManager sm ON site.managedBy=sm.managerId
        LEFT JOIN (select * from ELEMENT_CATEGORY where  d_type = 'SiteCategory') 
        ec ON site.categoryId=ec.CATEGORY_ID
        LEFT JOIN  SitePriority sp ON site.priority=sp.priorityId 
        LEFT JOIN Site parent ON site.parenthubsiteid=parent.siteid
        LEFT JOIN zone zone ON site.zone_Id=zone.ZONE_ID
        LEFT JOIN AREA area On area.area_id=zone.area_id
        LEFT JOIN AREA areaParent On areaParent.area_id=area.parent_area_id
        
        LEFT JOIN (
        SELECT 
            SITE_OBJECT_ID,
            WAREHOUSE_OBJECT_ID,
            WAREHOUSE_NAME,
            VERSION_ID,
            ROW_NUMBER() OVER (PARTITION BY SITE_OBJECT_ID,VERSION_ID ORDER BY SITE_OBJECT_ID) AS rn
        FROM
        SITE_WAREHOUSE_ASSOCIATION )swa ON site.ObjectID=swa.SITE_OBJECT_ID and swa.VERSION_ID=site.VersionID AND swa.rn = 1
        LEFT JOIN demarcationtype on demarcationtype.demarcationtypeid=site.demarcationtype;