package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRepeaterType is a Querydsl query type for RepeaterType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRepeaterType extends EntityPathBase<RepeaterType> {

    private static final long serialVersionUID = 1549160382L;

    public static final QRepeaterType repeaterType = new QRepeaterType("repeaterType");

    public final EnumPath<RepeaterType.ConnectorType> connectorType = createEnum("connectorType", RepeaterType.ConnectorType.class);

    public final NumberPath<Float> depth = createNumber("depth", Float.class);

    public final NumberPath<Float> gain = createNumber("gain", Float.class);

    public final NumberPath<Float> height = createNumber("height", Float.class);

    public final StringPath id = createString("id");

    public final StringPath lowerFreqRange = createString("lowerFreqRange");

    public final NumberPath<Float> maxInputPower = createNumber("maxInputPower", Float.class);

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    public final NumberPath<Integer> operationalTemperature = createNumber("operationalTemperature", Integer.class);

    public final NumberPath<Float> outputPower = createNumber("outputPower", Float.class);

    public final NumberPath<Float> powerConsumption = createNumber("powerConsumption", Float.class);

    public final NumberPath<Float> ripple = createNumber("ripple", Float.class);

    public final StringPath upperFreqRange = createString("upperFreqRange");

    public final NumberPath<Float> weight = createNumber("weight", Float.class);

    public final NumberPath<Float> width = createNumber("width", Float.class);

    public QRepeaterType(String variable) {
        super(RepeaterType.class, forVariable(variable));
    }

    public QRepeaterType(Path<? extends RepeaterType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRepeaterType(PathMetadata metadata) {
        super(RepeaterType.class, metadata);
    }

}

