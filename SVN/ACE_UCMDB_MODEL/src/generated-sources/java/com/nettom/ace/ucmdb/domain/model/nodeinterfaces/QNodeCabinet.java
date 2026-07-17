package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeCabinet is a Querydsl query type for NodeCabinet
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeCabinet extends EntityPathBase<NodeCabinet> {

    private static final long serialVersionUID = 1586579595L;

    public static final QNodeCabinet nodeCabinet = new QNodeCabinet("nodeCabinet");

    public final StringPath additionalInformation = createString("additionalInformation");

    public final NumberPath<Integer> cabinetIndex = createNumber("cabinetIndex", Integer.class);

    public final StringPath cabinetType = createString("cabinetType");

    public final StringPath description = createString("description");

    public final StringPath dimensionsAndWeight = createString("dimensionsAndWeight");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> issueNumber = createNumber("issueNumber", Integer.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final DateTimePath<java.time.LocalDateTime> manufacturingDate = createDateTime("manufacturingDate", java.time.LocalDateTime.class);

    public final StringPath model = createString("model");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath partNumber = createString("partNumber");

    public final StringPath powerConsumption = createString("powerConsumption");

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath versionId = createString("versionId");

    public QNodeCabinet(String variable) {
        super(NodeCabinet.class, forVariable(variable));
    }

    public QNodeCabinet(Path<? extends NodeCabinet> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeCabinet(PathMetadata metadata) {
        super(NodeCabinet.class, metadata);
    }

}

