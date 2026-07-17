package com.nettom.ace.ucmdb.domain.model.network.zone;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNpsArea is a Querydsl query type for NpsArea
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNpsArea extends EntityPathBase<NpsArea> {

    private static final long serialVersionUID = 1378614147L;

    public static final QNpsArea npsArea = new QNpsArea("npsArea");

    public final StringPath abbreviation = createString("abbreviation");

    public final NumberPath<Integer> areaLevel = createNumber("areaLevel", Integer.class);

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath networkId = createString("networkId");

    public final StringPath parentAreaId = createString("parentAreaId");

    public QNpsArea(String variable) {
        super(NpsArea.class, forVariable(variable));
    }

    public QNpsArea(Path<? extends NpsArea> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNpsArea(PathMetadata metadata) {
        super(NpsArea.class, metadata);
    }

}

