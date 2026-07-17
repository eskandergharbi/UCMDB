package com.nettom.ace.ucmdb.domain.model.network.service;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPsServiceForCell is a Querydsl query type for PsServiceForCell
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPsServiceForCell extends EntityPathBase<PsServiceForCell> {

    private static final long serialVersionUID = 1562902201L;

    public static final QPsServiceForCell psServiceForCell = new QPsServiceForCell("psServiceForCell");

    public final StringPath gsmCell = createString("gsmCell");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath service4Version = createString("service4Version");

    public final StringPath threeGCell = createString("threeGCell");

    public final NumberPath<Float> trafficBpsAverage = createNumber("trafficBpsAverage", Float.class);

    public final NumberPath<Float> unscaledTraffic = createNumber("unscaledTraffic", Float.class);

    public QPsServiceForCell(String variable) {
        super(PsServiceForCell.class, forVariable(variable));
    }

    public QPsServiceForCell(Path<? extends PsServiceForCell> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPsServiceForCell(PathMetadata metadata) {
        super(PsServiceForCell.class, metadata);
    }

}

