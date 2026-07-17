package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QDemarcationTypeView is a Querydsl query type for DemarcationTypeView
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDemarcationTypeView extends EntityPathBase<DemarcationTypeView> {

    private static final long serialVersionUID = -980766286L;

    public static final QDemarcationTypeView demarcationTypeView = new QDemarcationTypeView("demarcationTypeView");

    public final StringPath dtype = createString("dtype");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QDemarcationTypeView(String variable) {
        super(DemarcationTypeView.class, forVariable(variable));
    }

    public QDemarcationTypeView(Path<? extends DemarcationTypeView> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDemarcationTypeView(PathMetadata metadata) {
        super(DemarcationTypeView.class, metadata);
    }

}

