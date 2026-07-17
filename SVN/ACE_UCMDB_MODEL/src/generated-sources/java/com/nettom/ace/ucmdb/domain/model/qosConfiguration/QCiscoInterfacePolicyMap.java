package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCiscoInterfacePolicyMap is a Querydsl query type for CiscoInterfacePolicyMap
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCiscoInterfacePolicyMap extends EntityPathBase<CiscoInterfacePolicyMap> {

    private static final long serialVersionUID = 1805296836L;

    public static final QCiscoInterfacePolicyMap ciscoInterfacePolicyMap = new QCiscoInterfacePolicyMap("ciscoInterfacePolicyMap");

    public final QQosConfigurationItem _super = new QQosConfigurationItem(this);

    public final StringPath ciscoPolicyMap = createString("ciscoPolicyMap");

    //inherited
    public final StringPath description = _super.description;

    public final EnumPath<QosConfigurationEnums.CiscoDirection> direction = createEnum("direction", QosConfigurationEnums.CiscoDirection.class);

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final DateTimePath<java.util.Date> insertDate = _super.insertDate;

    //inherited
    public final StringPath insertedBy = _super.insertedBy;

    //inherited
    public final StringPath interfaceId = _super.interfaceId;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath neId = _super.neId;

    //inherited
    public final StringPath nepType = _super.nepType;

    //inherited
    public final DateTimePath<java.util.Date> updateDate = _super.updateDate;

    //inherited
    public final StringPath updatedBy = _super.updatedBy;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QCiscoInterfacePolicyMap(String variable) {
        super(CiscoInterfacePolicyMap.class, forVariable(variable));
    }

    public QCiscoInterfacePolicyMap(Path<? extends CiscoInterfacePolicyMap> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCiscoInterfacePolicyMap(PathMetadata metadata) {
        super(CiscoInterfacePolicyMap.class, metadata);
    }

}

