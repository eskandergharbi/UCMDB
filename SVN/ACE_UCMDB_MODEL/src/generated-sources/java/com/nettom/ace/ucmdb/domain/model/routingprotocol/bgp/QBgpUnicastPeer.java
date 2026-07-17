package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBgpUnicastPeer is a Querydsl query type for BgpUnicastPeer
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBgpUnicastPeer extends EntityPathBase<BgpUnicastPeer> {

    private static final long serialVersionUID = -393254048L;

    public static final QBgpUnicastPeer bgpUnicastPeer = new QBgpUnicastPeer("bgpUnicastPeer");

    public final StringPath id = createString("id");

    public final StringPath peer = createString("peer");

    public final EnumPath<BGPPeer.PeerCommand> peerCommand = createEnum("peerCommand", BGPPeer.PeerCommand.class);

    public final EnumPath<BGPPeerImportExport> peerImportExport = createEnum("peerImportExport", BGPPeerImportExport.class);

    public final StringPath unicastAttributesFamilyId = createString("unicastAttributesFamilyId");

    public final StringPath value = createString("value");

    public QBgpUnicastPeer(String variable) {
        super(BgpUnicastPeer.class, forVariable(variable));
    }

    public QBgpUnicastPeer(Path<? extends BgpUnicastPeer> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBgpUnicastPeer(PathMetadata metadata) {
        super(BgpUnicastPeer.class, metadata);
    }

}

