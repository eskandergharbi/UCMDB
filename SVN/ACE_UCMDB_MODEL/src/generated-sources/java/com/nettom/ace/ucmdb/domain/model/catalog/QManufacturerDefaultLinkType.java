package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QManufacturerDefaultLinkType is a Querydsl query type for ManufacturerDefaultLinkType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QManufacturerDefaultLinkType extends EntityPathBase<ManufacturerDefaultLinkType> {

    private static final long serialVersionUID = 2087551816L;

    public static final QManufacturerDefaultLinkType manufacturerDefaultLinkType = new QManufacturerDefaultLinkType("manufacturerDefaultLinkType");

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

    public final StringPath manufacturer = createString("manufacturer");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath transmissionLinkType = createString("transmissionLinkType");

    public QManufacturerDefaultLinkType(String variable) {
        super(ManufacturerDefaultLinkType.class, forVariable(variable));
    }

    public QManufacturerDefaultLinkType(Path<? extends ManufacturerDefaultLinkType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QManufacturerDefaultLinkType(PathMetadata metadata) {
        super(ManufacturerDefaultLinkType.class, metadata);
    }

}

