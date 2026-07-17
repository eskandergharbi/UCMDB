package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvManufacturer is a Querydsl query type for InvManufacturer
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvManufacturer extends EntityPathBase<InvManufacturer> {

    private static final long serialVersionUID = 24165579L;

    public static final QInvManufacturer invManufacturer = new QInvManufacturer("invManufacturer");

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

    public QInvManufacturer(String variable) {
        super(InvManufacturer.class, forVariable(variable));
    }

    public QInvManufacturer(Path<? extends InvManufacturer> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvManufacturer(PathMetadata metadata) {
        super(InvManufacturer.class, metadata);
    }

}

