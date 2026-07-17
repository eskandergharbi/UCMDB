package com.nettom.ace.ucmdb.domain.model.catalog.template;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCartRidgeTemplate is a Querydsl query type for InvCartRidgeTemplate
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCartRidgeTemplate extends EntityPathBase<InvCartRidgeTemplate> {

    private static final long serialVersionUID = -1315699476L;

    public static final QInvCartRidgeTemplate invCartRidgeTemplate = new QInvCartRidgeTemplate("invCartRidgeTemplate");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cabinetTemp = createString("cabinetTemp");

    public final StringPath cartRidgeType = createString("cartRidgeType");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> shelfIndex = createNumber("shelfIndex", Integer.class);

    public final NumberPath<Integer> startRu = createNumber("startRu", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvCartRidgeTemplate(String variable) {
        super(InvCartRidgeTemplate.class, forVariable(variable));
    }

    public QInvCartRidgeTemplate(Path<? extends InvCartRidgeTemplate> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCartRidgeTemplate(PathMetadata metadata) {
        super(InvCartRidgeTemplate.class, metadata);
    }

}

