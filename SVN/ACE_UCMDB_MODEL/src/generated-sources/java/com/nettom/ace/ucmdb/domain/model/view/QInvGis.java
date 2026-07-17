package com.nettom.ace.ucmdb.domain.model.view;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvGis is a Querydsl query type for InvGis
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvGis extends EntityPathBase<InvGis> {

    private static final long serialVersionUID = 281074882L;

    public static final QInvGis invGis = new QInvGis("invGis");

    public final StringPath address = createString("address");

    public final StringPath id = createString("id");

    public final StringPath moName = createString("moName");

    public final StringPath name = createString("name");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath versionId = createString("versionId");

    public final StringPath zoneName = createString("zoneName");

    public QInvGis(String variable) {
        super(InvGis.class, forVariable(variable));
    }

    public QInvGis(Path<? extends InvGis> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvGis(PathMetadata metadata) {
        super(InvGis.class, metadata);
    }

}

