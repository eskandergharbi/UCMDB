package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.zone.AreaLevel;
import com.nettom.ace.ucmdb.domain.service.zone.AreaLevelService;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class AreaLevelComponent extends HorizontalLayout {

	private static final long serialVersionUID = 1L;

	private ComboBox<AreaLevel> levelComboBoxNumber, nameComboBox;

	private final String AREA_LEVEL = getTranslation("ucmdb.page.system.area.level");
	private final String NAME = getTranslation("ucmdb.page.system.name");

	private List<AreaLevel> lst;

	public AreaLevelComponent(AreaLevelService service) {
		lst = service.findAnyMatching();
		
		this.add(setupLevelNumberCombo(), setupNameCombo());
		this.setDefaultVerticalComponentAlignment(Alignment.CENTER);
	}

	public ComboBox<AreaLevel> setupNameCombo() {
		nameComboBox = new ComboBox<>(NAME);
		nameComboBox.setClearButtonVisible(true);
		nameComboBox.setLabel(NAME);
//		nameComboBox.setWidth("41%");
		nameComboBox.setRequiredIndicatorVisible(true);
		nameComboBox.setItemLabelGenerator(AreaLevel::getName);
		nameComboBox.setItems(lst);
		nameComboBox.setValue(
				lst.stream().filter(areaLevel -> areaLevel.getName().contentEquals("WILAYAH")).findFirst().orElse(null));

		nameComboBox.addValueChangeListener(e -> {
			if (e.getValue() != null) {
				nameComboBox.getValue().getName();
				levelComboBoxNumber.setValue(nameComboBox.getValue());
			} else
				levelComboBoxNumber.clear();
		});

		return nameComboBox;
	}

	public ComboBox<AreaLevel> setupLevelNumberCombo() {
		levelComboBoxNumber = new ComboBox<>(AREA_LEVEL);
		levelComboBoxNumber.setClearButtonVisible(true);
		levelComboBoxNumber.setLabel(AREA_LEVEL);
//		levelComboBoxNumber.setWidth("41%");
		levelComboBoxNumber.setRequiredIndicatorVisible(true);
		levelComboBoxNumber.setItemLabelGenerator(areaLevel -> areaLevel.getLevelNumber().toString());
		levelComboBoxNumber.setItems(lst);
		levelComboBoxNumber.setValue(lst.stream()
				.filter(areaLevel -> areaLevel.getLevelNumber().equals(1)).findFirst().orElse(null));

		levelComboBoxNumber.addValueChangeListener(e -> {
			if (e.getValue() != null) {
				levelComboBoxNumber.getValue().getLevelNumber();
				nameComboBox.setValue(levelComboBoxNumber.getValue());
			} else
				nameComboBox.clear();
		});

		return levelComboBoxNumber;
	}

	public ComboBox<AreaLevel> getLevelComboBoxNumber() {
		return levelComboBoxNumber;
	}

	public void setLevelComboBoxNumber(ComboBox<AreaLevel> levelComboBoxNumber) {
		this.levelComboBoxNumber = levelComboBoxNumber;
	}

	public ComboBox<AreaLevel> getNameComboBox() {
		return nameComboBox;
	}

	public void setNameComboBox(ComboBox<AreaLevel> nameComboBox) {
		this.nameComboBox = nameComboBox;
	}
}
