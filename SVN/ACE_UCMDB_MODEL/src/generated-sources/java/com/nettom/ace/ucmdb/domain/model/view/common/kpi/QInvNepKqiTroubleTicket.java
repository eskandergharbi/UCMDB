package com.nettom.ace.ucmdb.domain.model.view.common.kpi;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvNepKqiTroubleTicket is a Querydsl query type for InvNepKqiTroubleTicket
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvNepKqiTroubleTicket extends EntityPathBase<InvNepKqiTroubleTicket> {

    private static final long serialVersionUID = -2141443917L;

    public static final QInvNepKqiTroubleTicket invNepKqiTroubleTicket = new QInvNepKqiTroubleTicket("invNepKqiTroubleTicket");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath affectedCi = createString("affectedCi");

    public final StringPath affectedElementType = createString("affectedElementType");

    public final StringPath assignmentTeam = createString("assignmentTeam");

    public final StringPath attachment = createString("attachment");

    public final StringPath buisnessRuleDescription = createString("buisnessRuleDescription");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    public final StringPath domain = createString("domain");

    public final NumberPath<Integer> elementCount = createNumber("elementCount", Integer.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath failedAcknowledgeStatus = createString("failedAcknowledgeStatus");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final BooleanPath isAcknowledged = createBoolean("isAcknowledged");

    public final StringPath kqiLevel = createString("kqiLevel");

    public final StringPath kqiTicketDetailsId = createString("kqiTicketDetailsId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.kpi.NepKqiType> kqiType = createEnum("kqiType", com.nettom.ace.ucmdb.domain.model.common.kpi.NepKqiType.class);

    public final StringPath lastCommunicatedDescription = createString("lastCommunicatedDescription");

    public final DateTimePath<java.time.LocalDateTime> lastUttUpdateDate = createDateTime("lastUttUpdateDate", java.time.LocalDateTime.class);

    public final StringPath name = createString("name");

    public final DateTimePath<java.time.LocalDateTime> nepKQIChangedate = createDateTime("nepKQIChangedate", java.time.LocalDateTime.class);

    public final StringPath nepKQIChangedby = createString("nepKQIChangedby");

    public final StringPath nepKQIInsertBy = createString("nepKQIInsertBy");

    public final DateTimePath<java.time.LocalDateTime> nepKQIInsertdate = createDateTime("nepKQIInsertdate", java.time.LocalDateTime.class);

    public final NumberPath<Long> nepTicketId = createNumber("nepTicketId", Long.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final BooleanPath openTicket = createBoolean("openTicket");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.kpi.OperationalStatus> planningOperational = createEnum("planningOperational", com.nettom.ace.ucmdb.domain.model.common.kpi.OperationalStatus.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath ticketId = createString("ticketId");

    public final StringPath uttPriority = createString("uttPriority");

    public final StringPath uttStatus = createString("uttStatus");

    public QInvNepKqiTroubleTicket(String variable) {
        super(InvNepKqiTroubleTicket.class, forVariable(variable));
    }

    public QInvNepKqiTroubleTicket(Path<? extends InvNepKqiTroubleTicket> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvNepKqiTroubleTicket(PathMetadata metadata) {
        super(InvNepKqiTroubleTicket.class, metadata);
    }

}

