package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPcuCardType is a Querydsl query type for PcuCardType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPcuCardType extends EntityPathBase<PcuCardType> {

    private static final long serialVersionUID = -1275925232L;

    public static final QPcuCardType pcuCardType = new QPcuCardType("pcuCardType");

    public final QNodeType _super = new QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final NumberPath<Float> maxGprsDLTrput = createNumber("maxGprsDLTrput", Float.class);

    public final NumberPath<Long> maxNbAssignedPdch = createNumber("maxNbAssignedPdch", Long.class);

    public final NumberPath<Long> maxNbPrpCards = createNumber("maxNbPrpCards", Long.class);

    public final NumberPath<Long> maxNbSim16KbpsGprsChannels = createNumber("maxNbSim16KbpsGprsChannels", Long.class);

    public final NumberPath<Float> maxNbSimActivePdch = createNumber("maxNbSimActivePdch", Float.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QPcuCardType(String variable) {
        super(PcuCardType.class, forVariable(variable));
    }

    public QPcuCardType(Path<? extends PcuCardType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPcuCardType(PathMetadata metadata) {
        super(PcuCardType.class, metadata);
    }

}

