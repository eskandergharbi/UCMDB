package com.nettom.ace.ucmdb.ui;

import java.io.Serializable;
import java.util.List;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.spring.annotation.VaadinSessionScope;


@VaadinSessionScope
@SpringComponent
public class MainApplication implements Serializable, HasLogger {
	
	/** generated serialVersionUID */
	private static final long serialVersionUID = 1;
	private static final String DEFAULT_VERSION_NAME = "Actual Network";
	
	

	public static MainApplication INSTANCE() {
		return VaadinSession.getCurrent().getService().getInstantiator().getOrCreate(MainApplication.class);
	}
	
	public  static Version getSelectedVersion() {
		Version selectedVersion=(Version) UI.getCurrent().getSession().getAttribute("NETWORK_VERSION") ;
        if(selectedVersion==null) 
        {
        	List<Version> versions=UcmdbServices.getInstance().getVersionService().findAll();
        	selectedVersion=versions.stream().filter(el-> el.getName().equals(DEFAULT_VERSION_NAME)).findAny().orElse(null);
           if(selectedVersion==null) {
        	   selectedVersion=versions.stream().findAny().get();
           }
        }
		return selectedVersion ;
	}
}
