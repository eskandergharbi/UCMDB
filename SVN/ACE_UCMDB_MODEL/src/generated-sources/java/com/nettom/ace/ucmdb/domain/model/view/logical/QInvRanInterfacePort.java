package com.nettom.ace.ucmdb.domain.model.view.logical;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvRanInterfacePort is a Querydsl query type for InvRanInterfacePort
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvRanInterfacePort extends EntityPathBase<InvRanInterfacePort> {

    private static final long serialVersionUID = 107757253L;

    public static final QInvRanInterfacePort invRanInterfacePort = new QInvRanInterfacePort("invRanInterfacePort");

    public final StringPath additionalInfo = createString("additionalInfo");

    public final StringPath dtype = createString("dtype");

    public final StringPath gateway = createString("gateway");

    public final StringPath id = createString("id");

    public final StringPath ip = createString("ip");

    public final StringPath name = createString("name");

    public final StringPath participantId = createString("participantId");

    public final StringPath portKey = createString("portKey");

    public final NumberPath<Integer> subInterfaceIndex = createNumber("subInterfaceIndex", Integer.class);

    public final StringPath subnet = createString("subnet");

    public final NumberPath<Integer> vlan = createNumber("vlan", Integer.class);

    public QInvRanInterfacePort(String variable) {
        super(InvRanInterfacePort.class, forVariable(variable));
    }

    public QInvRanInterfacePort(Path<? extends InvRanInterfacePort> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvRanInterfacePort(PathMetadata metadata) {
        super(InvRanInterfacePort.class, metadata);
    }

}

