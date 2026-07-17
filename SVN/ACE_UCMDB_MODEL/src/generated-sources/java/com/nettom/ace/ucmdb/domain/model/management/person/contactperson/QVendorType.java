package com.nettom.ace.ucmdb.domain.model.management.person.contactperson;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVendorType is a Querydsl query type for VendorType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVendorType extends EntityPathBase<VendorType> {

    private static final long serialVersionUID = -187573904L;

    public static final QVendorType vendorType = new QVendorType("vendorType");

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

    public final BooleanPath isReadOnly = createBoolean("isReadOnly");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QVendorType(String variable) {
        super(VendorType.class, forVariable(variable));
    }

    public QVendorType(Path<? extends VendorType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVendorType(PathMetadata metadata) {
        super(VendorType.class, metadata);
    }

}

