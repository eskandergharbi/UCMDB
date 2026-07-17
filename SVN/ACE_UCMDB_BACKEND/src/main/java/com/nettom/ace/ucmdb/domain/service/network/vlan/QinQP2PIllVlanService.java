package com.nettom.ace.ucmdb.domain.service.network.vlan;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.preferences.ServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccount;
import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvQinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQServiceOuterVlan;
import com.nettom.ace.ucmdb.domain.repository.network.vlan.QinQP2PIllVlanRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class QinQP2PIllVlanService  extends UcmdbGenericEntityService<QinQP2PIllVlan, String, QinQP2PIllVlanRepository> {
	
	public List<InvQinQP2PIllVlan> findBandwidth(Set<String> bandwidth) {
		QInvQinQP2PIllVlan qinqP2PIll = QInvQinQP2PIllVlan.invQinQP2PIllVlan;
		return getJPAQueryFactory().select(qinqP2PIll).from(qinqP2PIll).where(qinqP2PIll.serviceBandwidth.in(bandwidth))
				.fetch();
	}

	public String getServiceType(QinQP2PIllVlan qinQP2PIllVlan) {
		QinQServiceOuterVlan qinQServiceOuterVlan = null;
		if(qinQP2PIllVlan != null) {
			qinQServiceOuterVlan = UcmdbServiceProvider.getInstance().getQinQServiceOuterVlanService().loadById(qinQP2PIllVlan.getServiceVlan());
		}
		return qinQServiceOuterVlan.getServiceType().name();
	}

	public String getCustomerName(QinQP2PIllVlan qinQP2PIllVlan) {
		Customer customer = null;
		if(qinQP2PIllVlan != null) {
			customer = UcmdbServiceProvider.getInstance().getCustomerService().loadById(qinQP2PIllVlan.getCustomer());
		}
		return customer.getCustomerName();
	}

	public String getServiceAccount(QinQP2PIllVlan qinQP2PIllVlan) {
		ServiceAccount serviceAccount = null;
		if(qinQP2PIllVlan != null) {
			serviceAccount = UcmdbServiceProvider.getInstance().getServiceAccountService().loadById(qinQP2PIllVlan.getServiceAccount());
		}
		return serviceAccount.getAccountNumber();
	}

	public String getServiceBandwidth(QinQP2PIllVlan qinQP2PIllVlan) {
		ServiceBandwidth serviceBandwidth = null;
		if(qinQP2PIllVlan != null) {
			serviceBandwidth = UcmdbServiceProvider.getInstance().getBandwidthService().loadById(qinQP2PIllVlan.getServiceBandwidth());
		}
		return serviceBandwidth.getBwName();
	}

}

