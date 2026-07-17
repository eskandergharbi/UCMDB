package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvAutoDeducedConfiguredRing is a Querydsl query type for InvAutoDeducedConfiguredRing
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvAutoDeducedConfiguredRing extends EntityPathBase<InvAutoDeducedConfiguredRing> {

    private static final long serialVersionUID = 164928864L;

    public static final QInvAutoDeducedConfiguredRing invAutoDeducedConfiguredRing = new QInvAutoDeducedConfiguredRing("invAutoDeducedConfiguredRing");

    public final DateTimePath<java.time.LocalDateTime> changeDate = createDateTime("changeDate", java.time.LocalDateTime.class);

    public final StringPath changedBy = createString("changedBy");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertDate = createDateTime("insertDate", java.time.LocalDateTime.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final StringPath namedCapacity = createString("namedCapacity");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath realCapacity = createString("realCapacity");

    public final StringPath ringId = createString("ringId");

    public final StringPath ringName = createString("ringName");

    public final StringPath ringTechnology = createString("ringTechnology");

    public final StringPath versionId = createString("versionId");

    public QInvAutoDeducedConfiguredRing(String variable) {
        super(InvAutoDeducedConfiguredRing.class, forVariable(variable));
    }

    public QInvAutoDeducedConfiguredRing(Path<? extends InvAutoDeducedConfiguredRing> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvAutoDeducedConfiguredRing(PathMetadata metadata) {
        super(InvAutoDeducedConfiguredRing.class, metadata);
    }

}

