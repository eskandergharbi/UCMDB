package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.customer.NeRelation;

@Entity
@Table(name = "SERVICE_ACCOUNT_NE_RELATION")
public class ServiceAccountNeRelation extends NeRelation {

	private static final long serialVersionUID = -5519823966151625282L;

	private String serviceAccount;

	public ServiceAccountNeRelation() {

	}

	public ServiceAccountNeRelation(String id) {
		this.id = id;
	}

	public ServiceAccountNeRelation(String id, LocalDateTime changedate, String changedby, LocalDateTime insertdate,
			String neId, PossibleNodeType neType, String versionId, String serviceAccount) {
		super(id, changedate, changedby, insertdate, neId, neType, versionId);
		this.serviceAccount = serviceAccount;
	}

	public ServiceAccountNeRelation(String id, String neId, PossibleNodeType neType, String versionId) {
		super(id, neId, neType, versionId);
	}

	public ServiceAccountNeRelation(String neId, PossibleNodeType neType, String versionId) {
		super(null, neId, neType, versionId);
	}

	public ServiceAccountNeRelation(String neId, PossibleNodeType neType, String versionId, String serviceAccount) {
		super(null, neId, neType, versionId);
		this.serviceAccount = serviceAccount;
	}

	@Column(name = "SERVICE_ACCOUNT_ID")
	public String getServiceAccount() {
		return serviceAccount;
	}

	public void setServiceAccount(String serviceAccount) {
		this.serviceAccount = serviceAccount;
	}

	public static Set<String> getAssociatedNeIds(List<ServiceAccountNeRelation> serviceAccountNeRelations) {
		Set<String> result = new HashSet<>();
		for (ServiceAccountNeRelation serviceAccountNeRelation : serviceAccountNeRelations)
			result.add(serviceAccountNeRelation.getNeId());
		return result;
	}

}
