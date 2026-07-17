package com.nettom.ace.ucmdb.domain.model.common.customer;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

/**
 * @author nsamman
 */
@MappedSuperclass
public class NeRelation extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String neId;
	private PossibleNodeType neType;
	private String versionId;

	/**
	 * Default Constructor
	 */
	public NeRelation() {

	}

	/**
	 * 
	 * Minimal Constructor
	 * 
	 * @param id
	 */
	public NeRelation(String id) {
		super(id);
	}

	/**
	 * Full Constructor
	 * 
	 * @param id
	 * @param changedate
	 * @param changedby
	 * @param insertdate
	 * @param neId
	 * @param neType
	 * @param versionId
	 */
	public NeRelation(String id, LocalDateTime changedate, String changedby, LocalDateTime insertdate, String neId,
			PossibleNodeType neType, String versionId) {
		super(id, changedate, changedby, insertdate);
		this.neId = neId;
		this.neType = neType;
		this.versionId = versionId;
	}

	/**
	 * @param id
	 * @param neId
	 * @param neType
	 * @param versionId
	 */
	public NeRelation(String id, String neId, PossibleNodeType neType, String versionId) {
		this(id, null, null, null, neId, neType, versionId);
	}

	/**
	 * @return class unique id
	 */
	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	/**
	 * 
	 * @return NE internal id
	 */
	@Column(name = "NE_ID")
	public String getNeId() {
		return neId;
	}

	public void setNeId(String neId) {
		this.neId = neId;
	}

	/**
	 * 
	 * @return NE Type
	 */
	@Column(name = "NE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNeType() {
		return neType;
	}

	public void setNeType(PossibleNodeType neType) {
		this.neType = neType;
	}

	/**
	 * 
	 * @return Data Version Internal ID
	 */
	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public String getRelationKey() {
		if (neId != null && !neId.isEmpty() && neType != null)
			return neType + "_" + neId;
		return null;
	}

	public static <T extends NeRelation> Map<String, T> getRelationsKeys(String version, List<T> relations) {
		if (version == null || relations == null)
			return new HashMap<>();
		return relations.stream().filter(relation -> version.equals(relation.getVersionId()))
				.filter(relation -> relation.getRelationKey() != null)
				.collect(Collectors.toMap(T::getRelationKey, Function.identity(), (key1, key2) -> key2));
	}

}
