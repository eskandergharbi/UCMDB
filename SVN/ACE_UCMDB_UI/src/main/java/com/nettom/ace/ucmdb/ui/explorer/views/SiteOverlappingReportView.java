//package com.nettom.ace.ucmdb.ui.explorer.views;
//
//import java.util.Arrays;
//import java.util.List;
//
//import org.springframework.data.domain.Pageable;
//
//import com.nettom.ace.ucmdb.domain.model.dto.SiteOverlappingDto;
//import com.nettom.ace.ucmdb.domain.model.network.QElementAdditionalInfo;
//import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsArea;
//import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
//import com.nettom.ace.ucmdb.domain.model.view.site.QInvSite;
//import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
//import com.nettom.ace.ucmdb.ui.common.GenericView;
//import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
//import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
//import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
//import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
//import com.querydsl.core.types.Expression;
//import com.querydsl.core.types.Predicate;
//import com.querydsl.core.types.Projections;
//import com.querydsl.core.types.dsl.BooleanExpression;
//import com.vaadin.flow.router.Route;
//
//@Route(value = AppRouteConstant.SITE_OVERLAPPING, layout = InventoryLayout.class)
//public class SiteOverlappingReportView extends GenericView<SiteOverlappingDto> {
//
//	private static final long serialVersionUID = 7996816549493782209L;
//
//	public SiteOverlappingReportView() {
//
//	}
//
//	@Override
//	protected List<Expression<?>> getExpression() {
//		return Arrays.asList(QInvSite.invSite.id, QNpsArea.npsArea.name, QInvSite.invSite.name,
//				QElementAdditionalInfo.elementAdditionalInfo.value, QInvSite.invSite.objectId);
//	}
//
//	@Override
//	public long count(Predicate... filters) {
//		BooleanExpression predicate = QInvSite.invSite.versionId.eq(getSelectedVersionId());
//
//		for (int i = 0; i < filters.length; i++)
//			predicate = predicate.and(filters[i]);
//
//		long size = UcmdbServiceProvider.getInstance().getInvSiteService().getJPAQueryFactory().from(QInvSite.invSite)
//				.where(predicate).fetchCount();
//
//		System.out.println(size);
//
//		return size;
//	}
//
//	@Override
//	public List<SiteOverlappingDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
//		BooleanExpression predicate = QInvSite.invSite.versionId.eq(getSelectedVersionId());
//
//		for (int i = 0; i < filters.length; i++)
//			predicate = predicate.and(filters[i]);
//
//		List<SiteOverlappingDto> results = UcmdbServiceProvider.getInstance().getInvSiteService().getJPAQueryFactory()
//				.select(Projections.constructor(SiteOverlappingDto.class, QInvSite.invSite.id, QInvSite.invSite.name,
//						QInvSite.invSite.objectId, QInvSite.invSite.name, QInvSite.invSite.objectId))
//				.from(QInvSite.invSite).where(predicate)
//				.limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();
//
//		return results;
//	}
//
//	@Override
//	protected void setupGrid() {
//
////		JPAQuery<InvSite> x = UcmdbServiceProvider.getInstance().getInvSiteService().getJPAQueryFactory()
////				.select(QInvSite.invSite).from(QInvSite.invSite)
////				.where(QInvSite.invSite.versionId.eq(getSelectedVersionId()))
////				.leftJoin(QElementAdditionalInfoFixed.elementAdditionalInfoFixed)
////				.on(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.elementId.eq(QInvSite.invSite.id))
////				.leftJoin(QElementCustomizedAttribute.elementCustomizedAttribute)
////				.on(QElementCustomizedAttribute.elementCustomizedAttribute.id
////						.eq(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.fixedRef)
////						.and(QElementCustomizedAttribute.elementCustomizedAttribute.name.eq("Last 900 Status"))
////						.and(QElementCustomizedAttribute.elementCustomizedAttribute.name.eq("Last 1800 Status"))
////						.and(QElementCustomizedAttribute.elementCustomizedAttribute.name.eq("Last 2100 Status")))
////				.leftJoin(QElementCustConfConstraint.elementCustConfConstraint)
////				.on(QElementCustomizedAttribute.elementCustomizedAttribute.id
////						.eq(QElementCustConfConstraint.elementCustConfConstraint.customizedAttribute)
////						.and(QElementCustConfConstraint.elementCustConfConstraint.label.isNotNull())
////						.and(QElementCustConfConstraint.elementCustConfConstraint.label.isNotEmpty()));
//
//		addColumn(SiteOverlappingDto::getSiteName1, "site_name_1", "Site Name 1", QNpsArea.npsArea.name);
//
//		addColumn(SiteOverlappingDto::getSiteObjectId1, "site_ObjectId_1", "Site ObjectId 1", QNpsZone.npsZone);
//
//		addColumn(SiteOverlappingDto::getSiteName2, "site_name_2", "Site Name 2", QInvSite.invSite.name);
//
//		addColumn(SiteOverlappingDto::getSiteObjectId2, "site_ObjectId_2", "Site ObjectId 2", null);
//
//		addColumn(SiteOverlappingDto::getDistance, "distance", "Distance", QInvSite.invSite.objectId);
//
//		super.setupGrid();
//	}
//
//	@Override
//	protected boolean canActivate() {
//		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_MILESTONES_SHOW_REPORT);
//	}
//}