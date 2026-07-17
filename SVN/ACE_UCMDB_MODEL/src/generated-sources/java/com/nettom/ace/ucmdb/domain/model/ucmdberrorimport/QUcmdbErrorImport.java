package com.nettom.ace.ucmdb.domain.model.ucmdberrorimport;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QUcmdbErrorImport is a Querydsl query type for UcmdbErrorImport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUcmdbErrorImport extends EntityPathBase<UcmdbErrorImport> {

    private static final long serialVersionUID = 1448535207L;

    public static final QUcmdbErrorImport ucmdbErrorImport = new QUcmdbErrorImport("ucmdbErrorImport");

    public final StringPath fileName = createString("fileName");

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.enums.Process> process = createEnum("process", com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.enums.Process.class);

    public final DateTimePath<java.time.LocalDateTime> startDate = createDateTime("startDate", java.time.LocalDateTime.class);

    public final StringPath user = createString("user");

    public QUcmdbErrorImport(String variable) {
        super(UcmdbErrorImport.class, forVariable(variable));
    }

    public QUcmdbErrorImport(Path<? extends UcmdbErrorImport> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUcmdbErrorImport(PathMetadata metadata) {
        super(UcmdbErrorImport.class, metadata);
    }

}

