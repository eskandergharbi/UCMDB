package com.nettom.ace.ucmdb.domain.model.network.mpls;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMplsExplicitPath is a Querydsl query type for MplsExplicitPath
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMplsExplicitPath extends EntityPathBase<MplsExplicitPath> {

    private static final long serialVersionUID = 993031744L;

    public static final QMplsExplicitPath mplsExplicitPath = new QMplsExplicitPath("mplsExplicitPath");

    public final StringPath id = createString("id");

    public final BooleanPath isApplyed = createBoolean("isApplyed");

    public final StringPath mplsConfigurationId = createString("mplsConfigurationId");

    public final StringPath pathName = createString("pathName");

    public QMplsExplicitPath(String variable) {
        super(MplsExplicitPath.class, forVariable(variable));
    }

    public QMplsExplicitPath(Path<? extends MplsExplicitPath> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMplsExplicitPath(PathMetadata metadata) {
        super(MplsExplicitPath.class, metadata);
    }

}

