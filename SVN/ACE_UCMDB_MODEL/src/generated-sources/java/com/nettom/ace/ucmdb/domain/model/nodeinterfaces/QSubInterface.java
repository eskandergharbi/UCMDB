package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSubInterface is a Querydsl query type for SubInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSubInterface extends EntityPathBase<SubInterface> {

    private static final long serialVersionUID = 1558169316L;

    public static final QSubInterface subInterface = new QSubInterface("subInterface");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final NumberPath<Float> actualDemandsMbps = createNumber("actualDemandsMbps", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus> adminStatus = createEnum("adminStatus", com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.AuthenticationType> authentication = createEnum("authentication", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.AuthenticationType.class);

    public final StringPath authenticationKey = createString("authenticationKey");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath CVlanId = createString("CVlanId");

    public final NumberPath<Integer> delay = createNumber("delay", Integer.class);

    public final StringPath description = createString("description");

    public final BooleanPath enableHello = createBoolean("enableHello");

    public final BooleanPath enableMplsConfiguration = createBoolean("enableMplsConfiguration");

    public final BooleanPath enableMplsLdp = createBoolean("enableMplsLdp");

    public final BooleanPath enableMplsTe = createBoolean("enableMplsTe");

    public final NumberPath<Integer> enableMtu = createNumber("enableMtu", Integer.class);

    public final StringPath encapsulationType = createString("encapsulationType");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> index = createNumber("index", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath ipdata = createString("ipdata");

    public final StringPath ipDataV6 = createString("ipDataV6");

    public final StringPath keychainName = createString("keychainName");

    public final StringPath linkLocalAddress = createString("linkLocalAddress");

    public final StringPath logicalInterfaceId = createString("logicalInterfaceId");

    public final NumberPath<Integer> mplsl2vcId = createNumber("mplsl2vcId", Integer.class);

    public final StringPath mplsL2vcIp = createString("mplsL2vcIp");

    public final BooleanPath mplsTsvpTe = createBoolean("mplsTsvpTe");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeInterfaceId = createString("nodeInterfaceId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState> nodeState = createEnum("nodeState", com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState.class);

    public final StringPath physicalAddress = createString("physicalAddress");

    public final StringPath realPortName = createString("realPortName");

    public final StringPath routeMap = createString("routeMap");

    public final EnumPath<SubInterface.SubInterfaceRole> subInterfaceRole = createEnum("subInterfaceRole", SubInterface.SubInterfaceRole.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath timeSlot = createString("timeSlot");

    public final StringPath vlanId = createString("vlanId");

    public QSubInterface(String variable) {
        super(SubInterface.class, forVariable(variable));
    }

    public QSubInterface(Path<? extends SubInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSubInterface(PathMetadata metadata) {
        super(SubInterface.class, metadata);
    }

}

