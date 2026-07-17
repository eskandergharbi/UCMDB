package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QElementAdditionalInfo is a Querydsl query type for ElementAdditionalInfo
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QElementAdditionalInfo extends EntityPathBase<ElementAdditionalInfo> {

    private static final long serialVersionUID = 1073781386L;

    public static final QElementAdditionalInfo elementAdditionalInfo = new QElementAdditionalInfo("elementAdditionalInfo");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath attribute = createString("attribute");

    public final StringPath category = createString("category");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath elementId = createString("elementId");

    public final EnumPath<ElementAdditionalInfo.ElementType> elementType = createEnum("elementType", ElementAdditionalInfo.ElementType.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath note = createString("note");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath value = createString("value");

    public final StringPath versionId = createString("versionId");

    public QElementAdditionalInfo(String variable) {
        super(ElementAdditionalInfo.class, forVariable(variable));
    }

    public QElementAdditionalInfo(Path<? extends ElementAdditionalInfo> path) {
        super(path.getType(), path.getMetadata());
    }

    public QElementAdditionalInfo(PathMetadata metadata) {
        super(ElementAdditionalInfo.class, metadata);
    }

}

