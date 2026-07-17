package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCell is a Querydsl query type for Cell
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCell extends EntityPathBase<Cell> {

    private static final long serialVersionUID = -1770176183L;

    public static final QCell cell = new QCell("cell");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology> cellTechnology = createEnum("cellTechnology", com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath elementNodeId = createString("elementNodeId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final NumberPath<Long> maxNb2GCells = createNumber("maxNb2GCells", Long.class);

    public final NumberPath<Long> maxNb3GCells = createNumber("maxNb3GCells", Long.class);

    public final NumberPath<Long> maxNb4GCells = createNumber("maxNb4GCells", Long.class);

    public final NumberPath<Float> maxNeighborDist2G = createNumber("maxNeighborDist2G", Float.class);

    public final NumberPath<Float> maxNeighborDist3G = createNumber("maxNeighborDist3G", Float.class);

    public final NumberPath<Float> maxNeighborDist4G = createNumber("maxNeighborDist4G", Float.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QCell(String variable) {
        super(Cell.class, forVariable(variable));
    }

    public QCell(Path<? extends Cell> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCell(PathMetadata metadata) {
        super(Cell.class, metadata);
    }

}

