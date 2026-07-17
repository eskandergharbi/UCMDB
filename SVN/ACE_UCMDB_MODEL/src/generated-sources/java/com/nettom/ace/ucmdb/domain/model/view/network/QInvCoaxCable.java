package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCoaxCable is a Querydsl query type for InvCoaxCable
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCoaxCable extends EntityPathBase<InvCoaxCable> {

    private static final long serialVersionUID = -344761781L;

    public static final QInvCoaxCable invCoaxCable = new QInvCoaxCable("invCoaxCable");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> innerDuct = createNumber("innerDuct", Integer.class);

    public final DateTimePath<java.time.LocalDateTime> installDate = createDateTime("installDate", java.time.LocalDateTime.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath operator = createString("operator");

    public final StringPath ospPathwayId = createString("ospPathwayId");

    public final StringPath ospPathwayName = createString("ospPathwayName");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public final StringPath workOrder = createString("workOrder");

    public QInvCoaxCable(String variable) {
        super(InvCoaxCable.class, forVariable(variable));
    }

    public QInvCoaxCable(Path<? extends InvCoaxCable> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCoaxCable(PathMetadata metadata) {
        super(InvCoaxCable.class, metadata);
    }

}

