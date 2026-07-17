package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvSitePowerCooling is a Querydsl query type for InvSitePowerCooling
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvSitePowerCooling extends EntityPathBase<InvSitePowerCooling> {

    private static final long serialVersionUID = -356947702L;

    public static final QInvSitePowerCooling invSitePowerCooling = new QInvSitePowerCooling("invSitePowerCooling");

    public final StringPath id = createString("id");

    public final StringPath siteName = createString("siteName");

    public final StringPath versionId = createString("versionId");

    public QInvSitePowerCooling(String variable) {
        super(InvSitePowerCooling.class, forVariable(variable));
    }

    public QInvSitePowerCooling(Path<? extends InvSitePowerCooling> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvSitePowerCooling(PathMetadata metadata) {
        super(InvSitePowerCooling.class, metadata);
    }

}

