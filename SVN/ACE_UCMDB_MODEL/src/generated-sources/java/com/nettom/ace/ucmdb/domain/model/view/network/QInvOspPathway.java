package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvOspPathway is a Querydsl query type for InvOspPathway
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvOspPathway extends EntityPathBase<InvOspPathway> {

    private static final long serialVersionUID = 1307794477L;

    public static final QInvOspPathway invOspPathway = new QInvOspPathway("invOspPathway");

    public final StringPath coordinates = createString("coordinates");

    public final NumberPath<Integer> countOfInnerDucts = createNumber("countOfInnerDucts", Integer.class);

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> installDate = createDateTime("installDate", java.time.LocalDateTime.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath operatorName = createString("operatorName");

    public final StringPath opType = createString("opType");

    public final StringPath osppathwaytypeId = createString("osppathwaytypeId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site1Id = createString("site1Id");

    public final StringPath site2Id = createString("site2Id");

    public final StringPath siteName1 = createString("siteName1");

    public final StringPath siteName2 = createString("siteName2");

    public final StringPath versionId = createString("versionId");

    public final StringPath workOrder = createString("workOrder");

    public QInvOspPathway(String variable) {
        super(InvOspPathway.class, forVariable(variable));
    }

    public QInvOspPathway(Path<? extends InvOspPathway> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvOspPathway(PathMetadata metadata) {
        super(InvOspPathway.class, metadata);
    }

}

