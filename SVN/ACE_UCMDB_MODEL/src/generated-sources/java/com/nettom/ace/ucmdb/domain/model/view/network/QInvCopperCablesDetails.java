package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCopperCablesDetails is a Querydsl query type for InvCopperCablesDetails
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCopperCablesDetails extends EntityPathBase<InvCopperCablesDetails> {

    private static final long serialVersionUID = 483722660L;

    public static final QInvCopperCablesDetails invCopperCablesDetails = new QInvCopperCablesDetails("invCopperCablesDetails");

    public final StringPath colorStr = createString("colorStr");

    public final StringPath copperCableName = createString("copperCableName");

    public final StringPath copperSubUnitName = createString("copperSubUnitName");

    public final StringPath id = createString("id");

    public final StringPath info = createString("info");

    public final StringPath name = createString("name");

    public final StringPath operationalStatus = createString("operationalStatus");

    public final StringPath port1Type = createString("port1Type");

    public final StringPath port2Type = createString("port2Type");

    public final StringPath subNetStatus = createString("subNetStatus");

    public final StringPath subunitid = createString("subunitid");

    public final StringPath trlinkid = createString("trlinkid");

    public final StringPath versionId = createString("versionId");

    public QInvCopperCablesDetails(String variable) {
        super(InvCopperCablesDetails.class, forVariable(variable));
    }

    public QInvCopperCablesDetails(Path<? extends InvCopperCablesDetails> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCopperCablesDetails(PathMetadata metadata) {
        super(InvCopperCablesDetails.class, metadata);
    }

}

