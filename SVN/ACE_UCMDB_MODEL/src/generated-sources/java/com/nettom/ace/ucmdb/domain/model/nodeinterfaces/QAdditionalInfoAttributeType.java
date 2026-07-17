package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAdditionalInfoAttributeType is a Querydsl query type for AdditionalInfoAttributeType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAdditionalInfoAttributeType extends EntityPathBase<AdditionalInfoAttributeType> {

    private static final long serialVersionUID = 398108950L;

    public static final QAdditionalInfoAttributeType additionalInfoAttributeType = new QAdditionalInfoAttributeType("additionalInfoAttributeType");

    public final StringPath attribute = createString("attribute");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> elementType = createEnum("elementType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath id = createString("id");

    public QAdditionalInfoAttributeType(String variable) {
        super(AdditionalInfoAttributeType.class, forVariable(variable));
    }

    public QAdditionalInfoAttributeType(Path<? extends AdditionalInfoAttributeType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAdditionalInfoAttributeType(PathMetadata metadata) {
        super(AdditionalInfoAttributeType.class, metadata);
    }

}

