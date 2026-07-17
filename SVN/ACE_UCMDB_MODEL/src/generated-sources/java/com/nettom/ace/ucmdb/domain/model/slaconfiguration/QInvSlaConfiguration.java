package com.nettom.ace.ucmdb.domain.model.slaconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvSlaConfiguration is a Querydsl query type for InvSlaConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvSlaConfiguration extends EntityPathBase<InvSlaConfiguration> {

    private static final long serialVersionUID = 1657071750L;

    public static final QInvSlaConfiguration invSlaConfiguration = new QInvSlaConfiguration("invSlaConfiguration");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QInvSlaConfiguration(String variable) {
        super(InvSlaConfiguration.class, forVariable(variable));
    }

    public QInvSlaConfiguration(Path<? extends InvSlaConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvSlaConfiguration(PathMetadata metadata) {
        super(InvSlaConfiguration.class, metadata);
    }

}

