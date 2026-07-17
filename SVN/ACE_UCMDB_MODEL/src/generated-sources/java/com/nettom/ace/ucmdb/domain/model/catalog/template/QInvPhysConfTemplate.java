package com.nettom.ace.ucmdb.domain.model.catalog.template;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvPhysConfTemplate is a Querydsl query type for InvPhysConfTemplate
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvPhysConfTemplate extends EntityPathBase<InvPhysConfTemplate> {

    private static final long serialVersionUID = -2033321175L;

    public static final QInvPhysConfTemplate invPhysConfTemplate = new QInvPhysConfTemplate("invPhysConfTemplate");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final BooleanPath default$ = createBoolean("default");

    public final StringPath equipmentModel = createString("equipmentModel");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvPhysConfTemplate(String variable) {
        super(InvPhysConfTemplate.class, forVariable(variable));
    }

    public QInvPhysConfTemplate(Path<? extends InvPhysConfTemplate> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvPhysConfTemplate(PathMetadata metadata) {
        super(InvPhysConfTemplate.class, metadata);
    }

}

