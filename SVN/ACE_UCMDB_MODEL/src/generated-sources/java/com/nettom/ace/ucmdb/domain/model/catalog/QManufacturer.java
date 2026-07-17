package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QManufacturer is a Querydsl query type for Manufacturer
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QManufacturer extends EntityPathBase<Manufacturer> {

    private static final long serialVersionUID = 1427125421L;

    public static final QManufacturer manufacturer = new QManufacturer("manufacturer");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final StringPath address = createString("address");

    public final StringPath catalogId = createString("catalogId");

    public final BooleanPath default$ = createBoolean("default");

    public final StringPath email = createString("email");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath phone = createString("phone");

    public final StringPath shortName = createString("shortName");

    public final StringPath vendorTypeId = createString("vendorTypeId");

    public QManufacturer(String variable) {
        super(Manufacturer.class, forVariable(variable));
    }

    public QManufacturer(Path<? extends Manufacturer> path) {
        super(path.getType(), path.getMetadata());
    }

    public QManufacturer(PathMetadata metadata) {
        super(Manufacturer.class, metadata);
    }

}

