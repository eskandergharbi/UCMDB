package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCoaxCableType is a Querydsl query type for CoaxCableType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCoaxCableType extends EntityPathBase<CoaxCableType> {

    private static final long serialVersionUID = -1351937207L;

    public static final QCoaxCableType coaxCableType = new QCoaxCableType("coaxCableType");

    public final NumberPath<Double> attenuation = createNumber("attenuation", Double.class);

    public final NumberPath<Double> cableReel = createNumber("cableReel", Double.class);

    public final NumberPath<Integer> cableWeight = createNumber("cableWeight", Integer.class);

    public final NumberPath<Double> capacitance = createNumber("capacitance", Double.class);

    public final NumberPath<Double> coreDiameter = createNumber("coreDiameter", Double.class);

    public final NumberPath<Double> dielectricDiameter = createNumber("dielectricDiameter", Double.class);

    public final EnumPath<DielectricType> dielectricType = createEnum("dielectricType", DielectricType.class);

    public final NumberPath<Double> dielectricVelocityFactor = createNumber("dielectricVelocityFactor", Double.class);

    public final StringPath id = createString("id");

    public final NumberPath<Double> impedance = createNumber("impedance", Double.class);

    public final EnumPath<InnerConductor> innerConductor = createEnum("innerConductor", InnerConductor.class);

    public final BooleanPath isStandardType = createBoolean("isStandardType");

    public final StringPath manufacturer = createString("manufacturer");

    public final NumberPath<Integer> maxTemperature = createNumber("maxTemperature", Integer.class);

    public final NumberPath<Integer> minTemperature = createNumber("minTemperature", Integer.class);

    public final StringPath name = createString("name");

    public final NumberPath<Integer> noOfCoaxTubes = createNumber("noOfCoaxTubes", Integer.class);

    public final NumberPath<Integer> noOfQuads = createNumber("noOfQuads", Integer.class);

    public final NumberPath<Integer> numberOfCores = createNumber("numberOfCores", Integer.class);

    public final NumberPath<Integer> overallDiameter = createNumber("overallDiameter", Integer.class);

    public final NumberPath<Double> refMaxAttenuationFrequency = createNumber("refMaxAttenuationFrequency", Double.class);

    public final NumberPath<Double> shieldDiameter = createNumber("shieldDiameter", Double.class);

    public final EnumPath<ShieldType> shieldType = createEnum("shieldType", ShieldType.class);

    public final StringPath standardType = createString("standardType");

    public QCoaxCableType(String variable) {
        super(CoaxCableType.class, forVariable(variable));
    }

    public QCoaxCableType(Path<? extends CoaxCableType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCoaxCableType(PathMetadata metadata) {
        super(CoaxCableType.class, metadata);
    }

}

