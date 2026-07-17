package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVersionBackupConfiguration is a Querydsl query type for VersionBackupConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVersionBackupConfiguration extends EntityPathBase<VersionBackupConfiguration> {

    private static final long serialVersionUID = 1745217283L;

    public static final QVersionBackupConfiguration versionBackupConfiguration = new QVersionBackupConfiguration("versionBackupConfiguration");

    public final BooleanPath backupBeforeEmpty = createBoolean("backupBeforeEmpty");

    public final BooleanPath backupCircuit = createBoolean("backupCircuit");

    public final BooleanPath backupCustomView = createBoolean("backupCustomView");

    public final BooleanPath backupIpam = createBoolean("backupIpam");

    public final BooleanPath backupPassiveElement = createBoolean("backupPassiveElement");

    public final BooleanPath backupRdConnection = createBoolean("backupRdConnection");

    public final BooleanPath backupVlanMgmt = createBoolean("backupVlanMgmt");

    public final BooleanPath backupVrfMgmt = createBoolean("backupVrfMgmt");

    public final EnumPath<VersionBackupConfiguration.SrcBackupVersion> circuitSrcVersion = createEnum("circuitSrcVersion", VersionBackupConfiguration.SrcBackupVersion.class);

    public final EnumPath<VersionBackupConfiguration.SrcBackupVersion> customViewSrcVersion = createEnum("customViewSrcVersion", VersionBackupConfiguration.SrcBackupVersion.class);

    public final StringPath id = createString("id");

    public final EnumPath<VersionBackupConfiguration.SrcBackupVersion> ipamSrcVersion = createEnum("ipamSrcVersion", VersionBackupConfiguration.SrcBackupVersion.class);

    public final EnumPath<VersionBackupConfiguration.SrcBackupVersion> passiveElementSrcVersion = createEnum("passiveElementSrcVersion", VersionBackupConfiguration.SrcBackupVersion.class);

    public final EnumPath<VersionBackupConfiguration.SrcBackupVersion> rdConnectionSrcVersion = createEnum("rdConnectionSrcVersion", VersionBackupConfiguration.SrcBackupVersion.class);

    public final StringPath srcPlanningVersionId = createString("srcPlanningVersionId");

    public final StringPath versionId = createString("versionId");

    public final EnumPath<VersionBackupConfiguration.SrcBackupVersion> vlanMgmtSrcVersion = createEnum("vlanMgmtSrcVersion", VersionBackupConfiguration.SrcBackupVersion.class);

    public final EnumPath<VersionBackupConfiguration.SrcBackupVersion> vrfMgmtSrcVersion = createEnum("vrfMgmtSrcVersion", VersionBackupConfiguration.SrcBackupVersion.class);

    public QVersionBackupConfiguration(String variable) {
        super(VersionBackupConfiguration.class, forVariable(variable));
    }

    public QVersionBackupConfiguration(Path<? extends VersionBackupConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVersionBackupConfiguration(PathMetadata metadata) {
        super(VersionBackupConfiguration.class, metadata);
    }

}

