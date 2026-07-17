package com.nettom.ace.ucmdb.api.service;

import java.util.HashMap;
import java.util.Set;
import java.util.UUID;

import javax.persistence.Transient;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.ModuleAccessEnum;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.PermissionItem;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.Network;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CatalogType;
import com.nettom.ace.ucmdb.domain.model.catalog.Catalog;
//import com.nettom.ace.ucmdb.domain.model.nepapi.model.Appuser;
//import com.nettom.ace.ucmdb.domain.model.nepapi.model.NepAccessKey;
import com.nettom.ace.ucmdb.domain.model.network.NpsNetwork;
import com.nettom.ace.ucmdb.domain.model.network.Version;

public class Appauthority /* extends NepObject implements java.io.Serializable, NepAccessKey */ {
	
	/** serialVersionUID */
//	private static final long serialVersionUID = 1L;
//	
//	private Appuser appuser;
//	private Network netversion;
//	private Version activeVersion;
//	private Catalog catalog;
//	private Catalog npsCatalog;
//	private String actRegion;
//	private boolean isadmin;
//	private String key;
//	private double initTimestamp;
//	private Authentication authentication;
//	
//	public double getInitTimestamp() {
//		return initTimestamp;
//	}
//
//	public void setInitTimestamp(double initTimestamp) {
//		this.initTimestamp = initTimestamp;
//	}
//
//	/** default constructor */
//	public Appauthority() {
//		setKey(UUID.randomUUID().toString());
//	}
//	
//	public Appauthority(Appuser appuser) {
//		this.appuser = appuser;
//		netversion = new NpsNetwork("BB9D650EC37B8D08E040AC0A6F14592E");
//		netversion.setName(getVersion());
//		netversion.setOwner(getOwner());
//		netversion.setVdDataset(getDataset());
//		setKey(UUID.randomUUID().toString());
//	}
//	
//	public String getId() {
//		return this.id;
//	}
//	
//	public void setId(String appauthorityIdx) {
//		this.id = appauthorityIdx;
//	}
//	
//	public Appuser getAppuser() {
//		return this.appuser;
//	}
//	
//	public void setAppuser(Appuser appuser) {
//		this.appuser = appuser;
//	}
//
//	public void setNetversion(Network netversion) {
//		this.netversion = netversion;
//	}
//	
//	public Network getNpsNetwork() {
//		return netversion;
//	}
//	
//
//	public String getVersionId() {
//		return getActVersion().getId();
//	}
//	
//	
//	@Transient
//	public String getActDataset() {
//		return "MW";
//	}
//	
//	@Transient
//	public String getActRegion() {
//		return actRegion;
//	}
//	
//	@Transient
//	public Version getActVersion() {
//		return this.activeVersion;
//	}
//	
//	@Transient
//	public String getKey() {
//		return key;
//	}
//	
//	@Transient
//	public String getNetAdmin() {
//		return "admin";
//	}
//	
//	@Transient
//	public String getUsername() {
//		return appuser.getName();
//	}
//	
//	public String getDataset() {
//    	return "MW";
//    }
//
//	@Transient
//	public String getOwner() {
//		return "mobinets";
//	}
//	
//	@Transient
//	public String getVersion() {
//		return "Network";
//	}
//	
//	@Transient
//	public Authentication getUserDetails() {
//		return new UsernamePasswordAuthenticationToken(appuser.getName(), appuser.getA1());
//	}
//	
//	public void setKey(String key) {
//		this.key = key;
//	}
//	
//	public boolean isIsadmin() {
//    	return isadmin;
//    }
//
//	public void setIsadmin(boolean isadmin) {
//    	this.isadmin = isadmin;
//    }
//
//	@Override
//	public Catalog getCatalog() {
//		return catalog;
//	}
//
//	public void setCatalog(Catalog catalog) {
//		this.catalog = catalog;
//	}
//
//	@Override
//	public void setActVersion(Version version) {
//		activeVersion = version;
//		
//	}
//
//	@Override
//	public Catalog getNpsCatalog() {
//		return this.npsCatalog;
//	}
//
//	public void setNpsCatalog(Catalog npsCatalog) {
//		this.npsCatalog = npsCatalog;
//	}
//
//	public void setCatalogs(HashMap<CatalogType, Catalog> catalogs) {
//		if(catalogs.get(CatalogType.MwCatalog)!=null){
//			catalog = catalogs.get(CatalogType.MwCatalog);
//		}
//		if(catalogs.get(CatalogType.NpsCatalog)!=null){
//			npsCatalog = catalogs.get(CatalogType.NpsCatalog);
//		}
//		
//	}
//
//	@Override
//	public Authentication getAuthentication() {
//		if(authentication!=null){
//			return authentication;
//		}else{
//			return getUserDetails();
//		}
//	}
//
//	public void setAuthentication(Authentication authentication) {
//		this.authentication = authentication;
//	}
//
//	@Override
//	public ModuleAccessEnum getAccessRole(ModuleEnum module) {
//		return appuser.getPermissionCache().getAccessRole(module);
//	}
//
//	@Override
//	public boolean isAllowedToDo(ModuleEnum module, ActionEnum action) {
//		return appuser.getPermissionCache().isAllowed(module, action);
//	}
//	
//	@Override
//	public boolean isAllowedInAnyModule(ActionEnum action) {
//		return appuser.getPermissionCache().isAllowedInAnyModule(action);
//	}
//	
//	@Override
//	public boolean isAllowedToDo(ActionEnum action,PermissionItem permissionItem) {
//
//		return appuser.getPermissionCache().isAllowed(action, permissionItem);
//	}
//	
//	@Override
//	public boolean isAllowedToDo(ModuleEnum module, ActionEnum action, PermissionItem permissionItem) {
//		return appuser.getPermissionCache().isAllowed(module, action, permissionItem);
//	}
//
//	@Override
//	public Set<PermissionItem> getSpecificallyAllowedItems(ModuleEnum module, ActionEnum action) {
//		return appuser.getPermissionCache().getSpecificallyAllowedItems(module, action);
//	}
//
//	@Override
//	public boolean isAdmin(ModuleEnum module) {
//		return appuser.getPermissionCache().isAdmin(module);
//	}
//
//	@Override
//	public String getRole() {
//		return NepSecurity.ROLE_ADMIN;
//	}
	
}