package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBGPRoutingProtocol is a Querydsl query type for BGPRoutingProtocol
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBGPRoutingProtocol extends EntityPathBase<BGPRoutingProtocol> {

    private static final long serialVersionUID = 1262317357L;

    public static final QBGPRoutingProtocol bGPRoutingProtocol = new QBGPRoutingProtocol("bGPRoutingProtocol");

    public final com.nettom.ace.ucmdb.domain.model.routingprotocol.QRoutingProtocol _super = new com.nettom.ace.ucmdb.domain.model.routingprotocol.QRoutingProtocol(this);

    public final StringPath bgp = createString("bgp");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath commandLine = createString("commandLine");

    //inherited
    public final StringPath dumpsScript = _super.dumpsScript;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final BooleanPath graceFullRestrat = createBoolean("graceFullRestrat");

    public final StringPath group = createString("group");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath l2vpnFamily = createString("l2vpnFamily");

    public final StringPath multicastFamily = createString("multicastFamily");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath routerId = createString("routerId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath unicastFamily = createString("unicastFamily");

    public final StringPath versionId = createString("versionId");

    public final StringPath vplsAttributesFamily = createString("vplsAttributesFamily");

    public final StringPath vpnFamily = createString("vpnFamily");

    public final StringPath vpnv4Family = createString("vpnv4Family");

    public QBGPRoutingProtocol(String variable) {
        super(BGPRoutingProtocol.class, forVariable(variable));
    }

    public QBGPRoutingProtocol(Path<? extends BGPRoutingProtocol> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBGPRoutingProtocol(PathMetadata metadata) {
        super(BGPRoutingProtocol.class, metadata);
    }

}

