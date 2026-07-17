package com.nettom.ace.ucmdb.ui.views.demands;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.btsDemands.BtsDemandsDto;
import com.nettom.ace.ucmdb.domain.model.dto.btsDemands.MultiplexingRatioDto;
import com.nettom.ace.ucmdb.domain.model.dto.btsDemands.RouteHopsCheckDto;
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
@Route(value = AppRouteConstant.ROUTE_HOPS_CHECK_REPORT, layout = InventoryLayout.class)
public class RouteHopsCheckView extends GenericView<RouteHopsCheckDto> {

private static final long serialVersionUID = 1L;
	
	public RouteHopsCheckView() {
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
	public List<RouteHopsCheckDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {

	

	    return new ArrayList<RouteHopsCheckDto>();
	}
			
	protected void setupGrid() {
		addColumn(RouteHopsCheckDto::getRouteName, "route_name_key", getTranslation("ucmdb.view.routeView.routeName"), null);
		addColumn(RouteHopsCheckDto::getSourceNe, "source_ne_Key", getTranslation("ucmdb.view.routeView.sourceNe"),null);
	addColumn(RouteHopsCheckDto::getDestinationNe, "destination_ne_key", getTranslation("ucmdb.view.routeView.destinationNe"),null);
		addColumn(RouteHopsCheckDto::getSourceSiteName, "source_site_name_key", getTranslation("ucmdb.view.routeView.sourceSiteName"), null);
		addColumn(RouteHopsCheckDto::getTechno, "techno_key", getTranslation("ucmdb.view.routeView.techno"), null);
		addColumn(RouteHopsCheckDto::getRouteType, "route_type_key", getTranslation("ucmdb.view.routeView.routeType"), null);
		addColumn(RouteHopsCheckDto::getSiteLoop, "site_loop_key", getTranslation("ucmdb.view.routeView.siteLoop"),
				null);
			addColumn(RouteHopsCheckDto::getNeLoop, "ne_loop_key", getTranslation("ucmdb.view.routeView.neLoop"), null);
			addColumn(RouteHopsCheckDto::getSiteHops, "site_Hops_key", getTranslation("ucmdb.view.routeView.siteHops"), null);
			addColumn(RouteHopsCheckDto::getProtection, "protection_key", getTranslation("ucmdb.view.routeView.protection"), null);
		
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


