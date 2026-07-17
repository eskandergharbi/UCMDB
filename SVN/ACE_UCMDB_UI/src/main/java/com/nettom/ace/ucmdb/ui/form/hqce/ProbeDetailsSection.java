package com.nettom.ace.ucmdb.ui.form.hqce;

import java.util.Collections;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.CustomNeProbeDetails;
import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.FieldFactory;
import com.nettom.ace.ucmdb.ui.utils.LabelGenerators;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class ProbeDetailsSection {

	private static final Logger logger = LoggerFactory.getLogger(ProbeDetailsSection.class);

	private final ComboBox<CustomNeProbeDetails> probeId;
	private final TextField probeName;
	private final TextField probeOwner;
	private final TextField routerProbeName;
	private final ComboBox<LightNodeInterface> interfaceName;

	private final String selectedVersionId;

	public ProbeDetailsSection(Binder<InvHqCeRelation> binder, String selectedVersionId,
			InvHqCeRelation editedElement) {
		this.selectedVersionId = selectedVersionId;

		this.probeId = FieldFactory.createComboBox(getTranslation("ucmdb.form.hqce.probe-id"));
		this.probeName = FieldFactory.createReadOnlyTextField(getTranslation("ucmdb.form.hqce.probe-name"));
		this.probeOwner = FieldFactory.createReadOnlyTextField(getTranslation("ucmdb.form.hqce.probe-owner"));
		this.routerProbeName = FieldFactory
				.createReadOnlyTextField(getTranslation("ucmdb.form.hqce.router-probe-name"));
		this.interfaceName = FieldFactory.createComboBox(getTranslation("ucmdb.form.hqce.interface-name"));

		probeId.setItemLabelGenerator(probe -> probe != null && probe.getProbeId() != null ? probe.getProbeId() : "");
		interfaceName.setItemLabelGenerator(LabelGenerators.interfaceLabelGenerator());

		setupProbeIdData(editedElement);

		setupInterfaceNameData(editedElement);

		setupBindings(binder);

		setupInteractions();
	}

	private void setupProbeIdData(InvHqCeRelation editedElement) {
		try {
			if (editedElement != null && editedElement.getHqNEs() != null && editedElement.getHqNEs().getId() != null) {
				String hqIdValue = editedElement.getHqNEs().getId();
				probeId.setItems(UcmdbServices.getInstance().getInvHqCeRelationService().getProdeDetails(hqIdValue,
						selectedVersionId));
			} else {
				probeId.setItems(Collections.emptyList());
			}
		} catch (UcmdbException e) {
			logger.error("Error setting up probe ID data", e);
			probeId.setItems(Collections.emptyList());
		}
	}

	private void setupInterfaceNameData(InvHqCeRelation editedElement) {
		if (editedElement != null && editedElement.getCeNEs() != null && editedElement.getCeNEs().getId() != null) {
			String ceId = editedElement.getCeNEs().getId();
			interfaceName.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightAllNodeInterfaces(selectedVersionId, ceId));
		} else {
			interfaceName.setItems(Collections.emptyList());
		}
	}

	private void setupBindings(Binder<InvHqCeRelation> binder) {
		binder.forField(probeId).bind(relation -> {
			if (relation.getProbe_Id() == null || relation.getProbe_Id().isEmpty()) {
				return null;
			}
			return null;
		}, (relation, probe) -> {
			if (probe != null) {
				relation.setProbe_Id(probe.getProbeId());
				probeName.setValue(probe.getProbeName() != null ? probe.getProbeName() : "");
				probeOwner.setValue(probe.getProbeOwner() != null ? probe.getProbeOwner() : "");
				routerProbeName.setValue(probe.getNeProbeName() != null ? probe.getNeProbeName() : "");
			} else {
				relation.setProbe_Id(null);
				probeName.clear();
				probeOwner.clear();
				routerProbeName.clear();
			}
		});

		binder.forField(interfaceName).bind(InvHqCeRelation::getLightNodeInterface,
				InvHqCeRelation::setLightNodeInterface);
	}

	private void setupInteractions() {
		probeId.addValueChangeListener(event -> {
			CustomNeProbeDetails probe = event.getValue();
			if (probe != null) {
				probeName.setValue(probe.getProbeName() != null ? probe.getProbeName() : "");
				probeOwner.setValue(probe.getProbeOwner() != null ? probe.getProbeOwner() : "");
				routerProbeName.setValue(probe.getNeProbeName() != null ? probe.getNeProbeName() : "");
			} else {
				probeName.clear();
				probeOwner.clear();
				routerProbeName.clear();
			}
		});
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public void updateInterfaceOptions(String ceRouterId) {
		if (ceRouterId != null) {
			interfaceName.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightAllNodeInterfaces(selectedVersionId, ceRouterId));
		} else {
			interfaceName.setItems(Collections.emptyList());
		}
	}

	public void updateProbeOptions(String hqRouterId) {
		try {
			if (hqRouterId != null) {
				probeId.setItems(UcmdbServices.getInstance().getInvHqCeRelationService().getProdeDetails(hqRouterId,
						selectedVersionId));
			} else {
				probeId.setItems(Collections.emptyList());
			}
		} catch (UcmdbException e) {
			logger.error("Error updating probe options for HQ router ID: {}", hqRouterId, e);
			probeId.setItems(Collections.emptyList());
		}
	}

	public ComboBox<CustomNeProbeDetails> getProbeId() {
		return probeId;
	}

	public TextField getProbeName() {
		return probeName;
	}

	public TextField getProbeOwner() {
		return probeOwner;
	}

	public TextField getRouterProbeName() {
		return routerProbeName;
	}

	public ComboBox<LightNodeInterface> getInterfaceName() {
		return interfaceName;
	}
}
