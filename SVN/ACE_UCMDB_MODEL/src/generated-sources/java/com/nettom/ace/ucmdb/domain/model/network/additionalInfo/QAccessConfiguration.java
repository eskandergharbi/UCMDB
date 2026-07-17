package com.nettom.ace.ucmdb.domain.model.network.additionalInfo;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAccessConfiguration is a Querydsl query type for AccessConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAccessConfiguration extends EntityPathBase<AccessConfiguration> {

    private static final long serialVersionUID = 774825312L;

    public static final QAccessConfiguration accessConfiguration = new QAccessConfiguration("accessConfiguration");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.CommunicationProtocol> communicationProtocol = createEnum("communicationProtocol", com.nettom.ace.ucmdb.domain.model.UserTypes.CommunicationProtocol.class);

    public final StringPath id = createString("id");

    public final StringPath ipAddress = createString("ipAddress");

    public final StringPath nePassword = createString("nePassword");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeType = createString("nodeType");

    public final NumberPath<Integer> port = createNumber("port", Integer.class);

    public final StringPath userName = createString("userName");

    public final StringPath versionId = createString("versionId");

    public QAccessConfiguration(String variable) {
        super(AccessConfiguration.class, forVariable(variable));
    }

    public QAccessConfiguration(Path<? extends AccessConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAccessConfiguration(PathMetadata metadata) {
        super(AccessConfiguration.class, metadata);
    }

}

