package com.nettom.ace.ucmdb.domain.model.view.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvServiceArea is a Querydsl query type for InvServiceArea
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvServiceArea extends EntityPathBase<InvServiceArea> {

    private static final long serialVersionUID = 669307348L;

    public static final QInvServiceArea invServiceArea = new QInvServiceArea("invServiceArea");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath lac = createString("lac");

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath objectId = createString("objectId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QInvServiceArea(String variable) {
        super(InvServiceArea.class, forVariable(variable));
    }

    public QInvServiceArea(Path<? extends InvServiceArea> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvServiceArea(PathMetadata metadata) {
        super(InvServiceArea.class, metadata);
    }

}

