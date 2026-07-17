package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dao.customer.NepLongIdGenerator;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.customer.QCustomer;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.repository.view.CustomerRepository;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;


@Service
public class CustomerService extends FollowedEntityService<Customer, String, CustomerRepository> {
	
	private static final String EMAIL_PATTERN = "^([a-zA-Z0-9_\\.\\-+])+@[a-zA-Z0-9-.]+\\.[a-zA-Z0-9-]{2,}$";
	private static final Pattern EMAIL_REGEX = Pattern.compile(EMAIL_PATTERN);
	private static String PHONE_PATTERN = "\\+?\\d+";
	private static final Pattern PHONE_REGEX = Pattern.compile(PHONE_PATTERN);
	
	@Autowired
	private IdGeneratorService idGeneratorService;
	
	@Transactional
	public void saveCustomer(InvCustomer invCustomer) throws UcmdbException {
		Customer customer = null;
		if (invCustomer.getId() != null) {
			customer = loadById(invCustomer.getId());
			if (customer == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "Customer"));
			}
		} else {
			customer = new Customer();
		
			try {
				Long generatedCustomerId = idGeneratorService.reserveId(NepLongIdGenerator.CUSTOMER_ID_GENERATOR);
				customer.setCustomerId(Customer.CUSTOMER_ID_PREFIX+NptUtils.numberLeadingZerros(generatedCustomerId, 13));
				invCustomer.setCustomerId(customer.getCustomerId());
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			customer.setId(getIdStatic());
			invCustomer.setId(customer.getId());
		}

		validateCustomerFields(invCustomer);
		validateNameAndCustomerId(invCustomer.getCustomerId(),invCustomer.getCustomerName());
		customer.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		
		customer.setCustomerId(invCustomer.getCustomerId());
		customer.setCustomerName(invCustomer.getCustomerName());
		customer.setCustomerGroup(invCustomer.getCustomerGroup());
		customer.setHasSla(invCustomer.getHasSla());
		customer.setReportsIncluded(invCustomer.getReportsIncluded());
		customer.setFisrtName(invCustomer.getFisrtName());
		customer.setLastName(invCustomer.getLastName());
		//customer.setEmail(invCustomer.getEmail());
		customer.setEmailList(invCustomer.getEmailList());
		customer.setDescription(invCustomer.getDescription());
		customer.setPhonesList(invCustomer.getPhonesList());
 		customer.setActivationStatus(invCustomer.getActivationStatus());
		customer.setCustomerCategory(invCustomer.getCustomerCategory());
		save(customer);
	}
	
	private void validateCustomerFields(InvCustomer customer) throws UcmdbException {
		if (customer == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "Customer"));

		if (customer.getCustomerId() == null || customer.getCustomerId().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Customer Id"));

		if (customer.getCustomerName() == null || customer.getCustomerName().isEmpty())
			throw new UcmdbException(customer.getCustomerId() + " "
					+ UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Customer Name"));

		if (customer.getHasSla() == null)
			throw new UcmdbException(customer.getCustomerName() + " "
					+ UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Has Sla"));

		if (customer.getReportsIncluded() == null)
			throw new UcmdbException(customer.getCustomerName() + " "
					+ UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Reports Included"));
	}
	
	@Transactional
	public void deactiveCustomer(InvCustomer invCustomer) throws UcmdbException{
		Customer customer = null;
		if (invCustomer.getId() != null) {
			customer = loadById(invCustomer.getId());
			if (customer == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "Customer"));
			}
		}
		customer.setActivationStatus(ActivationStatus.INACTIVE);
		invCustomer.setActivationStatus(customer.getActivationStatus());
		save(customer);
	}
	
	private void validateCustomerFieldsUniqueness(InvCustomer customer, String existingIdByName, String existingIdByCustomerId) throws UcmdbException {
		if (existingIdByCustomerId != null && !customer.getId().equalsIgnoreCase(existingIdByCustomerId)) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.duplicate", customer.getCustomerId()));
		}

		if (existingIdByName != null && !customer.getId().equalsIgnoreCase(existingIdByName)) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.duplicate", customer.getCustomerName()));
		}
	}
	
	public void validateNameAndCustomerId(String invCustomerId, String invCustomerName) throws UcmdbException {
		/*if (invCustomerName == null || invCustomerId == null || invCustomerName.trim().isEmpty()
				|| invCustomerId.trim().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.node.fillNameAndId"));
		}*/
		Customer customerBean = findByCustomerName(invCustomerName);

		if ((customerBean != null && invCustomerId == null)
				|| (customerBean != null && !customerBean.getCustomerId().equals(invCustomerId))) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.name.already.exist"));
		}

		Customer customerId = findByCustomerId(invCustomerId);

		if ((customerId != null && invCustomerId == null)
				|| (customerId != null && !customerId.getCustomerId().equals(customerId.getCustomerId()))) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.id.already.exist"));
		}}
	
	public String getCustomerIdByName(String customerName) {
		Customer customer=	findByCustomerName(customerName);
			return customer !=null ?customer.getId():null ;
	}


	private Customer findByCustomerName(String customerName) {
		return findAnyMatching(QCustomer.customer.customerName.eq(customerName)).stream().findAny().orElse(null);
	}

	public Customer findByCustomerId(String customerId) {
		return findAnyMatching(QCustomer.customer.customerId.eq(customerId)).stream().findAny().orElse(null);
	}

	public boolean isValidEmail(String email) throws UcmdbException {
	 
	    if (email == null || email.trim().isEmpty()) {
	        return true;
	    }
	    Matcher matcher = EMAIL_REGEX.matcher(email.trim());
	    if (!matcher.matches()) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.customer.email.format"));
	    }
	    return true;
	}

	public boolean isValidPhone(String phone) throws UcmdbException {
		 
	    if (phone == null || phone.trim().isEmpty()) {
	        return true;
	    }
	    Matcher matcher = PHONE_REGEX.matcher(phone.trim());
	    if (!matcher.matches()) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.customer.phone.format"));
	    }
	    return true;
	}
	
	public List<Customer> getActiveCustomers() throws UcmdbException {
		try {
			return findAnyMatching(QCustomer.customer.activationStatus.eq(ActivationStatus.ACTIVE));
		} catch (Exception e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.error.loading", "Customers"), e);
		}
	}


}
