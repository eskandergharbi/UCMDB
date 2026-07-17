package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvEquipment is a Querydsl query type for InvEquipment
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvEquipment extends EntityPathBase<InvEquipment> {

    private static final long serialVersionUID = 1040702841L;

    public static final QInvEquipment invEquipment = new QInvEquipment("invEquipment");

    public final BooleanPath adaptivemodulation = createBoolean("adaptivemodulation");

    public final StringPath atpc = createString("atpc");

    public final StringPath bandwidth = createString("bandwidth");

    public final StringPath capacity = createString("capacity");

    public final StringPath capacitytype = createString("capacitytype");

    public final StringPath comment1 = createString("comment1");

    public final StringPath degradation = createString("degradation");

    public final StringPath devidx = createString("devidx");

    public final StringPath devtype = createString("devtype");

    public final StringPath emissioncode = createString("emissioncode");

    public final StringPath failbranchingeqp = createString("failbranchingeqp");

    public final StringPath failpowersupply = createString("failpowersupply");

    public final StringPath failrxdemodulator = createString("failrxdemodulator");

    public final StringPath failrxsidedupl = createString("failrxsidedupl");

    public final StringPath failrxsideunprot = createString("failrxsideunprot");

    public final StringPath failtxmodulator = createString("failtxmodulator");

    public final StringPath failtxsidedupl = createString("failtxsidedupl");

    public final StringPath failtxsideunprot = createString("failtxsideunprot");

    public final StringPath failunprotectedunits = createString("failunprotectedunits");

    public final NumberPath<Double> freqmax = createNumber("freqmax", Double.class);

    public final NumberPath<Double> freqmin = createNumber("freqmin", Double.class);

    public final StringPath frequband = createString("frequband");

    public final NumberPath<Long> idNumber = createNumber("idNumber", Long.class);

    public final BooleanPath isConfigured = createBoolean("isConfigured");

    public final StringPath mcsset = createString("mcsset");

    public final StringPath modulation = createString("modulation");

    public final StringPath notchdepthhigh = createString("notchdepthhigh");

    public final StringPath notchdepthlow = createString("notchdepthlow");

    public final StringPath notchdepthRBER = createString("notchdepthRBER");

    public final StringPath objectivecir = createString("objectivecir");

    public final StringPath parentdevidx = createString("parentdevidx");

    public final StringPath rber = createString("rber");

    public final StringPath rberThreshold = createString("rberThreshold");

    public final StringPath referencedelay = createString("referencedelay");

    public final StringPath revision = createString("revision");

    public final StringPath rxcirhigh = createString("rxcirhigh");

    public final StringPath rxcirlow = createString("rxcirlow");

    public final StringPath rxcirRBER = createString("rxcirRBER");

    public final StringPath rxthrhigh = createString("rxthrhigh");

    public final StringPath rxthrlow = createString("rxthrlow");

    public final StringPath signaturewidthhigh = createString("signaturewidthhigh");

    public final StringPath signaturewidthlow = createString("signaturewidthlow");

    public final StringPath signaturewidthRBER = createString("signaturewidthRBER");

    public final StringPath spectrumBW = createString("spectrumBW");

    public final StringPath subtype = createString("subtype");

    public final StringPath thermalnoise = createString("thermalnoise");

    public final StringPath txmaxpower = createString("txmaxpower");

    public final StringPath txminpower = createString("txminpower");

    public final StringPath txsteppower = createString("txsteppower");

    public final StringPath xpd = createString("xpd");

    public final StringPath xpif = createString("xpif");

    public QInvEquipment(String variable) {
        super(InvEquipment.class, forVariable(variable));
    }

    public QInvEquipment(Path<? extends InvEquipment> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvEquipment(PathMetadata metadata) {
        super(InvEquipment.class, metadata);
    }

}

