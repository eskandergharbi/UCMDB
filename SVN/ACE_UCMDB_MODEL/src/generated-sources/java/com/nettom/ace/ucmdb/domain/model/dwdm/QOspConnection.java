package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOspConnection is a Querydsl query type for OspConnection
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOspConnection extends EntityPathBase<OspConnection> {

    private static final long serialVersionUID = 1401248671L;

    public static final QOspConnection ospConnection = new QOspConnection("ospConnection");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cable = createString("cable");

    public final StringPath cablePair = createString("cablePair");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath element1End = createString("element1End");

    public final StringPath element1Id = createString("element1Id");

    public final EnumPath<OspConnectionElement.OspConnectionNodeType> element1Type = createEnum("element1Type", OspConnectionElement.OspConnectionNodeType.class);

    public final StringPath element2End = createString("element2End");

    public final StringPath element2Id = createString("element2Id");

    public final EnumPath<OspConnectionElement.OspConnectionNodeType> element2Type = createEnum("element2Type", OspConnectionElement.OspConnectionNodeType.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath info = createString("info");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath node2Id = createString("node2Id");

    public final StringPath nodeId = createString("nodeId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QOspConnection(String variable) {
        super(OspConnection.class, forVariable(variable));
    }

    public QOspConnection(Path<? extends OspConnection> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOspConnection(PathMetadata metadata) {
        super(OspConnection.class, metadata);
    }

}

