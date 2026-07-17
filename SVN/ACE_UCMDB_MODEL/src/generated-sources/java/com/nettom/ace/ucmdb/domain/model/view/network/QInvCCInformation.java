package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCCInformation is a Querydsl query type for InvCCInformation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCCInformation extends EntityPathBase<InvCCInformation> {

    private static final long serialVersionUID = 1665254973L;

    public static final QInvCCInformation invCCInformation = new QInvCCInformation("invCCInformation");

    public final StringPath bpCc1 = createString("bpCc1");

    public final StringPath bpCc2 = createString("bpCc2");

    public final StringPath cc1 = createString("cc1");

    public final StringPath cc2 = createString("cc2");

    public final DateTimePath<java.time.LocalDateTime> changeDate = createDateTime("changeDate", java.time.LocalDateTime.class);

    public final StringPath changedBy = createString("changedBy");

    public final StringPath circuitTransMode = createString("circuitTransMode");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertDate = createDateTime("insertDate", java.time.LocalDateTime.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final StringPath latitude = createString("latitude");

    public final StringPath longitude = createString("longitude");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath objectId = createString("objectId");

    public final StringPath siteName = createString("siteName");

    public final NumberPath<Long> transmissionMode = createNumber("transmissionMode", Long.class);

    public final StringPath tribDetailS1 = createString("tribDetailS1");

    public final StringPath tribDetailS2 = createString("tribDetailS2");

    public final StringPath userComment = createString("userComment");

    public final StringPath versionId = createString("versionId");

    public QInvCCInformation(String variable) {
        super(InvCCInformation.class, forVariable(variable));
    }

    public QInvCCInformation(Path<? extends InvCCInformation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCCInformation(PathMetadata metadata) {
        super(InvCCInformation.class, metadata);
    }

}

