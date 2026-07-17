package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMfsPiece is a Querydsl query type for MfsPiece
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMfsPiece extends EntityPathBase<MfsPiece> {

    private static final long serialVersionUID = -777026488L;

    public static final QMfsPiece mfsPiece = new QMfsPiece("mfsPiece");

    public final NumberPath<Long> gbReqNbPcmChanBeforeSFAlloc = createNumber("gbReqNbPcmChanBeforeSFAlloc", Long.class);

    public final StringPath id = createString("id");

    public final StringPath mfs = createString("mfs");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath protectedPieceId = createString("protectedPieceId");

    public final StringPath route = createString("route");

    public final StringPath sgsn = createString("sgsn");

    public QMfsPiece(String variable) {
        super(MfsPiece.class, forVariable(variable));
    }

    public QMfsPiece(Path<? extends MfsPiece> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMfsPiece(PathMetadata metadata) {
        super(MfsPiece.class, metadata);
    }

}

