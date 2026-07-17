package com.nettom.ace.ucmdb.ui.explorer.invetory;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.ui.HasViewManager;
import com.nettom.ace.ucmdb.ui.MainLayout;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.utils.BreadcrumbRegistry;
import com.nettom.ace.ucmdb.ui.views.InventoryHomeView;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;
import com.vaadin.flow.server.VaadinSession;

@ParentLayout(MainLayout.class)
@RoutePrefix(value = HasViewManager.MAIN_NAVIGATION_INVENTORY)
public class InventoryLayout extends UcmdbViewLayout implements BeforeEnterObserver {

	private static final long serialVersionUID = 3441066450593571046L;

	private static final String BREADCRUMB_SESSION_KEY = "inventory.breadcrumb.path";

	private VerticalLayout currentPathLayout = null;

	public InventoryLayout() {
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		Class<?> target = event.getNavigationTarget();
		Optional<Component> existing = getChildren()
				.filter(c -> "breadcrumb-bar".equals(c.getId().orElse(null)))
				.findFirst();

		if (InventoryHomeView.class.equals(target)) {
			if (existing.isPresent()) {
				remove(existing.get());
			}
			VaadinSession.getCurrent().setAttribute(BREADCRUMB_SESSION_KEY, null);
			return;
		}

		List<String> path = BreadcrumbRegistry.getInstance().getPath(target,event.getLocation().getQueryParameters().getParameters());

		String locationPath = event.getLocation().getPath();
		boolean isHome = HasViewManager.MAIN_NAVIGATION_INVENTORY.equals(locationPath)
				|| (HasViewManager.MAIN_NAVIGATION_INVENTORY + "/").equals(locationPath);

		if (path != null && !path.isEmpty()) {
			Component breadcrumb = buildBreadcrumb(path);
			breadcrumb.setId("breadcrumb-bar");
			if (existing.isPresent()) {
				resemble(existing.get(), breadcrumb);
			} else {
				addComponentAtIndex(0, breadcrumb);
			}
			VaadinSession.getCurrent().setAttribute(BREADCRUMB_SESSION_KEY, path);
		} else {
			if (isHome) {
				if (existing.isPresent()) {
					remove(existing.get());
				}
				VaadinSession.getCurrent().setAttribute(BREADCRUMB_SESSION_KEY, null);
			} else {
				@SuppressWarnings("unchecked")
				List<String> persisted = (List<String>) VaadinSession.getCurrent().getAttribute(BREADCRUMB_SESSION_KEY);
				if (persisted != null && !persisted.isEmpty()) {
					Component breadcrumb = buildBreadcrumb(persisted);
					breadcrumb.setId("breadcrumb-bar");
					if (existing.isPresent()) {
						resemble(existing.get(), breadcrumb);
					} else {
						addComponentAtIndex(0, breadcrumb);
					}
				} else {
					if (existing.isPresent()) {
						remove(existing.get());
					}
				}
			}
		}
	}

	private Component buildBreadcrumb(List<String> path) {
		HorizontalLayout breadcrumbLayout = new HorizontalLayout();
		breadcrumbLayout.setWidthFull();
		breadcrumbLayout.setPadding(false);
		breadcrumbLayout.setSpacing(false);
		breadcrumbLayout.addClassName("breadcrumb");

		Anchor inventoryLink = new Anchor(HasViewManager.MAIN_NAVIGATION_INVENTORY+"/inventory", "Inventory");
		inventoryLink.getStyle().set("text-decoration", "none");
		inventoryLink.addClassName("breadcrumb-item");
		inventoryLink.addClassName("breadcrumb-link");
		breadcrumbLayout.add(inventoryLink);

		for (int i = 0; i < path.size(); i++) {
			Span separator = new Span(">");
			separator.addClassName("breadcrumb-separator");
			breadcrumbLayout.add(separator);

			String label = path.get(i);

			if (i < path.size() - 1) {
				Span item = new Span(label);
				item.addClassName("breadcrumb-item");
				item.addClassName("breadcrumb-link");
				breadcrumbLayout.add(item);
			} else {
				Span item = new Span(label);
				item.addClassName("breadcrumb-item");
				item.addClassName("active");
				breadcrumbLayout.add(item);
			}
		}
		return breadcrumbLayout;
	}

	private void resemble(Component oldComponent, Component newComponent) {
		int index = getIndex(oldComponent);
		remove(oldComponent);
		addComponentAtIndex(Math.max(index, 0), newComponent);
	}

	private int getIndex(Component component) {
		Component[] children = getChildren().toArray(Component[]::new);
		for (int i = 0; i < children.length; i++) {
			if (children[i] == component) {
				return i;
			}
		}
		return -1;
	}
}