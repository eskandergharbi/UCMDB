package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOspPathwayType is a Querydsl query type for OspPathwayType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOspPathwayType extends EntityPathBase<OspPathwayType> {

    private static final long serialVersionUID = 269881955L;

    public static final QOspPathwayType ospPathwayType = new QOspPathwayType("ospPathwayType");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.FOConduitType> conduitType = createEnum("conduitType", com.nettom.ace.ucmdb.domain.model.UserTypes.FOConduitType.class);

    public final NumberPath<Integer> countOfInnerDucts = createNumber("countOfInnerDucts", Integer.class);

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.FOInstallationType> installationType = createEnum("installationType", com.nettom.ace.ucmdb.domain.model.UserTypes.FOInstallationType.class);

    public final StringPath name = createString("name");

    public QOspPathwayType(String variable) {
        super(OspPathwayType.class, forVariable(variable));
    }

    public QOspPathwayType(Path<? extends OspPathwayType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOspPathwayType(PathMetadata metadata) {
        super(OspPathwayType.class, metadata);
    }

}

