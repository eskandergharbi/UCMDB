package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRncType is a Querydsl query type for RncType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRncType extends EntityPathBase<RncType> {

    private static final long serialVersionUID = -929274075L;

    public static final QRncType rncType = new QRncType("rncType");

    public final QNodeType _super = new QNodeType(this);

    public final NumberPath<Double> availableChanelEmentsDownLink = createNumber("availableChanelEmentsDownLink", Double.class);

    public final NumberPath<Double> availableChanelEmentSupLink = createNumber("availableChanelEmentSupLink", Double.class);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    public final StringPath dType = createString("dType");

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final NumberPath<Double> maxCsDLTrput = createNumber("maxCsDLTrput", Double.class);

    public final NumberPath<Double> maxCsULTrput = createNumber("maxCsULTrput", Double.class);

    public final NumberPath<Double> maxDLTrput = createNumber("maxDLTrput", Double.class);

    public final NumberPath<Double> maxIubPerLicense = createNumber("maxIubPerLicense", Double.class);

    public final NumberPath<Double> maxIubTrputPerES = createNumber("maxIubTrputPerES", Double.class);

    public final NumberPath<Double> maxIubTrputPerMS = createNumber("maxIubTrputPerMS", Double.class);

    public final NumberPath<Double> maxNbCells = createNumber("maxNbCells", Double.class);

    public final NumberPath<Double> maxNbErlangs = createNumber("maxNbErlangs", Double.class);

    public final NumberPath<Double> maxNbNodeb = createNumber("maxNbNodeb", Double.class);

    public final NumberPath<Double> maxNbSimUser = createNumber("maxNbSimUser", Double.class);

    public final NumberPath<Double> maxPsDLTrput = createNumber("maxPsDLTrput", Double.class);

    public final NumberPath<Double> maxPsULTrput = createNumber("maxPsULTrput", Double.class);

    public final NumberPath<Double> maxULTrput = createNumber("maxULTrput", Double.class);

    //inherited
    public final StringPath name = _super.name;

    public final StringPath roleTypeContainer = createString("roleTypeContainer");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QRncType(String variable) {
        super(RncType.class, forVariable(variable));
    }

    public QRncType(Path<? extends RncType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRncType(PathMetadata metadata) {
        super(RncType.class, metadata);
    }

}

