package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvFOCableDetails is a Querydsl query type for InvFOCableDetails
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvFOCableDetails extends EntityPathBase<InvFOCableDetails> {

    private static final long serialVersionUID = -730100931L;

    public static final QInvFOCableDetails invFOCableDetails = new QInvFOCableDetails("invFOCableDetails");

    public final StringPath foBufferTubeName = createString("foBufferTubeName");

    public final StringPath fostrandName = createString("fostrandName");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath status = createString("status");

    public final StringPath versionId = createString("versionId");

    public QInvFOCableDetails(String variable) {
        super(InvFOCableDetails.class, forVariable(variable));
    }

    public QInvFOCableDetails(Path<? extends InvFOCableDetails> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvFOCableDetails(PathMetadata metadata) {
        super(InvFOCableDetails.class, metadata);
    }

}

