package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.HssType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.form.ServedNodeForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.binder.Binder;

public class HssNetworkingForm extends AbstractAceElementEditComponent<InvHss>{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private HssType hssType;
	protected static final String SERVEDMSCMSS = getTranslation("ucmdb.form.hss.servedmscmss");
	protected static final String SERVEDSGSN = getTranslation("ucmdb.form.hss.servedsgsn");
	protected static final String SERVEDGGSN = getTranslation("ucmdb.form.hss.servedggsn");

	
	public HssNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvHssService(), elementObjectId, possibleNodeType);
		
		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();

		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");
		
		
		List<ServedNode> servedNodes=new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode(SERVEDMSCMSS, PossibleNodeType.MSS,PossibleNodeType.MSC));
		servedNodes.add(new ServedNode(SERVEDSGSN, PossibleNodeType.SGSN));
		servedNodes.add(new ServedNode(SERVEDGGSN, PossibleNodeType.GGSN));
		
		ServedNodeForm servedNodeForm = new ServedNodeForm(editedElement == null?null:editedElement.getId(), servedNodes);
		
		Set<InvNode> selectedMssMscNodes = new HashSet<>();
		selectedMssMscNodes.addAll(UcmdbServices.getInstance().getInvMssService()
		                                  .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType));
		selectedMssMscNodes.addAll(UcmdbServices.getInstance().getInvMscService()
		                                  .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType));

		Set<InvSgsn> selectedSgsn =  UcmdbServices.getInstance().getInvSgsnService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedSgsntoInvNode = selectedSgsn.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvGgsn> selectedGgsn =  UcmdbServices.getInstance().getInvGgsnService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedGgsntoInvNode = selectedGgsn.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvMme> selectedMme =  UcmdbServices.getInstance().getInvMmeService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedMmetoInvNode = selectedMme.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		for (Entry<PossibleNodeType, MultiComboBox<InvNode>>  comboNode : servedNodeForm.getNodeTypeComboBoxes().entrySet()) {
			
			 switch (comboNode.getKey()) {
			 	case MSS: case MSC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvHss::getServedMssMsc,InvHss::setServedMssMsc);
			 		comboNode.getValue().setValue(selectedMssMscNodes);
		            this.editedElement.setServedMssMsc(selectedMssMscNodes); 
			 		break;
			 	case SGSN:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvHss::getServedSgsn,InvHss::setServedSgsn);
			 		comboNode.getValue().setValue(selectedSgsntoInvNode);
		            this.editedElement.setServedSgsn(selectedSgsntoInvNode); 
			 		break;
			 	case GGSN:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvHss::getServedGgsn,InvHss::setServedGgsn);
			 		comboNode.getValue().setValue(selectedGgsntoInvNode);
		            this.editedElement.setServedGgsn(selectedGgsntoInvNode); 
			 		break;
			 	case MME:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvHss::getServedMme,InvHss::setServedMme);
			 		comboNode.getValue().setValue(selectedMmetoInvNode);
		            this.editedElement.setServedMme(selectedMmetoInvNode); 
			 		break;
				default:
					break;
				}
			}
		
			elementDetailsLayout.add(connectionsLayout, servedNodeForm);
			storeOriginalValues(elementPropertiesformLayout.getChildren());
			storeOriginalValues(servedNodeForm.getFormLayout().getChildren());
		}
	
	public InvHss getinvHss() {
		return editedElement;
	}

	public Binder<InvHss> getBinder() {
		return invElementBinder;
	}

	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.HSS;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getHssService().saveNetworkingHss(editedElement, getSelectedVersionId());
	    }
	}

	@Override
	public boolean includeMap() {
		return false;
	}
	
	public HssType getHssType() {
		return hssType;
	}

	public void setHssType(HssType hssType) {
		this.hssType = hssType;
	}

	
	@Override
	protected InvHss loadElement(String elementObjectId) {
		if (PossibleNodeType.HSS.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvHssService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				hssType = UcmdbServices.getInstance().getHssTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvHss>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}

