package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dto.SiteDto;
import com.nettom.ace.ucmdb.domain.model.network.QElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.QElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QElementCustConfConstraint;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.model.view.site.QInvSite;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SITE_MILESTONES, layout = InventoryLayout.class)
public class SiteMilestoneView extends GenericView<SiteDto> {

	private static final long serialVersionUID = 7996816549493782209L;

	public SiteMilestoneView() {
	
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Arrays.asList(QInvSite.invSite.id, QNpsArea.npsArea.name, QInvSite.invSite.name,
				QElementAdditionalInfo.elementAdditionalInfo.value, QInvSite.invSite.objectId);
	}

	@Override
	public long count(Predicate... filters) {
		BooleanExpression predicate = QInvSite.invSite.versionId.eq(getSelectedVersionId());

		for (int i = 0; i < filters.length; i++)
			predicate = predicate.and(filters[i]);

		long size = UcmdbServiceProvider.getInstance().getInvSiteService().getJPAQueryFactory().from(QInvSite.invSite)
				.where(predicate).fetchCount();

		System.out.println(size);

		return size;
	}

	@Override
	public List<SiteDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		BooleanExpression predicate = QInvSite.invSite.versionId.eq(getSelectedVersionId());

		QElementAdditionalInfo arabic_name_join = new QElementAdditionalInfo("arabic_name");
		String arabicNameKey = "Arabic Name";

		QElementAdditionalInfo phase_join = new QElementAdditionalInfo("phase");
		String phaseKey = "Phase";

		QElementAdditionalInfo last_900_join = new QElementAdditionalInfo("last_900");
		String last_900_Key = "Last 900 Status";

		QElementAdditionalInfo last_1800_join = new QElementAdditionalInfo("last_1800");
		String last_1800_Key = "Last 1800 Status";

		QElementAdditionalInfo last_2100_join = new QElementAdditionalInfo("last_2100");
		String last_2100_Key = "Last 2100 Status";

		for (int i = 0; i < filters.length; i++)
			predicate = predicate.and(filters[i]);

		List<SiteDto> results = UcmdbServiceProvider.getInstance().getInvSiteService().getJPAQueryFactory()
				.select(Projections.constructor(SiteDto.class, QInvSite.invSite.id, QNpsArea.npsArea.name,
						QNpsZone.npsZone, QInvSite.invSite.name, arabic_name_join.value, QInvSite.invSite.objectId,
						QInvSite.invSite.insertdate, phase_join.value, last_900_join.value, last_1800_join.value,
						last_2100_join.value))
				.from(QInvSite.invSite).where(predicate).leftJoin(QNpsZone.npsZone)
				.on(QInvSite.invSite.zoneId.eq(QNpsZone.npsZone.id)).leftJoin(QNpsArea.npsArea)
				.on(QNpsZone.npsZone.area.eq(QNpsArea.npsArea.id)).leftJoin(arabic_name_join)
				.on(arabic_name_join.elementId.eq(QInvSite.invSite.id)
						.and(arabic_name_join.attribute.eq(arabicNameKey)))
				.leftJoin(phase_join)
				.on(phase_join.elementId.eq(QInvSite.invSite.id).and(phase_join.attribute.eq(phaseKey)))
				.leftJoin(last_900_join)
				.on(last_900_join.elementId.eq(QInvSite.invSite.id).and(last_900_join.attribute.eq(last_900_Key)))
				.leftJoin(last_1800_join)
				.on(last_1800_join.elementId.eq(QInvSite.invSite.id).and(last_1800_join.attribute.eq(last_1800_Key)))
				.leftJoin(last_2100_join)
				.on(last_2100_join.elementId.eq(QInvSite.invSite.id).and(last_2100_join.attribute.eq(last_2100_Key)))
				.leftJoin(QElementAdditionalInfoFixed.elementAdditionalInfoFixed)
				.on(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.elementId.eq(QInvSite.invSite.id))
				.leftJoin(QElementCustomizedAttribute.elementCustomizedAttribute)
				.on(QElementCustomizedAttribute.elementCustomizedAttribute.id
						.eq(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.fixedRef)
						.and(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.elementType
								.eq(PossibleNodeType.Site.toElementType())))
				.leftJoin(QElementCustomizedAttribute.elementCustomizedAttribute)
				.on(QElementCustomizedAttribute.elementCustomizedAttribute.id
						.eq(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.fixedRef)
						.and(QElementCustomizedAttribute.elementCustomizedAttribute.name.eq("Last 900 Status"))
						.and(QElementCustomizedAttribute.elementCustomizedAttribute.name.eq("Last 1800 Status"))
						.and(QElementCustomizedAttribute.elementCustomizedAttribute.name.eq("Last 2100 Status")))
				.leftJoin(QElementCustConfConstraint.elementCustConfConstraint)
				.on(QElementCustomizedAttribute.elementCustomizedAttribute.id
						.eq(QElementCustConfConstraint.elementCustConfConstraint.customizedAttribute)
						.and(QElementCustConfConstraint.elementCustConfConstraint.label.isNotNull())
						.and(QElementCustConfConstraint.elementCustConfConstraint.label.isNotEmpty()))
				.limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();

