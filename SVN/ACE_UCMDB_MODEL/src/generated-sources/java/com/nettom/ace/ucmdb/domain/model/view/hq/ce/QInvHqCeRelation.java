package com.nettom.ace.ucmdb.domain.model.view.hq.ce;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvHqCeRelation is a Querydsl query type for InvHqCeRelation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvHqCeRelation extends EntityPathBase<InvHqCeRelation> {

    private static final long serialVersionUID = 1243945359L;

    public static final QInvHqCeRelation invHqCeRelation = new QInvHqCeRelation("invHqCeRelation");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath ceCustomerId = createString("ceCustomerId");

    public final StringPath ceCustomerName = createString("ceCustomerName");

    public final StringPath ceCustomerNameId = createString("ceCustomerNameId");

    public final StringPath ceId = createString("ceId");

    public final StringPath ceLoopbackIp = createString("ceLoopbackIp");

    public final StringPath ceName = createString("ceName");

    public final StringPath ceNeId = createString("ceNeId");

    public final StringPath ceNeName = createString("ceNeName");

    public final StringPath ceNodeId = createString("ceNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> ceType = createEnum("ceType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath ceVendor = createString("ceVendor");

    public final StringPath ceWanIp = createString("ceWanIp");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath hqCustomerId = createString("hqCustomerId");

    public final StringPath hqCustomerName = createString("hqCustomerName");

    public final StringPath hqCustomerNameId = createString("hqCustomerNameId");

    public final StringPath hqId = createString("hqId");

    public final StringPath hqLoopbackIp = createString("hqLoopbackIp");

    public final StringPath hqName = createString("hqName");

    public final StringPath hqNeId = createString("hqNeId");

    public final StringPath hqNeName = createString("hqNeName");

    public final StringPath hqNodeId = createString("hqNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> hqType = createEnum("hqType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath hqVendor = createString("hqVendor");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath interfaceId = createString("interfaceId");

    public final StringPath interfaceKey = createString("interfaceKey");

    public final StringPath interfaceName = createString("interfaceName");

    public final StringPath monitored = createString("monitored");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType> neInterfaceType = createEnum("neInterfaceType", com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath probe_Id = createString("probe_Id");

    public final StringPath probeId = createString("probeId");

    public final StringPath probeName = createString("probeName");

    public final StringPath probeOwner = createString("probeOwner");

    public final StringPath requestId = createString("requestId");

    public final StringPath routerProbeName = createString("routerProbeName");

    public final StringPath statusName = createString("statusName");

    public final StringPath submitter = createString("submitter");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.WOStatus> wostatusdescription = createEnum("wostatusdescription", com.nettom.ace.ucmdb.domain.model.WOStatus.class);

    public QInvHqCeRelation(String variable) {
        super(InvHqCeRelation.class, forVariable(variable));
    }

    public QInvHqCeRelation(Path<? extends InvHqCeRelation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvHqCeRelation(PathMetadata metadata) {
        super(InvHqCeRelation.class, metadata);
    }

}

