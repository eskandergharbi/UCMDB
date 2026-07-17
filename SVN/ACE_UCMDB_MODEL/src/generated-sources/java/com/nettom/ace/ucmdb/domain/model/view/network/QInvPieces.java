package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvPieces is a Querydsl query type for InvPieces
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvPieces extends EntityPathBase<InvPieces> {

    private static final long serialVersionUID = 1632682740L;

    public static final QInvPieces invPieces = new QInvPieces("invPieces");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> prentType = createEnum("prentType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public QInvPieces(String variable) {
        super(InvPieces.class, forVariable(variable));
    }

    public QInvPieces(Path<? extends InvPieces> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvPieces(PathMetadata metadata) {
        super(InvPieces.class, metadata);
    }

}

