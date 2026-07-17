package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInventoryNeighbor is a Querydsl query type for InventoryNeighbor
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInventoryNeighbor extends EntityPathBase<InventoryNeighbor> {

    private static final long serialVersionUID = 539800551L;

    public static final QInventoryNeighbor inventoryNeighbor = new QInventoryNeighbor("inventoryNeighbor");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cellId = createString("cellId");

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

    public final StringPath neighborCellId = createString("neighborCellId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QInventoryNeighbor(String variable) {
        super(InventoryNeighbor.class, forVariable(variable));
    }

    public QInventoryNeighbor(Path<? extends InventoryNeighbor> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInventoryNeighbor(PathMetadata metadata) {
        super(InventoryNeighbor.class, metadata);
    }

}

