package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvAdditionalInformation is a Querydsl query type for InvAdditionalInformation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvAdditionalInformation extends EntityPathBase<InvAdditionalInformation> {

    private static final long serialVersionUID = 1300509430L;

    public static final QInvAdditionalInformation invAdditionalInformation = new QInvAdditionalInformation("invAdditionalInformation");

    public final StringPath additionalInfoId = createString("additionalInfoId");

    public final StringPath attribute = createString("attribute");

    public final StringPath category = createString("category");

    public final DateTimePath<java.time.LocalDateTime> changeDate = createDateTime("changeDate", java.time.LocalDateTime.class);

    public final StringPath changedBy = createString("changedBy");

    public final StringPath documentId = createString("documentId");

    public final StringPath dType = createString("dType");

    public final StringPath elementId = createString("elementId");

    public final StringPath elementType = createString("elementType");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath fixedRef = createString("fixedRef");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertDate = createDateTime("insertDate", java.time.LocalDateTime.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath note = createString("note");

    public final StringPath subnetStatus = createString("subnetStatus");

    public final StringPath value = createString("value");

    public final StringPath versionId = createString("versionId");

    public QInvAdditionalInformation(String variable) {
        super(InvAdditionalInformation.class, forVariable(variable));
    }

    public QInvAdditionalInformation(Path<? extends InvAdditionalInformation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvAdditionalInformation(PathMetadata metadata) {
        super(InvAdditionalInformation.class, metadata);
    }

}

