package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvSupportedProtocol is a Querydsl query type for InvSupportedProtocol
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvSupportedProtocol extends EntityPathBase<InvSupportedProtocol> {

    private static final long serialVersionUID = 1811065892L;

    public static final QInvSupportedProtocol invSupportedProtocol = new QInvSupportedProtocol("invSupportedProtocol");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath admTypeId = createString("admTypeId");

    public final StringPath atmSwitchTypeId = createString("atmSwitchTypeId");

    public final StringPath bscTypeId = createString("bscTypeId");

    public final StringPath btsTypeId = createString("btsTypeId");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath ethernetSwitchTypeId = createString("ethernetSwitchTypeId");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath id = createString("id");

    public final StringPath iduTypeId = createString("iduTypeId");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath netStatus = createString("netStatus");

    public final StringPath nodebTypeId = createString("nodebTypeId");

    public final StringPath ranBtsTypeId = createString("ranBtsTypeId");

    public final StringPath rncTypeId = createString("rncTypeId");

    public final StringPath routerTypeId = createString("routerTypeId");

    public final StringPath subNetStatus = createString("subNetStatus");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols> supportedProtocol = createEnum("supportedProtocol", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols.class);

    public final StringPath wdmTypeId = createString("wdmTypeId");

    public QInvSupportedProtocol(String variable) {
        super(InvSupportedProtocol.class, forVariable(variable));
    }

    public QInvSupportedProtocol(Path<? extends InvSupportedProtocol> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvSupportedProtocol(PathMetadata metadata) {
        super(InvSupportedProtocol.class, metadata);
    }

}

