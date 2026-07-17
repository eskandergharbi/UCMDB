package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOspfEntries is a Querydsl query type for OspfEntries
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOspfEntries extends EntityPathBase<OspfEntries> {

    private static final long serialVersionUID = -778189633L;

    public static final QOspfEntries ospfEntries = new QOspfEntries("ospfEntries");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath area = createString("area");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath genericMask = createString("genericMask");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath networkIp = createString("networkIp");

    public final StringPath ospfId = createString("ospfId");

    public final StringPath ospfInterfaceId = createString("ospfInterfaceId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QOspfEntries(String variable) {
        super(OspfEntries.class, forVariable(variable));
    }

    public QOspfEntries(Path<? extends OspfEntries> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOspfEntries(PathMetadata metadata) {
        super(OspfEntries.class, metadata);
    }

}

