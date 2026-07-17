package com.nettom.ace.ucmdb.domain.model.ipManagement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIll is a Querydsl query type for Ill
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIll extends EntityPathBase<Ill> {

    private static final long serialVersionUID = 1645202668L;

    public static final QIll ill = new QIll("ill");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath accountNumber = createString("accountNumber");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath customerIP = createString("customerIP");

    public final StringPath customerName = createString("customerName");

    public final DateTimePath<java.time.LocalDateTime> dateOfService = createDateTime("dateOfService", java.time.LocalDateTime.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath fullName = createString("fullName");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath networkRouted = createString("networkRouted");

    public final StringPath omanTelIP = createString("omanTelIP");

    public final StringPath remark = createString("remark");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QIll(String variable) {
        super(Ill.class, forVariable(variable));
    }

    public QIll(Path<? extends Ill> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIll(PathMetadata metadata) {
        super(Ill.class, metadata);
    }

}

