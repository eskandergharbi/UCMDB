package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QParameter is a Querydsl query type for Parameter
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QParameter extends EntityPathBase<Parameter> {

    private static final long serialVersionUID = -2044355965L;

    public static final QParameter parameter = new QParameter("parameter");

    public final StringPath command = createString("command");

    public final StringPath descriptor = createString("descriptor");

    public final StringPath displayName = createString("displayName");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertDate = createDateTime("insertDate", java.time.LocalDateTime.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final NumberPath<Integer> maxValue = createNumber("maxValue", Integer.class);

    public final NumberPath<Integer> minValue = createNumber("minValue", Integer.class);

    public final EnumPath<QosConfigurationEnums.ParameterType> parameterType = createEnum("parameterType", QosConfigurationEnums.ParameterType.class);

    public final NumberPath<Integer> paramterIndex = createNumber("paramterIndex", Integer.class);

    public final StringPath possibleValues = createString("possibleValues");

    public final DateTimePath<java.util.Date> updateDate = createDateTime("updateDate", java.util.Date.class);

    public final StringPath updatedBy = createString("updatedBy");

    public QParameter(String variable) {
        super(Parameter.class, forVariable(variable));
    }

    public QParameter(Path<? extends Parameter> path) {
        super(path.getType(), path.getMetadata());
    }

    public QParameter(PathMetadata metadata) {
        super(Parameter.class, metadata);
    }

}

