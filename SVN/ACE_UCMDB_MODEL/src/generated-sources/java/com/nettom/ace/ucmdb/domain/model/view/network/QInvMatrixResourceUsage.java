package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvMatrixResourceUsage is a Querydsl query type for InvMatrixResourceUsage
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvMatrixResourceUsage extends EntityPathBase<InvMatrixResourceUsage> {

    private static final long serialVersionUID = 956850339L;

    public static final QInvMatrixResourceUsage invMatrixResourceUsage = new QInvMatrixResourceUsage("invMatrixResourceUsage");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath versionId = createString("versionId");

    public QInvMatrixResourceUsage(String variable) {
        super(InvMatrixResourceUsage.class, forVariable(variable));
    }

    public QInvMatrixResourceUsage(Path<? extends InvMatrixResourceUsage> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvMatrixResourceUsage(PathMetadata metadata) {
        super(InvMatrixResourceUsage.class, metadata);
    }

}

