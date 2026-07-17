package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvIslandSite is a Querydsl query type for InvIslandSite
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvIslandSite extends EntityPathBase<InvIslandSite> {

    private static final long serialVersionUID = -1924941013L;

    public static final QInvIslandSite invIslandSite = new QInvIslandSite("invIslandSite");

    public final StringPath id = createString("id");

    public QInvIslandSite(String variable) {
        super(InvIslandSite.class, forVariable(variable));
    }

    public QInvIslandSite(Path<? extends InvIslandSite> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvIslandSite(PathMetadata metadata) {
        super(InvIslandSite.class, metadata);
    }

}

