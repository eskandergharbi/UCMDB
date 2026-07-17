package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCabinetTypeSpace is a Querydsl query type for CabinetTypeSpace
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCabinetTypeSpace extends EntityPathBase<CabinetTypeSpace> {

    private static final long serialVersionUID = 348784976L;

    public static final QCabinetTypeSpace cabinetTypeSpace = new QCabinetTypeSpace("cabinetTypeSpace");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cabinetTypeId = createString("cabinetTypeId");

    public final StringPath caption = createString("caption");

    public final StringPath catalogId = createString("catalogId");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final NumberPath<Integer> fromRu = createNumber("fromRu", Integer.class);

    public final NumberPath<Float> heightPercentage = createNumber("heightPercentage", Float.class);

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Integer> toRu = createNumber("toRu", Integer.class);

    public final NumberPath<Float> widthPercentage = createNumber("widthPercentage", Float.class);

    public final NumberPath<Float> XPercentage = createNumber("XPercentage", Float.class);

    public final NumberPath<Float> YPercentage = createNumber("YPercentage", Float.class);

    public QCabinetTypeSpace(String variable) {
        super(CabinetTypeSpace.class, forVariable(variable));
    }

    public QCabinetTypeSpace(Path<? extends CabinetTypeSpace> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCabinetTypeSpace(PathMetadata metadata) {
        super(CabinetTypeSpace.class, metadata);
    }

}

