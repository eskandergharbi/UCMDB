package com.nettom.ace.ucmdb.domain.model.network.fourg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLteCell is a Querydsl query type for LteCell
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLteCell extends EntityPathBase<LteCell> {

    private static final long serialVersionUID = 1701062123L;

    public static final QLteCell lteCell = new QLteCell("lteCell");

    public final com.nettom.ace.ucmdb.domain.model.network.QCell _super = new com.nettom.ace.ucmdb.domain.model.network.QCell(this);

    public final EnumPath<LteCell.DuplexMode> cellDuplexingMode = createEnum("cellDuplexingMode", LteCell.DuplexMode.class);

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology> cellTechnology = _super.cellTechnology;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Long> downlinkEarfcn = createNumber("downlinkEarfcn", Long.class);

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    public final StringPath enodeb = createString("enodeb");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final NumberPath<Long> maxNb2GCells = _super.maxNb2GCells;

    //inherited
    public final NumberPath<Long> maxNb3GCells = _super.maxNb3GCells;

    //inherited
    public final NumberPath<Long> maxNb4GCells = _super.maxNb4GCells;

    //inherited
    public final NumberPath<Float> maxNeighborDist2G = _super.maxNeighborDist2G;

    //inherited
    public final NumberPath<Float> maxNeighborDist3G = _super.maxNeighborDist3G;

    //inherited
    public final NumberPath<Float> maxNeighborDist4G = _super.maxNeighborDist4G;

    public final StringPath mimoConfiguration = createString("mimoConfiguration");

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath objectId = _super.objectId;

    public final NumberPath<Integer> pcid = createNumber("pcid", Integer.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> provisionedDate = _super.provisionedDate;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath trackingArea = createString("trackingArea");

    public final NumberPath<Long> uplinkEarfcn = createNumber("uplinkEarfcn", Long.class);

    public QLteCell(String variable) {
        super(LteCell.class, forVariable(variable));
    }

    public QLteCell(Path<? extends LteCell> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLteCell(PathMetadata metadata) {
        super(LteCell.class, metadata);
    }

}

