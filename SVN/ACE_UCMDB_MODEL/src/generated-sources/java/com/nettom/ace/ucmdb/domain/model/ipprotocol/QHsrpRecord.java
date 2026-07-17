package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHsrpRecord is a Querydsl query type for HsrpRecord
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHsrpRecord extends EntityPathBase<HsrpRecord> {

    private static final long serialVersionUID = -1479521598L;

    public static final QHsrpRecord hsrpRecord = new QHsrpRecord("hsrpRecord");

    public final QIpInterfaceProtocol _super = new QIpInterfaceProtocol(this);

    public final StringPath authentication = createString("authentication");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final BooleanPath hasDefaultGroup = createBoolean("hasDefaultGroup");

    public final BooleanPath hasDefaultPriority = createBoolean("hasDefaultPriority");

    public final NumberPath<Integer> hsrpGroup = createNumber("hsrpGroup", Integer.class);

    public final StringPath hsrpId = createString("hsrpId");

    public final NumberPath<Integer> hsrpPriority = createNumber("hsrpPriority", Integer.class);

    public final EnumPath<HsrpRecord.HsrpType> hsrpType = createEnum("hsrpType", HsrpRecord.HsrpType.class);

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath nepInterfaceId = _super.nepInterfaceId;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath parentInterfaceId = _super.parentInterfaceId;

    public final NumberPath<Integer> reduction = createNumber("reduction", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath track = createString("track");

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final NumberPath<Long> vlanId = _super.vlanId;

    public QHsrpRecord(String variable) {
        super(HsrpRecord.class, forVariable(variable));
    }

    public QHsrpRecord(Path<? extends HsrpRecord> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHsrpRecord(PathMetadata metadata) {
        super(HsrpRecord.class, metadata);
    }

}

