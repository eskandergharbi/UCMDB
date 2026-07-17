package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QEthernetSwitchType is a Querydsl query type for EthernetSwitchType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEthernetSwitchType extends EntityPathBase<EthernetSwitchType> {

    private static final long serialVersionUID = -1413380191L;

    public static final QEthernetSwitchType ethernetSwitchType = new QEthernetSwitchType("ethernetSwitchType");

    public final QNodeType _super = new QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QEthernetSwitchType(String variable) {
        super(EthernetSwitchType.class, forVariable(variable));
    }

    public QEthernetSwitchType(Path<? extends EthernetSwitchType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QEthernetSwitchType(PathMetadata metadata) {
        super(EthernetSwitchType.class, metadata);
    }

}

