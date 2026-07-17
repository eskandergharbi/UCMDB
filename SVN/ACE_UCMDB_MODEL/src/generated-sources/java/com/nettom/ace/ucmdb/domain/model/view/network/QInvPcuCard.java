package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvPcuCard is a Querydsl query type for InvPcuCard
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvPcuCard extends EntityPathBase<InvPcuCard> {

    private static final long serialVersionUID = -1084398269L;

    public static final QInvPcuCard invPcuCard = new QInvPcuCard("invPcuCard");

    public final StringPath bscId = createString("bscId");

    public final StringPath bscName = createString("bscName");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath mfsName = createString("mfsName");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath sgsnName = createString("sgsnName");

    public final StringPath siteId = createString("siteId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvPcuCard(String variable) {
        super(InvPcuCard.class, forVariable(variable));
    }

    public QInvPcuCard(Path<? extends InvPcuCard> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvPcuCard(PathMetadata metadata) {
        super(InvPcuCard.class, metadata);
    }

}

