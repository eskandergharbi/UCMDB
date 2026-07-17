package com.nettom.ace.ucmdb.domain.dao.dashboard;

import java.util.List;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.view.dashboard.NeByManufacturer;
import com.nettom.ace.ucmdb.domain.model.view.dashboard.NeByStatus;

@Repository
public class DashboardDAO {

	
	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	public DashboardDAO(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
 	  this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
	}

	public long countSite(String versionId) {
		String SQL_QUERY = "SELECT COUNT(*) FROM SITE WHERE VERSIONID= :VERSIONID";

		MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
		mapSqlParameterSource.addValue("VERSIONID", versionId);
		return namedParameterJdbcTemplate.queryForObject(SQL_QUERY, mapSqlParameterSource, Long.class);
	}
	public long countAdm(String versionId) {
		String SQL_QUERY = "SELECT COUNT(*) FROM ADM WHERE VERSIONID= :VERSIONID";
		MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
		mapSqlParameterSource.addValue("VERSIONID", versionId);
		return namedParameterJdbcTemplate.queryForObject(SQL_QUERY, mapSqlParameterSource, Long.class);
	}
	
	public long countPort(String versionId) {
		String SQL_QUERY = "SELECT COUNT(*) FROM NODEINTERFACE WHERE VERSIONID= :VERSIONID";
		MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
		mapSqlParameterSource.addValue("VERSIONID", versionId);
		return namedParameterJdbcTemplate.queryForObject(SQL_QUERY, mapSqlParameterSource, Long.class);
	}
	public long countTransmissionLink(String versionId) {
		String SQL_QUERY = "SELECT COUNT(*) FROM TRANSMISSIONLINK_VW WHERE VERSIONID= :VERSIONID";
		MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
		mapSqlParameterSource.addValue("VERSIONID", versionId);
		return namedParameterJdbcTemplate.queryForObject(SQL_QUERY, mapSqlParameterSource, Long.class);
	}
	
	public long countIdu(String versionId) {
		String SQL_QUERY = "SELECT COUNT(*) FROM IDU WHERE VERSIONID= :VERSIONID";
		MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
		mapSqlParameterSource.addValue("VERSIONID", versionId);
		return namedParameterJdbcTemplate.queryForObject(SQL_QUERY, mapSqlParameterSource, Long.class);
	}
	public long countWdm(String versionId) {
		String SQL_QUERY = "SELECT COUNT(*) FROM WDM WHERE VERSIONID= :VERSIONID";
		MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
		mapSqlParameterSource.addValue("VERSIONID", versionId);
		return namedParameterJdbcTemplate.queryForObject(SQL_QUERY, mapSqlParameterSource, Long.class);
	}

	public List<NeByManufacturer> neByManufacturer(String versionId) {
		String SQL_QUERY = "SELECT MANUFACTURERID,MANUFACTURER,COUNT(*) AS COUNT FROM NE_VIEW WHERE MANUFACTURERID IS NOT NULL AND VERSIONID= :VERSIONID GROUP BY MANUFACTURERID,MANUFACTURER ";
		MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
		mapSqlParameterSource.addValue("VERSIONID", versionId);

		RowMapper<NeByManufacturer> rowMapper = (rs, rowNum) -> {
			NeByManufacturer item = new NeByManufacturer();
			item.setManufacturer(rs.getString("MANUFACTURER"));
			item.setManufacturerId(rs.getString("MANUFACTURERID"));
			item.setCount(rs.getLong("count"));
			return item;

		};

		return namedParameterJdbcTemplate.query(SQL_QUERY, mapSqlParameterSource, rowMapper);
	}
	
	public List<NeByStatus> sitesByStatus(String versionId) {
		String SQL_QUERY = "SELECT STATUS_NAME,COUNT(*) AS COUNT FROM INV_SITE_VW WHERE VERSIONID= :VERSIONID AND STATUS_NAME IS NOT NULL  GROUP BY STATUS_NAME ";
		MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
		mapSqlParameterSource.addValue("VERSIONID", versionId);

		RowMapper<NeByStatus> rowMapper = (rs, rowNum) -> {
			NeByStatus item = new NeByStatus();
			item.setStatus(rs.getString("STATUS_NAME"));
 			item.setCount(rs.getLong("count"));
			return item;

		};

		return namedParameterJdbcTemplate.query(SQL_QUERY, mapSqlParameterSource, rowMapper);
	}
}