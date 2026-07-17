package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSRanController is a Querydsl query type for SRanController
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSRanController extends EntityPathBase<SRanController> {

    private static final long serialVersionUID = 431690918L;

    public static final QSRanController sRanController = new QSRanController("sRanController");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QSRanController(String variable) {
        super(SRanController.class, forVariable(variable));
    }

    public QSRanController(Path<? extends SRanController> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSRanController(PathMetadata metadata) {
        super(SRanController.class, metadata);
    }

}