		return results;
	}

	@Override
	protected void setupGrid() {

	JPAQuery<InvSite> x = UcmdbServiceProvider.getInstance().getInvSiteService().getJPAQueryFactory().select(QInvSite.invSite)
				.from(QInvSite.invSite).where(QInvSite.invSite.versionId.eq(getSelectedVersionId()))
				.leftJoin(QElementAdditionalInfoFixed.elementAdditionalInfoFixed)
				.on(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.elementId.eq(QInvSite.invSite.id))
				.leftJoin(QElementCustomizedAttribute.elementCustomizedAttribute)
				.on(QElementCustomizedAttribute.elementCustomizedAttribute.id
						.eq(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.fixedRef)
						.and(QElementCustomizedAttribute.elementCustomizedAttribute.name.eq("Last 900 Status"))
						.and(QElementCustomizedAttribute.elementCustomizedAttribute.name.eq("Last 1800 Status"))
						.and(QElementCustomizedAttribute.elementCustomizedAttribute.name.eq("Last 2100 Status")))
				.leftJoin(QElementCustConfConstraint.elementCustConfConstraint)
				.on(QElementCustomizedAttribute.elementCustomizedAttribute.id
						.eq(QElementCustConfConstraint.elementCustConfConstraint.customizedAttribute)
						.and(QElementCustConfConstraint.elementCustConfConstraint.label.isNotNull())
						.and(QElementCustConfConstraint.elementCustConfConstraint.label.isNotEmpty()));

		addColumn(SiteDto::getRegionName, "region_key", "Region", QNpsArea.npsArea.name);

		addColumn(SiteDto::getFormattedName, "zone_name_key", "Zone", QNpsZone.npsZone);

		addColumn(SiteDto::getSiteName, "site_name_key", "Site Name", QInvSite.invSite.name);

		addColumn(SiteDto::getArabicName, "arabic_name_key", "Arabic Name", null);

		addColumn(SiteDto::getSiteObjectId, "site_id_key", "Site ID", QInvSite.invSite.objectId);

		addColumn(s -> {
		    if (s == null) return "";
		    return formatDateTime(s.getInsertSiteDate());
		}, "insert_site_date_key", "Create Date", QInvSite.invSite.insertdate);
		
		addColumn(SiteDto::getPhase, "phase_key", "Phase", null);

		addColumn(SiteDto::getLast_900_site, "last_900_status_key", "Last 900 Status", null);

		addColumn(SiteDto::getLast_1800_site, "last_1800_status_key", "Last 1800 Status", null);

		addColumn(SiteDto::getLast_2100_site, "last_2100_status_key", "Last 2100 Status", null);

		//addColumn(SiteDto::getLast_900_date, "last_900_date_key", "Last 2100 Date", null);

		//addColumn(SiteDto::getLast_1800_date, "last_1800_date_key", "Last 2100 Date", null);

		//addColumn(SiteDto::getLast_2100_date, "last_2100_date_key", "Last 2100 Date", null);

		super.setupGrid();
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_MILESTONES_SHOW_REPORT);
	}
}