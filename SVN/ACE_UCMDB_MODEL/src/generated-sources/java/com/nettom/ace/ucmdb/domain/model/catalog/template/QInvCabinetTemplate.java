package com.nettom.ace.ucmdb.domain.model.catalog.template;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCabinetTemplate is a Querydsl query type for InvCabinetTemplate
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCabinetTemplate extends EntityPathBase<InvCabinetTemplate> {

    private static final long serialVersionUID = -228280167L;

    public static final QInvCabinetTemplate invCabinetTemplate = new QInvCabinetTemplate("invCabinetTemplate");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final NumberPath<Integer> cabinetIndex = createNumber("cabinetIndex", Integer.class);

    public final StringPath cabinetType = createString("cabinetType");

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

    public final StringPath physConfTemp = createString("physConfTemp");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvCabinetTemplate(String variable) {
        super(InvCabinetTemplate.class, forVariable(variable));
    }

    public QInvCabinetTemplate(Path<? extends InvCabinetTemplate> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCabinetTemplate(PathMetadata metadata) {
        super(InvCabinetTemplate.class, metadata);
    }

}

