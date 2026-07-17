package com.nettom.ace.ucmdb.domain.model.mpi;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNepMpi is a Querydsl query type for NepMpi
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNepMpi extends EntityPathBase<NepMpi> {

    private static final long serialVersionUID = 2078848124L;

    public static final QNepMpi nepMpi = new QNepMpi("nepMpi");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath mpiId = createString("mpiId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QNepMpi(String variable) {
        super(NepMpi.class, forVariable(variable));
    }

    public QNepMpi(Path<? extends NepMpi> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNepMpi(PathMetadata metadata) {
        super(NepMpi.class, metadata);
    }

}

