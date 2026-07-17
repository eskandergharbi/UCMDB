package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSmartExtension is a Querydsl query type for SmartExtension
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSmartExtension extends EntityPathBase<SmartExtension> {

    private static final long serialVersionUID = -1547936867L;

    public static final QSmartExtension smartExtension = new QSmartExtension("smartExtension");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QSmartExtension(String variable) {
        super(SmartExtension.class, forVariable(variable));
    }

    public QSmartExtension(Path<? extends SmartExtension> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSmartExtension(PathMetadata metadata) {
        super(SmartExtension.class, metadata);
    }

}

