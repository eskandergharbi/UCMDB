package com.nettom.ace.ucmdb.domain.model.mpls;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSupportedProtocol is a Querydsl query type for SupportedProtocol
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSupportedProtocol extends EntityPathBase<SupportedProtocol> {

    private static final long serialVersionUID = -1328058871L;

    public static final QSupportedProtocol supportedProtocol1 = new QSupportedProtocol("supportedProtocol1");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath admTypeId = createString("admTypeId");

    public final StringPath atmSwitchTypeId = createString("atmSwitchTypeId");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath ethernetSwitchTypeId = createString("ethernetSwitchTypeId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath iduTypeId = createString("iduTypeId");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath routerTypeId = createString("routerTypeId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<MplsTypes.SupportedProtocols> supportedProtocol = createEnum("supportedProtocol", MplsTypes.SupportedProtocols.class);

    public final StringPath wdmTypeId = createString("wdmTypeId");

    public QSupportedProtocol(String variable) {
        super(SupportedProtocol.class, forVariable(variable));
    }

    public QSupportedProtocol(Path<? extends SupportedProtocol> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSupportedProtocol(PathMetadata metadata) {
        super(SupportedProtocol.class, metadata);
    }

}

