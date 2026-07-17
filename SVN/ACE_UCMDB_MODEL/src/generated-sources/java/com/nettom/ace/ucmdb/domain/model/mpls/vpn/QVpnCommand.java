package com.nettom.ace.ucmdb.domain.model.mpls.vpn;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVpnCommand is a Querydsl query type for VpnCommand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVpnCommand extends EntityPathBase<VpnCommand> {

    private static final long serialVersionUID = 2027765550L;

    public static final QVpnCommand vpnCommand = new QVpnCommand("vpnCommand");

    public final StringPath attribute = createString("attribute");

    public final StringPath command = createString("command");

    public final StringPath id = createString("id");

    public final StringPath parentRouterVpnId = createString("parentRouterVpnId");

    public final StringPath parentVpnId = createString("parentVpnId");

    public final StringPath versionId = createString("versionId");

    public QVpnCommand(String variable) {
        super(VpnCommand.class, forVariable(variable));
    }

    public QVpnCommand(Path<? extends VpnCommand> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVpnCommand(PathMetadata metadata) {
        super(VpnCommand.class, metadata);
    }

}

