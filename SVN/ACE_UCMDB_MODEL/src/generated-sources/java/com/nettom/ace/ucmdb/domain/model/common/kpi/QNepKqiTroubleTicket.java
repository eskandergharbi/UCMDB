package com.nettom.ace.ucmdb.domain.model.common.kpi;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNepKqiTroubleTicket is a Querydsl query type for NepKqiTroubleTicket
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNepKqiTroubleTicket extends EntityPathBase<NepKqiTroubleTicket> {

    private static final long serialVersionUID = -612815757L;

    public static final QNepKqiTroubleTicket nepKqiTroubleTicket = new QNepKqiTroubleTicket("nepKqiTroubleTicket");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath affectedCi = createString("affectedCi");

    public final StringPath affectedElementType = createString("affectedElementType");

    public final StringPath attachment = createString("attachment");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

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

    public final StringPath kqiTicketDetailsId = createString("kqiTicketDetailsId");

    public final StringPath lastCommunicatedDescription = createString("lastCommunicatedDescription");

    public final DateTimePath<java.time.LocalDateTime> lastUttUpdateDate = createDateTime("lastUttUpdateDate", java.time.LocalDateTime.class);

    public final NumberPath<Long> nepTicketId = createNumber("nepTicketId", Long.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath ticketId = createString("ticketId");

    public final StringPath uttPriority = createString("uttPriority");

    public final StringPath uttStatus = createString("uttStatus");

    public QNepKqiTroubleTicket(String variable) {
        super(NepKqiTroubleTicket.class, forVariable(variable));
    }

    public QNepKqiTroubleTicket(Path<? extends NepKqiTroubleTicket> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNepKqiTroubleTicket(PathMetadata metadata) {
        super(NepKqiTroubleTicket.class, metadata);
    }

}

