package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvMss is a Querydsl query type for InvMss
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvMss extends EntityPathBase<InvMss> {

    private static final long serialVersionUID = 783904318L;

    public static final QInvMss invMss = new QInvMss("invMss");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final NumberPath<Integer> countryCode = createNumber("countryCode", Integer.class);

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final NumberPath<Integer> iPrefix = createNumber("iPrefix", Integer.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Integer> max2GCells = createNumber("max2GCells", Integer.class);

    public final NumberPath<Integer> max2GCells4EachLocarea = createNumber("max2GCells4EachLocarea", Integer.class);

    public final NumberPath<Double> max2GErlangs = createNumber("max2GErlangs", Double.class);

    public final NumberPath<Integer> max2GErlangs4EachLocarea = createNumber("max2GErlangs4EachLocarea", Integer.class);

    public final NumberPath<Integer> max2GSubscribers = createNumber("max2GSubscribers", Integer.class);

    public final NumberPath<Integer> max2GSubscribers4EachLocarea = createNumber("max2GSubscribers4EachLocarea", Integer.class);

    public final NumberPath<Integer> max3GCells = createNumber("max3GCells", Integer.class);

    public final NumberPath<Integer> max3GCells4EachLocarea = createNumber("max3GCells4EachLocarea", Integer.class);

    public final NumberPath<Double> max3GErlangs = createNumber("max3GErlangs", Double.class);

    public final NumberPath<Double> max3GErlangs4EachLocarea = createNumber("max3GErlangs4EachLocarea", Double.class);

    public final NumberPath<Integer> max3GSubscribers = createNumber("max3GSubscribers", Integer.class);

    public final NumberPath<Integer> max3GSubscribers4EachLocarea = createNumber("max3GSubscribers4EachLocarea", Integer.class);

    public final NumberPath<Integer> maxBcChSDcCh = createNumber("maxBcChSDcCh", Integer.class);

    public final NumberPath<Integer> maxBcChsDcch4EachLocarea = createNumber("maxBcChsDcch4EachLocarea", Integer.class);

    public final NumberPath<Integer> maxBscs = createNumber("maxBscs", Integer.class);

    public final NumberPath<Integer> maxe1PerBoard = createNumber("maxe1PerBoard", Integer.class);

    public final NumberPath<Float> maxerLangs = createNumber("maxerLangs", Float.class);

    public final NumberPath<Integer> maxInterfaceCards = createNumber("maxInterfaceCards", Integer.class);

    public final NumberPath<Integer> maxLinksInterfaceBoard = createNumber("maxLinksInterfaceBoard", Integer.class);

    public final NumberPath<Integer> maxLinksSignalingBoard = createNumber("maxLinksSignalingBoard", Integer.class);

    public final NumberPath<Integer> maxPagingCap = createNumber("maxPagingCap", Integer.class);

    public final NumberPath<Integer> maxRncs = createNumber("maxRncs", Integer.class);

    public final NumberPath<Integer> maxSignalingCards = createNumber("maxSignalingCards", Integer.class);

    public final NumberPath<Integer> maxSignalLinksPerBoard = createNumber("maxSignalLinksPerBoard", Integer.class);

    public final NumberPath<Integer> maxsTmperBoard = createNumber("maxsTmperBoard", Integer.class);

    public final NumberPath<Integer> maxSubscribers = createNumber("maxSubscribers", Integer.class);

    public final NumberPath<Integer> maxTrxs = createNumber("maxTrxs", Integer.class);

    public final NumberPath<Integer> maxTrxs4EachLocarea = createNumber("maxTrxs4EachLocarea", Integer.class);

    public final NumberPath<Integer> mssBhCa = createNumber("mssBhCa", Integer.class);

    public final StringPath mssRange = createString("mssRange");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final NumberPath<Integer> networkCode = createNumber("networkCode", Integer.class);

    public final NumberPath<Integer> nPrefix = createNumber("nPrefix", Integer.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath softwareVersion = createString("softwareVersion");

    public final NumberPath<Integer> subscribers = createNumber("subscribers", Integer.class);

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvMss(String variable) {
        super(InvMss.class, forVariable(variable));
    }

    public QInvMss(Path<? extends InvMss> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvMss(PathMetadata metadata) {
        super(InvMss.class, metadata);
    }

}

