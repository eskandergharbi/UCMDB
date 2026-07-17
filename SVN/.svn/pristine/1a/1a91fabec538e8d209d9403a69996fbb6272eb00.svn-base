package com.nettom.ace.ucmdb.domain.service.common;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.google.common.base.Strings;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvExchange;
import com.nettom.ace.ucmdb.domain.service.NetStatusService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.network.ExchangeService;

public class ExchangeServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(ExchangeServerCsvHandler.class);
	
	private SiteService siteService;
	private NetStatusService netStatusService;
	private ExchangeService exchangeService;
	
	private List<InvExchange> exchanges = new ArrayList<>();
	
	public ExchangeServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService, NetStatusService netStatusService, ExchangeService exchangeService) {
		super(attributes, versionId);
		this.siteService = siteService;
		this.exchangeService = exchangeService;
		this.netStatusService = netStatusService;
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				String area = valueTab[0];
				String exc = valueTab[1];
				String name = valueTab[2];
				String exchType = valueTab[3];
				String system = valueTab[4];
				String capacity = valueTab[5];
				String slmc = valueTab[6];
				String section = valueTab[7];
				String warea = valueTab[8];
				String note = valueTab[9];
				String note2 = valueTab[10];
				String note3 = valueTab[11];
				String note4 = valueTab[12];
				String note5 = valueTab[13];
				String net = valueTab[14];
				String singord = valueTab[15];
				String motherExc = valueTab[16];
				String exchLoc = valueTab[17];
				String exchRegion = valueTab[18];
				String g3eFid = valueTab[19];
				String gfname = valueTab[20];
				String featureType = valueTab[21];
				//String glat = valueTab[22];
				//String glong = valueTab[23];
				String gdis = valueTab[22];
				String site = valueTab[23];
				String installationDateStr = valueTab[24];
				String status = valueTab[25];
				String zone = valueTab[26];
				String company = valueTab[27];
				String code2 = valueTab[28];
				String jobState = valueTab[29];
				
				if(area == null || area.isEmpty())
				{
					addError("ucmdb.exception.exchange.missing.mandatoryFields", Category.VALIDATION_FAILED, _lineNumber, "Area");
					return;
				}
				
				if(exc == null || exc.isEmpty())
				{
					addError("ucmdb.exception.exchange.missing.mandatoryFields", Category.VALIDATION_FAILED, _lineNumber, "Exhange Code");
					return;
				}
				
				if(site == null)
				{
					addError("ucmdb.general.exception.site.notexist", Category.VALIDATION_FAILED, _lineNumber, site);
				}
				
				Site siteValue = siteService.findByObjectIdAndVersionId(site, versionId);
				if(siteValue == null)
				{
					addError("ucmdb.general.exception.site.notexist", Category.VALIDATION_FAILED, _lineNumber, site);
				}
				
				Integer capacityValue = null;
				if(capacity != null && !capacity.trim().isEmpty())
				{
					try
					{
						capacityValue = Integer.valueOf(capacity.trim());
					}
					catch(Exception e)
					{
						addError("ucmdb.exception.exchange.capacity.invalid", Category.VALIDATION_FAILED, _lineNumber, capacity);
					}
				}
				
				LocalDateTime installationDate = null;
				if(installationDateStr != null && !installationDateStr.trim().isEmpty())
				{
					try
					{
						Date date = DEFAULT_DATE_FORMAT.parse(installationDateStr);
						installationDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
					}
					catch(Exception e)
					{
						addError("ucmdb.exception.exchange.installationdate.invalid", Category.VALIDATION_FAILED, _lineNumber, installationDateStr);
					}
				}
				
				if(singord != null && !singord.trim().isEmpty())
				{
					if(singord.trim().equalsIgnoreCase("Y") || singord.trim().equalsIgnoreCase("N"))
						singord = singord.trim().toUpperCase();
					else
					{
						addError("ucmdb.exception.exchange.sinord.invalid", Category.VALIDATION_FAILED, _lineNumber, singord);
						singord = null;
					}
				}
				
				if(net != null && !net.trim().isEmpty())
				{
					if(net.trim().equalsIgnoreCase("Y") || net.trim().equalsIgnoreCase("N"))
						net = net.trim().toUpperCase();
					else
					{
						addError("ucmdb.exception.exchange.netord.invalid", Category.VALIDATION_FAILED, _lineNumber, net);
						net = null;
					}
				}
				
				NetStatus netStatus = null;
				if(status != null && !status.trim().isEmpty())
				{
					netStatus = netStatusService.findNetStatusByName(status);
					
					if(netStatus == null)
					{
						addError("ucmdb.exception.exchange.status.invalid", Category.VALIDATION_FAILED, _lineNumber, status);
					}
				}
				
				InvExchange exchange = new InvExchange();
				exchange.setArea(area);
				exchange.setCode(exc);
				exchange.setName(name);
				exchange.setExchType(exchType);
				exchange.setSystem(system);
				exchange.setCapacity(capacityValue);
				exchange.setSlmc(slmc);
				exchange.setDivision(section);
				exchange.setWarea(warea);
				exchange.setNote(note);
				exchange.setNote2(note2);
				exchange.setNote3(note3);
				exchange.setNote4(note4);
				exchange.setNote5(note5);
				exchange.setNet(net);
				exchange.setSingord(singord);
				exchange.setMotherExc(motherExc);
				exchange.setExchLoc(exchLoc);
				exchange.setExchRegion(exchRegion);
				exchange.setG3eFid(g3eFid);
				exchange.setGfname(gfname);
				exchange.setFeatureType(featureType);
				//exchange.setGlat(glat);
				//exchange.setGlong(glong);
				exchange.setGdis(gdis);
				exchange.setSiteId(siteValue.getID_NPT());
				exchange.setVersionId(versionId);
				exchange.setInstallationDate(installationDate);
				exchange.setInvNetStatus(netStatus);
				exchange.setZone(zone);
				exchange.setCompany(company);
				exchange.setCode2(code2);
				exchange.setJobState(jobState);
				exchanges.add(exchange);
				
			}
			catch(Exception e)
			{
				log.error(e, e);
			}
		}
		
	}
	
	@Override
	public void endDocument() {
		
		if(exchanges != null && !exchanges.isEmpty())
		{
			Set<String> motherExchnages = exchanges.stream().filter(exchange -> exchange.getMotherExc() != null && !exchange.getMotherExc().trim().isEmpty())
			        .map(exchange -> exchange.getMotherExc()).collect(Collectors.toSet());
			
			exchanges.sort(new Comparator<InvExchange>() {
				
				@Override
				public int compare(InvExchange o1, InvExchange o2) {
					
					if(Strings.isNullOrEmpty(o1.getMotherExc()) && !Strings.isNullOrEmpty(o2.getMotherExc()))
						return -1;
					else if(!Strings.isNullOrEmpty(o1.getMotherExc()) && Strings.isNullOrEmpty(o2.getMotherExc()))
						return 1;
					else if(!Strings.isNullOrEmpty(o1.getMotherExc()) && !Strings.isNullOrEmpty(o2.getMotherExc()))
					{
						if(motherExchnages.contains(o1.getCode()) && !motherExchnages.contains(o2.getCode()))
							return -1;
						else if(!motherExchnages.contains(o1.getCode()) && motherExchnages.contains(o2.getCode()))
							return 1;
						else if(motherExchnages.contains(o1.getCode()) && motherExchnages.contains(o2.getCode()))
						{
							if(o1.getMotherExc().equals(o2.getCode()))
								return 1;
							else if(o2.getMotherExc().equals(o1.getCode()))
								return -1;
						}
					}
					
					return o1.getCode().compareTo(o2.getCode());
				}
			});
			
			for (InvExchange exchange : exchanges)
			{
				try
				{
					saveOrUpdateExchange(versionId, exchange);
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.exchange.importerror", Category.VALIDATION_FAILED, e.getMessage());
				}
			}
		}
		
		if (getErrorList().size() > 0)	
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	private void saveOrUpdateExchange(String versionId, InvExchange exchange) throws UcmdbException {
		Exchange oldExchange = exchangeService.findByCodeAndVersionId(exchange.getCode(), versionId); 
		if(oldExchange == null)
		{
			exchangeService.saveExchange(exchange, versionId);
		}
		else
		{
			exchange.setId(oldExchange.getId());
			exchangeService.saveExchange(exchange, versionId);
		}
	}
}
