package com.nettom.ace.ucmdb.domain.model.view.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvOspConnection is a Querydsl query type for InvOspConnection
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvOspConnection extends EntityPathBase<InvOspConnection> {

    private static final long serialVersionUID = 1849935689L;

    public static final QInvOspConnection invOspConnection = new QInvOspConnection("invOspConnection");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cable = createString("cable");

    public final StringPath cablePair = createString("cablePair");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath element1End = createString("element1End");

    public final StringPath element1Id = createString("element1Id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType> element1Type = createEnum("element1Type", com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType.class);

    public final StringPath element2End = createString("element2End");

    public final StringPath element2Id = createString("element2Id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType> element2Type = createEnum("element2Type", com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType.class);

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

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath node2Id = createString("node2Id");

    public final StringPath node2Name = createString("node2Name");

    public final StringPath node2ObjectId = createString("node2ObjectId");

    public final StringPath node2TypeCategory = createString("node2TypeCategory");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeObjectId = createString("nodeObjectId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType2 = createEnum("nodeType2", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath nodeTypeCategory = createString("nodeTypeCategory");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QInvOspConnection(String variable) {
        super(InvOspConnection.class, forVariable(variable));
    }

    public QInvOspConnection(Path<? extends InvOspConnection> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvOspConnection(PathMetadata metadata) {
        super(InvOspConnection.class, metadata);
    }

}

