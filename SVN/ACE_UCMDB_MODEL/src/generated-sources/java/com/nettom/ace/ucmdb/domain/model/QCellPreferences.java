package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCellPreferences is a Querydsl query type for CellPreferences
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCellPreferences extends EntityPathBase<CellPreferences> {

    private static final long serialVersionUID = 231955119L;

    public static final QCellPreferences cellPreferences = new QCellPreferences("cellPreferences");

    public final BooleanPath allowCarriers = createBoolean("allowCarriers");

    public final StringPath id = createString("id");

    public final EnumPath<UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", UserTypes.PossibleNodeType.class);

    public QCellPreferences(String variable) {
        super(CellPreferences.class, forVariable(variable));
    }

    public QCellPreferences(Path<? extends CellPreferences> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCellPreferences(PathMetadata metadata) {
        super(CellPreferences.class, metadata);
    }

}

