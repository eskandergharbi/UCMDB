package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBtsPiece is a Querydsl query type for BtsPiece
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBtsPiece extends EntityPathBase<BtsPiece> {

    private static final long serialVersionUID = 1067045953L;

    public static final QBtsPiece btsPiece = new QBtsPiece("btsPiece");

    public final NumberPath<Float> actualDemandsMbps = createNumber("actualDemandsMbps", Float.class);

    public final StringPath bscPiece = createString("bscPiece");

    public final StringPath bscPortId = createString("bscPortId");

    public final StringPath bts = createString("bts");

    public final StringPath endNodeIP = createString("endNodeIP");

    public final StringPath id = createString("id");

    public final NumberPath<Float> mbpsCapacity = createNumber("mbpsCapacity", Float.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath protectedPieceId = createString("protectedPieceId");

    public final NumberPath<Long> reqNbPcmChan4thisNodeBSFAlloc = createNumber("reqNbPcmChan4thisNodeBSFAlloc", Long.class);

    public final StringPath route = createString("route");

    public final StringPath startNodeIP = createString("startNodeIP");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes> trafficType = createEnum("trafficType", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes.class);

    public final NumberPath<Integer> vlan = createNumber("vlan", Integer.class);

    public QBtsPiece(String variable) {
        super(BtsPiece.class, forVariable(variable));
    }

    public QBtsPiece(Path<? extends BtsPiece> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBtsPiece(PathMetadata metadata) {
        super(BtsPiece.class, metadata);
    }

}

