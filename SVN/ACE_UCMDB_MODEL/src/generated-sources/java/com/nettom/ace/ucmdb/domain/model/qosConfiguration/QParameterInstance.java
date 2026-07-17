package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QParameterInstance is a Querydsl query type for ParameterInstance
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QParameterInstance extends EntityPathBase<ParameterInstance> {

    private static final long serialVersionUID = -1075748808L;

    public static final QParameterInstance parameterInstance = new QParameterInstance("parameterInstance");

    public final StringPath commandInstance = createString("commandInstance");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertDate = createDateTime("insertDate", java.time.LocalDateTime.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final StringPath parameter = createString("parameter");

    public final StringPath parameterValue = createString("parameterValue");

    public final DateTimePath<java.time.LocalDateTime> updateDate = createDateTime("updateDate", java.time.LocalDateTime.class);

    public final StringPath updatedBy = createString("updatedBy");

    public QParameterInstance(String variable) {
        super(ParameterInstance.class, forVariable(variable));
    }

    public QParameterInstance(Path<? extends ParameterInstance> path) {
        super(path.getType(), path.getMetadata());
    }

    public QParameterInstance(PathMetadata metadata) {
        super(ParameterInstance.class, metadata);
    }

}

