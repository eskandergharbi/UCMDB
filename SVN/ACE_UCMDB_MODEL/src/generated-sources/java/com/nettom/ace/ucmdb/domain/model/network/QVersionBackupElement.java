package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVersionBackupElement is a Querydsl query type for VersionBackupElement
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVersionBackupElement extends EntityPathBase<VersionBackupElement> {

    private static final long serialVersionUID = -188522807L;

    public static final QVersionBackupElement versionBackupElement = new QVersionBackupElement("versionBackupElement");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> elementType = createEnum("elementType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final BooleanPath folder = createBoolean("folder");

    public final StringPath id = createString("id");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final StringPath srcVersionId = createString("srcVersionId");

    public final StringPath versionBackupConfId = createString("versionBackupConfId");

    public QVersionBackupElement(String variable) {
        super(VersionBackupElement.class, forVariable(variable));
    }

    public QVersionBackupElement(Path<? extends VersionBackupElement> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVersionBackupElement(PathMetadata metadata) {
        super(VersionBackupElement.class, metadata);
    }

}

