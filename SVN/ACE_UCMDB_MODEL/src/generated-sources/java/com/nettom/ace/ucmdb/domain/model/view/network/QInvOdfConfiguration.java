package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvOdfConfiguration is a Querydsl query type for InvOdfConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvOdfConfiguration extends EntityPathBase<InvOdfConfiguration> {

    private static final long serialVersionUID = -266858444L;

    public static final QInvOdfConfiguration invOdfConfiguration = new QInvOdfConfiguration("invOdfConfiguration");

    public final StringPath category = createString("category");

    public final NumberPath<Long> columnIndex = createNumber("columnIndex", Long.class);

    public final NumberPath<Long> columnSize = createNumber("columnSize", Long.class);

    public final StringPath id = createString("id");

    public final NumberPath<Long> magazinePortNumber = createNumber("magazinePortNumber", Long.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath odfCabinetName = createString("odfCabinetName");

    public final StringPath odfMagazineName = createString("odfMagazineName");

    public final StringPath odfTypeName = createString("odfTypeName");

    public final NumberPath<Long> rowIndex = createNumber("rowIndex", Long.class);

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath versionId = createString("versionId");

    public QInvOdfConfiguration(String variable) {
        super(InvOdfConfiguration.class, forVariable(variable));
    }

    public QInvOdfConfiguration(Path<? extends InvOdfConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvOdfConfiguration(PathMetadata metadata) {
        super(InvOdfConfiguration.class, metadata);
    }

}

