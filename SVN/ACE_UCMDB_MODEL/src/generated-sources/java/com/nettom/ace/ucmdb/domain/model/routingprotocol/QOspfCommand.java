package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOspfCommand is a Querydsl query type for OspfCommand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOspfCommand extends EntityPathBase<OspfCommand> {

    private static final long serialVersionUID = 1763778426L;

    public static final QOspfCommand ospfCommand = new QOspfCommand("ospfCommand");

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

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath ospfId = createString("ospfId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QOspfCommand(String variable) {
        super(OspfCommand.class, forVariable(variable));
    }

    public QOspfCommand(Path<? extends OspfCommand> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOspfCommand(PathMetadata metadata) {
        super(OspfCommand.class, metadata);
    }

}

