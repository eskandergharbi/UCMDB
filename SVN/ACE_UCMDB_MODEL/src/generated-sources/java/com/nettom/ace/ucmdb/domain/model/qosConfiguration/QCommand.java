package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCommand is a Querydsl query type for Command
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCommand extends EntityPathBase<Command> {

    private static final long serialVersionUID = 816624805L;

    public static final QCommand command = new QCommand("command");

    public final StringPath category = createString("category");

    public final StringPath descriptor = createString("descriptor");

    public final StringPath displayName = createString("displayName");

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> insertDate = createDateTime("insertDate", java.util.Date.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final EnumPath<QosConfigurationEnums.OsType> osType = createEnum("osType", QosConfigurationEnums.OsType.class);

    public final EnumPath<QosConfigurationEnums.Protocol> protocol = createEnum("protocol", QosConfigurationEnums.Protocol.class);

    public final DateTimePath<java.util.Date> updateDate = createDateTime("updateDate", java.util.Date.class);

    public final StringPath updatedBy = createString("updatedBy");

    public QCommand(String variable) {
        super(Command.class, forVariable(variable));
    }

    public QCommand(Path<? extends Command> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCommand(PathMetadata metadata) {
        super(Command.class, metadata);
    }

}

