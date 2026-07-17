package com.nettom.ace.ucmdb.domain.model.networkservice;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNetworkServiceTrafficPlan is a Querydsl query type for NetworkServiceTrafficPlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNetworkServiceTrafficPlan extends EntityPathBase<NetworkServiceTrafficPlan> {

    private static final long serialVersionUID = -1384965985L;

    public static final QNetworkServiceTrafficPlan networkServiceTrafficPlan = new QNetworkServiceTrafficPlan("networkServiceTrafficPlan");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath aEndAggKlm = createString("aEndAggKlm");

    public final StringPath aEndAggPortCaption = createString("aEndAggPortCaption");

    public final StringPath aEndAggPortCustomDesc = createString("aEndAggPortCustomDesc");

    public final NumberPath<Integer> aEndAggPortIndex = createNumber("aEndAggPortIndex", Integer.class);

    public final StringPath aEndAggPortKey = createString("aEndAggPortKey");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType> aEndAggPortKind = createEnum("aEndAggPortKind", com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType.class);

    public final StringPath aEndKlm = createString("aEndKlm");

    public final StringPath aEndMainMdfPortDesc = createString("aEndMainMdfPortDesc");

    public final StringPath aEndMdfPort = createString("aEndMdfPort");

    public final StringPath aEndNeId = createString("aEndNeId");

    public final StringPath aEndNeName = createString("aEndNeName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> aEndNeType = createEnum("aEndNeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath aEndOchPhotonicP = createString("aEndOchPhotonicP");

    public final StringPath aEndOchPhotonicW = createString("aEndOchPhotonicW");

    public final StringPath aEndOperatorOdfPort = createString("aEndOperatorOdfPort");

    public final StringPath aEndOperatorOdfPortDesc = createString("aEndOperatorOdfPortDesc");

    public final StringPath aEndPortCaption = createString("aEndPortCaption");

    public final StringPath aEndPortCustomDesc = createString("aEndPortCustomDesc");

    public final NumberPath<Integer> aEndPortIndex = createNumber("aEndPortIndex", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> aEndPortInterfaceType = createEnum("aEndPortInterfaceType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final StringPath aEndPortKey = createString("aEndPortKey");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType> aEndPortKind = createEnum("aEndPortKind", com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType.class);

    public final NumberPath<Integer> aEndShelfIndex = createNumber("aEndShelfIndex", Integer.class);

    public final NumberPath<Integer> aEndSlotIndex = createNumber("aEndSlotIndex", Integer.class);

    public final StringPath aEndTribNoCaption = createString("aEndTribNoCaption");

    public final NumberPath<Integer> aEndTribNoIndex = createNumber("aEndTribNoIndex", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> aEndTribNoInterfaceType = createEnum("aEndTribNoInterfaceType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final StringPath aEndTribNoKey = createString("aEndTribNoKey");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType> aEndTribNoKind = createEnum("aEndTribNoKind", com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType.class);

    public final StringPath aEndUserSideDesc = createString("aEndUserSideDesc");

    public final StringPath aEndVendorMdfPort = createString("aEndVendorMdfPort");

    public final StringPath aEndVendorMdfPortDesc = createString("aEndVendorMdfPortDesc");

    public final StringPath aEndVendorOdfPort = createString("aEndVendorOdfPort");

    public final StringPath aEndVendorOdfPortDesc = createString("aEndVendorOdfPortDesc");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath deletedBy = createString("deletedBy");

    public final DateTimePath<java.time.LocalDateTime> deletionDate = createDateTime("deletionDate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final BooleanPath isDeleted = createBoolean("isDeleted");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath networkServiceInfo = createString("networkServiceInfo");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology> networkServiceTechnology = createEnum("networkServiceTechnology", com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology.class);

    public final DateTimePath<java.time.LocalDateTime> restoreDate = createDateTime("restoreDate", java.time.LocalDateTime.class);

    public final StringPath restoredBy = createString("restoredBy");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode> transmissionMode = createEnum("transmissionMode", com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode.class);

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Long> workOrderNumber = createNumber("workOrderNumber", Long.class);

    public final StringPath zEndAggKlm = createString("zEndAggKlm");

    public final StringPath zEndAggPortCaption = createString("zEndAggPortCaption");

    public final StringPath zEndAggPortCustomDesc = createString("zEndAggPortCustomDesc");

    public final NumberPath<Integer> zEndAggPortIndex = createNumber("zEndAggPortIndex", Integer.class);

    public final StringPath zEndAggPortKey = createString("zEndAggPortKey");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType> zEndAggPortKind = createEnum("zEndAggPortKind", com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType.class);

    public final StringPath zEndKlm = createString("zEndKlm");

    public final StringPath zEndMainMdfPortDesc = createString("zEndMainMdfPortDesc");

    public final StringPath zEndMdfPort = createString("zEndMdfPort");

    public final StringPath zEndNeId = createString("zEndNeId");

    public final StringPath zEndNeName = createString("zEndNeName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> zEndNeType = createEnum("zEndNeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath zEndOchPhotonicP = createString("zEndOchPhotonicP");

    public final StringPath zEndOchPhotonicW = createString("zEndOchPhotonicW");

    public final StringPath zEndOperatorOdfPort = createString("zEndOperatorOdfPort");

    public final StringPath zEndOperatorOdfPortDesc = createString("zEndOperatorOdfPortDesc");

    public final StringPath zEndPortCaption = createString("zEndPortCaption");

    public final StringPath zEndPortCustomDesc = createString("zEndPortCustomDesc");

    public final NumberPath<Integer> zEndPortIndex = createNumber("zEndPortIndex", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> zEndPortInterfaceType = createEnum("zEndPortInterfaceType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final StringPath zEndPortKey = createString("zEndPortKey");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType> zEndPortKind = createEnum("zEndPortKind", com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType.class);

    public final NumberPath<Integer> zEndShelfIndex = createNumber("zEndShelfIndex", Integer.class);

    public final NumberPath<Integer> zEndSlotIndex = createNumber("zEndSlotIndex", Integer.class);

    public final StringPath zEndTribNoCaption = createString("zEndTribNoCaption");

    public final NumberPath<Integer> zEndTribNoIndex = createNumber("zEndTribNoIndex", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> zEndTribNoInterfaceType = createEnum("zEndTribNoInterfaceType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final StringPath zEndTribNoKey = createString("zEndTribNoKey");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType> zEndTribNoKind = createEnum("zEndTribNoKind", com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType.class);

    public final StringPath zEndUserSideDesc = createString("zEndUserSideDesc");

    public final StringPath zEndVendorMdfPort = createString("zEndVendorMdfPort");

    public final StringPath zEndVendorMdfPortDesc = createString("zEndVendorMdfPortDesc");

    public final StringPath zEndVendorOdfPort = createString("zEndVendorOdfPort");

    public final StringPath zEndVendorOdfPortDesc = createString("zEndVendorOdfPortDesc");

    public QNetworkServiceTrafficPlan(String variable) {
        super(NetworkServiceTrafficPlan.class, forVariable(variable));
    }

    public QNetworkServiceTrafficPlan(Path<? extends NetworkServiceTrafficPlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNetworkServiceTrafficPlan(PathMetadata metadata) {
        super(NetworkServiceTrafficPlan.class, metadata);
    }

}

