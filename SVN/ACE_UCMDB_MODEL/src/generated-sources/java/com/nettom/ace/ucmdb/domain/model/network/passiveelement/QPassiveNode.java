package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPassiveNode is a Querydsl query type for PassiveNode
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPassiveNode extends EntityPathBase<PassiveNode> {

    private static final long serialVersionUID = -90994761L;

    public static final QPassiveNode passiveNode = new QPassiveNode("passiveNode");

    public final QAbstractPassiveElement _super = new QAbstractPassiveElement(this);

    public final StringPath catalog = createString("catalog");

    //inherited
    public final StringPath category = _super.category;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath passiveElementStatus = createString("passiveElementStatus");

    public final StringPath site = createString("site");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QPassiveNode(String variable) {
        super(PassiveNode.class, forVariable(variable));
    }

    public QPassiveNode(Path<? extends PassiveNode> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPassiveNode(PathMetadata metadata) {
        super(PassiveNode.class, metadata);
    }

}

