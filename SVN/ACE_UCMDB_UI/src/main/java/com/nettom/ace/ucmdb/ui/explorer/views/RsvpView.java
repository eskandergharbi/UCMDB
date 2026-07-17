package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.dto.RsvpDto;
import com.nettom.ace.ucmdb.domain.model.dto.DeviceIpManagementDto;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRouter;
import com.nettom.ace.ucmdb.domain.model.rsvp.QRsvp;
import com.nettom.ace.ucmdb.domain.model.rsvp.QRsvpDestination;
import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.service.RsvpService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;



public class RsvpView extends GenericView<RsvpDto> {

    private static final long serialVersionUID = -7063969820649335034L;
    private QRsvp view = QRsvp.rsvp;

    private static final String NEW_RSVP = getTranslation("ucmdb.view.new.rsvp");

    public RsvpView(RsvpService rsvpService) {
    	super();
	    exportItem(UcmdbActionConst.EXPORT_RSVP);
    }

    @Override
    protected boolean canActivate() {
        return SecurityUtils.isAccessGranted(UcmdbActionConst.RSVP_SHOW_REPORT);
    }

    @Override
    protected List<Expression<?>> getExpression() {

    	QRsvp rsvp = QRsvp.rsvp;

        return Arrays.asList(
            rsvp.name,                         
            rsvp.router,                       
            rsvp.destination,                  
            rsvp.flowType.stringValue(),
            rsvp.flowLoad
        );
    }

    @Override
    public long count(Predicate... filters) {

        Predicate predicate = ExpressionUtils.allOf(filters);

        QRsvp rsvp = QRsvp.rsvp;
        QRouter router = QRouter.router;
        QRsvpDestination destination = QRsvpDestination.rsvpDestination;
        QRouter destRouter = new QRouter("destRouter");
        
        return UcmdbServiceProvider.getInstance()
                .getMdfPortService()
                .getJPAQueryFactory()
                .select(rsvp.count())  
                .from(rsvp)
                .innerJoin(router).on(router.id.eq(rsvp.router))
                .innerJoin(destination).on(destination.id.eq(rsvp.destination))
                .innerJoin(destRouter).on(destRouter.id.eq(destination.router))
                .where(predicate)
                .fetchOne();
    }


    @Override
    public List<RsvpDto> fetch(
            List<Expression<?>> projection,
            Pageable pageable,
            Predicate... filters) {

         Predicate predicate = ExpressionUtils.allOf(filters);
         
         QRsvp rsvp = QRsvp.rsvp;
         QRouter router = QRouter.router;
         QRsvpDestination destination = QRsvpDestination.rsvpDestination;
         QRouter destRouter = new QRouter("destRouter");
         
         return UcmdbServiceProvider.getInstance()
                 .getMdfPortService()
                 .getJPAQueryFactory()
             .select(Projections.constructor(
                 RsvpDto.class,
                 rsvp.objectId,
                 router.objectId,
                 destination.objectId,
                 destRouter.objectId,
                 rsvp.flowType.stringValue(),
                 rsvp.flowLoad
             ))
             .from(rsvp)
             .innerJoin(router).on(router.id.eq(rsvp.router))
             .innerJoin(destination).on(destination.id.eq(rsvp.destination))
             .innerJoin(destRouter).on(destRouter.id.eq(destination.router))
             .where(predicate)
             .offset(pageable.getOffset())
             .limit(pageable.getPageSize())
             .fetch();
    }
    
    

    @Override
    protected void setupGrid() {
    	addColumn(RsvpDto::getRsvpObjectId, "rsvpObjectId", getTranslation("ucmdb.conf.objectId"), QRsvp.rsvp.objectId);
    	addColumn(RsvpDto::getRouterObjectId, "routerObjectId", getTranslation("ucmdb.conf.rsvp.sourceNode.objectId"), QRouter.router.objectId);
    	addColumn(RsvpDto::getDestinationRouterObjectId, "destinationRouterObjectId", getTranslation("ucmdb.conf.rsvp.destinationNode.objectId"), new QRouter("destRouter").objectId);
    	addColumn(RsvpDto::getFlowType, "flowType", getTranslation("ucmdb.conf.rsvp.flowType"), QRsvp.rsvp.flowType);
    	addColumn(RsvpDto::getFlowLoad, "flowLoad", getTranslation("ucmdb.conf.rsvp.flowLoad"), QRsvp.rsvp.flowLoad);
        super.setupGrid();
    }
 
}
