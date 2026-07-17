package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QThresholdTemplateDetails is a Querydsl query type for ThresholdTemplateDetails
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QThresholdTemplateDetails extends EntityPathBase<ThresholdTemplateDetails> {

    private static final long serialVersionUID = 396324580L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QThresholdTemplateDetails thresholdTemplateDetails = new QThresholdTemplateDetails("thresholdTemplateDetails");

    public final com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModel equipmentModel;

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> interfaceType = createEnum("interfaceType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final com.nettom.ace.ucmdb.domain.model.QNetStatus netStatus;

    public final NumberPath<Double> threshold = createNumber("threshold", Double.class);

    public QThresholdTemplateDetails(String variable) {
        this(ThresholdTemplateDetails.class, forVariable(variable), INITS);
    }

    public QThresholdTemplateDetails(Path<? extends ThresholdTemplateDetails> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QThresholdTemplateDetails(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QThresholdTemplateDetails(PathMetadata metadata, PathInits inits) {
        this(ThresholdTemplateDetails.class, metadata, inits);
    }

    public QThresholdTemplateDetails(Class<? extends ThresholdTemplateDetails> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.equipmentModel = inits.isInitialized("equipmentModel") ? new com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModel(forProperty("equipmentModel")) : null;
        this.netStatus = inits.isInitialized("netStatus") ? new com.nettom.ace.ucmdb.domain.model.QNetStatus(forProperty("netStatus")) : null;
    }

}

