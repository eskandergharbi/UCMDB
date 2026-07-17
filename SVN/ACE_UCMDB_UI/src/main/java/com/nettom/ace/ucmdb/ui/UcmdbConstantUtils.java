package com.nettom.ace.ucmdb.ui;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.UI;

public class UcmdbConstantUtils {
    
    public static final String MM_DD_YYYY_HH_MM_SS = "MM-dd-yyyy H:mm:ss";
    
    public static String getChoiceOfDateFormat() {
        
        return MM_DD_YYYY_HH_MM_SS;
    }
    public static String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}
}
