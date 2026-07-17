package com.nettom.ace.ucmdb.domain.model.view.ipmpls;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvIPVRFRecords is a Querydsl query type for InvIPVRFRecords
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvIPVRFRecords extends EntityPathBase<InvIPVRFRecords> {

    private static final long serialVersionUID = 670922549L;

    public static final QInvIPVRFRecords invIPVRFRecords = new QInvIPVRFRecords("invIPVRFRecords");

    public final StringPath age = createString("age");

    public final StringPath description = createString("description");

    public final StringPath destIp = createString("destIp");

    public final StringPath destMask = createString("destMask");

    public final StringPath id = createString("id");

    public final StringPath interfaceName = createString("interfaceName");

    public final StringPath ipAddress = createString("ipAddress");

    public final NumberPath<Double> metric = createNumber("metric", Double.class);

    public final StringPath nextHopIp = createString("nextHopIp");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath rd = createString("rd");

    public final StringPath routerName = createString("routerName");

    public final StringPath routingProtocolType = createString("routingProtocolType");

    public final StringPath srcInterface = createString("srcInterface");

    public final StringPath status = createString("status");

    public final StringPath versionId = createString("versionId");

    public final StringPath vpnName = createString("vpnName");

    public QInvIPVRFRecords(String variable) {
        super(InvIPVRFRecords.class, forVariable(variable));
    }

    public QInvIPVRFRecords(Path<? extends InvIPVRFRecords> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvIPVRFRecords(PathMetadata metadata) {
        super(InvIPVRFRecords.class, metadata);
    }

}

