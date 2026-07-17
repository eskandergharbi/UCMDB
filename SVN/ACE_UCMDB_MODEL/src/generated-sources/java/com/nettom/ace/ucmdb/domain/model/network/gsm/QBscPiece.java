package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBscPiece is a Querydsl query type for BscPiece
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBscPiece extends EntityPathBase<BscPiece> {

    private static final long serialVersionUID = -278524144L;

    public static final QBscPiece bscPiece = new QBscPiece("bscPiece");

    public final NumberPath<Long> aterPsGbReqNbPcmChanBSFAlloc = createNumber("aterPsGbReqNbPcmChanBSFAlloc", Long.class);

    public final StringPath bsc = createString("bsc");

    public final StringPath id = createString("id");

    public final StringPath mfsPiece = createString("mfsPiece");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath protectedPieceId = createString("protectedPieceId");

    public final StringPath route = createString("route");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.BscTrafficType> trafficType = createEnum("trafficType", com.nettom.ace.ucmdb.domain.model.UserTypes.BscTrafficType.class);

    public QBscPiece(String variable) {
        super(BscPiece.class, forVariable(variable));
    }

    public QBscPiece(Path<? extends BscPiece> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBscPiece(PathMetadata metadata) {
        super(BscPiece.class, metadata);
    }

}

