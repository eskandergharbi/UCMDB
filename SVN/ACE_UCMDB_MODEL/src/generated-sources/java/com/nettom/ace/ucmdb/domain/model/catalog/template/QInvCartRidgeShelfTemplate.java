package com.nettom.ace.ucmdb.domain.model.catalog.template;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCartRidgeShelfTemplate is a Querydsl query type for InvCartRidgeShelfTemplate
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCartRidgeShelfTemplate extends EntityPathBase<InvCartRidgeShelfTemplate> {

    private static final long serialVersionUID = 2076771218L;

    public static final QInvCartRidgeShelfTemplate invCartRidgeShelfTemplate = new QInvCartRidgeShelfTemplate("invCartRidgeShelfTemplate");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cartRidgeTemp = createString("cartRidgeTemp");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> indexOnCartRidge = createNumber("indexOnCartRidge", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath shelfType = createString("shelfType");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvCartRidgeShelfTemplate(String variable) {
        super(InvCartRidgeShelfTemplate.class, forVariable(variable));
    }

    public QInvCartRidgeShelfTemplate(Path<? extends InvCartRidgeShelfTemplate> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCartRidgeShelfTemplate(PathMetadata metadata) {
        super(InvCartRidgeShelfTemplate.class, metadata);
    }

}

