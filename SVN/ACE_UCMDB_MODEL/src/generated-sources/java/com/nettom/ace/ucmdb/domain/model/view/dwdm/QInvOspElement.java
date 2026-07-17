package com.nettom.ace.ucmdb.domain.model.view.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvOspElement is a Querydsl query type for InvOspElement
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvOspElement extends EntityPathBase<InvOspElement> {

    private static final long serialVersionUID = -2055756175L;

    public static final QInvOspElement invOspElement = new QInvOspElement("invOspElement");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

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

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvOspElement(String variable) {
        super(InvOspElement.class, forVariable(variable));
    }

    public QInvOspElement(Path<? extends InvOspElement> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvOspElement(PathMetadata metadata) {
        super(InvOspElement.class, metadata);
    }

}

