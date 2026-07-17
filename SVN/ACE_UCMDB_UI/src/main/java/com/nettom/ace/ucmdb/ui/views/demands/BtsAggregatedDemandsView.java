package com.nettom.ace.ucmdb.ui.views.demands;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.btsDemands.BtsAggregatedDemandsDto;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.network.QElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.routeutils.TrafficUtils;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BTS_AGGREGATED_DEMANDS_REPORT, layout = InventoryLayout.class)
public class BtsAggregatedDemandsView extends GenericView<BtsAggregatedDemandsDto> {

	private static final long serialVersionUID = 1L;
	
	public BtsAggregatedDemandsView() {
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
	public List<BtsAggregatedDemandsDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {

	    QBtsPiece btsPiece = QBtsPiece.btsPiece;
	    QBts bts = QBts.bts;
	    QElementAdditionalInfo addInfo = QElementAdditionalInfo.elementAdditionalInfo;

	    BooleanExpression predicate =
	            bts.versionId.eq(getSelectedVersionId())
	            .and(bts.dtype.eq("Bts"));
	    for (Predicate filter : filters) {
	        predicate = predicate.and(filter);
	    }
	    List<Tuple> tuples = UcmdbServiceProvider.getInstance()
	            .getBtsPieceService()
	            .getJPAQueryFactory()
	            .select(
	                    bts.id,
	                    bts.objectId,
	                    bts.versionId,
	                    btsPiece.trafficType,
	                    btsPiece.reqNbPcmChan4thisNodeBSFAlloc,
	                    btsPiece.mbpsCapacity,
	                    addInfo.value
	            )
	            .from(btsPiece)
	            .leftJoin(bts).on(bts.id.eq(btsPiece.bts))
	            .leftJoin(addInfo).on(
	                    addInfo.elementId.eq(bts.id)
	                    .and(addInfo.versionId.eq(bts.versionId))
	                    .and(addInfo.attribute.equalsIgnoreCase("RBLT"))
	            )
	            .where(predicate)
	            .offset(pageable.getOffset())
	            .limit(pageable.getPageSize())
	            .fetch();

	    Map<String, BtsAggregatedDemandsDto> map = new LinkedHashMap<>();

	    for (Tuple t : tuples) {

	        String btsId = t.get(bts.id);
	        String objectId = t.get(bts.objectId);
	        String version = t.get(bts.versionId);

	        UserDemandsTrafficTypes trafficType = t.get(btsPiece.trafficType);
	        Long reqNbChan = t.get(btsPiece.reqNbPcmChan4thisNodeBSFAlloc);
	        Float mbpsCap = t.get(btsPiece.mbpsCapacity);

	        String rblt = t.get(addInfo.value);

	        BtsAggregatedDemandsDto dto = map.computeIfAbsent(
	                btsId,
	                id -> new BtsAggregatedDemandsDto(objectId, 0F, 0F, rblt, version)
	        );

	        float capacity = 0f;

	        if (trafficType == null || trafficType.toString().equals("BTS_TRAFFIC")) {
	            if (reqNbChan != null)
	                capacity = reqNbChan;
	        } else if (trafficType.toString().equals("REALTIME")) {
	            if (mbpsCap != null)
	                capacity = mbpsCap;
	        }

	        if (trafficType == null || trafficType.toString().equals("BTS_TRAFFIC")) {
	            dto.setE1Traffic(dto.getE1Traffic() + (capacity / TrafficUtils.tsTrafficForE1));
	        } else if (trafficType.toString().equals("REALTIME")) {
	            dto.setMbpsCapacity(dto.getMbpsCapacity() + capacity);
	        }
	    }

	    return new ArrayList<>(map.values());
	}

			
	protected void setupGrid() {
		addColumn(BtsAggregatedDemandsDto::getBtsId, "bts_id", getTranslation("ucmdb.view.bts.id"), QBts.bts.objectId);
		addColumn(BtsAggregatedDemandsDto::getE1Traffic, "e1_traffic_Key", getTranslation("ucmdb.view.e1.traffic"),
				 QBtsPiece.btsPiece.reqNbPcmChan4thisNodeBSFAlloc);
	addColumn(BtsAggregatedDemandsDto::getMbpsCapacity, "mbps_capacity_key", getTranslation("ucmdb.view.mbps.capacity"),
			QBtsPiece.btsPiece.mbpsCapacity);
		addColumn(BtsAggregatedDemandsDto::getRblt, "rblt_key", getTranslation("ucmdb.view.bts.rblt"),  QElementAdditionalInfo.elementAdditionalInfo.value);
		
		super.setupGrid();
	} 
	
	
	
		
		
	
	protected void addButtons() {
		Button importCsv = new Button("Import");
		//TODO
	addToolbarButton(importCsv);
	}
	@Override
	protected boolean canActivate() {
		return true;
	}
}



