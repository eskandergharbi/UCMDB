package com.nettom.ace.ucmdb.domain.model.view.network.vpn.command;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvVpnCommand is a Querydsl query type for InvVpnCommand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvVpnCommand extends EntityPathBase<InvVpnCommand> {

    private static final long serialVersionUID = 1631388681L;

    public static final QInvVpnCommand invVpnCommand = new QInvVpnCommand("invVpnCommand");

    public final StringPath attribute = createString("attribute");

    public final StringPath command = createString("command");

    public final StringPath id = createString("id");

    public final StringPath parentRouterVpnId = createString("parentRouterVpnId");

    public final StringPath parentVpnId = createString("parentVpnId");

    public final StringPath versionId = createString("versionId");

    public QInvVpnCommand(String variable) {
        super(InvVpnCommand.class, forVariable(variable));
    }

    public QInvVpnCommand(Path<? extends InvVpnCommand> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvVpnCommand(PathMetadata metadata) {
        super(InvVpnCommand.class, metadata);
    }

}

