package com.nettom.ace.ucmdb.domain.service.network.vlan;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.preferences.ServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccount;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQMplsVlan;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvQinQMplsVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQCustomerVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQMplsVlan;
import com.nettom.ace.ucmdb.domain.repository.network.vlan.QinQMplsVlanRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class QinQMplsVlanService extends UcmdbGenericEntityService<QinQMplsVlan, String, QinQMplsVlanRepository> {

	public List<InvQinQMplsVlan> findBandwidth(Set<String> bandwidth) {
		QInvQinQMplsVlan qinqMpls = QInvQinQMplsVlan.invQinQMplsVlan;
		return getJPAQueryFactory().select(qinqMpls).from(qinqMpls).where(qinqMpls.serviceBandwidth.in(bandwidth))
				.fetch();
	}

	public String getCustomerVlan(QinQMplsVlan qinQMplsVlan) {
		QinQCustomerVlan qinQCustomerVlan = null;
		if(qinQMplsVlan != null) {
			qinQCustomerVlan = UcmdbServiceProvider.getInstance().getQinQCustomerVlanService().loadById(qinQMplsVlan.getCustomerVlan());
		}
		return qinQCustomerVlan.getCustomer();
	}

	public String getCustomerName(QinQMplsVlan qinQMplsVlan) {
		Customer customer = null;
		if(qinQMplsVlan != null) {
			String customerId = getCustomerVlan(qinQMplsVlan);
			customer = UcmdbServiceProvider.getInstance().getCustomerService().loadById(customerId);
		}
		return customer.getCustomerName();
	}

	public String getSiteName(QinQMplsVlan qinQMplsVlan) {
		Site site = null;
		if(qinQMplsVlan != null) {
			site = UcmdbServiceProvider.getInstance().getSiteService().loadById(qinQMplsVlan.getSiteId());
		}
		return site.getName();
	}

	public String getServiceAccount(QinQMplsVlan qinQMplsVlan) {
		if(qinQMplsVlan == null || qinQMplsVlan.getServiceAccount() == null) return null;
		ServiceAccount serviceAccount = null;
		serviceAccount = UcmdbServiceProvider.getInstance().getServiceAccountService().loadById(qinQMplsVlan.getServiceAccount());
		return serviceAccount.getAccountNumber();
	}

	public String getBandwidthBwName(QinQMplsVlan qinQMplsVlan) {
		ServiceBandwidth serviceBandwidth = null;
		if(qinQMplsVlan != null) {
			serviceBandwidth = UcmdbServiceProvider.getInstance().getBandwidthService().loadById(qinQMplsVlan.getBandwidth());
		}
		return serviceBandwidth.getBwName();
	}

}
