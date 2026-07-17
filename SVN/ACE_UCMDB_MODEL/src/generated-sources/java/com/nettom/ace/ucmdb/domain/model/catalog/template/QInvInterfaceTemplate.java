package com.nettom.ace.ucmdb.domain.model.catalog.template;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvInterfaceTemplate is a Querydsl query type for InvInterfaceTemplate
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvInterfaceTemplate extends EntityPathBase<InvInterfaceTemplate> {

    private static final long serialVersionUID = -1423473478L;

    public static final QInvInterfaceTemplate invInterfaceTemplate = new QInvInterfaceTemplate("invInterfaceTemplate");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath boardTemp = createString("boardTemp");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> indexOnBoard = createNumber("indexOnBoard", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> nodeInterfaceType = createEnum("nodeInterfaceType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvInterfaceTemplate(String variable) {
        super(InvInterfaceTemplate.class, forVariable(variable));
    }

    public QInvInterfaceTemplate(Path<? extends InvInterfaceTemplate> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvInterfaceTemplate(PathMetadata metadata) {
        super(InvInterfaceTemplate.class, metadata);
    }

}

