package com.nettom.ace.ucmdb.ui.form.pcucard;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.catalog.PcuCardType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPcuCard;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvPcuCard;
import com.nettom.ace.ucmdb.domain.service.view.InvPcuCardService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PCU_CARD, layout = InventoryLayout.class)
public class BscPcuCardView extends GenericEntityCrudView<InvPcuCard,String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1855444476284695079L;
	private PcuCardType pcuCardType;
	private BscType bscType;
	private String exportPermission;

	
	public BscPcuCardView(InvPcuCardService service,PossibleNodeType possibleNodeType,String elementObjectId) {
		super(QInvPcuCard.invPcuCard, service);
		
		StringPath versionId = QInvPcuCard.invPcuCard.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		BooleanExpression p = versionId.eq(selectedVersion.getIdVersion());
		NepObject element = UcmdbServices.getInstance().getVersionService().loadNepObject(possibleNodeType,
				elementObjectId, getSelectedVersionId());
		String elementId = "";
		if (element != null)
			elementId = element.getId();
		Predicate predicate = QInvPcuCard.invPcuCard.bscId.eq(elementId);
		
		setFilter(p.and(predicate));
	
		exportPermission = UcmdbActionConst.getInventoryPermission(possibleNodeType).get("export");
		exportItem(exportPermission);
	}
	
	@Override
	protected void setupGrid() {
		super.setupGrid();
		addColumn(InvPcuCard::getObjectId, "OBJECT_ID_KEY", UcmdbConstant.OBJECT_ID,
				QInvPcuCard.invPcuCard.objectId);
		
		addColumn(InvPcuCard::getName, "PCU_CARD_NAME_KEY", UcmdbConstant.PCU_CARD_NAME,
				QInvPcuCard.invPcuCard.name);
		addColumn(InvPcuCard::getElementNodeId, "PCU_CARD_ID_KEY", UcmdbConstant.PCU_CARD_ID,
				QInvPcuCard.invPcuCard.elementNodeId);
		addColumn(InvPcuCard::getTypeName, "PCU_CARD_TYPE_KEY", UcmdbConstant.PCU_CARD_TYPE,
				QInvPcuCard.invPcuCard.typeName);
		addColumn(InvPcuCard::getBscName, "PCU_CARD_PARENT_BSC_KEY", UcmdbConstant.PCU_CARD_PARENT_BSC,
				QInvPcuCard.invPcuCard.bscName);
		addColumn(InvPcuCard::getSgsnName, "PCU_CARD_PARENT_SGSN_KEY", UcmdbConstant.PCU_CARD_PARENT_SGSN,
				QInvPcuCard.invPcuCard.sgsnName);
		addColumn(InvPcuCard::getMfsName, "PCU_CARD_PARENT_MFS_KEY", UcmdbConstant.PCU_CARD_PARENT_MFS,
				QInvPcuCard.invPcuCard.mfsName);
		addLocaleDateColumn(InvPcuCard::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvPcuCard.invPcuCard.insertdate);
		addLocaleDateColumn(InvPcuCard::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvPcuCard.invPcuCard.changedate);
		
	}
	@Override
	protected void addCrudEditColumn() {
		// TODO Auto-generated method stub
		super.addCrudEditColumn();
	}
	
	public PcuCardType getPcuCardType() {
		return pcuCardType;
	}
	public void setPcuCardType(PcuCardType pcuCardType) {
		this.pcuCardType = pcuCardType;
	}

	
	
	public void setBscType(BscType bscType) {
		this.bscType = bscType;
	}
	
	public BscType getBscType() {
		return bscType;
	}

}
