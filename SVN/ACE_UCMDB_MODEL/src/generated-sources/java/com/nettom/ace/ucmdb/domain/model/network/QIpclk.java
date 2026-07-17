package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIpclk is a Querydsl query type for Ipclk
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIpclk extends EntityPathBase<Ipclk> {

    private static final long serialVersionUID = 964973460L;

    public static final QIpclk ipclk = new QIpclk("ipclk");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QIpclk(String variable) {
        super(Ipclk.class, forVariable(variable));
    }

    public QIpclk(Path<? extends Ipclk> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIpclk(PathMetadata metadata) {
        super(Ipclk.class, metadata);
    }

}

