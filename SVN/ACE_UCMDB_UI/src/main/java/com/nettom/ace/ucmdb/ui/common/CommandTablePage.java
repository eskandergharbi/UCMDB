package com.nettom.ace.ucmdb.ui.common;

import java.util.ArrayList;
import java.util.Collection;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.vaadin.flow.component.html.Div;

public class CommandTablePage extends Div{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4020237341950083261L;
	
	private Command command;
	private InvNetworkElement nodeBean;
	private Collection<CommandInstance> commandInstances = new ArrayList<>();
	
	
	public CommandTablePage(Command command,InvNetworkElement nodeBean) {
		this.command = command;
		this.nodeBean = nodeBean;
	}
	

}
