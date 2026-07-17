package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvRepeater is a Querydsl query type for InvRepeater
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvRepeater extends EntityPathBase<InvRepeater> {

    private static final long serialVersionUID = -1205788918L;

    public static final QInvRepeater invRepeater = new QInvRepeater("invRepeater");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath subNetStatus = createString("subNetStatus");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public final StringPath vswr = createString("vswr");

    public QInvRepeater(String variable) {
        super(InvRepeater.class, forVariable(variable));
    }

    public QInvRepeater(Path<? extends InvRepeater> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvRepeater(PathMetadata metadata) {
        super(InvRepeater.class, metadata);
    }

}

