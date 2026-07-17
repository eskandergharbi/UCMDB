package com.nettom.ace.ucmdb.domain.model.network.service;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPsService is a Querydsl query type for PsService
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPsService extends EntityPathBase<PsService> {

    private static final long serialVersionUID = -1398895950L;

    public static final QPsService psService = new QPsService("psService");

    public final NumberPath<Float> alphaParameter = createNumber("alphaParameter", Float.class);

    public final BooleanPath availableWithEdge = createBoolean("availableWithEdge");

    public final BooleanPath availableWithGprs = createBoolean("availableWithGprs");

    public final BooleanPath availableWithGprsEdge = createBoolean("availableWithGprsEdge");

    public final NumberPath<Long> averageSize = createNumber("averageSize", Long.class);

    public final StringPath hsdpaSchedulerType = createString("hsdpaSchedulerType");

    public final StringPath id = createString("id");

    public final NumberPath<Long> maxSize = createNumber("maxSize", Long.class);

    public final NumberPath<Long> meanNbPacketCalls = createNumber("meanNbPacketCalls", Long.class);

    public final NumberPath<Float> meanPacketInterArrivalTime = createNumber("meanPacketInterArrivalTime", Float.class);

    public final NumberPath<Long> meanPacketsPerPacketCall = createNumber("meanPacketsPerPacketCall", Long.class);

    public final NumberPath<Float> meanReadTime = createNumber("meanReadTime", Float.class);

    public final NumberPath<Long> minSize = createNumber("minSize", Long.class);

    public final StringPath name = createString("name");

    public final StringPath packetInterArrivalDistribution = createString("packetInterArrivalDistribution");

    public final StringPath packetSizeDistributionType = createString("packetSizeDistributionType");

    public final NumberPath<Long> packetTimeout = createNumber("packetTimeout", Long.class);

    public final StringPath supported3GSystemTypes = createString("supported3GSystemTypes");

    public QPsService(String variable) {
        super(PsService.class, forVariable(variable));
    }

    public QPsService(Path<? extends PsService> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPsService(PathMetadata metadata) {
        super(PsService.class, metadata);
    }

}

