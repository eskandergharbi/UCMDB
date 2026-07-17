package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvELineHistory is a Querydsl query type for InvELineHistory
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvELineHistory extends EntityPathBase<InvELineHistory> {

    private static final long serialVersionUID = -566245174L;

    public static final QInvELineHistory invELineHistory = new QInvELineHistory("invELineHistory");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath description = createString("description");

    public final StringPath endNode = createString("endNode");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath identifier = createString("identifier");

    public final StringPath inCVlan = createString("inCVlan");

    public final StringPath inInterface = createString("inInterface");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath inSVlan = createString("inSVlan");

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath outCVlan = createString("outCVlan");

    public final StringPath outInterface = createString("outInterface");

    public final StringPath outSVlan = createString("outSVlan");

    public final StringPath siteComment = createString("siteComment");

    public final StringPath startNode = createString("startNode");

    public final StringPath startNodeType = createString("startNodeType");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QInvELineHistory(String variable) {
        super(InvELineHistory.class, forVariable(variable));
    }

    public QInvELineHistory(Path<? extends InvELineHistory> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvELineHistory(PathMetadata metadata) {
        super(InvELineHistory.class, metadata);
    }

}

