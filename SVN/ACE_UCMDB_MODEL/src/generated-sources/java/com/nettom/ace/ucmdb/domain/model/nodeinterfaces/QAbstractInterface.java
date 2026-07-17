package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAbstractInterface is a Querydsl query type for AbstractInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAbstractInterface extends EntityPathBase<AbstractInterface> {

    private static final long serialVersionUID = -1539309044L;

    public static final QAbstractInterface abstractInterface = new QAbstractInterface("abstractInterface");

    public final NumberPath<Float> actualDemandsMbps = createNumber("actualDemandsMbps", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus> adminStatus = createEnum("adminStatus", com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.AuthenticationType> authentication = createEnum("authentication", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.AuthenticationType.class);

    public final StringPath authenticationKey = createString("authenticationKey");

    public final StringPath commandLine = createString("commandLine");

    public final EnumPath<CPOSChannelType> cposChannelType = createEnum("cposChannelType", CPOSChannelType.class);

    public final StringPath CVlanId = createString("CVlanId");

    public final NumberPath<Integer> delay = createNumber("delay", Integer.class);

    public final StringPath description = createString("description");

    public final StringPath dumpsScript = createString("dumpsScript");

    public final BooleanPath enableHello = createBoolean("enableHello");

    public final BooleanPath enableMplsConfiguration = createBoolean("enableMplsConfiguration");

    public final BooleanPath enableMplsLdp = createBoolean("enableMplsLdp");

    public final BooleanPath enableMplsTe = createBoolean("enableMplsTe");

    public final NumberPath<Integer> enableMtu = createNumber("enableMtu", Integer.class);

    public final BooleanPath hasSubInterface = createBoolean("hasSubInterface");

    public final StringPath id = createString("id");

    public final StringPath interfaceName = createString("interfaceName");

    public final StringPath ipData = createString("ipData");

    public final StringPath ipDataV6 = createString("ipDataV6");

    public final StringPath keychainName = createString("keychainName");

    public final StringPath linkLocalAddress = createString("linkLocalAddress");

    public final NumberPath<Integer> mplsl2vcId = createNumber("mplsl2vcId", Integer.class);

    public final StringPath mplsL2vcIp = createString("mplsL2vcIp");

    public final BooleanPath mplsTsvpTe = createBoolean("mplsTsvpTe");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState> nodeState = createEnum("nodeState", com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState.class);

    public final StringPath physicalAddress = createString("physicalAddress");

    public final StringPath portChannelId = createString("portChannelId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode> portChannelMode = createEnum("portChannelMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> possibleLevel = createEnum("possibleLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final StringPath realPortName = createString("realPortName");

    public final StringPath routeMap = createString("routeMap");

    public final StringPath versionId = createString("versionId");

    public final StringPath vlanId = createString("vlanId");

    public final StringPath vlanSetTrunk = createString("vlanSetTrunk");

    public QAbstractInterface(String variable) {
        super(AbstractInterface.class, forVariable(variable));
    }

    public QAbstractInterface(Path<? extends AbstractInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAbstractInterface(PathMetadata metadata) {
        super(AbstractInterface.class, metadata);
    }

}

