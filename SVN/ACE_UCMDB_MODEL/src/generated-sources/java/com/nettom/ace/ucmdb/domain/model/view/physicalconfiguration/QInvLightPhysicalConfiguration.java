package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvLightPhysicalConfiguration is a Querydsl query type for InvLightPhysicalConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvLightPhysicalConfiguration extends EntityPathBase<InvLightPhysicalConfiguration> {

    private static final long serialVersionUID = -928102615L;

    public static final QInvLightPhysicalConfiguration invLightPhysicalConfiguration = new QInvLightPhysicalConfiguration("invLightPhysicalConfiguration");

    public final StringPath assetType = createString("assetType");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath itemValue = createString("itemValue");

    public final StringPath modelIdentifier = createString("modelIdentifier");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeIndex = createString("nodeIndex");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeObjectId = createString("nodeObjectId");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath partNumber = createString("partNumber");

    public final StringPath poNumber = createString("poNumber");

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath siteId = createString("siteId");

    public final StringPath softwareVersion = createString("softwareVersion");

    public final StringPath technology = createString("technology");

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath vendorName = createString("vendorName");

    public final StringPath versionId = createString("versionId");

    public final StringPath zoneName = createString("zoneName");

    public QInvLightPhysicalConfiguration(String variable) {
        super(InvLightPhysicalConfiguration.class, forVariable(variable));
    }

    public QInvLightPhysicalConfiguration(Path<? extends InvLightPhysicalConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvLightPhysicalConfiguration(PathMetadata metadata) {
        super(InvLightPhysicalConfiguration.class, metadata);
    }

}

