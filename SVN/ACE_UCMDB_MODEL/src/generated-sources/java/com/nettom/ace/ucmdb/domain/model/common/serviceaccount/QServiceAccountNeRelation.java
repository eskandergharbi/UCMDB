package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QServiceAccountNeRelation is a Querydsl query type for ServiceAccountNeRelation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QServiceAccountNeRelation extends EntityPathBase<ServiceAccountNeRelation> {

    private static final long serialVersionUID = -1961651867L;

    public static final QServiceAccountNeRelation serviceAccountNeRelation = new QServiceAccountNeRelation("serviceAccountNeRelation");

    public final com.nettom.ace.ucmdb.domain.model.common.customer.QNeRelation _super = new com.nettom.ace.ucmdb.domain.model.common.customer.QNeRelation(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath neId = _super.neId;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> neType = _super.neType;

    public final StringPath serviceAccount = createString("serviceAccount");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QServiceAccountNeRelation(String variable) {
        super(ServiceAccountNeRelation.class, forVariable(variable));
    }

    public QServiceAccountNeRelation(Path<? extends ServiceAccountNeRelation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QServiceAccountNeRelation(PathMetadata metadata) {
        super(ServiceAccountNeRelation.class, metadata);
    }

}

