package com.nettom.ace.ucmdb.domain.model.network.ericsonidus;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QEricssonIduLogicalSiteParam is a Querydsl query type for EricssonIduLogicalSiteParam
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEricssonIduLogicalSiteParam extends EntityPathBase<EricssonIduLogicalSiteParam> {

    private static final long serialVersionUID = 281908768L;

    public static final QEricssonIduLogicalSiteParam ericssonIduLogicalSiteParam = new QEricssonIduLogicalSiteParam("ericssonIduLogicalSiteParam");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath lanBoard = createString("lanBoard");

    public final StringPath lanPort = createString("lanPort");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Integer> switchPort1 = createNumber("switchPort1", Integer.class);

    public final NumberPath<Integer> switchPort2 = createNumber("switchPort2", Integer.class);

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Integer> wanPort = createNumber("wanPort", Integer.class);

    public final StringPath wanSlot = createString("wanSlot");

    public QEricssonIduLogicalSiteParam(String variable) {
        super(EricssonIduLogicalSiteParam.class, forVariable(variable));
    }

    public QEricssonIduLogicalSiteParam(Path<? extends EricssonIduLogicalSiteParam> path) {
        super(path.getType(), path.getMetadata());
    }

    public QEricssonIduLogicalSiteParam(PathMetadata metadata) {
        super(EricssonIduLogicalSiteParam.class, metadata);
    }

}

