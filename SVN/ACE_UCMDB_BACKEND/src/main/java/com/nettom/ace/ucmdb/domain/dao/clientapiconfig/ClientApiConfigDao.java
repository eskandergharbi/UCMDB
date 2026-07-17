package com.nettom.ace.ucmdb.domain.dao.clientapiconfig;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcDaoSupport;
import org.springframework.stereotype.Repository;

import com.mobinets.nep.client.UttApiClientConfig;
import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;

@Repository
public class ClientApiConfigDao   implements HasLogger {

	private static final Log log = LogFactory.getLog(ClientApiConfigDao.class);
	private static final String TROUBLE_TICKET_CONF = "TROUBLE_TICKET_CONF";

	public static final String NETWORK_INCIDENT = "NETWORK_INCIDENT";
	public static final String CHANGE_MANAGEMENT = "CHANGE_MANAGEMENT";
	public static final String RESOURCE_MANAGEMENT = "RESOURCE_MANAGEMENT";

	// **************************** NetWork Incident *****************
	private final static String UTT_API_HTTPPROTOCOL = "UTT_API_HTTPPROTOCOL";
	private final static String UTT_API_IP = "UTT_API_IP";
	private final static String UTT_API_PORT = "UTT_API_PORT";
	private final static String UTT_API_ROOT_NAME = "UTT_API_ROOT_NAME";
	private final static String UTT_API_API_NAME = "UTT_API_API_NAME";
	private final static String UTT_API_DATE_FORMAT_REQUEST = "UTT_API_DATE_FORMAT_REQUEST";
	private final static String UTT_API_DATE_FORMAT_RESPONSE = "UTT_API_DATE_FORMAT_RESPONSE";
	private final static String UTT_API_ATTACHMENT_MAX_SIZE = "UTT_API_ATTACHMENT_MAX_SIZE";
	private final static String UTT_API_SOAP_LOGGING_ENABLED = "UTT_API_SOAP_LOGGING_ENABLED";

	// **************************** Change Management *****************

	private final static String CHANGE_MGT_API_HTTPPROTOCOL = "CHANGE_MGT_API_HTTPPROTOCOL";
	private final static String CHANGE_MGT_API_IP = "CHANGE_MGT_API_IP";
	private final static String CHANGE_MGT_API_PORT = "CHANGE_MGT_API_PORT";
	private final static String CHANGE_MGT_ROOT_NAME = "CHANGE_MGT_ROOT_NAME";
	private final static String CHANGE_MGT_API_NAME = "CHANGE_MGT_API_NAME";
	private final static String CHANGE_MGT_DATE_FORMAT_REQUEST = "CHANGE_MGT_DATE_FORMAT_REQUEST";
	private final static String CHANGE_MGT_DATE_FORMAT_RESPONSE = "CHANGE_MGT_DATE_FORMAT_RESPONSE";

	// **************************** Resource Management *****************
	private final static String RESOURCE_MGT_API_HTTPPROTOCOL = "RESOURCE_MGT_API_HTTPPROTOCOL";
	private final static String RESOURCE_MGT_API_IP = "RESOURCE_MGT_API_IP";
	private final static String RESOURCE_MGT_API_PORT = "RESOURCE_MGT_API_PORT";
	private final static String RESOURCE_MGT_ROOT_NAME = "RESOURCE_MGT_ROOT_NAME";
	private final static String RESOURCE_MGT_API_NAME = "RESOURCE_MGT_API_NAME";
	private final static String RESOURCE_MGT_DATE_FORMAT_REQUEST = "RESOURCE_MGT_DATE_FORMAT_REQUEST";
	private final static String RESOURCE_MGT_DATE_FORMAT_RESPONSE = "RESOURCE_MGT_DATE_FORMAT_RESPONSE";

	// **************************************************************************/
	public final String UTT_TICKET_MAX_RECORDS_COUNT = "UTT_TICKET_MAX_RECORDS_COUNT";
	public final static String NE_CR_DUMP_FILE_SIZE_MB = "NE_CR_DUMP_FILE_SIZE_MB";

	@Autowired
	private JdbcTemplate entityManager;
	
	 

	@SuppressWarnings("rawtypes")
	public Map<String, String> getAPIConf() {
		try {
			String sqlQuery = "SELECT * FROM " + TROUBLE_TICKET_CONF;
			Map<String, String> values = new HashMap<>();
			List<Map<String, Object>> results = entityManager.queryForList(sqlQuery);

			for (Map m : results)
				values.put((String) m.get("CONF_KEY"), (String) m.get("CONF_VALUE"));

			return values;
		} catch (Exception e) {
			log.error("Error while loading API_CONF");
			return null;
		}
	}

	public String getTroubleTicketConf(String key) {
		try {
			String sqlQuery = "SELECT CONF_VALUE FROM " + TROUBLE_TICKET_CONF + " WHERE CONF_KEY = ? ";
			String result = (String) entityManager.queryForObject(sqlQuery, new Object[] { key }, String.class);
			return result;
		} catch (Exception e) {
			log.error("Error while loading TROUBLE_TICKET_CONF");
			return null;
		}
	}

