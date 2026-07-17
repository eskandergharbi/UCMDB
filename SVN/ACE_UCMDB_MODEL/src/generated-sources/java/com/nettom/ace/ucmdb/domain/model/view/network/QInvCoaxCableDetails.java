package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCoaxCableDetails is a Querydsl query type for InvCoaxCableDetails
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCoaxCableDetails extends EntityPathBase<InvCoaxCableDetails> {

    private static final long serialVersionUID = 905778551L;

    public static final QInvCoaxCableDetails invCoaxCableDetails = new QInvCoaxCableDetails("invCoaxCableDetails");

    public final StringPath coaxPairName = createString("coaxPairName");

    public final StringPath coaxSubUnitName = createString("coaxSubUnitName");

    public final StringPath id = createString("id");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath versionId = createString("versionId");

    public QInvCoaxCableDetails(String variable) {
        super(InvCoaxCableDetails.class, forVariable(variable));
    }

    public QInvCoaxCableDetails(Path<? extends InvCoaxCableDetails> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCoaxCableDetails(PathMetadata metadata) {
        super(InvCoaxCableDetails.class, metadata);
    }

}

