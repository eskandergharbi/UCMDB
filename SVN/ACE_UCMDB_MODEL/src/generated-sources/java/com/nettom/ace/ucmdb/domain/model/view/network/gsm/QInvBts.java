package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvBts is a Querydsl query type for InvBts
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvBts extends EntityPathBase<InvBts> {

    private static final long serialVersionUID = 1797682591L;

    public static final QInvBts invBts = new QInvBts("invBts");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath dType = createString("dType");

    public final BooleanPath dynamicAbisSupported = createBoolean("dynamicAbisSupported");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Float> maxGprsDLTrput = createNumber("maxGprsDLTrput", Float.class);

    public final NumberPath<Float> maxGprsDLTrput4eachCell = createNumber("maxGprsDLTrput4eachCell", Float.class);

    public final NumberPath<Long> maxNbAssignedPdch4eachCellDownlink = createNumber("maxNbAssignedPdch4eachCellDownlink", Long.class);

    public final NumberPath<Long> maxNbAssignedPdchDownlink = createNumber("maxNbAssignedPdchDownlink", Long.class);

    public final NumberPath<Integer> maxNbAssignedPdchPerCellUplink = createNumber("maxNbAssignedPdchPerCellUplink", Integer.class);

    public final NumberPath<Integer> maxNbAssignedPdchUplink = createNumber("maxNbAssignedPdchUplink", Integer.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    public final NumberPath<Float> maxNbErlangs4eachCell = createNumber("maxNbErlangs4eachCell", Float.class);

    public final NumberPath<Long> maxNbOutgoingPorts = createNumber("maxNbOutgoingPorts", Long.class);

    public final NumberPath<Long> maxNbTrx = createNumber("maxNbTrx", Long.class);

    public final NumberPath<Long> maxNbTrx4eachCell = createNumber("maxNbTrx4eachCell", Long.class);

    public final NumberPath<Float> maxULThroughput = createNumber("maxULThroughput", Float.class);

    public final NumberPath<Float> maxULThroughput4eachCell = createNumber("maxULThroughput4eachCell", Float.class);

    public final StringPath name = createString("name");

    public final NumberPath<Integer> nbPcmChan4Bts = createNumber("nbPcmChan4Bts", Integer.class);

    public final NumberPath<Integer> nbPcmChanPerTrx = createNumber("nbPcmChanPerTrx", Integer.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath operatorId = createString("operatorId");

    public final StringPath operatorName = createString("operatorName");

    public final StringPath parentNodeId = createString("parentNodeId");

    public final StringPath parentNodeObjectId = createString("parentNodeObjectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath roleContainer = createString("roleContainer");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath statusName = createString("statusName");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvBts(String variable) {
        super(InvBts.class, forVariable(variable));
    }

    public QInvBts(Path<? extends InvBts> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvBts(PathMetadata metadata) {
        super(InvBts.class, metadata);
    }

}

