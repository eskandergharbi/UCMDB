package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCommandInstance is a Querydsl query type for CommandInstance
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCommandInstance extends EntityPathBase<CommandInstance> {

    private static final long serialVersionUID = -1748682662L;

    public static final QCommandInstance commandInstance = new QCommandInstance("commandInstance");

    public final StringPath command = createString("command");

    public final NumberPath<Integer> endLine = createNumber("endLine", Integer.class);

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> insertDate = createDateTime("insertDate", java.util.Date.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final StringPath path = createString("path");

    public final StringPath qosConfigurationItem = createString("qosConfigurationItem");

    public final NumberPath<Integer> startLine = createNumber("startLine", Integer.class);

    public final DateTimePath<java.util.Date> updateDate = createDateTime("updateDate", java.util.Date.class);

    public final StringPath updatedBy = createString("updatedBy");

    public QCommandInstance(String variable) {
        super(CommandInstance.class, forVariable(variable));
    }

    public QCommandInstance(Path<? extends CommandInstance> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCommandInstance(PathMetadata metadata) {
        super(CommandInstance.class, metadata);
    }

}

