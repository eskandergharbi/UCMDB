package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOdf is a Querydsl query type for Odf
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOdf extends EntityPathBase<Odf> {

    private static final long serialVersionUID = -57090966L;

    public static final QOdf odf = new QOdf("odf");

    public final StringPath code = createString("code");

    public final StringPath code2 = createString("code2");

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath id = createString("id");

    public final NumberPath<Double> latitude = createNumber("latitude", Double.class);

    public final NumberPath<Double> longitude = createNumber("longitude", Double.class);

    public final NumberPath<Integer> maxPortCount = createNumber("maxPortCount", Integer.class);

    public final StringPath name = createString("name");

    public final StringPath newOdf = createString("newOdf");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType> parentType = createEnum("parentType", com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType.class);

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final DateTimePath<java.time.LocalDateTime> work = createDateTime("work", java.time.LocalDateTime.class);

    public final StringPath workArea = createString("workArea");

    public final StringPath workBy = createString("workBy");

    public final StringPath zoneId = createString("zoneId");

    public QOdf(String variable) {
        super(Odf.class, forVariable(variable));
    }

    public QOdf(Path<? extends Odf> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOdf(PathMetadata metadata) {
        super(Odf.class, metadata);
    }

}

