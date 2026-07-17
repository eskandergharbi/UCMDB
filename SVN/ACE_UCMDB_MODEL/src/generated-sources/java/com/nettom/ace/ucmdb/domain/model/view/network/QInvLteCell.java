package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvLteCell is a Querydsl query type for InvLteCell
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvLteCell extends EntityPathBase<InvLteCell> {

    private static final long serialVersionUID = 132477200L;

    public static final QInvLteCell invLteCell = new QInvLteCell("invLteCell");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell.DuplexMode> cellDuplexingMode = createEnum("cellDuplexingMode", com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell.DuplexMode.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology> cellTechnology = createEnum("cellTechnology", com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Long> downlinkEarfcn = createNumber("downlinkEarfcn", Long.class);

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath enodeb = createString("enodeb");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath mimoConfiguration = createString("mimoConfiguration");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath tacName = createString("tacName");

    public final StringPath trackingArea = createString("trackingArea");

    public QInvLteCell(String variable) {
        super(InvLteCell.class, forVariable(variable));
    }

    public QInvLteCell(Path<? extends InvLteCell> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvLteCell(PathMetadata metadata) {
        super(InvLteCell.class, metadata);
    }

}

