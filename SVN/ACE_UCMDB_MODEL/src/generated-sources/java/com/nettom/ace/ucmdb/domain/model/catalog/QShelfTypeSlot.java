package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QShelfTypeSlot is a Querydsl query type for ShelfTypeSlot
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QShelfTypeSlot extends EntityPathBase<ShelfTypeSlot> {

    private static final long serialVersionUID = -2065972410L;

    public static final QShelfTypeSlot shelfTypeSlot = new QShelfTypeSlot("shelfTypeSlot");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath catalogId = createString("catalogId");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final NumberPath<Float> heightPercentage = createNumber("heightPercentage", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Integer> indexOnSlot = createNumber("indexOnSlot", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> rearShelf = createNumber("rearShelf", Integer.class);

    public final StringPath shelfTypeId = createString("shelfTypeId");

    public final NumberPath<Integer> slot = createNumber("slot", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Float> widthPercentage = createNumber("widthPercentage", Float.class);

    public final NumberPath<Float> XPercentage = createNumber("XPercentage", Float.class);

    public final NumberPath<Float> YPercentage = createNumber("YPercentage", Float.class);

    public QShelfTypeSlot(String variable) {
        super(ShelfTypeSlot.class, forVariable(variable));
    }

    public QShelfTypeSlot(Path<? extends ShelfTypeSlot> path) {
        super(path.getType(), path.getMetadata());
    }

    public QShelfTypeSlot(PathMetadata metadata) {
        super(ShelfTypeSlot.class, metadata);
    }

}

