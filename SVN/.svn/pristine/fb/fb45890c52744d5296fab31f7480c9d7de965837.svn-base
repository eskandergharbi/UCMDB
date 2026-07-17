package com.nettom.ace.ucmdb.ui.common.components;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.querydsl.core.types.Predicate;
import com.vaadin.flow.component.combobox.ComboBox;

public class NetworkElementSearchCombobox extends ComboBox<LightNode> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<Predicate> filters;

	public void addFilter(Predicate predicate) {
		filters.add(predicate);
	}
	public void addSiteId(String site) {
		if(site==null)
			return ;
		filters.add(QInvNetworkElement.invNetworkElement.siteId.eq(site));
		setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
				.fetchLightNetworkElements(UcmdbConstantUtils.getSelectedVersionId(), filters));
	}
	public void addNodeType(PossibleNodeType nodeType) {
		if(nodeType==null)
			return ;
		filters.add(QInvNetworkElement.invNetworkElement.nodeType.eq(nodeType));
		setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
				.fetchLightNetworkElements(UcmdbConstantUtils.getSelectedVersionId(), filters));
	}
	public void addTypeCategory(String typeCategory) {
		if(typeCategory==null)
			return ;
		filters.add(QInvNetworkElement.invNetworkElement.typeCategory.eq(typeCategory));
		setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
				.fetchLightNetworkElements(UcmdbConstantUtils.getSelectedVersionId(), filters));
	}
	
	public NetworkElementSearchCombobox() {
		filters = new ArrayList<Predicate>();
		setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
				.fetchLightNetworkElements(UcmdbConstantUtils.getSelectedVersionId(), filters));
	}

}
