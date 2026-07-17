package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvPhysicalConfiguration is a Querydsl query type for InvPhysicalConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvPhysicalConfiguration extends EntityPathBase<InvPhysicalConfiguration> {

    private static final long serialVersionUID = -264083425L;

    public static final QInvPhysicalConfiguration invPhysicalConfiguration = new QInvPhysicalConfiguration("invPhysicalConfiguration");

    public final StringPath adminStatus = createString("adminStatus");

    public final StringPath assetType = createString("assetType");

    public final NumberPath<Integer> cabinetIndex = createNumber("cabinetIndex", Integer.class);

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> interfaceIndex = createNumber("interfaceIndex", Integer.class);

    public final StringPath interfaceStatus = createString("interfaceStatus");

    public final StringPath interfaceType = createString("interfaceType");

    public final StringPath itemValue = createString("itemValue");

    public final StringPath modelIdentifier = createString("modelIdentifier");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeIndex = createString("nodeIndex");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeObjectId = createString("nodeObjectId");

    public final StringPath nodeState = createString("nodeState");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath partNumber = createString("partNumber");

    public final StringPath poNumber = createString("poNumber");

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath sfpDescription = createString("sfpDescription");

    public final NumberPath<Integer> shelfindex = createNumber("shelfindex", Integer.class);

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Integer> slot = createNumber("slot", Integer.class);

    public final NumberPath<Integer> slotIndex = createNumber("slotIndex", Integer.class);

    public final StringPath softwareVersion = createString("softwareVersion");

    public final StringPath technology = createString("technology");

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath vendorName = createString("vendorName");

    public final StringPath versionId = createString("versionId");

    public final StringPath zoneName = createString("zoneName");

    public QInvPhysicalConfiguration(String variable) {
        super(InvPhysicalConfiguration.class, forVariable(variable));
    }

    public QInvPhysicalConfiguration(Path<? extends InvPhysicalConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvPhysicalConfiguration(PathMetadata metadata) {
        super(InvPhysicalConfiguration.class, metadata);
    }

}

