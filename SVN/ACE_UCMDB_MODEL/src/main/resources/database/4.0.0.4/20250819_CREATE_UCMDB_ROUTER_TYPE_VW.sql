 create or replace view  UCMDB_ROUTER_TYPE_VW as
  select
       	type.ROUTERTYPEID as TYPE_ID,
        type.name      as TYPE_NAME,
        type.model     as TYPE_MODEL,
        MANUF.name     as MANUFACTURER_NAME,
        MANUF.MANUFACTURERID as MANUFACTURERID,
        EQMODEL.FAMILY as EQ_MODEL_FAMILY,
        type.category as TYPE_CATEGORY
    from
        ROUTERTYPE        type
        left join MANUFACTURER   MANUF on type.MANUFACTURERID = MANUF.MANUFACTURERID
        left join EQUIPMENTMODEL EQMODEL on type.model = EQMODEL.MODELNAME;