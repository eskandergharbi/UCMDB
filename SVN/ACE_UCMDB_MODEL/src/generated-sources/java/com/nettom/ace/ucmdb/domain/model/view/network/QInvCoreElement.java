package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCoreElement is a Querydsl query type for InvCoreElement
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCoreElement extends EntityPathBase<InvCoreElement> {

    private static final long serialVersionUID = 2073529358L;

    public static final QInvCoreElement invCoreElement = new QInvCoreElement("invCoreElement");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath ggsn = createString("ggsn");

    public final StringPath hlr = createString("hlr");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath ipAddress = createString("ipAddress");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath mgw = createString("mgw");

    public final StringPath mme = createString("mme");

    public final StringPath mss = createString("mss");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath operatorName = createString("operatorName");

    public final StringPath pgw = createString("pgw");

    public final StringPath preCfg = createString("preCfg");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath sgsn = createString("sgsn");

    public final StringPath sgw = createString("sgw");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath softSwitch = createString("softSwitch");

    public final StringPath stp = createString("stp");

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvCoreElement(String variable) {
        super(InvCoreElement.class, forVariable(variable));
    }

    public QInvCoreElement(Path<? extends InvCoreElement> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCoreElement(PathMetadata metadata) {
        super(InvCoreElement.class, metadata);
    }

}

