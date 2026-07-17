package com.nettom.ace.ucmdb.domain.service.vlan;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.ServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccount;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.vlan.Dot1QVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QDot1QVlan;
import com.nettom.ace.ucmdb.domain.repository.vlan.Dot1QVlanRepository;
import com.nettom.ace.ucmdb.domain.service.CustomerService;
import com.nettom.ace.ucmdb.domain.service.FollowedEntityService;
import com.nettom.ace.ucmdb.domain.service.ServiceAccountService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvServiceBandwidthService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
@Service
public class Dot1QVlanService  extends FollowedEntityService<Dot1QVlan, String, Dot1QVlanRepository> {
	@Autowired
	private CustomerService customerService;
	@Autowired
	private InvServiceBandwidthService InvServiceBandwidthService;
	@Autowired
	private ServiceAccountService serviceAccountService;
	
	public void _validateDot1VlanFields(Dot1QVlan dot1qValn)  {
		if(dot1qValn == null){
			throw new RuntimeException(UcmdbI18nManager.getText("ucmdb.exception.dot1QVLan.exist"));
		}
		if(dot1qValn.getServiceType() == null){
			throw new RuntimeException(UcmdbI18nManager.getText("ucmdb.exception.dot1QVLan.serviceType"));
		}
		if(dot1qValn.getCustomerVlan() == null){
			throw new RuntimeException(UcmdbI18nManager.getText("ucmdb.exception.dot1QVLan.customerVlan"));
		}
		if(dot1qValn.getCustomer() == null || dot1qValn.getCustomer().isEmpty() ){
			throw new RuntimeException(UcmdbI18nManager.getText("ucmdb.exception.dot1QVLan.customer"));
		}
		if(customerService.loadById(dot1qValn.getCustomer())==null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.dot1QVLan.doesnotexist", "Customer"));
	
		if(dot1qValn.getBandwidth() == null){
			throw new RuntimeException(UcmdbI18nManager.getText("ucmdb.exception.dot1QVLan.bandwidth"));
		}
		if(InvServiceBandwidthService.loadById(dot1qValn.getBandwidth())==null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.dot1QVLan.doesnotexist", "Bandwidth"));
		
		if(dot1qValn.getServiceAccount() != null)
		{
			if(serviceAccountService.loadById(dot1qValn.getServiceAccount())==null)
				throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.dot1QVLan.doesnotexist", "Service Account"));
		}
		
		
		
		if(dot1qValn.getActivationStatus() == null){
			throw new RuntimeException(UcmdbI18nManager.getText("ucmdb.exception.dot1QVLan.vlanStatus"));
		}
		if(dot1qValn.getVlanCreatedDate() == null){
			throw new RuntimeException(UcmdbI18nManager.getText("ucmdb.exception.dot1QVLan.vlanCreatedDate"));
		}
		if(dot1qValn.getRemark()!= null && dot1qValn.getRemark().length()>NptUtils.DEFAULT_MAX_TEXT_LENGHT){
			throw new RuntimeException(UcmdbI18nManager.getTextParam("general.exception.error.maxsize", "Remark",NptUtils.DEFAULT_MAX_TEXT_LENGHT));
		}
	}
	public void _validateDot1VlanFieldsUniqueness(Dot1QVlan dot1qVlan) {
		Dot1QVlan existingQVlan =getRepository().findByCustomerVlan(dot1qVlan.getCustomerVlan());
		
		if(existingQVlan != null && !existingQVlan.getId().equals(dot1qVlan.getId()))
		{
			throw new RuntimeException(UcmdbI18nManager.getTextParam("general.exception.duplicate", dot1qVlan.getCustomerVlan()));
		}
	}
	
	public List<Dot1QVlan> findBandwidth(Set<String> bandwidth) {
		QDot1QVlan dot1q = QDot1QVlan.dot1QVlan;
		return getJPAQueryFactory().select(dot1q).from(dot1q).where(dot1q.bandwidth.in(bandwidth))
				.fetch();
	}
	public String getCustomerName(Dot1QVlan dot1qVlan) {
		Customer customer = null;
		if(dot1qVlan != null) {
			customer = UcmdbServiceProvider.getInstance().getCustomerService().loadById(dot1qVlan.getCustomer());
		}
		return customer.getCustomerName();
	}
	public String getBandwidthName(Dot1QVlan dot1qVlan) {
		ServiceBandwidth serviceBandwidth = null;
		if(dot1qVlan != null) {
			serviceBandwidth = UcmdbServiceProvider.getInstance().getBandwidthService().loadById(dot1qVlan.getBandwidth());
		}
		return serviceBandwidth.getBwName();
	}
	public String getServiceAccountName(Dot1QVlan dot1qVlan) {
		ServiceAccount serviceAccount = null;
		if(dot1qVlan != null) {
			serviceAccount = UcmdbServiceProvider.getInstance().getServiceAccountService().loadById(dot1qVlan.getServiceAccount());
		}
		return serviceAccount.getAccountNumber();
	}
	
}
