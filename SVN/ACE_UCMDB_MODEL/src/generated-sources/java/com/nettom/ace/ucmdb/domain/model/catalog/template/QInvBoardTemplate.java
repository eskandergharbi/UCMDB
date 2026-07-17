package com.nettom.ace.ucmdb.domain.model.catalog.template;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvBoardTemplate is a Querydsl query type for InvBoardTemplate
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvBoardTemplate extends EntityPathBase<InvBoardTemplate> {

    private static final long serialVersionUID = -2073881369L;

    public static final QInvBoardTemplate invBoardTemplate = new QInvBoardTemplate("invBoardTemplate");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath boardType = createString("boardType");

    public final StringPath cartRidgeShelfTemplate = createString("cartRidgeShelfTemplate");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> indexOnSlot = createNumber("indexOnSlot", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath shefTemp = createString("shefTemp");

    public final NumberPath<Integer> slot = createNumber("slot", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvBoardTemplate(String variable) {
        super(InvBoardTemplate.class, forVariable(variable));
    }

    public QInvBoardTemplate(Path<? extends InvBoardTemplate> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvBoardTemplate(PathMetadata metadata) {
        super(InvBoardTemplate.class, metadata);
    }

}

