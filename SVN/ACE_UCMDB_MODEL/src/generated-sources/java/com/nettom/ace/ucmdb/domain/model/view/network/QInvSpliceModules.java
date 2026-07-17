package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvSpliceModules is a Querydsl query type for InvSpliceModules
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvSpliceModules extends EntityPathBase<InvSpliceModules> {

    private static final long serialVersionUID = -835300644L;

    public static final QInvSpliceModules invSpliceModules = new QInvSpliceModules("invSpliceModules");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final NumberPath<Long> nbOfSpliceEnclosures = createNumber("nbOfSpliceEnclosures", Long.class);

    public final StringPath netStatus = createString("netStatus");

    public final StringPath netStatusName = createString("netStatusName");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Long> shelfIndex = createNumber("shelfIndex", Long.class);

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath smoduleType = createString("smoduleType");

    public final StringPath spliceModuleTypeId = createString("spliceModuleTypeId");

    public final StringPath subNetStatus = createString("subNetStatus");

    public final StringPath versionId = createString("versionId");

    public QInvSpliceModules(String variable) {
        super(InvSpliceModules.class, forVariable(variable));
    }

    public QInvSpliceModules(Path<? extends InvSpliceModules> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvSpliceModules(PathMetadata metadata) {
        super(InvSpliceModules.class, metadata);
    }

}