	public UttApiClientConfig loadApiClientConfig(String key) {
		return loadApiClientConfig(getAPIConf(), key);
	}

	public static UttApiClientConfig loadApiClientConfig(Map<String, String> apiConf, String key) {
		if (apiConf == null || key == null) {
			log.error("Error while loading Api Client Config");
			return new UttApiClientConfig(null, null, null, null, null, null, null);
		}
		switch (key) {
		case NETWORK_INCIDENT:
			return getUttApiClientConfigByKeys(apiConf, UTT_API_HTTPPROTOCOL, UTT_API_IP, UTT_API_PORT,
					UTT_API_ROOT_NAME, UTT_API_API_NAME, UTT_API_DATE_FORMAT_REQUEST, UTT_API_DATE_FORMAT_RESPONSE,
					UTT_API_ATTACHMENT_MAX_SIZE, UTT_API_SOAP_LOGGING_ENABLED);
		case CHANGE_MANAGEMENT:
			return getUttApiClientConfigByKeys(apiConf, CHANGE_MGT_API_HTTPPROTOCOL, CHANGE_MGT_API_IP,
					CHANGE_MGT_API_PORT, CHANGE_MGT_ROOT_NAME, CHANGE_MGT_API_NAME, CHANGE_MGT_DATE_FORMAT_REQUEST,
					CHANGE_MGT_DATE_FORMAT_RESPONSE, null, UTT_API_SOAP_LOGGING_ENABLED);
		case RESOURCE_MANAGEMENT:
			return getUttApiClientConfigByKeys(apiConf, RESOURCE_MGT_API_HTTPPROTOCOL, RESOURCE_MGT_API_IP,
					RESOURCE_MGT_API_PORT, RESOURCE_MGT_ROOT_NAME, RESOURCE_MGT_API_NAME,
					RESOURCE_MGT_DATE_FORMAT_REQUEST, RESOURCE_MGT_DATE_FORMAT_RESPONSE, null,
					UTT_API_SOAP_LOGGING_ENABLED);
		default: {
			log.error("Error while loading Api Client Config");
			return new UttApiClientConfig(null, null, null, null, null, null, null);
		}
		}
	}

	private static UttApiClientConfig getUttApiClientConfigByKeys(Map<String, String> apiConf, String httpPotocolkey,
			String ipkey, String portKey, String rootNameKey, String apiNameKey, String requestDateFormatKey,
			String responseDateFormatKey, String attachmentMaxSize, String isSoapLogEnabled) {
		UttApiClientConfig uttApiClientConfig = null;
		try {
			if (apiConf == null) {
				log.error("Error while loading Api Client Config");
				return new UttApiClientConfig(null, null, null, null, null, null, null);
			}

			String httpPotocol = apiConf.get(httpPotocolkey);
			if (httpPotocol == null || httpPotocol.isEmpty())
				log.error("Error while loading API HTTP Protocol");

			String ip = apiConf.get(ipkey);
			if (ip == null || ip.isEmpty())
				log.error("Error while loadingAPI HTTP Ip");

			String port = apiConf.get(portKey);
			if (port == null || port.isEmpty())
				log.error("Error while loading API HTTP Port");

			String rootName = apiConf.get(rootNameKey);
			if (rootName == null || rootName.isEmpty())
				log.error("Error while loadingAPI API HTTP Root Name");

			String apiName = apiConf.get(apiNameKey);
			if (apiName == null || apiName.isEmpty())
				log.error("Error while loading API HTTP API Name");

			String requestDateFormat = apiConf.get(requestDateFormatKey);
			if (requestDateFormat == null || requestDateFormat.isEmpty())
				log.error("Error while loadingAPI API request Date Format");

			String responseDateFormat = apiConf.get(responseDateFormatKey);
			if (responseDateFormat == null || responseDateFormat.isEmpty())
				log.error("Error while loading API response Date Format");

			Double attachementMaxSizeValue = null;
			if (attachmentMaxSize != null) {
				attachementMaxSizeValue = NptUtils.parseDouble(apiConf.get(attachmentMaxSize));
				if (attachementMaxSizeValue == null)
					log.error("Missing configured UTT attachment Max Size value");
			}

			boolean isSoapLoggingEnabled = false;
			if (apiConf.get(isSoapLogEnabled) != null) {
				try {
					isSoapLoggingEnabled = Boolean.parseBoolean(apiConf.get(isSoapLogEnabled));
				} catch (Exception e) {
					log.error(e.getMessage(), e);
				}
				if (attachementMaxSizeValue == null)
					log.error("Missing configured UTT Soap Logging Enabled value");
			}

			uttApiClientConfig = new UttApiClientConfig(httpPotocol, ip, port, rootName, apiName, requestDateFormat,
					responseDateFormat, attachementMaxSizeValue);
			uttApiClientConfig.setLogSoapMessage(isSoapLoggingEnabled);

		} catch (Exception e) {
			log.error("Error while loading Api Client Config)" + e.getMessage(), e);
		}
		return uttApiClientConfig;
	}

}
