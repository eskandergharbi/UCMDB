package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBGPPeer is a Querydsl query type for BGPPeer
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBGPPeer extends EntityPathBase<BGPPeer> {

    private static final long serialVersionUID = -828807405L;

    public static final QBGPPeer bGPPeer = new QBGPPeer("bGPPeer");

    public final StringPath bgpId = createString("bgpId");

    public final StringPath id = createString("id");

    public final StringPath peer = createString("peer");

    public final EnumPath<BGPPeer.PeerCommand> peerCommand = createEnum("peerCommand", BGPPeer.PeerCommand.class);

    public final EnumPath<BGPPeerImportExport> peerImportExport = createEnum("peerImportExport", BGPPeerImportExport.class);

    public final StringPath value = createString("value");

    public final StringPath vpnv4FamilyId = createString("vpnv4FamilyId");

    public QBGPPeer(String variable) {
        super(BGPPeer.class, forVariable(variable));
    }

    public QBGPPeer(Path<? extends BGPPeer> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBGPPeer(PathMetadata metadata) {
        super(BGPPeer.class, metadata);
    }

}

