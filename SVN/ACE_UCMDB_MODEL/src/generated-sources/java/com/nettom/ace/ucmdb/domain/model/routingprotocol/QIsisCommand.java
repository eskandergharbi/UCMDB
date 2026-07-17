package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIsisCommand is a Querydsl query type for IsisCommand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIsisCommand extends EntityPathBase<IsisCommand> {

    private static final long serialVersionUID = 609561920L;

    public static final QIsisCommand isisCommand = new QIsisCommand("isisCommand");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath attribute = createString("attribute");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath command = createString("command");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath isisId = createString("isisId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QIsisCommand(String variable) {
        super(IsisCommand.class, forVariable(variable));
    }

    public QIsisCommand(Path<? extends IsisCommand> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIsisCommand(PathMetadata metadata) {
        super(IsisCommand.class, metadata);
    }

}

