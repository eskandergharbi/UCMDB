package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSpliceModule is a Querydsl query type for SpliceModule
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSpliceModule extends EntityPathBase<SpliceModule> {

    private static final long serialVersionUID = 703261935L;

    public static final QSpliceModule spliceModule = new QSpliceModule("spliceModule");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final NumberPath<Integer> nbOfSpliceEnclosures = createNumber("nbOfSpliceEnclosures", Integer.class);

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Integer> shelfIndex = createNumber("shelfIndex", Integer.class);

    public final StringPath siteId = createString("siteId");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QSpliceModule(String variable) {
        super(SpliceModule.class, forVariable(variable));
    }

    public QSpliceModule(Path<? extends SpliceModule> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSpliceModule(PathMetadata metadata) {
        super(SpliceModule.class, metadata);
    }

}

