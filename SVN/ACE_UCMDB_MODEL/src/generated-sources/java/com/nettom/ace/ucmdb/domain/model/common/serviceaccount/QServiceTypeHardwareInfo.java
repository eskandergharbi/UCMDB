package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QServiceTypeHardwareInfo is a Querydsl query type for ServiceTypeHardwareInfo
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QServiceTypeHardwareInfo extends EntityPathBase<ServiceTypeHardwareInfo> {

    private static final long serialVersionUID = 1151993835L;

    public static final QServiceTypeHardwareInfo serviceTypeHardwareInfo = new QServiceTypeHardwareInfo("serviceTypeHardwareInfo");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath boardTypeId = createString("boardTypeId");

    public final StringPath catalogId = createString("catalogId");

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

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath portType = createString("portType");

    public final StringPath serviceTypeHardwareId = createString("serviceTypeHardwareId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath typeCategory = createString("typeCategory");

    public QServiceTypeHardwareInfo(String variable) {
        super(ServiceTypeHardwareInfo.class, forVariable(variable));
    }

    public QServiceTypeHardwareInfo(Path<? extends ServiceTypeHardwareInfo> path) {
        super(path.getType(), path.getMetadata());
    }

    public QServiceTypeHardwareInfo(PathMetadata metadata) {
        super(ServiceTypeHardwareInfo.class, metadata);
    }

}

