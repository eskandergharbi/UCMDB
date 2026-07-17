package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIpInterfaceProtocol is a Querydsl query type for IpInterfaceProtocol
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIpInterfaceProtocol extends EntityPathBase<IpInterfaceProtocol> {

    private static final long serialVersionUID = 1646607618L;

    public static final QIpInterfaceProtocol ipInterfaceProtocol = new QIpInterfaceProtocol("ipInterfaceProtocol");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath nepInterfaceId = createString("nepInterfaceId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath parentInterfaceId = createString("parentInterfaceId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Long> vlanId = createNumber("vlanId", Long.class);

    public QIpInterfaceProtocol(String variable) {
        super(IpInterfaceProtocol.class, forVariable(variable));
    }

    public QIpInterfaceProtocol(Path<? extends IpInterfaceProtocol> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIpInterfaceProtocol(PathMetadata metadata) {
        super(IpInterfaceProtocol.class, metadata);
    }

}

