package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QWdm is a Querydsl query type for Wdm
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QWdm extends EntityPathBase<Wdm> {

    private static final long serialVersionUID = -57083271L;

    public static final QWdm wdm = new QWdm("wdm");

    public final StringPath id = createString("id");

    public final BooleanPath isAutoCreated = createBoolean("isAutoCreated");

    public final BooleanPath isisRoutingAbility = createBoolean("isisRoutingAbility");

    public final BooleanPath isTunnelNode = createBoolean("isTunnelNode");

    public final NumberPath<Long> maxE1Vc12CrossConnection = createNumber("maxE1Vc12CrossConnection", Long.class);

    public final NumberPath<Float> maxMbpsSwitching = createNumber("maxMbpsSwitching", Float.class);

    public final NumberPath<Long> maxVc3CrossConnection = createNumber("maxVc3CrossConnection", Long.class);

    public final NumberPath<Long> maxVc4CrossConnection = createNumber("maxVc4CrossConnection", Long.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final BooleanPath ospfRoutingAbility = createBoolean("ospfRoutingAbility");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final BooleanPath routingTableAbility = createBoolean("routingTableAbility");

    public final StringPath site = createString("site");

    public final BooleanPath staticRoutingAbility = createBoolean("staticRoutingAbility");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QWdm(String variable) {
        super(Wdm.class, forVariable(variable));
    }

    public QWdm(Path<? extends Wdm> path) {
        super(path.getType(), path.getMetadata());
    }

    public QWdm(PathMetadata metadata) {
        super(Wdm.class, metadata);
    }

}

