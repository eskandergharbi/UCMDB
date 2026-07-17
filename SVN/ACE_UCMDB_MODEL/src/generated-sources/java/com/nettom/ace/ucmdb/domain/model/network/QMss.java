package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMss is a Querydsl query type for Mss
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMss extends EntityPathBase<Mss> {

    private static final long serialVersionUID = -57092410L;

    public static final QMss mss = new QMss("mss");

    public final NumberPath<Integer> countryCode = createNumber("countryCode", Integer.class);

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> IPrefix = createNumber("IPrefix", Integer.class);

    public final NumberPath<Integer> max2GCells = createNumber("max2GCells", Integer.class);

    public final NumberPath<Integer> max2GCells4EachLocArea = createNumber("max2GCells4EachLocArea", Integer.class);

    public final NumberPath<Double> max2GErlangs = createNumber("max2GErlangs", Double.class);

    public final NumberPath<Integer> max2GErlangs4EachLocArea = createNumber("max2GErlangs4EachLocArea", Integer.class);

    public final NumberPath<Integer> max2GSubscribers = createNumber("max2GSubscribers", Integer.class);

    public final NumberPath<Integer> max2GSubscribers4EachLocArea = createNumber("max2GSubscribers4EachLocArea", Integer.class);

    public final NumberPath<Integer> max3GCells = createNumber("max3GCells", Integer.class);

    public final NumberPath<Integer> max3GCells4EachLocArea = createNumber("max3GCells4EachLocArea", Integer.class);

    public final NumberPath<Double> max3GErlangs = createNumber("max3GErlangs", Double.class);

    public final NumberPath<Double> max3GErlangs4EachLocArea = createNumber("max3GErlangs4EachLocArea", Double.class);

    public final NumberPath<Integer> max3GSubscribers = createNumber("max3GSubscribers", Integer.class);

    public final NumberPath<Integer> max3GSubscribers4EachLocArea = createNumber("max3GSubscribers4EachLocArea", Integer.class);

    public final NumberPath<Integer> maxBcchSdcch = createNumber("maxBcchSdcch", Integer.class);

    public final NumberPath<Integer> maxBcchSdcch4EachLocArea = createNumber("maxBcchSdcch4EachLocArea", Integer.class);

    public final NumberPath<Integer> maxBscs = createNumber("maxBscs", Integer.class);

    public final NumberPath<Integer> maxE1PerBoard = createNumber("maxE1PerBoard", Integer.class);

    public final NumberPath<Float> maxErlangs = createNumber("maxErlangs", Float.class);

    public final NumberPath<Integer> maxInterfaceCards = createNumber("maxInterfaceCards", Integer.class);

    public final NumberPath<Integer> maxLinksInterfaceBoard = createNumber("maxLinksInterfaceBoard", Integer.class);

    public final NumberPath<Integer> maxLinksSignalingBoard = createNumber("maxLinksSignalingBoard", Integer.class);

    public final NumberPath<Integer> maxPagingCap = createNumber("maxPagingCap", Integer.class);

    public final NumberPath<Integer> maxRncs = createNumber("maxRncs", Integer.class);

    public final NumberPath<Integer> maxSignalingCards = createNumber("maxSignalingCards", Integer.class);

    public final NumberPath<Integer> maxSignalLinksPerBoard = createNumber("maxSignalLinksPerBoard", Integer.class);

    public final NumberPath<Integer> maxStmPerBoard = createNumber("maxStmPerBoard", Integer.class);

    public final NumberPath<Integer> maxSubscribers = createNumber("maxSubscribers", Integer.class);

    public final NumberPath<Integer> maxTrxs = createNumber("maxTrxs", Integer.class);

    public final NumberPath<Integer> maxTrxs4EachLocArea = createNumber("maxTrxs4EachLocArea", Integer.class);

    public final NumberPath<Integer> mssBhca = createNumber("mssBhca", Integer.class);

    public final StringPath mssRange = createString("mssRange");

    public final StringPath name = createString("name");

    public final NumberPath<Integer> networkCode = createNumber("networkCode", Integer.class);

    public final NumberPath<Integer> NPrefix = createNumber("NPrefix", Integer.class);

    public final StringPath objectId = createString("objectId");

    public final BooleanPath poolMss = createBoolean("poolMss");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath softwareVersion = createString("softwareVersion");

    public final NumberPath<Integer> subscribers = createNumber("subscribers", Integer.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QMss(String variable) {
        super(Mss.class, forVariable(variable));
    }

    public QMss(Path<? extends Mss> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMss(PathMetadata metadata) {
        super(Mss.class, metadata);
    }

}

