package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.bilgi.geokit.kernel.feature.geom.GKPoint;
import com.bilgi.geokit.kernel.util.GKDistance;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.model.view.site.QInvSite;
import com.nettom.ace.ucmdb.domain.service.view.InvSiteService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.Grid.SelectionMode;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.provider.ListDataProvider;

public class SiteOverlappingView extends VerticalLayout {

	private static final long serialVersionUID = -8020044362167647880L;

	Map<InvSite, List<InvSite>> groupedSites = new HashMap<InvSite, List<InvSite>>();
	ListDataProvider<InvSite> dataProvider;
	Grid<InvSite> grid = new Grid<>(InvSite.class, false);

	public SiteOverlappingView(InvSiteService service) {
		String versionId = UcmdbConstantUtils.getSelectedVersionId();

		grid.setHeightByRows(true);
		grid.setSelectionMode(SelectionMode.SINGLE);
		grid.setMultiSort(true);
		grid.addThemeVariants(GridVariant.MATERIAL_COLUMN_DIVIDERS, GridVariant.LUMO_ROW_STRIPES);
		grid.setWidthFull();

		NumberField field = new NumberField();
		field.setPlaceholder("Enter the distance");

		Button button = new Button("Send invite");
		button.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		button.addClickListener(e -> {
			try {
				getSitesOverlappingReport(versionId, field.getValue());
			} catch (UcmdbException e1) {
				e1.printStackTrace();
			}
			dataProvider = new ListDataProvider<InvSite>(groupedSites.keySet());
			System.out.println(groupedSites.keySet());
			dataProvider.refreshAll();

//			Map<InvSite, List<InvSite>> result = new HashMap<InvSite, List<InvSite>>();
//			try {
//				result = getSitesOverlappingReport(versionId, field.getValue());
//			} catch (UcmdbException e1) {
//				// TODO Auto-generated catch block
//				e1.printStackTrace();
//			}
//
//			List<InvSite> rows = new ArrayList<InvSite>();
//
//			for (Map.Entry<InvSite, List<InvSite>> entry : result.entrySet()) {
//				InvSite mainSite = entry.getKey();
//
//				for (InvSite overlapping : entry.getValue())
//					rows.add(overlapping);
//			}
//			
//			groupedSites.forEach((k, v) -> {
//				v.forEach(item -> {
//					rows.add(new Object[] { k.getName(), k.getObjectId(), item.getName(), item.getObjectId(),
//							GKDistance.distance(coordSys, new GKPoint(k.getLongitude(), k.getLatitude()),
//									new GKPoint(item.getLongitude(), item.getLatitude())) });
//				});
//			});
//			
//			grid.setDataProvider(dataProvider);
//			grid.getDataProvider().refreshAll();

			field.clear();
		});

		HorizontalLayout layout = new HorizontalLayout(field, button);
		layout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layout.setFlexGrow(1, field);

		add(layout, grid);
	}

//public class SiteOverlappingView extends GenericEntityCrudView<InvSite, String> {
//
//	private static final long serialVersionUID = -8020044362167647880L;
//
//	public SiteOverlappingView(InvSiteService service) {
//		super(QInvSite.invSite, service, PossibleNodeType.Site, UcmdbServices.getInstance().getSiteLayerService());
//		StringPath versionId = QInvSite.invSite.versionId;
//		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
//		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
//		dataProvider.setFilter(p);
//
//		exportItem(UcmdbActionConst.EXPORT_SITE_OVERLAPPING);
//	}
//
//	@Override
//	protected void setupGrid() {
//		super.setupGrid();
//
//		addColumn(InvSite::getName, "name1", "Site 1 Name", QInvSite.invSite.name);
//		addColumn(InvSite::getObjectId, "objectId1", "Site 1 ObjectId", QInvSite.invSite.objectId);
//		addColumn(InvSite::getName, "name2", "Site 2 Name", QInvSite.invSite.name);
//		addColumn(InvSite::getObjectId, "objectId2", "Site 2 ObjectId", QInvSite.invSite.objectId);
////		addColumn(InvSite::getObjectId, "objectId2", "Site 2 ObjectId", GKDistance.distance(usedProj,
////				new GKPoint(k.getLongitude(), k.getLatitude()), new GKPoint(item.getLongitude(), item.getLatitude())));
//	}

	public Map<InvSite, List<InvSite>> getSitesOverlappingReport(String versionId, double distance)
			throws UcmdbException {
		List<InvSite> sites = UcmdbServiceProvider.getInstance().getInvSiteService()
				.findAnyMatching(QInvSite.invSite.versionId.eq(UcmdbConstantUtils.getSelectedVersionId()));
		GKICoordinateSystem coordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem("geo_wgs84");

		sites.parallelStream().filter(site1 -> {
			Stream<Site> sites2 = sites.stream().filter(site2 -> {
				if (site1 != site2)
					if (GKDistance.distance(coordSys, new GKPoint(site1.getLongitude(), site1.getLatitude()),
							new GKPoint(site2.getLongitude(), site2.getLatitude())) <= distance)
						return true;

				return false;
			}).map(s -> {
				return null;
			});
			return true;
		});

		sites.stream().map((site) -> {
			return null;
		});

		for (InvSite site : sites) {
			List<InvSite> overlappedSites = sites.stream()
					.filter(c -> GKDistance.distance(coordSys, new GKPoint(site.getLongitude(), site.getLatitude()),
							new GKPoint(c.getLongitude(), c.getLatitude())) <= distance)
					.collect(Collectors.toList());
			overlappedSites.remove(site);
			overlappedSites.removeAll(groupedSites.keySet());

			if (!overlappedSites.isEmpty())
				groupedSites.put(site, overlappedSites);

			groupedSites.forEach((k, v) -> {
				v.forEach(item -> {
//					rows.add(new Object[] { k.getName(), k.getObjectId(), item.getName(), item.getObjectId(),
//							GKDistance.distance(coordSys, new GKPoint(k.getLongitude(), k.getLatitude()),
//									new GKPoint(item.getLongitude(), item.getLatitude())) });

					grid.addColumn(k.getName()).setHeader("Site Name 1");
					grid.addColumn(k.getObjectId()).setHeader("Site ObjectId 1");
					grid.addColumn(item.getName()).setHeader("Site Name 2");
					grid.addColumn(item.getObjectId()).setHeader("Site ObjectId 2");

					grid.addColumn(row -> GKDistance.distance(coordSys, new GKPoint(k.getLongitude(), k.getLatitude()),
							new GKPoint(item.getLongitude(), item.getLatitude()))).setHeader("Distance");
				});
			});
		}
		return groupedSites;
	}

//	@Override
//	protected boolean canActivate() {
//		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_OVERLAPPING_SHOW_REPORT);
//	}
}