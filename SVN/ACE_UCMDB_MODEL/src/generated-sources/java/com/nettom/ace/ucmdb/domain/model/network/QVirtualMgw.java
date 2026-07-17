package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVirtualMgw is a Querydsl query type for VirtualMgw
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVirtualMgw extends EntityPathBase<VirtualMgw> {

    private static final long serialVersionUID = -442655303L;

    public static final QVirtualMgw virtualMgw = new QVirtualMgw("virtualMgw");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath mgw = createString("mgw");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath value = createString("value");

    public QVirtualMgw(String variable) {
        super(VirtualMgw.class, forVariable(variable));
    }

    public QVirtualMgw(Path<? extends VirtualMgw> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVirtualMgw(PathMetadata metadata) {
        super(VirtualMgw.class, metadata);
    }

}

