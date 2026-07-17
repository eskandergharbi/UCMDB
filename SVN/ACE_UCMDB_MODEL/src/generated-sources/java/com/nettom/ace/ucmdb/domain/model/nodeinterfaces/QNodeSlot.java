package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeSlot is a Querydsl query type for NodeSlot
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeSlot extends EntityPathBase<NodeSlot> {

    private static final long serialVersionUID = -1896879957L;

    public static final QNodeSlot nodeSlot = new QNodeSlot("nodeSlot");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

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

    public final StringPath nodeType = createString("nodeType");

    public final StringPath shelf = createString("shelf");

    public final StringPath shelfTypeSlot = createString("shelfTypeSlot");

    public final NumberPath<Integer> slotIndex = createNumber("slotIndex", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QNodeSlot(String variable) {
        super(NodeSlot.class, forVariable(variable));
    }

    public QNodeSlot(Path<? extends NodeSlot> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeSlot(PathMetadata metadata) {
        super(NodeSlot.class, metadata);
    }

}

