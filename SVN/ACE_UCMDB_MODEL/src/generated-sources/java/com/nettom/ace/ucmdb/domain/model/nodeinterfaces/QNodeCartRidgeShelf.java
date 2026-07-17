package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeCartRidgeShelf is a Querydsl query type for NodeCartRidgeShelf
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeCartRidgeShelf extends EntityPathBase<NodeCartRidgeShelf> {

    private static final long serialVersionUID = -36477972L;

    public static final QNodeCartRidgeShelf nodeCartRidgeShelf = new QNodeCartRidgeShelf("nodeCartRidgeShelf");

    public final QNodeShelfCommon _super = new QNodeShelfCommon(this);

    //inherited
    public final StringPath additionalInformation = _super.additionalInformation;

    public final StringPath cartRidge = createString("cartRidge");

    //inherited
    public final StringPath description = _super.description;

    //inherited
    public final StringPath dimensionsAndWeight = _super.dimensionsAndWeight;

    //inherited
    public final StringPath id = _super.id;

    public final NumberPath<Integer> indexOnCartRidge = createNumber("indexOnCartRidge", Integer.class);

    //inherited
    public final NumberPath<Integer> issueNumber = _super.issueNumber;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> manufacturingDate = _super.manufacturingDate;

    //inherited
    public final StringPath model = _super.model;

    //inherited
    public final StringPath partNumber = _super.partNumber;

    //inherited
    public final StringPath powerConsumption = _super.powerConsumption;

    //inherited
    public final StringPath serialNumber = _super.serialNumber;

    //inherited
    public final NumberPath<Integer> shelfIndex = _super.shelfIndex;

    //inherited
    public final StringPath shelfType = _super.shelfType;

    //inherited
    public final NumberPath<Integer> startRu = _super.startRu;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QNodeCartRidgeShelf(String variable) {
        super(NodeCartRidgeShelf.class, forVariable(variable));
    }

    public QNodeCartRidgeShelf(Path<? extends NodeCartRidgeShelf> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeCartRidgeShelf(PathMetadata metadata) {
        super(NodeCartRidgeShelf.class, metadata);
    }

}

