package com.nettom.ace.ucmdb.domain.model.ipManagement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAdsl is a Querydsl query type for Adsl
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAdsl extends EntityPathBase<Adsl> {

    private static final long serialVersionUID = -538570535L;

    public static final QAdsl adsl = new QAdsl("adsl");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath bras = createString("bras");

    public final StringPath brasSubInterfaces = createString("brasSubInterfaces");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Integer> customerTelephoneNo = createNumber("customerTelephoneNo", Integer.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> innerVlan = createNumber("innerVlan", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath msanManagementIP = createString("msanManagementIP");

    public final StringPath msanName = createString("msanName");

    public final StringPath msanPort = createString("msanPort");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath remark = createString("remark");

    public final NumberPath<Integer> serviceVlan = createNumber("serviceVlan", Integer.class);

    public final StringPath staticIP = createString("staticIP");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QAdsl(String variable) {
        super(Adsl.class, forVariable(variable));
    }

    public QAdsl(Path<? extends Adsl> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAdsl(PathMetadata metadata) {
        super(Adsl.class, metadata);
    }

}

