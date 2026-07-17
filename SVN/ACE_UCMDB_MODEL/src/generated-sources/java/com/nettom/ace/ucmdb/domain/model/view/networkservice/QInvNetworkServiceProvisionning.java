package com.nettom.ace.ucmdb.domain.model.view.networkservice;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvNetworkServiceProvisionning is a Querydsl query type for InvNetworkServiceProvisionning
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvNetworkServiceProvisionning extends EntityPathBase<InvNetworkServiceProvisionning> {

    private static final long serialVersionUID = 797852758L;

    public static final QInvNetworkServiceProvisionning invNetworkServiceProvisionning = new QInvNetworkServiceProvisionning("invNetworkServiceProvisionning");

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

    public final StringPath backConnection = createString("backConnection");

    public final StringPath bandwidthId = createString("bandwidthId");

    public final StringPath bandwidthName = createString("bandwidthName");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath customer = createString("customer");

    public final StringPath customerName = createString("customerName");

    public final StringPath deletedBy = createString("deletedBy");

    public final DateTimePath<java.time.LocalDateTime> deletionDate = createDateTime("deletionDate", java.time.LocalDateTime.class);

    public final NumberPath<Integer> endAggPortIndex = createNumber("endAggPortIndex", Integer.class);

    public final StringPath endVendorOdfDesc = createString("endVendorOdfDesc");

    public final StringPath externalBearerId = createString("externalBearerId");

    public final StringPath externalCircuitId = createString("externalCircuitId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final BooleanPath isDeleted = createBoolean("isDeleted");

    public final StringPath letterRegNb = createString("letterRegNb");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath networkVendor = createString("networkVendor");

    public final StringPath nmsRemark = createString("nmsRemark");

    public final StringPath nmsStatus = createString("nmsStatus");

    public final StringPath nsrNetstatusName = createString("nsrNetstatusName");

    public final StringPath nstpId = createString("nstpId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode> nstpTransmissionMode = createEnum("nstpTransmissionMode", com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode.class);

    public final StringPath parentServiceName = createString("parentServiceName");

    public final StringPath refNo = createString("refNo");

    public final StringPath remark = createString("remark");

    public final DateTimePath<java.time.LocalDateTime> requestDate = createDateTime("requestDate", java.time.LocalDateTime.class);

    public final StringPath requester = createString("requester");

    public final StringPath requestVia = createString("requestVia");

    public final DateTimePath<java.time.LocalDateTime> restoreDate = createDateTime("restoreDate", java.time.LocalDateTime.class);

    public final StringPath restoredBy = createString("restoredBy");

    public final StringPath serviceAccount = createString("serviceAccount");

    public final StringPath serviceAccountNumber = createString("serviceAccountNumber");

    public final StringPath serviceName = createString("serviceName");

    public final StringPath serviceRequest = createString("serviceRequest");

    public final StringPath serviceTypeId = createString("serviceTypeId");

    public final StringPath serviceTypeName = createString("serviceTypeName");

    public final StringPath siteComment = createString("siteComment");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath subject = createString("subject");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology> technology = createEnum("technology", com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology.class);

    public final StringPath versionId = createString("versionId");

    public final DateTimePath<java.time.LocalDateTime> woCreationDate = createDateTime("woCreationDate", java.time.LocalDateTime.class);

    public final NumberPath<Long> workOrderNb = createNumber("workOrderNb", Long.class);

    public final StringPath zEndAggKlm = createString("zEndAggKlm");

    public final StringPath zEndAggPortCaption = createString("zEndAggPortCaption");

    public final StringPath zEndAggPortCustomDesc = createString("zEndAggPortCustomDesc");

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

    public final StringPath zEndOperatorOdfDesc = createString("zEndOperatorOdfDesc");

    public final StringPath zEndOperatorOdfPort = createString("zEndOperatorOdfPort");

    public final StringPath zEndPortcaption = createString("zEndPortcaption");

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

    public QInvNetworkServiceProvisionning(String variable) {
        super(InvNetworkServiceProvisionning.class, forVariable(variable));
    }

    public QInvNetworkServiceProvisionning(Path<? extends InvNetworkServiceProvisionning> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvNetworkServiceProvisionning(PathMetadata metadata) {
        super(InvNetworkServiceProvisionning.class, metadata);
    }

}

