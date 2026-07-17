package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeInterfaceStatus is a Querydsl query type for NodeInterfaceStatus
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeInterfaceStatus extends EntityPathBase<NodeInterfaceStatus> {

    private static final long serialVersionUID = 497917374L;

    public static final QNodeInterfaceStatus nodeInterfaceStatus = new QNodeInterfaceStatus("nodeInterfaceStatus");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final BooleanPath allowConnection = createBoolean("allowConnection");

    public final BooleanPath allowTraffic = createBoolean("allowTraffic");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QNodeInterfaceStatus(String variable) {
        super(NodeInterfaceStatus.class, forVariable(variable));
    }

    public QNodeInterfaceStatus(Path<? extends NodeInterfaceStatus> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeInterfaceStatus(PathMetadata metadata) {
        super(NodeInterfaceStatus.class, metadata);
    }

}

