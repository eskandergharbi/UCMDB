package com.nettom.ace.ucmdb.domain.service;

import java.util.Collection;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dao.dashboard.DashboardDAO;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.dashboard.NeByManufacturer;
import com.nettom.ace.ucmdb.domain.model.view.dashboard.NeByStatus;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.domain.service.view.InvSiteService;
import com.querydsl.core.types.Predicate;

@Service
public class DashboardService {
	
	private DashboardDAO dashboardDAO;
	private InvNetworkElementService invNetworkElementService;
	private InvSiteService invSiteService;
	
	public DashboardService(DashboardDAO dashboardDAO, InvNetworkElementService invNetworkElementService, InvSiteService invSiteService) {
		super();
		this.dashboardDAO = dashboardDAO;
		this.invNetworkElementService = invNetworkElementService;
		this.invSiteService = invSiteService;
	}
	
	public Long countSite(Predicate predicate) {
		return invSiteService.countAnyMatching(predicate);
	}
	
	public Long countAdm(String versionId) {
		return this.dashboardDAO.countAdm(versionId);
	}
	
	public Long countMW(String idVersion) {
		return this.dashboardDAO.countPort(idVersion);
	}
	
	public Long countWdm(String idVersion) {
		return this.dashboardDAO.countWdm(idVersion);
	}
	
	public Long countRAN(String idVersion) {
		return this.dashboardDAO.countWdm(idVersion);
	}
	
	public Long countIP(String idVersion) {
		return this.dashboardDAO.countWdm(idVersion);
	}
	
	public Long countCore(String idVersion) {
		return this.invNetworkElementService.countAnyMatching(QInvNetworkElement.invNetworkElement.versionId.eq(idVersion));
	}
	
	public Long countNe(String idVersion, Collection<PossibleNodeType> neTypes) {
		return this.invNetworkElementService.countAnyMatching(QInvNetworkElement.invNetworkElement.versionId.eq(idVersion)
		        .and(QInvNetworkElement.invNetworkElement.nodeType.isNotNull().and(QInvNetworkElement.invNetworkElement.nodeType.in(neTypes))));
	}
	
	public List<NeByManufacturer> getNeByManufacturers(String idVersion) {
		return this.dashboardDAO.neByManufacturer(idVersion);
	}
	
	public List<NeByStatus> getSiteByStatus(String idVersion) {
		return this.dashboardDAO.sitesByStatus(idVersion);
	}
	
}
