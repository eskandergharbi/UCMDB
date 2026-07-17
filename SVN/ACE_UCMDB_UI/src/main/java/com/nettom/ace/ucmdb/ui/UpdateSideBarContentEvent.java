package com.nettom.ace.ucmdb.ui;

import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.EventData;


public class UpdateSideBarContentEvent extends ComponentEvent<UcmdbViewLayout> {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final SideBarComponent content;

    public UpdateSideBarContentEvent(UcmdbViewLayout source, boolean fromClient,@EventData("event.data") SideBarComponent content) {
        super(source, false);
        System.err.println("updateSideBarMenu  :::: ");
        this.content = content;
    }

    public SideBarComponent getContent() {
        return content;
    }
}
