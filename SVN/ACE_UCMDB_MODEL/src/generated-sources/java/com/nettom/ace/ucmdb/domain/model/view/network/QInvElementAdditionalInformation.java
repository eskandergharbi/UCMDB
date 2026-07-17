package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvElementAdditionalInformation is a Querydsl query type for InvElementAdditionalInformation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvElementAdditionalInformation extends EntityPathBase<InvElementAdditionalInformation> {

    private static final long serialVersionUID = 37384024L;

    public static final QInvElementAdditionalInformation invElementAdditionalInformation = new QInvElementAdditionalInformation("invElementAdditionalInformation");

    public final StringPath attribute = createString("attribute");

    public final StringPath category = createString("category");

    public final StringPath dType = createString("dType");

    public final StringPath eaiId = createString("eaiId");

    public final StringPath elementCategory = createString("elementCategory");

    public final StringPath elementId = createString("elementId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType> elementType = createEnum("elementType", com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType.class);

    public final StringPath id = createString("id");

    public final StringPath note = createString("note");

    public final StringPath value = createString("value");

    public final StringPath versionId = createString("versionId");

    public QInvElementAdditionalInformation(String variable) {
        super(InvElementAdditionalInformation.class, forVariable(variable));
    }

    public QInvElementAdditionalInformation(Path<? extends InvElementAdditionalInformation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvElementAdditionalInformation(PathMetadata metadata) {
        super(InvElementAdditionalInformation.class, metadata);
    }

}

