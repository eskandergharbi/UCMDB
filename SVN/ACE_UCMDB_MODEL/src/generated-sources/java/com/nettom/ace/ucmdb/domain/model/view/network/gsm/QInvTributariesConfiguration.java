package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvTributariesConfiguration is a Querydsl query type for InvTributariesConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvTributariesConfiguration extends EntityPathBase<InvTributariesConfiguration> {

    private static final long serialVersionUID = 267456648L;

    public static final QInvTributariesConfiguration invTributariesConfiguration = new QInvTributariesConfiguration("invTributariesConfiguration");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final NumberPath<Long> nbLanPort = createNumber("nbLanPort", Long.class);

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath trafficName = createString("trafficName");

    public final NumberPath<Long> trafficType = createNumber("trafficType", Long.class);

    public final NumberPath<Long> tributaryNumber = createNumber("tributaryNumber", Long.class);

    public final StringPath versionId = createString("versionId");

    public QInvTributariesConfiguration(String variable) {
        super(InvTributariesConfiguration.class, forVariable(variable));
    }

    public QInvTributariesConfiguration(Path<? extends InvTributariesConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvTributariesConfiguration(PathMetadata metadata) {
        super(InvTributariesConfiguration.class, metadata);
    }

}

