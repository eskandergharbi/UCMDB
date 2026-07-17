package com.nettom.ace.ucmdb.domain.model.catalog.template;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvShelfTemplate is a Querydsl query type for InvShelfTemplate
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvShelfTemplate extends EntityPathBase<InvShelfTemplate> {

    private static final long serialVersionUID = -409075669L;

    public static final QInvShelfTemplate invShelfTemplate = new QInvShelfTemplate("invShelfTemplate");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cabinetTemp = createString("cabinetTemp");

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

    public final StringPath shelfType = createString("shelfType");

    public final NumberPath<Integer> startRu = createNumber("startRu", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvShelfTemplate(String variable) {
        super(InvShelfTemplate.class, forVariable(variable));
    }

    public QInvShelfTemplate(Path<? extends InvShelfTemplate> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvShelfTemplate(PathMetadata metadata) {
        super(InvShelfTemplate.class, metadata);
    }

}

