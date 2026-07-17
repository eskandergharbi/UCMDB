package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFoCableType is a Querydsl query type for FoCableType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFoCableType extends EntityPathBase<FoCableType> {

    private static final long serialVersionUID = -1215791069L;

    public static final QFoCableType foCableType = new QFoCableType("foCableType");

    public final NumberPath<Float> attenuationFactor = createNumber("attenuationFactor", Float.class);

    public final NumberPath<Float> cableLength = createNumber("cableLength", Float.class);

    public final StringPath cableType = createString("cableType");

    public final NumberPath<Float> cableWeight = createNumber("cableWeight", Float.class);

    public final NumberPath<Float> chromaticDispersion = createNumber("chromaticDispersion", Float.class);

    public final NumberPath<Float> chromaticDispersionSlope = createNumber("chromaticDispersionSlope", Float.class);

    public final NumberPath<Float> connectorLoss = createNumber("connectorLoss", Float.class);

    public final NumberPath<Integer> countOfMultiModeFiberOptic = createNumber("countOfMultiModeFiberOptic", Integer.class);

    public final NumberPath<Integer> countOfSingleModeFiber = createNumber("countOfSingleModeFiber", Integer.class);

    public final NumberPath<Float> effectiveCoreArea = createNumber("effectiveCoreArea", Float.class);

    public final StringPath elementDescription = createString("elementDescription");

    public final StringPath id = createString("id");

    public final StringPath internalPartNumber = createString("internalPartNumber");

    public final StringPath manufacturerId = createString("manufacturerId");

    public final NumberPath<Float> maxBend = createNumber("maxBend", Float.class);

    public final NumberPath<Float> minBend = createNumber("minBend", Float.class);

    public final StringPath name = createString("name");

    public final StringPath nature = createString("nature");

    public final NumberPath<Integer> nbStrandsPerTube = createNumber("nbStrandsPerTube", Integer.class);

    public final NumberPath<Integer> nbTubes = createNumber("nbTubes", Integer.class);

    public final NumberPath<Float> nonLinearRefractiveIndex = createNumber("nonLinearRefractiveIndex", Float.class);

    public final NumberPath<Float> numericalAperture = createNumber("numericalAperture", Float.class);

    public final NumberPath<Float> outerDiameter = createNumber("outerDiameter", Float.class);

    public final StringPath partNumber = createString("partNumber");

    public final NumberPath<Float> pmdLinkDesignValue = createNumber("pmdLinkDesignValue", Float.class);

    public final NumberPath<Float> zeroDispersionWaveLenght = createNumber("zeroDispersionWaveLenght", Float.class);

    public QFoCableType(String variable) {
        super(FoCableType.class, forVariable(variable));
    }

    public QFoCableType(Path<? extends FoCableType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFoCableType(PathMetadata metadata) {
        super(FoCableType.class, metadata);
    }

}

