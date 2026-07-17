
CREATE OR REPLACE VIEW ucmdb_repeater_vw AS
    SELECT
        r.*,
        site.name     AS site_name,
        site.objectid AS site_objectid,
        type.name     AS type_name
    FROM
        repeater     r
        LEFT JOIN site         site ON r.siteid = site.siteid
        LEFT JOIN repeatertype type ON type.repeatertypeid = r.repeatertypeid;
        

CREATE OR REPLACE VIEW ucmdb_repeatertype_vw AS
    SELECT
        r.repeatertypeid AS type_id,
		r.name as type_name,
		r.model,
		r.depth,
		r.weight,
		r.height,
		r.width,
		r.operationaltemp,
		r.powerconsumption,
		r.connectortype,
		r.ripple,
		r.gain,
		r.maxinputpower,
		r.outputpower,
		r.upperfreqrange,
		r.lowerfreqrange,
		r.manufacturerid,
		r.defaultboardtype,
		r.insertdate,
		r.changedate,
		r.insertedby,
		r.changedby,
		r.external_code,
		r.net_status,
		r.subnetstatus,
		r.catalogid
    FROM
        repeatertype r;
      