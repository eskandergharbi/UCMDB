package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvVrf is a Querydsl query type for InvVrf
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvVrf extends EntityPathBase<InvVrf> {

    private static final long serialVersionUID = 783912923L;

    public static final QInvVrf invVrf = new QInvVrf("invVrf");

    public final StringPath assignedBy = createString("assignedBy");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath identifier = createString("identifier");

    public final StringPath insertDate = createString("insertDate");

    public final StringPath ipAddress = createString("ipAddress");

    public final StringPath mask = createString("mask");

    public final StringPath name = createString("name");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> neType = createEnum("neType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath owner = createString("owner");

    public final StringPath rd = createString("rd");

    public final StringPath rtExport = createString("rtExport");

    public final StringPath rtImport = createString("rtImport");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology> technologie = createEnum("technologie", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final StringPath vlanId = createString("vlanId");

    public final StringPath vrfLevel = createString("vrfLevel");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus> vrfStatus = createEnum("vrfStatus", com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus.class);

    public final StringPath zone = createString("zone");

    public QInvVrf(String variable) {
        super(InvVrf.class, forVariable(variable));
    }

    public QInvVrf(Path<? extends InvVrf> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvVrf(PathMetadata metadata) {
        super(InvVrf.class, metadata);
    }

}

