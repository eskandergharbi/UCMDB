package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QCramerCircuitDetails is a Querydsl query type for CramerCircuitDetails
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCramerCircuitDetails extends EntityPathBase<CramerCircuitDetails> {

    private static final long serialVersionUID = -1431579416L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QCramerCircuitDetails cramerCircuitDetails = new QCramerCircuitDetails("cramerCircuitDetails");

    public final QCircuitDetailsIdentifier detailsIdentifier;

    public final StringPath leasedStatus = createString("leasedStatus");

    public final StringPath rootCircuitStatus = createString("rootCircuitStatus");

    public final StringPath supplierReference = createString("supplierReference");

    public QCramerCircuitDetails(String variable) {
        this(CramerCircuitDetails.class, forVariable(variable), INITS);
    }

    public QCramerCircuitDetails(Path<? extends CramerCircuitDetails> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QCramerCircuitDetails(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QCramerCircuitDetails(PathMetadata metadata, PathInits inits) {
        this(CramerCircuitDetails.class, metadata, inits);
    }

    public QCramerCircuitDetails(Class<? extends CramerCircuitDetails> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.detailsIdentifier = inits.isInitialized("detailsIdentifier") ? new QCircuitDetailsIdentifier(forProperty("detailsIdentifier")) : null;
    }

}

