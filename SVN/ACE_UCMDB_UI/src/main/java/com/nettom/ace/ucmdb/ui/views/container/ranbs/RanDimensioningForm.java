package com.nettom.ace.ucmdb.ui.views.container.ranbs;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.form.dimensioning.FourGDimensioningForm;
import com.nettom.ace.ucmdb.ui.form.dimensioning.ThreeGDimensioningForm;
import com.nettom.ace.ucmdb.ui.form.dimensioning.TwoGDimensioningForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.Tabs.Orientation;
import com.vaadin.flow.data.binder.Binder;

public class RanDimensioningForm extends AbstractAceElementEditComponent<InvRanBsNode> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Binder<InvRanBsNode> invElementBinder;
	private Set<String> selectedTechnologies = new HashSet<>();
	private InvBts role2G;
	private InvNodeB role3G;
	private InvENodeB role4G; 
	
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	
	public RanDimensioningForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvRanBsNodeService(),elementObjectId,possibleNodeType);
		role2G = UcmdbServices.getInstance().getInvBtsService().findByRoleContainer(this.editedElement.getId(),
				getSelectedVersionId());
		role3G = UcmdbServices.getInstance().getInvNodeBService().findByRoleContainer(this.editedElement.getId(),
				getSelectedVersionId());
		role4G = UcmdbServices.getInstance().getInvENodeBService().findByRoleContainer(this.editedElement.getId(),
				getSelectedVersionId());
		initializeDefaultTechnologies();
		loadElement(elementObjectId);
		setWidthFull();
		VerticalLayout dimensioningTable = buildRanDimensioning();
		add(dimensioningTable);
	}
	
	private void initializeDefaultTechnologies() {
		
		if (role2G != null) {
			selectedTechnologies.add("2G");
		}
		if (role3G != null) {
			selectedTechnologies.add("3G");
		}
		if (role4G != null) {
			selectedTechnologies.add("4G");
		}
	}

	protected InvRanBsNode loadElement(String elementObjectId) {

		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
		}
		invElementBinder = new Binder<InvRanBsNode>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	
	protected VerticalLayout buildRanDimensioning() {
	    VerticalLayout dimensioning = new VerticalLayout();
	    VerticalLayout dimContent = new VerticalLayout();
	    dimensioning.setSpacing(false);
	    dimensioning.setWidthFull();
	    dimContent.setWidthFull();
	    dimContent.setMargin(false);
	    dimensioning.setPadding(isTemplateMapped());
	    
	    Tabs dimensioningTabs = new Tabs();
	    dimensioningTabs.setOrientation(Orientation.HORIZONTAL);

	    List<Tab> techTabs = new ArrayList<>();

	    if (role2G != null) {
	        Tab tab2G = new Tab("2G");
	        techTabs.add(tab2G);
	    }
	    if (role3G != null) {
	        Tab tab3G = new Tab("3G");
	        techTabs.add(tab3G);
	    }
	    if (role4G != null) {
	        Tab tab4G = new Tab("4G");
	        techTabs.add(tab4G);
	    }

	    dimensioningTabs.add(techTabs.toArray(new Tab[0]));

	    dimensioningTabs.addSelectedChangeListener(event -> {
	        if (event.getSelectedTab() != null) {
	            dimContent.removeAll();
	            String selectedTabLabel = event.getSelectedTab().getLabel();
	            if ("2G".equals(selectedTabLabel)) {
	                dimContent.add(add2GDimensioningFields());
	            } else if ("3G".equals(selectedTabLabel)) {
	                dimContent.add(add3GDimensioningFields());
	            } else if ("4G".equals(selectedTabLabel)) {
	                dimContent.add(add4GDimensioningFields());
	            }
	        }
	    });

	    if (!techTabs.isEmpty()) {
	        dimensioningTabs.setSelectedIndex(0);
	        String firstTabLabel = techTabs.get(0).getLabel();
	        if ("2G".equals(firstTabLabel)) {
	            dimContent.add(add2GDimensioningFields());
	        } else if ("3G".equals(firstTabLabel)) {
	            dimContent.add(add3GDimensioningFields());
	        } else if ("4G".equals(firstTabLabel)) {
	            dimContent.add(add4GDimensioningFields());
	        }
	    }

	    elementDetailsLayout.add(dimensioningTabs,dimContent);
	    return dimensioning;
	}


	
	private Component add2GDimensioningFields() {
		TwoGDimensioningForm dimensioningForm = new TwoGDimensioningForm(editedElement.getObjectId(),
				PossibleNodeType.RanBs);
		return dimensioningForm;
	}
	
	private Component add3GDimensioningFields() {
		ThreeGDimensioningForm dimensioningForm = new ThreeGDimensioningForm(editedElement.getObjectId(),
				PossibleNodeType.RanBs);
		return dimensioningForm;
	}
	
	private Component add4GDimensioningFields() {
		FourGDimensioningForm dimensioningForm = new FourGDimensioningForm(editedElement.getObjectId(),
				PossibleNodeType.RanBs);
		return dimensioningForm;
	}
	
	public Set<String> getSelectedTechnologies() {
		return selectedTechnologies;
	}

	public void setSelectedTechnologies(Set<String> selectedTechnologies) {
		this.selectedTechnologies = selectedTechnologies;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.RanBs;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		
	}

	@Override
	public boolean includeMap() {
		return false;
	}
	
}
