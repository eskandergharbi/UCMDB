package com.nettom.ace.ucmdb.domain.model.catalog.association.customitemcode;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNepCatalogClassification is a Querydsl query type for NepCatalogClassification
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNepCatalogClassification extends EntityPathBase<NepCatalogClassification> {

    private static final long serialVersionUID = 384921882L;

    public static final QNepCatalogClassification nepCatalogClassification = new QNepCatalogClassification("nepCatalogClassification");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final NumberPath<Integer> categoryId = createNumber("categoryId", Integer.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath defaultCatalogName = createString("defaultCatalogName");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nepNodeType = createEnum("nepNodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath nepTypeCategory = createString("nepTypeCategory");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QNepCatalogClassification(String variable) {
        super(NepCatalogClassification.class, forVariable(variable));
    }

    public QNepCatalogClassification(Path<? extends NepCatalogClassification> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNepCatalogClassification(PathMetadata metadata) {
        super(NepCatalogClassification.class, metadata);
    }

}

