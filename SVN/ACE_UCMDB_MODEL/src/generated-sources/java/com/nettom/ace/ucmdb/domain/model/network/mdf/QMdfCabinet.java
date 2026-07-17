package com.nettom.ace.ucmdb.domain.model.network.mdf;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMdfCabinet is a Querydsl query type for MdfCabinet
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMdfCabinet extends EntityPathBase<MdfCabinet> {

    private static final long serialVersionUID = 319953519L;

    public static final QMdfCabinet mdfCabinet = new QMdfCabinet("mdfCabinet");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cabinetType = createString("cabinetType");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Integer> columnSize = createNumber("columnSize", Integer.class);

    public final NumberPath<Integer> columnStartingIndex = createNumber("columnStartingIndex", Integer.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath mdfId = createString("mdfId");

    public final StringPath name = createString("name");

    public final EnumPath<com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput.PortNamingRules> namingRule = createEnum("namingRule", com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput.PortNamingRules.class);

    public final StringPath namingRulePattern = createString("namingRulePattern");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> rowSize = createNumber("rowSize", Integer.class);

    public final NumberPath<Integer> rowStartingIndex = createNumber("rowStartingIndex", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QMdfCabinet(String variable) {
        super(MdfCabinet.class, forVariable(variable));
    }

    public QMdfCabinet(Path<? extends MdfCabinet> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMdfCabinet(PathMetadata metadata) {
        super(MdfCabinet.class, metadata);
    }

}

