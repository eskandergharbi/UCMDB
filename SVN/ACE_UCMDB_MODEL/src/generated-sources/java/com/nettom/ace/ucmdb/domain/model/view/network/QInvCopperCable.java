package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCopperCable is a Querydsl query type for InvCopperCable
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCopperCable extends EntityPathBase<InvCopperCable> {

    private static final long serialVersionUID = 1859876949L;

    public static final QInvCopperCable invCopperCable = new QInvCopperCable("invCopperCable");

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

    public QInvCopperCable(String variable) {
        super(InvCopperCable.class, forVariable(variable));
    }

    public QInvCopperCable(Path<? extends InvCopperCable> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCopperCable(PathMetadata metadata) {
        super(InvCopperCable.class, metadata);
    }

}

