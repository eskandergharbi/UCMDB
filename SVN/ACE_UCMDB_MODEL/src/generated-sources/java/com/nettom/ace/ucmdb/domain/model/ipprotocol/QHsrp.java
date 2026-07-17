package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHsrp is a Querydsl query type for Hsrp
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHsrp extends EntityPathBase<Hsrp> {

    private static final long serialVersionUID = -2011610351L;

    public static final QHsrp hsrp = new QHsrp("hsrp");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath hsrpIp = createString("hsrpIp");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QHsrp(String variable) {
        super(Hsrp.class, forVariable(variable));
    }

    public QHsrp(Path<? extends Hsrp> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHsrp(PathMetadata metadata) {
        super(Hsrp.class, metadata);
    }

}

