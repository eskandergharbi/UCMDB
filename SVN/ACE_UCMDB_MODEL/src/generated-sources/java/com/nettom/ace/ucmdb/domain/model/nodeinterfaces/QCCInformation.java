package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCCInformation is a Querydsl query type for CCInformation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCCInformation extends EntityPathBase<CCInformation> {

    private static final long serialVersionUID = -1746929119L;

    public static final QCCInformation cCInformation = new QCCInformation("cCInformation");

    public final StringPath bpcc1 = createString("bpcc1");

    public final StringPath bpcc2 = createString("bpcc2");

    public final StringPath cc1 = createString("cc1");

    public final StringPath cc2 = createString("cc2");

    public final StringPath comment = createString("comment");

    public final StringPath desciption = createString("desciption");

    public final StringPath id = createString("id");

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode> transmissionMode = createEnum("transmissionMode", com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode.class);

    public final StringPath tribDetails1 = createString("tribDetails1");

    public final StringPath tribDetails2 = createString("tribDetails2");

    public final StringPath versionId = createString("versionId");

    public QCCInformation(String variable) {
        super(CCInformation.class, forVariable(variable));
    }

    public QCCInformation(Path<? extends CCInformation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCCInformation(PathMetadata metadata) {
        super(CCInformation.class, metadata);
    }

}

