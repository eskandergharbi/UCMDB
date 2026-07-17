package com.nettom.ace.ucmdb.domain.model.view.subscriber;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvSubscriber is a Querydsl query type for InvSubscriber
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvSubscriber extends EntityPathBase<InvSubscriber> {

    private static final long serialVersionUID = -1374581227L;

    public static final QInvSubscriber invSubscriber = new QInvSubscriber("invSubscriber");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath accountNo = createString("accountNo");

    public final StringPath address = createString("address");

    public final StringPath adslLogin = createString("adslLogin");

    public final DateTimePath<java.time.LocalDateTime> appointementDate = createDateTime("appointementDate", java.time.LocalDateTime.class);

    public final StringPath arBillFnameCj = createString("arBillFnameCj");

    public final StringPath arBillLnameCj = createString("arBillLnameCj");

    public final StringPath arBillMinitCj = createString("arBillMinitCj");

    public final StringPath arBillTitleCj = createString("arBillTitleCj");

    public final StringPath arTiltleCj = createString("arTiltleCj");

    public final StringPath billFname = createString("billFname");

    public final StringPath billLname = createString("billLname");

    public final StringPath billMinit = createString("billMinit");

    public final StringPath billTitle = createString("billTitle");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final DateTimePath<java.time.LocalDateTime> completionDate = createDateTime("completionDate", java.time.LocalDateTime.class);

    public final StringPath contractNumber = createString("contractNumber");

    public final StringPath cpeSerialNumber = createString("cpeSerialNumber");

    public final StringPath cpeType = createString("cpeType");

    public final StringPath custAddress1 = createString("custAddress1");

    public final StringPath custAddress3 = createString("custAddress3");

    public final StringPath customerCategory = createString("customerCategory");

    public final StringPath customerGroup = createString("customerGroup");

    public final StringPath customerId = createString("customerId");

    public final StringPath custPhone1 = createString("custPhone1");

    public final StringPath custPhone2 = createString("custPhone2");

    public final DateTimePath<java.time.LocalDateTime> discontinueDate = createDateTime("discontinueDate", java.time.LocalDateTime.class);

    public final StringPath exchange1 = createString("exchange1");

    public final StringPath exchange2 = createString("exchange2");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath firstContactNumber = createString("firstContactNumber");

    public final StringPath fullName = createString("fullName");

    public final BooleanPath hasSla = createBoolean("hasSla");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final DateTimePath<java.time.LocalDateTime> lastAutoDiscoveryDate = createDateTime("lastAutoDiscoveryDate", java.time.LocalDateTime.class);

    public final StringPath mplsTechnology = createString("mplsTechnology");

    public final StringPath netStatus = createString("netStatus");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.dwdm.NetworkStatus> networkStatus = createEnum("networkStatus", com.nettom.ace.ucmdb.domain.model.dwdm.NetworkStatus.class);

    public final StringPath obbSequenceNumber = createString("obbSequenceNumber");

    public final StringPath obcTag = createString("obcTag");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.subscriber.OperationalStatus> operationalStatus = createEnum("operationalStatus", com.nettom.ace.ucmdb.domain.model.common.subscriber.OperationalStatus.class);

    public final StringPath orderedBy = createString("orderedBy");

    public final StringPath orderNumber = createString("orderNumber");

    public final StringPath orderType = createString("orderType");

    public final StringPath postalArea = createString("postalArea");

    public final StringPath postalCode = createString("postalCode");

    public final StringPath preconnectTag = createString("preconnectTag");

    public final StringPath profileType = createString("profileType");

    public final StringPath remark = createString("remark");

    public final NumberPath<Float> rentalCharge = createNumber("rentalCharge", Float.class);

    public final StringPath reservationId = createString("reservationId");

    public final StringPath salesCode = createString("salesCode");

    public final StringPath secondContactNumber = createString("secondContactNumber");

    public final StringPath serviceCategory = createString("serviceCategory");

    public final StringPath serviceInfo = createString("serviceInfo");

    public final StringPath serviceProfileDescription = createString("serviceProfileDescription");

    public final StringPath serviceProfileId = createString("serviceProfileId");

    public final StringPath serviceProfileId2 = createString("serviceProfileId2");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology> serviceTechnology = createEnum("serviceTechnology", com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology.class);

    public final StringPath serviceTypeName = createString("serviceTypeName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.subscriber.CustomerServiceNeRelationStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.common.subscriber.CustomerServiceNeRelationStatus.class);

    public final StringPath statusName = createString("statusName");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath subscriberType = createString("subscriberType");

    public final StringPath subscribreNumber = createString("subscribreNumber");

    public final StringPath titleCj = createString("titleCj");

    public final StringPath voicePassword = createString("voicePassword");

    public QInvSubscriber(String variable) {
        super(InvSubscriber.class, forVariable(variable));
    }

    public QInvSubscriber(Path<? extends InvSubscriber> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvSubscriber(PathMetadata metadata) {
        super(InvSubscriber.class, metadata);
    }

}

