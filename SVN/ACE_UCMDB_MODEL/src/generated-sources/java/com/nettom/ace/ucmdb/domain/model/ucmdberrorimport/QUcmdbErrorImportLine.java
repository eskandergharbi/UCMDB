package com.nettom.ace.ucmdb.domain.model.ucmdberrorimport;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QUcmdbErrorImportLine is a Querydsl query type for UcmdbErrorImportLine
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUcmdbErrorImportLine extends EntityPathBase<UcmdbErrorImportLine> {

    private static final long serialVersionUID = -778412741L;

    public static final QUcmdbErrorImportLine ucmdbErrorImportLine = new QUcmdbErrorImportLine("ucmdbErrorImportLine");

    public final StringPath category = createString("category");

    public final StringPath id = createString("id");

    public final StringPath importId = createString("importId");

    public final StringPath message = createString("message");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final NumberPath<Integer> row = createNumber("row", Integer.class);

    public QUcmdbErrorImportLine(String variable) {
        super(UcmdbErrorImportLine.class, forVariable(variable));
    }

    public QUcmdbErrorImportLine(Path<? extends UcmdbErrorImportLine> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUcmdbErrorImportLine(PathMetadata metadata) {
        super(UcmdbErrorImportLine.class, metadata);
    }

}

