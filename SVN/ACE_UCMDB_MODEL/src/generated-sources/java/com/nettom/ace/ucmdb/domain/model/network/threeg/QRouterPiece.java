package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRouterPiece is a Querydsl query type for RouterPiece
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRouterPiece extends EntityPathBase<RouterPiece> {

    private static final long serialVersionUID = 1092660391L;

    public static final QRouterPiece routerPiece = new QRouterPiece("routerPiece");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath router = createString("router");

    public QRouterPiece(String variable) {
        super(RouterPiece.class, forVariable(variable));
    }

    public QRouterPiece(Path<? extends RouterPiece> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRouterPiece(PathMetadata metadata) {
        super(RouterPiece.class, metadata);
    }

}

