package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIsisPreference is a Querydsl query type for IsisPreference
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIsisPreference extends EntityPathBase<IsisPreference> {

    private static final long serialVersionUID = -1906463034L;

    public static final QIsisPreference isisPreference = new QIsisPreference("isisPreference");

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

    public final StringPath isisId = createString("isisId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> preference = createNumber("preference", Integer.class);

    public final StringPath preferencePolicyName = createString("preferencePolicyName");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QIsisPreference(String variable) {
        super(IsisPreference.class, forVariable(variable));
    }

    public QIsisPreference(Path<? extends IsisPreference> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIsisPreference(PathMetadata metadata) {
        super(IsisPreference.class, metadata);
    }

}

