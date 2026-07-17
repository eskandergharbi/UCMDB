package com.nettom.ace.ucmdb.ui.views.demands;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.btsDemands.BtsDemandsDto;
import com.nettom.ace.ucmdb.domain.model.network.QElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBtsPiece;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;
@Route(value = AppRouteConstant.BTS_DEMANDS_REPORT, layout = InventoryLayout.class)
public class BtsDemandsView extends GenericView<BtsDemandsDto> {

	private static final long serialVersionUID = 1L;
	
	public BtsDemandsView() {
		addButtons();
	}

	
	
	@Override
	protected List<Expression<?>> getExpression() {
		QBtsPiece btsPiece = QBtsPiece.btsPiece;
		return Arrays.asList(btsPiece.objectId, btsPiece.objectId);
	}

	@Override
	public long count(Predicate... filters) {
		QBtsPiece btsPiece = QBtsPiece.btsPiece;
	    QBts bts = QBts.bts;
	    BooleanExpression predicate =
	    		bts.versionId.eq(getSelectedVersionId()).and(bts.dtype.eq("Bts"));
	    QElementAdditionalInfo addInfo = QElementAdditionalInfo.elementAdditionalInfo;
	    for (Predicate filter : filters) {
	        predicate = predicate.and(filter);
	    } 
	return	UcmdbServiceProvider.getInstance()
        .getBtsPieceService()
        .getJPAQueryFactory()
        .select(btsPiece.count())
        .from(btsPiece)
        .leftJoin(bts).on(bts.id.eq(btsPiece.bts)).leftJoin(addInfo).on(
                addInfo.elementId.eq(bts.id)
                .and(addInfo.versionId.eq(bts.versionId))
                .and(addInfo.attribute.equalsIgnoreCase("RBLT"))
).where(predicate).fetchOne();
	}


	@Override
	public List<BtsDemandsDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {

	    QBtsPiece btsPiece = QBtsPiece.btsPiece;
	    QBts bts = QBts.bts;
	    QElementAdditionalInfo addInfo = QElementAdditionalInfo.elementAdditionalInfo;
	 

	    BooleanExpression predicate =
	    		bts.versionId.eq(getSelectedVersionId()).and(bts.dtype.eq("Bts"));
	    for (Predicate filter : filters) {
	        predicate = predicate.and(filter);
	    }
	    List<BtsDemandsDto> results =
	        UcmdbServiceProvider.getInstance()
	            .getBtsPieceService()
	            .getJPAQueryFactory()
	            .select(Projections.constructor(
	            		BtsDemandsDto.class,
	                bts.objectId,
	                btsPiece.objectId,
	              btsPiece.trafficType,
	               addInfo.value,
	              btsPiece.reqNbPcmChan4thisNodeBSFAlloc,
	                btsPiece.mbpsCapacity,
	               bts.versionId
	            ))
	            .from(btsPiece)
	            .leftJoin(bts).on(bts.id.eq(btsPiece.bts))
	            .leftJoin(addInfo).on(
	                    addInfo.elementId.eq(bts.id)
	                            .and(addInfo.versionId.eq(bts.versionId))
	                            .and(addInfo.attribute.equalsIgnoreCase("RBLT"))
	            )
	            .where(predicate)
	            .limit(pageable.getPageSize())
	            .offset(pageable.getOffset())
	            .fetch();

	    return results;
	}
			
	protected void setupGrid() {
		addColumn(BtsDemandsDto::getBtsId, "bts_id", getTranslation("ucmdb.view.bts.id"), QBts.bts.objectId);
		addColumn(BtsDemandsDto::getTrafficId, "traffic_id_Key", getTranslation("ucmdb.view.traffic.id"),
				QBtsPiece.btsPiece.objectId);
	addColumn(BtsDemandsDto::getTrafficType, "traffic_type_key", getTranslation("ucmdb.view.traffic.type"),
			QBtsPiece.btsPiece.trafficType);
		addColumn(BtsDemandsDto::getDemands, "demands_key", getTranslation("ucmdb.view.allocated.pool.demands"), QBtsPiece.btsPiece.reqNbPcmChan4thisNodeBSFAlloc);
		addColumn(BtsDemandsDto::getUnit, "unit_key", getTranslation("ucmdb.view.allocated.pool.unit"), QBtsPiece.btsPiece.mbpsCapacity);
		addColumn(BtsDemandsDto::getRblt, "rblt_key", getTranslation("ucmdb.view.bts.rblt"), QElementAdditionalInfo.elementAdditionalInfo.value);
		
		super.setupGrid();
	}
	
	@Override
	protected boolean canActivate() {
		return true;
	}
	
	protected void addButtons() {
		Button importCsv = new Button("Import");
		//TODO
	addToolbarButton(importCsv);
	}
}

