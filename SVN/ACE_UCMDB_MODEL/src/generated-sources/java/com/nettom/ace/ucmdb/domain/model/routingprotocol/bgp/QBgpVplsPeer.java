package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBgpVplsPeer is a Querydsl query type for BgpVplsPeer
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBgpVplsPeer extends EntityPathBase<BgpVplsPeer> {

    private static final long serialVersionUID = 1504127988L;

    public static final QBgpVplsPeer bgpVplsPeer = new QBgpVplsPeer("bgpVplsPeer");

    public final StringPath id = createString("id");

    public final StringPath peer = createString("peer");

    public final EnumPath<BGPPeer.PeerCommand> peerCommand = createEnum("peerCommand", BGPPeer.PeerCommand.class);

    public final StringPath value = createString("value");

    public final StringPath vplsAttributesFamilyId = createString("vplsAttributesFamilyId");

    public QBgpVplsPeer(String variable) {
        super(BgpVplsPeer.class, forVariable(variable));
    }

    public QBgpVplsPeer(Path<? extends BgpVplsPeer> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBgpVplsPeer(PathMetadata metadata) {
        super(BgpVplsPeer.class, metadata);
    }

}

