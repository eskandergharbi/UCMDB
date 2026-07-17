package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvNeighbordRecord is a Querydsl query type for InvNeighbordRecord
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvNeighbordRecord extends EntityPathBase<InvNeighbordRecord> {

    private static final long serialVersionUID = 1907882209L;

    public static final QInvNeighbordRecord invNeighbordRecord = new QInvNeighbordRecord("invNeighbordRecord");

    public final StringPath description = createString("description");

    public final StringPath farNodeId = createString("farNodeId");

    public final StringPath farPortCaption = createString("farPortCaption");

    public final StringPath farPortIP = createString("farPortIP");

    public final StringPath holdTime = createString("holdTime");

    public final StringPath id = createString("id");

    public final StringPath linkCost = createString("linkCost");

    public final StringPath localPortCaption = createString("localPortCaption");

    public final StringPath localPortIP = createString("localPortIP");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord.NeighboringStatus> neighboringStatus = createEnum("neighboringStatus", com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord.NeighboringStatus.class);

    public final StringPath neighBorName = createString("neighBorName");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath versionId = createString("versionId");

    public QInvNeighbordRecord(String variable) {
        super(InvNeighbordRecord.class, forVariable(variable));
    }

    public QInvNeighbordRecord(Path<? extends InvNeighbordRecord> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvNeighbordRecord(PathMetadata metadata) {
        super(InvNeighbordRecord.class, metadata);
    }

}

