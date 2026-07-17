package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAbstractPassiveElement is a Querydsl query type for AbstractPassiveElement
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAbstractPassiveElement extends EntityPathBase<AbstractPassiveElement> {

    private static final long serialVersionUID = 1870156777L;

    public static final QAbstractPassiveElement abstractPassiveElement = new QAbstractPassiveElement("abstractPassiveElement");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath category = createString("category");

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

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QAbstractPassiveElement(String variable) {
        super(AbstractPassiveElement.class, forVariable(variable));
    }

    public QAbstractPassiveElement(Path<? extends AbstractPassiveElement> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAbstractPassiveElement(PathMetadata metadata) {
        super(AbstractPassiveElement.class, metadata);
    }

}

