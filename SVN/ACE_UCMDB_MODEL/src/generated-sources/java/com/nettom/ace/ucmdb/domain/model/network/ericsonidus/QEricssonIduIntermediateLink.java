package com.nettom.ace.ucmdb.domain.model.network.ericsonidus;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QEricssonIduIntermediateLink is a Querydsl query type for EricssonIduIntermediateLink
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEricssonIduIntermediateLink extends EntityPathBase<EricssonIduIntermediateLink> {

    private static final long serialVersionUID = -1765893322L;

    public static final QEricssonIduIntermediateLink ericssonIduIntermediateLink = new QEricssonIduIntermediateLink("ericssonIduIntermediateLink");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    public final StringPath etuSlot = createString("etuSlot");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath npuSlot = createString("npuSlot");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Integer> switchPort1 = createNumber("switchPort1", Integer.class);

    public final NumberPath<Integer> switchPort2 = createNumber("switchPort2", Integer.class);

    public final NumberPath<Integer> wanPort1 = createNumber("wanPort1", Integer.class);

    public final NumberPath<Integer> wanPort2 = createNumber("wanPort2", Integer.class);

    public QEricssonIduIntermediateLink(String variable) {
        super(EricssonIduIntermediateLink.class, forVariable(variable));
    }

    public QEricssonIduIntermediateLink(Path<? extends EricssonIduIntermediateLink> path) {
        super(path.getType(), path.getMetadata());
    }

    public QEricssonIduIntermediateLink(PathMetadata metadata) {
        super(EricssonIduIntermediateLink.class, metadata);
    }

}

