package com.nettom.ace.ucmdb.domain.model.neighboring;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNeighborRecord is a Querydsl query type for NeighborRecord
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNeighborRecord extends EntityPathBase<NeighborRecord> {

    private static final long serialVersionUID = -1655331896L;

    public static final QNeighborRecord neighborRecord = new QNeighborRecord("neighborRecord");

    public final StringPath description = createString("description");

    public final StringPath farNode = createString("farNode");

    public final StringPath farPortCaption = createString("farPortCaption");

    public final StringPath farPortIP = createString("farPortIP");

    public final StringPath holdTime = createString("holdTime");

    public final StringPath id = createString("id");

    public final StringPath linkCost = createString("linkCost");

    public final StringPath localPortCaption = createString("localPortCaption");

    public final StringPath localPortIP = createString("localPortIP");

    public final EnumPath<NeighborRecord.NeighboringStatus> neighboringStatus = createEnum("neighboringStatus", NeighborRecord.NeighboringStatus.class);

    public final StringPath node = createString("node");

    public final StringPath versionId = createString("versionId");

    public QNeighborRecord(String variable) {
        super(NeighborRecord.class, forVariable(variable));
    }

    public QNeighborRecord(Path<? extends NeighborRecord> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNeighborRecord(PathMetadata metadata) {
        super(NeighborRecord.class, metadata);
    }

}

