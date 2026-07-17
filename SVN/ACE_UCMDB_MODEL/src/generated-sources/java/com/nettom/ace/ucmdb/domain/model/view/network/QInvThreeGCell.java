package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvThreeGCell is a Querydsl query type for InvThreeGCell
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvThreeGCell extends EntityPathBase<InvThreeGCell> {

    private static final long serialVersionUID = -547410022L;

    public static final QInvThreeGCell invThreeGCell = new QInvThreeGCell("invThreeGCell");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cellName = createString("cellName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology> cellTechnology = createEnum("cellTechnology", com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath lacId = createString("lacId");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath nodebId = createString("nodebId");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath racId = createString("racId");

    public final StringPath subNetStatus = createString("subNetStatus");

    public QInvThreeGCell(String variable) {
        super(InvThreeGCell.class, forVariable(variable));
    }

    public QInvThreeGCell(Path<? extends InvThreeGCell> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvThreeGCell(PathMetadata metadata) {
        super(InvThreeGCell.class, metadata);
    }

}

