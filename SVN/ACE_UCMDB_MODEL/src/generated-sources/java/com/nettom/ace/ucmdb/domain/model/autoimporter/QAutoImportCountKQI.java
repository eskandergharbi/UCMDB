package com.nettom.ace.ucmdb.domain.model.autoimporter;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAutoImportCountKQI is a Querydsl query type for AutoImportCountKQI
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAutoImportCountKQI extends EntityPathBase<AutoImportCountKQI> {

    private static final long serialVersionUID = 1710946446L;

    public static final QAutoImportCountKQI autoImportCountKQI = new QAutoImportCountKQI("autoImportCountKQI");

    public final StringPath autoImporterReportId = createString("autoImporterReportId");

    public final StringPath category = createString("category");

    public final StringPath domain = createString("domain");

    public final NumberPath<Integer> dumpsCount = createNumber("dumpsCount", Integer.class);

    public final StringPath id = createString("id");

    public final StringPath kqi = createString("kqi");

    public final NumberPath<Integer> nepCount = createNumber("nepCount", Integer.class);

    public final StringPath neType = createString("neType");

    public final StringPath vendor = createString("vendor");

    public final NumberPath<Integer> xmlCount = createNumber("xmlCount", Integer.class);

    public QAutoImportCountKQI(String variable) {
        super(AutoImportCountKQI.class, forVariable(variable));
    }

    public QAutoImportCountKQI(Path<? extends AutoImportCountKQI> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAutoImportCountKQI(PathMetadata metadata) {
        super(AutoImportCountKQI.class, metadata);
    }

}

