package com.nettom.ace.ucmdb.domain.model.common.kpi;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNepKqi is a Querydsl query type for NepKqi
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNepKqi extends EntityPathBase<NepKqi> {

    private static final long serialVersionUID = -1232595632L;

    public static final QNepKqi nepKqi = new QNepKqi("nepKqi");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath affectedCI = createString("affectedCI");

    public final StringPath assignmentTeam = createString("assignmentTeam");

    public final StringPath buisnessRuleDescription = createString("buisnessRuleDescription");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final EnumPath<NepKqiDescriptionTemplate> descriptionTemplate = createEnum("descriptionTemplate", NepKqiDescriptionTemplate.class);

    public final StringPath displayName = createString("displayName");

    public final StringPath domain = createString("domain");

    public final StringPath email = createString("email");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final EnumPath<NepKqiBehavior> kqiBehavior = createEnum("kqiBehavior", NepKqiBehavior.class);

    public final EnumPath<NepKqiCategory> kqiCategory = createEnum("kqiCategory", NepKqiCategory.class);

    public final EnumPath<NepKqiClassification> kqiClassification = createEnum("kqiClassification", NepKqiClassification.class);

    public final StringPath kqiLevel = createString("kqiLevel");

    public final EnumPath<NepKqiType> kqiType = createEnum("kqiType", NepKqiType.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath netype = createString("netype");

    public final BooleanPath openTicket = createBoolean("openTicket");

    public final EnumPath<OperationalStatus> planningOperational = createEnum("planningOperational", OperationalStatus.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QNepKqi(String variable) {
        super(NepKqi.class, forVariable(variable));
    }

    public QNepKqi(Path<? extends NepKqi> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNepKqi(PathMetadata metadata) {
        super(NepKqi.class, metadata);
    }

}

