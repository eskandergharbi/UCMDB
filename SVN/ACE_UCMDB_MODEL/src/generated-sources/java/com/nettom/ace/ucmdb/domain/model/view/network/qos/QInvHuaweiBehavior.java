package com.nettom.ace.ucmdb.domain.model.view.network.qos;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvHuaweiBehavior is a Querydsl query type for InvHuaweiBehavior
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvHuaweiBehavior extends EntityPathBase<InvHuaweiBehavior> {

    private static final long serialVersionUID = 1592794991L;

    public static final QInvHuaweiBehavior invHuaweiBehavior = new QInvHuaweiBehavior("invHuaweiBehavior");

    public final StringPath commandName = createString("commandName");

    public final StringPath configurationKind = createString("configurationKind");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath value = createString("value");

    public final StringPath versionId = createString("versionId");

    public QInvHuaweiBehavior(String variable) {
        super(InvHuaweiBehavior.class, forVariable(variable));
    }

    public QInvHuaweiBehavior(Path<? extends InvHuaweiBehavior> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvHuaweiBehavior(PathMetadata metadata) {
        super(InvHuaweiBehavior.class, metadata);
    }

}

