package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import org.vaadin.gatanaso.MultiselectComboBox;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeCableType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCable;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOspPathway;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.provider.DataProvider;

/**
 * 
 * @author tbah
 *
 * @param <E>
 * @param <T>
 */
public abstract class CableElementEditComponent<E extends InvCable, T extends NodeCableType>
        extends AbstractAceElementEditComponent<E> {

    private static final long serialVersionUID = 8958232147676015376L;
    private static final String OSP_PATHWAY_REQUIRED = getTranslation("ucmdb.view.osp-pathway.required");

    protected TextField nameField;
    protected DatePicker installDateField;
    protected TextField operatorField;
    protected TextField workOrderField;
    protected ComboBox<NodeCableType> typeCmb;
    protected MultiselectComboBox<InvOspPathway> ospPathwayCb;
    protected ComboBox<Integer> innerDuctCmb;
    protected List<NodeCableType> nodeTypes;
    protected TextField ospPathwayNameField;
    protected TextField ospPathwayIdField;

    public CableElementEditComponent(
            UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
            String elementId, PossibleNodeType nodeType, GisContext gmapBuilder, Class clazz) {
        super(entityService, elementId, nodeType, gmapBuilder, clazz);
    }

    public CableElementEditComponent(
            UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
            String elementId, PossibleNodeType nodeType, GisContext gmapBuilder) {
        super(entityService, elementId, nodeType, gmapBuilder);
    }

    @Override
    protected Component getElementPropertiesLayout() {
        super.getElementPropertiesLayout();

        // Load existing OSP Pathways
        List<InvOspPathway> invOspPathways = new ArrayList<>();
        if (editedElement != null && editedElement.getOspPathwayIds() != null) {
            invOspPathways = UcmdbServiceProvider.getInstance()
                    .getInvOspPathwayService()
                    .findAnyMatching(QInvOspPathway.invOspPathway.id.in(this.editedElement.getOspPathwayIds()));
        }
        this.editedElement.setOspPathways(new HashSet<>(invOspPathways));

        
        nameField = new TextField(UcmdbConstant.NAME);
        nameField.setWidthFull();
        installDateField = new DatePicker(UcmdbConstant.INSTALL_DATE);
        installDateField.setWidthFull();
        operatorField = new TextField(UcmdbConstant.OPERATOR);
        workOrderField = new TextField(UcmdbConstant.WORK_ORDER);

        ospPathwayCb = new MultiselectComboBox<>(UcmdbConstant.OSP_PATHWAYS);
        ospPathwayCb.setWidthFull();

        innerDuctCmb = new ComboBox<>(UcmdbConstant.INNER_DUCT);
        innerDuctCmb.setWidthFull();

        typeCmb = new ComboBox<>(UcmdbConstant.TYPE);
        typeCmb.setWidthFull();

        ospPathwayNameField = new TextField();
        ospPathwayIdField = new TextField();

        // Data providers
        typeCmb.setDataProvider((DataProvider<NodeCableType, String>) getNodeTypes());
        typeCmb.setItemLabelGenerator(item -> item != null && item.getName() != null ? item.getName() : "");

        ospPathwayCb.setDataProvider((DataProvider<InvOspPathway, String>) getOspPathways());
        ospPathwayCb.setItemLabelGenerator(item -> item != null && item.getName() != null ? item.getName() : "");
        innerDuctCmb.setItemLabelGenerator(item -> item != null ? item.toString() : "0");

        // Listener for dynamic updating of inner ducts
        ospPathwayCb.addValueChangeListener(listener -> {
            List<Integer> newInnerDucts = new ArrayList<>();
            if (!listener.getValue().isEmpty()) {
                for (InvOspPathway pathway : listener.getValue()) {
                	int countOfInnerduct = UcmdbServiceProvider.getInstance()
                			.getInvOspPathwayService().getCountOfInnerDuct(pathway,pathway.getVersionId());
                        for (int i = 1; i <= countOfInnerduct; i++) {
                            if (!newInnerDucts.contains(i)) {
                                newInnerDucts.add(i);
                            }
                        }
                    
                }
            }
            // If the current value is present, keep it
            if (editedElement.getInnerDuct() != null && !newInnerDucts.contains(editedElement.getInnerDuct())) {
                newInnerDucts.add(editedElement.getInnerDuct());
            }

            innerDuctCmb.setItems(newInnerDucts.isEmpty() ? Arrays.asList(1) : newInnerDucts);

            if (editedElement.getInnerDuct() != null && newInnerDucts.contains(editedElement.getInnerDuct())) {
                innerDuctCmb.setValue(editedElement.getInnerDuct());
            }
        });

        // Prepare the inner ducts if the component exists
        if (editedElement.getId() != null && editedElement.getOspPathWays() != null) {
            ospPathwayCb.setReadOnly(true);

            List<Integer> initialInnerDucts = new ArrayList<>();
            for (InvOspPathway pathway : editedElement.getOspPathWays()) {
                Integer count = pathway.getCountOfInnerDucts();
                if (count != null) {
                    for (int i = 1; i <= count; i++) {
                        if (!initialInnerDucts.contains(i)) initialInnerDucts.add(i);
                    }
                }
            }
            // Add the existing value if it is not in the list
            if (editedElement.getInnerDuct() != null && !initialInnerDucts.contains(editedElement.getInnerDuct())) {
                initialInnerDucts.add(editedElement.getInnerDuct());
            }

            innerDuctCmb.setItems(initialInnerDucts.isEmpty() ? Arrays.asList(1) : initialInnerDucts);

            if (editedElement.getInnerDuct() != null) {
                innerDuctCmb.setValue(editedElement.getInnerDuct());
            }
        }

        // Binder des champs
        invElementBinder.forField(nameField).asRequired().bind(InvCable::getName, InvCable::setName);
        invElementBinder.forField(installDateField)
                .withConverter(new LocalDateTimeToLocalDateConverter())
                .bind(InvCable::getInstallDate, InvCable::setInstallDate);
        invElementBinder.forField(netStatusComponent.getNepStatusCombo())
                .asRequired()
                .withValidator((v, c) -> (v == null || v.getId() == null)
                        ? ValidationResult.error(OSP_PATHWAY_REQUIRED)
                        : ValidationResult.ok())
                .bind(InvCable::getInvNetStatus, InvCable::setInvNetStatus);
        invElementBinder.forField(typeCmb)
                .asRequired()
                .withValidator((v, c) -> (v == null || v.getId() == null)
                        ? ValidationResult.error(OSP_PATHWAY_REQUIRED)
                        : ValidationResult.ok())
                .bind(InvCable::getType, InvCable::setType);
        invElementBinder.forField(workOrderField).bind(InvCable::getWorkOrder, InvCable::setWorkOrder);
        invElementBinder.forField(operatorField).bind(InvCable::getOperator, InvCable::setOperator);
        invElementBinder.forField(ospPathwayCb)
                .asRequired()
                .withValidator((v, c) -> (v == null || v.isEmpty())
                        ? ValidationResult.error(OSP_PATHWAY_REQUIRED)
                        : ValidationResult.ok())
                .withValidator((value, context) -> {
                    if (value != null && !value.isEmpty()) {
                        for (InvOspPathway pathway : value) {
                            if (pathway.getId() == null || pathway.getId().isEmpty()) {
                                return ValidationResult.error("Invalid OSP Pathway");
                            }
                        }
                    }
                    return ValidationResult.ok();
                })
                .bind(InvCable::getOspPathWays, (element, value) -> {
                    element.setOspPathways(value);
                    if (value != null && !value.isEmpty()) {
                        String pathwayIds = value.stream()
                                .map(InvOspPathway::getId)
                                .filter(id -> id != null && !id.isEmpty())
                                .collect(Collectors.joining(","));
                        String pathwayNames = value.stream()
                                .map(InvOspPathway::getName)
                                .filter(name -> name != null && !name.isEmpty())
                                .collect(Collectors.joining(","));
                        element.setOspPathwayId(pathwayIds);
                        element.setOspPathwayName(pathwayNames);
                    } else {
                        element.setOspPathwayId("");
                        element.setOspPathwayName("");
                    }
                });
        invElementBinder.forField(innerDuctCmb).asRequired()
                .bind(InvCable::getInnerDuct, InvCable::setInnerDuct);
        invElementBinder.forField(ospPathwayIdField)
                .bind(InvCable::getOspPathwayId, InvCable::setOspPathwayId);
        invElementBinder.forField(ospPathwayNameField)
                .bind(InvCable::getOspPathwayName, InvCable::setOspPathwayName);

        elementDetailsLayout.add(netStatusComponent.getFollowedAttLayout());
        storeOriginalValues(elementPropertiesformLayout.getChildren());
        storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());

        elementPropertiesformLayout.add(
                nameField, installDateField, operatorField, workOrderField,
                ospPathwayCb, innerDuctCmb, typeCmb
        );
        addCommonFields();

        if (editedElement.getOspPathWays() != null && !editedElement.getOspPathWays().isEmpty()) {
            ospPathwayCb.setValue(editedElement.getOspPathWays());
        }

        return elementDetailsLayout;
    }


    protected abstract DataProvider<? extends NodeCableType, String> getNodeTypes();

    protected abstract DataProvider<? extends InvOspPathway, String> getOspPathways();

    public E getInvCable() {
        return editedElement;
    }

    public Binder<E> getInvElementBinder() {
        return invElementBinder;
    }

    protected E loadElement(String elementObjectId) {
        if (elementObjectId != null) {
            editedElement = ((NetworkElementService<E, String, ? extends AbstractEntityRepository<E, String>>) entityService)
                    .findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
            this.isEditView = true;
        } else {
            this.editedElement = createNewInstance();
            this.isEditView = false;
            this.editedElement.setVersionId(getSelectedVersionId());
        }

        invElementBinder = new Binder<>();
        invElementBinder.setBean(editedElement);
        return editedElement;
    }

    private E createNewInstance() {
        try {
            Constructor<?> ctor = clazz.getConstructor();
            return (E) ctor.newInstance();
        } catch (Exception e) {
            getLogger().error("Error creating instance", e);
        }
        return null;
    }

    public MultiselectComboBox<InvOspPathway> getOspPathwayCb() {
        return ospPathwayCb;
    }

    public void setOspPathwayCb(MultiselectComboBox<InvOspPathway> ospPathwayCb) {
        this.ospPathwayCb = ospPathwayCb;
    }
}
