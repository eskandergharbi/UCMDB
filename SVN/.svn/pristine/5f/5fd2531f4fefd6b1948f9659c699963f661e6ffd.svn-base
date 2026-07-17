package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Lob;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.CommandLineProtocol;

@Entity
@DiscriminatorValue(QosConfigurationItem.CONF_SCRIPT)
public class QosScript extends QosConfigurationItem implements CommandLineProtocol {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8594963138358990809L;
	private String dumpsScript;
	private String commandLine;
	
	public QosScript() {
		
	}
	
	@Column(name = "DUMPS_SCRIPT")
	@Lob
	public String getDumpsScript() {
		return dumpsScript;
	}
	
	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}
	
	@Column(name = "COMMAND_LINE")
	@Lob
	public String getCommandLine() {
		return commandLine;
	}
	
	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
	}
}
