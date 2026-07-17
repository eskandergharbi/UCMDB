package com.nettom.ace.ucmdb.domain.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.customer.CustomerNERelation;
import com.nettom.ace.ucmdb.domain.model.common.customer.NeRelation;
import com.nettom.ace.ucmdb.domain.model.common.customer.QCustomerNERelation;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.repository.view.CustomerNERelationRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class CustomerNERelationService
		extends UcmdbGenericEntityService<CustomerNERelation, String, CustomerNERelationRepository> {
	public CustomerNERelation findByNeIdAndVersionId(String neId, String versionId) {
	    if (neId == null || neId.isEmpty() || versionId == null || versionId.isEmpty()) {
	        return null;
	    }
	    return findAnyMatching(
	        QCustomerNERelation.customerNERelation.neId.eq(neId)
	            .and(QCustomerNERelation.customerNERelation.versionId.eq(versionId))
	    ).stream().findFirst().orElse(null);
	}
	public String getCustomerName(CustomerNERelation customerNERelation) {
		Customer customer = null;
		if (customerNERelation != null) {
			customer = UcmdbServiceProvider.getInstance().getCustomerService()
					.loadById(customerNERelation.getCustomer());
		}
		return customer.getCustomerName();
	}

	public List<CustomerNERelation> getCustomerNeRelationByCustomerIdByNeType(String customerId, String version,
			PossibleNodeType nodeType) throws UcmdbException {

		if (customerId != null && !customerId.isEmpty() && version != null && !version.isEmpty() && nodeType != null)
			return findAnyMatching(QCustomerNERelation.customerNERelation.customer.eq(customerId)
					.and(QCustomerNERelation.customerNERelation.neType.eq(nodeType))
					.and(QCustomerNERelation.customerNERelation.versionId.equalsIgnoreCase(version)));
		return null;
	}

	@Transactional
	public void saveCustomerNeRelations(String versionId, CustomerNERelation customerNERelation) throws UcmdbException {
		try {
			if (versionId == null || versionId.isEmpty())
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionId"));

			if (customerNERelation == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "customerNERelations"));

			Map<String, CustomerNERelation> relationsByKey = NeRelation.getRelationsKeys(versionId,
					_getCustomerNERelations(versionId));

			_validateCustomerNERelationFields(customerNERelation);

//				relation.setFollowedAttributes(Appuser.getUserName(SecurityContextHolder.getContext()), new Date());

			if (customerNERelation.getRelationKey() != null
					&& relationsByKey.containsKey(customerNERelation.getRelationKey()))
				customerNERelation.setId(relationsByKey.get(customerNERelation.getRelationKey()).getId());
			else
				customerNERelation.setId(getIdStatic());

			save(customerNERelation);

		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.saving", "Customer NE Relations")
							+ e.getMessage());
		}
	}

	private List<CustomerNERelation> _getCustomerNERelations(String versionId) throws UcmdbException {
		if (versionId == null || versionId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", " VersionId"));

		try {
			return findAnyMatching(QCustomerNERelation.customerNERelation.versionId.eq(versionId));
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Customer NE Relation")
							+ e.getMessage());
		}
	}

	private void _validateCustomerNERelationFields(CustomerNERelation customerNERelation) throws UcmdbException {
		if (customerNERelation == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "Customer NE Relation"));

		if (customerNERelation.getVersionId() == null || customerNERelation.getVersionId().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "CustomerNERelation VersionId"));

		if (customerNERelation.getCustomerId() == null || customerNERelation.getCustomerId().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "CustomerNERelation CustomerId"));

		if (customerNERelation.getNeId() == null || customerNERelation.getNeId().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "CustomerNERelation NeId"));

		if (customerNERelation.getNeType() == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "CustomerNERelation NeType"));
	}
	@Transactional
	public void saveOrUpdateForNode(TelecomNodeBean node, InvCustomer customer) throws UcmdbException {
	    if (node == null) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "Node"));
	    }

	    CustomerNERelation existing = findAnyMatching(
	        QCustomerNERelation.customerNERelation.neId.eq(node.getID_NPT())
	            .and(QCustomerNERelation.customerNERelation.versionId.eq(node.getVersionId()))
	    ).stream().findFirst().orElse(null);

	    if (customer != null) {
	        if (existing == null) {
	            existing = new CustomerNERelation();
	            existing.setNeId(node.getID_NPT());
	            existing.setNeType(node.getNeType());
	            existing.setVersionId(node.getVersionId());
		        existing.setId(getIdStatic());   

	        }
	        existing.setCustomer(customer.getId());  

	        save(existing);
	    }
	}
}