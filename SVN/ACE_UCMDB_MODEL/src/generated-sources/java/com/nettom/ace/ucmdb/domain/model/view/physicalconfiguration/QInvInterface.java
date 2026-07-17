package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvInterface is a Querydsl query type for InvInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvInterface extends EntityPathBase<InvInterface> {

    private static final long serialVersionUID = 642833401L;

    public static final QInvInterface invInterface = new QInvInterface("invInterface");

    public final StringPath hubSiteObjectId = createString("hubSiteObjectId");

    public final StringPath id = createString("id");

    public final StringPath model = createString("model");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeType = createString("nodeType");

    public final NumberPath<Integer> numberOf10gponConnected = createNumber("numberOf10gponConnected", Integer.class);

    public final NumberPath<Integer> numberOf10gponNotConnected = createNumber("numberOf10gponNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfAmConnected = createNumber("numberOfAmConnected", Integer.class);

    public final NumberPath<Integer> numberOfAmNotConnected = createNumber("numberOfAmNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfComboConnected = createNumber("numberOfComboConnected", Integer.class);

    public final NumberPath<Integer> numberOfComboNotConnected = createNumber("numberOfComboNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfCposConnected = createNumber("numberOfCposConnected", Integer.class);

    public final NumberPath<Integer> numberOfCposNotConnected = createNumber("numberOfCposNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfDmConnected = createNumber("numberOfDmConnected", Integer.class);

    public final NumberPath<Integer> numberOfDmNotConnected = createNumber("numberOfDmNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfExpiConnected = createNumber("numberOfExpiConnected", Integer.class);

    public final NumberPath<Integer> numberOfExpiNotConnected = createNumber("numberOfExpiNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfExpoConnected = createNumber("numberOfExpoConnected", Integer.class);

    public final NumberPath<Integer> numberOfExpoNotConnected = createNumber("numberOfExpoNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfGfastConnected = createNumber("numberOfGfastConnected", Integer.class);

    public final NumberPath<Integer> numberOfGfastNotConnected = createNumber("numberOfGfastNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfHdslConnected = createNumber("numberOfHdslConnected", Integer.class);

    public final NumberPath<Integer> numberOfHdslNotConnected = createNumber("numberOfHdslNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfIfConnected = createNumber("numberOfIfConnected", Integer.class);

    public final NumberPath<Integer> numberOfNgponConnected = createNumber("numberOfNgponConnected", Integer.class);

    public final NumberPath<Integer> numberOfNgponNotConnected = createNumber("numberOfNgponNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfOltConnected = createNumber("numberOfOltConnected", Integer.class);

    public final NumberPath<Integer> numberOfOltNotConnected = createNumber("numberOfOltNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfOntConnected = createNumber("numberOfOntConnected", Integer.class);

    public final NumberPath<Integer> numberOfOntNotConnected = createNumber("numberOfOntNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfPosConnected = createNumber("numberOfPosConnected", Integer.class);

    public final NumberPath<Integer> numberOfPosNotConnected = createNumber("numberOfPosNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfProtectionLineNotConnected = createNumber("numberOfProtectionLineNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfRprConnected = createNumber("numberOfRprConnected", Integer.class);

    public final NumberPath<Integer> numberOfRprNotConnected = createNumber("numberOfRprNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfShdslConnected = createNumber("numberOfShdslConnected", Integer.class);

    public final NumberPath<Integer> numberOfShdslNotConnected = createNumber("numberOfShdslNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfTimeSignalConnected = createNumber("numberOfTimeSignalConnected", Integer.class);

    public final NumberPath<Integer> numberOfTimeSignalNotConnected = createNumber("numberOfTimeSignalNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfVdslConnected = createNumber("numberOfVdslConnected", Integer.class);

    public final NumberPath<Integer> numberOfVdslNotConnected = createNumber("numberOfVdslNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfVoaConnected = createNumber("numberOfVoaConnected", Integer.class);

    public final NumberPath<Integer> numberOfVoaNotConnected = createNumber("numberOfVoaNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfWdmEvenBandConnected = createNumber("numberOfWdmEvenBandConnected", Integer.class);

    public final NumberPath<Integer> numberOfWdmEvenBandNotConnected = createNumber("numberOfWdmEvenBandNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfWdmInConnected = createNumber("numberOfWdmInConnected", Integer.class);

    public final NumberPath<Integer> numberOfWdmInNotConnected = createNumber("numberOfWdmInNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfWdmOddBandConnected = createNumber("numberOfWdmOddBandConnected", Integer.class);

    public final NumberPath<Integer> numberOfWdmOddBandNotConnected = createNumber("numberOfWdmOddBandNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfWdmOutConnected = createNumber("numberOfWdmOutConnected", Integer.class);

    public final NumberPath<Integer> numberOfWdmOutNotConnected = createNumber("numberOfWdmOutNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfXdslConnected = createNumber("numberOfXdslConnected", Integer.class);

    public final NumberPath<Integer> numberOfXdslNotConnected = createNumber("numberOfXdslNotConnected", Integer.class);

    public final NumberPath<Integer> numberOfXgponConnected = createNumber("numberOfXgponConnected", Integer.class);

    public final NumberPath<Integer> numberOfXgponNotConnected = createNumber("numberOfXgponNotConnected", Integer.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath siteId = createString("siteId");

    public final StringPath versionId = createString("versionId");

    public final StringPath zoneName = createString("zoneName");

    public QInvInterface(String variable) {
        super(InvInterface.class, forVariable(variable));
    }

    public QInvInterface(Path<? extends InvInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvInterface(PathMetadata metadata) {
        super(InvInterface.class, metadata);
    }

}

