package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFixedLineDataServiceProfile is a Querydsl query type for FixedLineDataServiceProfile
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFixedLineDataServiceProfile extends EntityPathBase<FixedLineDataServiceProfile> {

    private static final long serialVersionUID = -1643627332L;

    public static final QFixedLineDataServiceProfile fixedLineDataServiceProfile = new QFixedLineDataServiceProfile("fixedLineDataServiceProfile");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final BooleanPath autoDiscovered = createBoolean("autoDiscovered");

    public final BooleanPath cbsUnlimited = createBoolean("cbsUnlimited");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final BooleanPath cirUnlimited = createBoolean("cirUnlimited");

    public final StringPath description = createString("description");

    public final BooleanPath disabled = createBoolean("disabled");

    public final NumberPath<Float> downstreamMaximumRate = createNumber("downstreamMaximumRate", Float.class);

    public final NumberPath<Float> downstreamMinimumRate = createNumber("downstreamMinimumRate", Float.class);

    public final DateTimePath<java.time.LocalDateTime> endDate = createDateTime("endDate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final BooleanPath isStandard = createBoolean("isStandard");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final BooleanPath pbsUnlimited = createBoolean("pbsUnlimited");

    public final BooleanPath pirUnlimited = createBoolean("pirUnlimited");

    public final StringPath profileName = createString("profileName");

    public final EnumPath<FixedLineDataServiceProfile.DataProfilType> profileType = createEnum("profileType", FixedLineDataServiceProfile.DataProfilType.class);

    public final DateTimePath<java.time.LocalDateTime> startDate = createDateTime("startDate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Float> upstreamMaximumRate = createNumber("upstreamMaximumRate", Float.class);

    public final NumberPath<Float> upstreamMinimumRate = createNumber("upstreamMinimumRate", Float.class);

    public QFixedLineDataServiceProfile(String variable) {
        super(FixedLineDataServiceProfile.class, forVariable(variable));
    }

    public QFixedLineDataServiceProfile(Path<? extends FixedLineDataServiceProfile> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFixedLineDataServiceProfile(PathMetadata metadata) {
        super(FixedLineDataServiceProfile.class, metadata);
    }

}

