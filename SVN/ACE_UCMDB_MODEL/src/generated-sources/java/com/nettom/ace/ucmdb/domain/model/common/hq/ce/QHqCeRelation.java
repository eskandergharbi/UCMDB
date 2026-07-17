package com.nettom.ace.ucmdb.domain.model.common.hq.ce;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHqCeRelation is a Querydsl query type for HqCeRelation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHqCeRelation extends EntityPathBase<HqCeRelation> {

    private static final long serialVersionUID = -515206678L;

    public static final QHqCeRelation hqCeRelation = new QHqCeRelation("hqCeRelation");

    public final com.nettom.ace.ucmdb.domain.model.QMplsWoObject _super = new com.nettom.ace.ucmdb.domain.model.QMplsWoObject(this);

    public final StringPath ceCustomerId = createString("ceCustomerId");

    public final StringPath ceId = createString("ceId");

    public final StringPath ceName = createString("ceName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> ceType = createEnum("ceType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath ceWanIp = createString("ceWanIp");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath hqCustomerId = createString("hqCustomerId");

    public final StringPath hqId = createString("hqId");

    public final StringPath hqName = createString("hqName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> hqType = createEnum("hqType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath interfaceId = createString("interfaceId");

    public final StringPath interfaceKey = createString("interfaceKey");

    public final StringPath interfaceName = createString("interfaceName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType> neInterfaceType = createEnum("neInterfaceType", com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath probeId = createString("probeId");

    //inherited
    public final StringPath requestId = _super.requestId;

    //inherited
    public final StringPath submitter = _super.submitter;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    //inherited
    public final StringPath woStatusDescription = _super.woStatusDescription;

    public QHqCeRelation(String variable) {
        super(HqCeRelation.class, forVariable(variable));
    }

    public QHqCeRelation(Path<? extends HqCeRelation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHqCeRelation(PathMetadata metadata) {
        super(HqCeRelation.class, metadata);
    }

}

