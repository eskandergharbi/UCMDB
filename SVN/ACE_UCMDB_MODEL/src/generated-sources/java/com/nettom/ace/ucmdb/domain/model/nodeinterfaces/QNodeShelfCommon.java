package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeShelfCommon is a Querydsl query type for NodeShelfCommon
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeShelfCommon extends EntityPathBase<NodeShelfCommon> {

    private static final long serialVersionUID = -1144503960L;

    public static final QNodeShelfCommon nodeShelfCommon = new QNodeShelfCommon("nodeShelfCommon");

    public final StringPath additionalInformation = createString("additionalInformation");

    public final StringPath description = createString("description");

    public final StringPath dimensionsAndWeight = createString("dimensionsAndWeight");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> issueNumber = createNumber("issueNumber", Integer.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final DateTimePath<java.time.LocalDateTime> manufacturingDate = createDateTime("manufacturingDate", java.time.LocalDateTime.class);

    public final StringPath model = createString("model");

    public final StringPath partNumber = createString("partNumber");

    public final StringPath powerConsumption = createString("powerConsumption");

    public final StringPath serialNumber = createString("serialNumber");

    public final NumberPath<Integer> shelfIndex = createNumber("shelfIndex", Integer.class);

    public final StringPath shelfType = createString("shelfType");

    public final NumberPath<Integer> startRu = createNumber("startRu", Integer.class);

    public final StringPath versionId = createString("versionId");

    public QNodeShelfCommon(String variable) {
        super(NodeShelfCommon.class, forVariable(variable));
    }

    public QNodeShelfCommon(Path<? extends NodeShelfCommon> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeShelfCommon(PathMetadata metadata) {
        super(NodeShelfCommon.class, metadata);
    }

}

