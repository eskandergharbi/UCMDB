package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSpusForRnc is a Querydsl query type for SpusForRnc
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSpusForRnc extends EntityPathBase<SpusForRnc> {

    private static final long serialVersionUID = 410912247L;

    public static final QSpusForRnc spusForRnc = new QSpusForRnc("spusForRnc");

    public final NumberPath<Double> bhca = createNumber("bhca", Double.class);

    public final StringPath id = createString("id");

    public final StringPath mainSpu = createString("mainSpu");

    public final StringPath rnc = createString("rnc");

    public final StringPath slot = createString("slot");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.SpuType> spuType = createEnum("spuType", com.nettom.ace.ucmdb.domain.model.UserTypes.SpuType.class);

    public final StringPath versionId = createString("versionId");

    public QSpusForRnc(String variable) {
        super(SpusForRnc.class, forVariable(variable));
    }

    public QSpusForRnc(Path<? extends SpusForRnc> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSpusForRnc(PathMetadata metadata) {
        super(SpusForRnc.class, metadata);
    }

}

