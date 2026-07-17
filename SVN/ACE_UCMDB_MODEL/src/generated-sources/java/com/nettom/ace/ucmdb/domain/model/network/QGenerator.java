package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGenerator is a Querydsl query type for Generator
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGenerator extends EntityPathBase<Generator> {

    private static final long serialVersionUID = 211139404L;

    public static final QGenerator generator = new QGenerator("generator");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> lastCheckUpdate = createDateTime("lastCheckUpdate", java.time.LocalDateTime.class);

    public final StringPath lastComment = createString("lastComment");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath site = createString("site");

    public final StringPath tag = createString("tag");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final StringPath warranty = createString("warranty");

    public QGenerator(String variable) {
        super(Generator.class, forVariable(variable));
    }

    public QGenerator(Path<? extends Generator> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGenerator(PathMetadata metadata) {
        super(Generator.class, metadata);
    }

}

