package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvNgooss is a Querydsl query type for InvNgooss
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvNgooss extends EntityPathBase<InvNgooss> {

    private static final long serialVersionUID = 1573887272L;

    public static final QInvNgooss invNgooss = new QInvNgooss("invNgooss");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath accountNumber = createString("accountNumber");

    public final NumberPath<Integer> adslNumber = createNumber("adslNumber", Integer.class);

    public final StringPath assignedby = createString("assignedby");

    public final NumberPath<Integer> bandwidth = createNumber("bandwidth", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ipManagement.BandwidthUnit> bandwidthUnit = createEnum("bandwidthUnit", com.nettom.ace.ucmdb.domain.model.ipManagement.BandwidthUnit.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath customeraccountnumber = createString("customeraccountnumber");

    public final StringPath customeremail = createString("customeremail");

    public final StringPath customername = createString("customername");

    public final StringPath detailSubnets = createString("detailSubnets");

    public final StringPath device = createString("device");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> innervlan = createNumber("innervlan", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath interfacee = createString("interfacee");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ipManagement.IpType> iptype = createEnum("iptype", com.nettom.ace.ucmdb.domain.model.ipManagement.IpType.class);

    public final StringPath msanmanagip = createString("msanmanagip");

    public final StringPath msanname = createString("msanname");

    public final StringPath msanport = createString("msanport");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodedetails = createString("nodedetails");

    public final StringPath omanTelPrefix = createString("omanTelPrefix");

    public final StringPath remark1 = createString("remark1");

    public final StringPath remark2 = createString("remark2");

    public final StringPath ripePrefix = createString("ripePrefix");

    public final StringPath serviceAccountId = createString("serviceAccountId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ipManagement.ServiceCategory> servicecategory = createEnum("servicecategory", com.nettom.ace.ucmdb.domain.model.ipManagement.ServiceCategory.class);

    public final NumberPath<Integer> servicevlan = createNumber("servicevlan", Integer.class);

    public final StringPath site = createString("site");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath subnetsAssignment = createString("subnetsAssignment");

    public final StringPath subNetStatus = createString("subNetStatus");

    public final DateTimePath<java.time.LocalDateTime> update = createDateTime("update", java.time.LocalDateTime.class);

    public QInvNgooss(String variable) {
        super(InvNgooss.class, forVariable(variable));
    }

    public QInvNgooss(Path<? extends InvNgooss> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvNgooss(PathMetadata metadata) {
        super(InvNgooss.class, metadata);
    }

}

