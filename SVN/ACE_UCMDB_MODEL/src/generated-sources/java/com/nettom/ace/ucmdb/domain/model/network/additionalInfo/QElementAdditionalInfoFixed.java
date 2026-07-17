package com.nettom.ace.ucmdb.domain.model.network.additionalInfo;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QElementAdditionalInfoFixed is a Querydsl query type for ElementAdditionalInfoFixed
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QElementAdditionalInfoFixed extends EntityPathBase<ElementAdditionalInfoFixed> {

    private static final long serialVersionUID = 662599477L;

    public static final QElementAdditionalInfoFixed elementAdditionalInfoFixed = new QElementAdditionalInfoFixed("elementAdditionalInfoFixed");

    public final com.nettom.ace.ucmdb.domain.model.network.QElementAdditionalInfo _super = new com.nettom.ace.ucmdb.domain.model.network.QElementAdditionalInfo(this);

    public final StringPath attribute = createString("attribute");

    //inherited
    public final StringPath category = _super.category;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath document = createString("document");

    //inherited
    public final StringPath elementId = _super.elementId;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType> elementType = _super.elementType;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath fixedRef = createString("fixedRef");

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath note = _super.note;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath value = createString("value");

    //inherited
    public final StringPath versionId = _super.versionId;

    public QElementAdditionalInfoFixed(String variable) {
        super(ElementAdditionalInfoFixed.class, forVariable(variable));
    }

    public QElementAdditionalInfoFixed(Path<? extends ElementAdditionalInfoFixed> path) {
        super(path.getType(), path.getMetadata());
    }

    public QElementAdditionalInfoFixed(PathMetadata metadata) {
        super(ElementAdditionalInfoFixed.class, metadata);
    }

}

