package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVersionBackupAdditionalInfo is a Querydsl query type for VersionBackupAdditionalInfo
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVersionBackupAdditionalInfo extends EntityPathBase<VersionBackupAdditionalInfo> {

    private static final long serialVersionUID = 1802056968L;

    public static final QVersionBackupAdditionalInfo versionBackupAdditionalInfo = new QVersionBackupAdditionalInfo("versionBackupAdditionalInfo");

    public final StringPath additionalInfoAttribute = createString("additionalInfoAttribute");

    public final StringPath id = createString("id");

    public final StringPath srcVersionId = createString("srcVersionId");

    public final StringPath versionBackupConfId = createString("versionBackupConfId");

    public QVersionBackupAdditionalInfo(String variable) {
        super(VersionBackupAdditionalInfo.class, forVariable(variable));
    }

    public QVersionBackupAdditionalInfo(Path<? extends VersionBackupAdditionalInfo> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVersionBackupAdditionalInfo(PathMetadata metadata) {
        super(VersionBackupAdditionalInfo.class, metadata);
    }

}

