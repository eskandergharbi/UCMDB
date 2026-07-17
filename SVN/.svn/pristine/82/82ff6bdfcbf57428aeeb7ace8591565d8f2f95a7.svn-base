package com.nettom.ace.ucmdb.ui.utils;

import com.vaadin.flow.data.provider.ListDataProvider;

public  class PortAssociationModelFilter {
    private final ListDataProvider<PortAssociationModel> dataProvider;

    private String ne1;
	private String port1;
	private String protectionPort1;
	private String xpicPort1;
	private String ne2;
	private String port2;
	private String protectionPort2;
	private String xpicPort2;

    public PortAssociationModelFilter(ListDataProvider<PortAssociationModel> dataProvider) {
        this.dataProvider = dataProvider;
        this.dataProvider.addFilter(this::test);
    }

    public void setNe1(String ne1) {
        this.ne1 = ne1;
        this.dataProvider.refreshAll();
    }

    public void setPort1(String port1) {
		this.port1 = port1;
		 this.dataProvider.refreshAll();
	}
	
    public void setProtectionPort1(String protectionPort1) {
		this.protectionPort1 = protectionPort1;
		 this.dataProvider.refreshAll();
	}
	
    public void setXpicPort1(String xpicPort1) {
		this.xpicPort1 = xpicPort1;
		 this.dataProvider.refreshAll();
	}
	
    public void setNe2(String ne2) {
		this.ne2 = ne2;
		 this.dataProvider.refreshAll();
	}


	public void setPort2(String port2) {
		this.port2 = port2;
		 this.dataProvider.refreshAll();
	}

	public void setProtectionPort2(String protectionPort2) {
		this.protectionPort2 = protectionPort2;
		 this.dataProvider.refreshAll();
	}
	
	public void setXpicPort2(String xpicPort2) {
		this.xpicPort2 = xpicPort2;
		 this.dataProvider.refreshAll();
	}
	

    public boolean test(PortAssociationModel portAssociationModel) {
        boolean matchesNe1 = matches(portAssociationModel.getNe1(), ne1);
        boolean matchesPort1 = matches(portAssociationModel.getPort1(), port1);
        boolean matchesProtectionPort1 = matches(portAssociationModel.getProtectionPort1(),protectionPort1);
        boolean matchesXpicPort1 = matches(portAssociationModel.getXpicPort1(), xpicPort1);
        boolean matchesNe2 = matches(portAssociationModel.getNe2(), ne2);
        boolean matchesPort2 = matches(portAssociationModel.getPort2(), port2);
        boolean matchesProtectionPort2 = matches(portAssociationModel.getProtectionPort2(),protectionPort2);
        boolean matchesXpicPort2 = matches(portAssociationModel.getXpicPort2(), xpicPort2);
        

        return matchesNe1 && matchesPort1 && matchesProtectionPort1 && matchesXpicPort1 && matchesNe2 && matchesPort2 && matchesProtectionPort2 && matchesXpicPort2;
    }

    private boolean matches(String value, String searchTerm) {
        return searchTerm == null || searchTerm.isEmpty() || value
                .toLowerCase().contains(searchTerm.toLowerCase());
    }
}