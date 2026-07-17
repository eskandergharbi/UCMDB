package com.nettom.ace.ucmdb.ui.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand.IfMatchCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand.IfMatchIpCommands;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand.IfMatchIpv6Commands;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand.IfMatchRouteTypeCommands;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpPrefixList;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutePolicy;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H5;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.shared.Registration;

public class IfMatchGrid extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	private Map<HorizontalLayout, IfMatchRouteMapCommand> values = new HashMap<HorizontalLayout, IfMatchRouteMapCommand>();

	private H5 errorConfigBands = new H5();
	private FormLayout bandSubForm = new FormLayout();
	private FormLayout bandForm = new FormLayout();
	private TextField filterCommand = new TextField();
	private TextField filterParameter1 = new TextField();
	private TextField filterParameter2 = new TextField();
	private TextField filterDescription = new TextField();

	private InvRoutePolicy editedElement;

	public IfMatchGrid(String id) {
		editedElement = UcmdbServiceProvider.getInstance().getInvRoutePolicyService().findByIdAndVersionId(id,
				UcmdbConstantUtils.getSelectedVersionId());
		initGrid();
	}

	public void initGrid() {

		this.removeAll();
		errorConfigBands.setVisible(false);
		errorConfigBands.getStyle().set("color", "red");
		bandSubForm = new FormLayout();

		bandForm = new FormLayout();
		Button newBandButton = new Button("", VaadinIcon.PLUS.create(), item -> {
			filterCommand.clear();
			filterParameter1.clear();
			filterParameter2.clear();
			createBandRow(new IfMatchRouteMapCommand());
		});

		TextField commandLabel = new TextField();
		commandLabel.setValue("Command");
		commandLabel.setWidth("22%");
		commandLabel.setReadOnly(true);

		filterCommand.setWidth("22%");

		TextField parameter1Label = new TextField();
		parameter1Label.setValue("Parameter1");
		parameter1Label.setWidth("22%");
		parameter1Label.setReadOnly(true);

		filterParameter1.setWidth("22%");

		TextField parameter2Label = new TextField();
		parameter2Label.setValue("Parameter2");
		parameter2Label.setWidth("22%");
		parameter2Label.setReadOnly(true);

		filterParameter2.setWidth("22%");

		TextField descriptionLabel = new TextField();
		descriptionLabel.setValue("Description");
		descriptionLabel.setWidth("22%");
		descriptionLabel.setReadOnly(true);

		filterDescription.setWidth("22%");

		HorizontalLayout h2 = new HorizontalLayout();
		h2.setWidthFull();
		h2.setDefaultVerticalComponentAlignment(Alignment.CENTER);

		HorizontalLayout h3 = new HorizontalLayout();
		h3.setWidthFull();
		h3.setDefaultVerticalComponentAlignment(Alignment.CENTER);

		Button closeButton1 = new Button(new Icon(VaadinIcon.CLOSE_SMALL));
		closeButton1.addThemeVariants(ButtonVariant.LUMO_ICON);
		closeButton1.getElement().setAttribute("aria-label", "Close");
		closeButton1.getStyle().set("color", "red");
		closeButton1.setVisible(false);

		Button searchBtn = new Button(new Icon(VaadinIcon.SEARCH));
		searchBtn.addThemeVariants(ButtonVariant.LUMO_ICON);
		searchBtn.getElement().setAttribute("aria-label", "Close");
		searchBtn.getElement().setAttribute("title", "Reset Search");
		searchBtn.addClickListener(listener -> {
			values.entrySet().forEach(value -> {
				value.getKey().setVisible(true);
			});
			filterCommand.clear();
			filterParameter1.clear();
			filterParameter2.clear();
		});

		h3.add(searchBtn, filterCommand, filterParameter1, filterParameter2, filterDescription, closeButton1);
		h2.add(newBandButton, commandLabel, parameter1Label, parameter2Label, descriptionLabel, closeButton1);

		bandForm.add(h2, 2);
		bandForm.add(h3, 2);
		bandForm.add(bandSubForm, 2);
		bandForm.setWidthFull();
		bandForm.getElement().getStyle().set("overflow", "auto");
		bandForm.setWidth("100%");
		bandForm.getStyle().set("border", "2px solid #E6EAEE").set("padding", "5px");

		add(bandForm);

		List<TextField> fields = Arrays.asList(filterCommand, filterParameter1, filterParameter2);
		fields.forEach(field -> {
			field.setValueChangeMode(ValueChangeMode.EAGER);
			field.addValueChangeListener(listener -> {
				search();
			});
		});
	}

	public void createBandRow(IfMatchRouteMapCommand ifMatchRouteMapCommand) {
//		ifMatchRouteMapCommand.setBandTechnology(bandTechnology);

		HorizontalLayout h1 = new HorizontalLayout();
		h1.setWidthFull();
		Button closeButton = new Button(new Icon(VaadinIcon.TRASH));
		closeButton.addThemeVariants(ButtonVariant.LUMO_ICON);
		closeButton.getElement().setAttribute("aria-label", "Close");
		closeButton.getStyle().set("color", "red");

		closeButton.addClickListener(listener -> {
			bandSubForm.remove(h1);
			values.remove(h1);
		});

		ComboBox<IfMatchCommand> ifMatchCommandCombo = new ComboBox<IfMatchCommand>();
		ifMatchCommandCombo.setWidth("22%");
		ifMatchCommandCombo.setItems(IfMatchCommand.values());

		ifMatchCommandCombo.addFocusListener(event -> errorConfigBands.setVisible(false));

		ifMatchCommandCombo.addValueChangeListener(listener -> {
			if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
					&& !"".equals(listener.getValue().toString()) && values.get(h1) != null) {
				values.get(h1).setIfMatchCommand(ifMatchCommandCombo.getValue());
				search();
			}
		});

		TextField descriptionField = new TextField();

		AtomicReference<AbstractField<?, ?>> parameter1FieldRef = new AtomicReference<>(
				fillParameter1(ifMatchCommandCombo.getValue(), ifMatchRouteMapCommand.getParameter1(), h1));

		AtomicReference<AbstractField<?, ?>> returnLossFieldRef = new AtomicReference<>(
				fillParameter2(ifMatchCommandCombo.getValue(), parameter1FieldRef.get().getValue(),
						ifMatchRouteMapCommand.getParameter2(), h1));

		AtomicReference<Registration> param1RegRef = new AtomicReference<>();
		AtomicReference<Registration> returnRegRef = new AtomicReference<>();

		// helper that attaches the value-change listener to the provided parameter1
		// field
		Consumer<AbstractField<?, ?>> attachParam1Listener = field -> {
			// remove old listener if present
			Registration old = param1RegRef.getAndSet(null);
			if (old != null)
				old.remove();

			// if it's a TextField and you want changes while typing, enable EAGER mode
			if (field instanceof TextField) {
				((TextField) field).setValueChangeMode(ValueChangeMode.EAGER);
			}

			Registration reg = field.addValueChangeListener(event -> {
				Object newValue = event.getValue();

				AbstractField<?, ?> newReturnLoss = fillParameter2(ifMatchCommandCombo.getValue(), newValue,
						ifMatchRouteMapCommand.getParameter2(), h1);

				Registration oldReturn = returnRegRef.getAndSet(null);
				if (oldReturn != null)
					oldReturn.remove();

				returnLossFieldRef.set(newReturnLoss);

				h1.removeAll();
				h1.add(closeButton, ifMatchCommandCombo, field, returnLossFieldRef.get(), descriptionField);
			});

			param1RegRef.set(reg);
		};

		attachParam1Listener.accept(parameter1FieldRef.get());

		ifMatchCommandCombo.addValueChangeListener(evt -> {
			IfMatchCommand newCmd = evt.getValue();
			if (newCmd != null) {
				AbstractField<?, ?> newParam1 = fillParameter1(newCmd, ifMatchRouteMapCommand.getParameter1(), h1);
				parameter1FieldRef.set(newParam1);

				attachParam1Listener.accept(newParam1);

				AbstractField<?, ?> newReturnLoss = fillParameter2(newCmd, newParam1.getValue(),
						ifMatchRouteMapCommand.getParameter2(), h1);
				returnLossFieldRef.set(newReturnLoss);

				returnLossFieldRef.get().clear();
				returnLossFieldRef.get().setEnabled(true);
				descriptionField.clear();

				h1.removeAll();
				h1.add(closeButton, ifMatchCommandCombo, parameter1FieldRef.get(), returnLossFieldRef.get(),
						descriptionField);
			}
		});
		if (ifMatchRouteMapCommand.getIfMatchCommand() != null)
			ifMatchCommandCombo.setValue(ifMatchRouteMapCommand.getIfMatchCommand());

		if (ifMatchRouteMapCommand.getParameter1() != null && parameter1FieldRef.get() != null) {
			AbstractField<?, ?> field = parameter1FieldRef.get();
			Object value = ifMatchRouteMapCommand.getParameter1();

			if (field instanceof TextField && value instanceof String) {
				((TextField) field).setValue((String) value);

			} else if (field instanceof NumberField && value instanceof Double) {
				((NumberField) field).setValue((Double) value);

			} else if (field instanceof ComboBox) {
				ComboBox<?> combo = (ComboBox<?>) field;

				if (ifMatchRouteMapCommand.getIfMatchCommand() != null) {
					switch (ifMatchRouteMapCommand.getIfMatchCommand()) {
					case ACL:
						((ComboBox<String>) combo).setItems("standard", "advanced");
						((ComboBox<String>) combo).setValue(value.toString());
						break;
					case INTERFACECMD:
						((ComboBox<String>) combo).setItems(prepareInterfaces());
						((ComboBox<String>) combo).setValue(value.toString());
						break;
					case IPPREFIX:
						List<String> ipPrefixs = UcmdbServiceProvider.getInstance().getIpPrefixListService()
								.findByVersionIdAndNodeId(UcmdbConstantUtils.getSelectedVersionId(),
										editedElement.getNodeId())
								.stream().map(e -> e.getName()).collect(Collectors.toList());
						((ComboBox<String>) combo).setItems(ipPrefixs.toString());
						((ComboBox<String>) combo).setValue(value.toString());
						break;

					case IP:
						((ComboBox<IfMatchIpCommands>) combo).setItems(IfMatchIpCommands.values());
						((ComboBox<IfMatchIpCommands>) combo)
								.setValue(IfMatchIpCommands.valueFromString(value.toString()));
						break;

					case ROUTETYPE:
						((ComboBox<IfMatchRouteTypeCommands>) combo).setItems(IfMatchRouteTypeCommands.values());
						((ComboBox<IfMatchRouteTypeCommands>) combo)
								.setValue(IfMatchRouteTypeCommands.valueOf(value.toString()));
						break;

					case IPV6:
						((ComboBox<IfMatchIpv6Commands>) combo).setItems(IfMatchIpv6Commands.values());
						((ComboBox<IfMatchIpv6Commands>) combo).setValue(IfMatchIpv6Commands.valueOf(value.toString()));
						break;

					default:
						break;
					}
				}
			}
		}

		if (ifMatchRouteMapCommand.getParameter2() != null && returnLossFieldRef.get() != null) {
			AbstractField<?, ?> field = returnLossFieldRef.get();

			Object value = ifMatchRouteMapCommand.getParameter2();

			if (field instanceof TextField && value instanceof String) {
				((TextField) field).setValue((String) value);
			} else if (field instanceof NumberField && value instanceof Double) {
				((NumberField) field).setValue((Double) value);
			} else if (field instanceof ComboBox) {
				ComboBox<String> combo = (ComboBox) field;

				if (ifMatchRouteMapCommand.getParameter1() != null)
					if (ifMatchRouteMapCommand.getIfMatchCommand().equals(IfMatchCommand.IP))
						if (value != null) {
							if ((ifMatchRouteMapCommand.getParameter1()
									.equals(IfMatchIpCommands.GROUPADDRESSACL.toString()))
									|| (ifMatchRouteMapCommand.getParameter1()
											.equals(IfMatchIpCommands.NEXTHOPACL.toString()))
									|| (ifMatchRouteMapCommand.getParameter1()
											.equals(IfMatchIpCommands.ROUTESOURCEACL.toString()))) {
								((ComboBox<String>) combo).setItems("standard", "advanced");
								((ComboBox<String>) combo).setValue(value.toString());
							}
							if ((ifMatchRouteMapCommand.getParameter1()
									.equals(IfMatchIpCommands.GROUPADDRESSIPPREFIX.toString()))
									|| (ifMatchRouteMapCommand.getParameter1()
											.equals(IfMatchIpCommands.NEXTHOPIPPREFIX.toString()))
									|| (ifMatchRouteMapCommand.getParameter1()
											.equals(IfMatchIpCommands.ROUTESOURCEIPPREFIX.toString()))) {
								List<String> ipPrefixs = UcmdbServiceProvider.getInstance().getIpPrefixListService()
										.findByVersionIdAndNodeId(UcmdbConstantUtils.getSelectedVersionId(),
												editedElement.getNodeId())
										.stream().map(e -> e.getName()).collect(Collectors.toList());
								combo.setItems(ipPrefixs);
								((ComboBox<String>) combo).setValue(value.toString());
							}
						}
			}
		}

		if (ifMatchRouteMapCommand.getDescription() != null)
			descriptionField.setValue(ifMatchRouteMapCommand.getDescription());

		descriptionField.addFocusListener(event -> errorConfigBands.setVisible(false));

		descriptionField.addValueChangeListener(listener -> {
			values.get(h1).setDescription(listener.getValue());
			search();
		});

		descriptionField.setWidth("22%");

		h1.add(closeButton, ifMatchCommandCombo, parameter1FieldRef.get(), returnLossFieldRef.get(), descriptionField);
		bandSubForm.add(h1, 2);

		values.put(h1, ifMatchRouteMapCommand);

	}

	public Set<IfMatchRouteMapCommand> getIfMatchRouteMapCommands() {
		return values.values().stream().collect(Collectors.toSet());
	}

	public void setIfMatchRouteMapCommands(Set<IfMatchRouteMapCommand> commands) {
		commands = values.values().stream().collect(Collectors.toSet());
	}

	public H5 getErrorConfigBands() {
		return errorConfigBands;
	}

	public void initValues() {
		this.values = new HashMap<HorizontalLayout, IfMatchRouteMapCommand>();
	}

	public void search() {
		values.entrySet().forEach(value -> {
			value.getKey().setVisible(true);

			if (filterCommand.getValue() != null && !"".equals(filterCommand.getValue()))
				if (value.getValue().getIfMatchCommand() == null || !value.getValue().getIfMatchCommand().name()
						.toLowerCase().trim().contains(filterCommand.getValue().toLowerCase().trim()))
					value.getKey().setVisible(false);

			if (filterParameter1.getValue() != null && !"".equals(filterParameter1.getValue())) {
				if (value.getValue().getParameter1() == null)
					value.getKey().setVisible(false);
				else {
					String numberAsString = value.getValue().getParameter1();
					if (!numberAsString.contains(filterParameter1.getValue()))
						value.getKey().setVisible(false);
				}
			}

			if (filterParameter2.getValue() != null && !"".equals(filterParameter2.getValue())) {
				if (value.getValue().getParameter2() == null)
					value.getKey().setVisible(false);
				else {
					String numberAsString = value.getValue().getParameter2();
					if (!numberAsString.contains(filterParameter2.getValue()))
						value.getKey().setVisible(false);
				}
			}
		});
	}

	public AbstractField<?,?> fillParameter1(IfMatchCommand command, String value, HorizontalLayout layout) {
		fillParameter2(command, "", "", layout);
		value = "";
		if (command != null) {
			if (command.equals(IfMatchCommand.ACL)) {
				ComboBox<String> combo = new ComboBox<String>();
				combo.setItems("standard", "advanced");

				if (value != null && !value.isEmpty() && !"".equals(value))
					combo.setValue(value);

				combo.addFocusListener(event -> errorConfigBands.setVisible(false));

				combo.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter1(listener.getValue());
						search();
					}
				});

				combo.setWidth("22%");

				return combo;
			}

			if ((command.equals(IfMatchCommand.ASPATHFILTER)) || (command.equals(IfMatchCommand.COMMUNITYFILTER))
					|| (command.equals(IfMatchCommand.EXTCOMMUNITYFILTER))) {
				TextField field = new TextField();

				if (value != null && !value.isEmpty() && !"".equals(value))
					field.setValue(value);

				field.addFocusListener(event -> errorConfigBands.setVisible(false));

				field.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter1(listener.getValue());
						search();
					}
				});

				field.setWidth("22%");

				return field;
			}
			if ((command.equals(IfMatchCommand.COST)) || (command.equals(IfMatchCommand.TAG))) {
				IntegerField field = new IntegerField();

				if (value != null && !value.isEmpty() && !"".equals(value))
					field.setValue(Integer.valueOf(value));

				field.addFocusListener(event -> errorConfigBands.setVisible(false));

				field.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter1(listener.getValue().toString());
						search();
					}
				});

				field.setWidth("22%");

				return field;
			}
			if (command.equals(IfMatchCommand.INTERFACECMD)) {
				ComboBox<String> combo = new ComboBox<String>();
				combo.setItems(prepareInterfaces());

				if (value != null && !value.isEmpty() && !"".equals(value))
					combo.setValue(value);

				combo.addFocusListener(event -> errorConfigBands.setVisible(false));

				combo.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter1(listener.getValue());
						search();
					}
				});

				combo.setWidth("22%");

				return combo;
			}

			if (command.equals(IfMatchCommand.IP)) {
				ComboBox<IfMatchIpCommands> combo = new ComboBox<IfMatchIpCommands>();
				combo.setItems(IfMatchIpCommands.values());

				if (value != null && !value.isEmpty() && !"".equals(value))
					if (IfMatchIpCommands.values().toString().contains((value)))
						combo.setValue(IfMatchIpCommands.valueOf(value));

				combo.addFocusListener(event -> errorConfigBands.setVisible(false));

				combo.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter1(listener.getValue().toString());
						search();
					}
				});

				combo.setWidth("22%");

				return combo;
			}

			if (command.equals(IfMatchCommand.IPPREFIX)) {
				ComboBox<String> combo = new ComboBox<String>();

				if (editedElement != null && editedElement.getId() != null) {
					List<String> ipPrefixs = UcmdbServiceProvider.getInstance().getIpPrefixListService()
							.findByVersionIdAndNodeId(UcmdbConstantUtils.getSelectedVersionId(),
									editedElement.getNodeId())
							.stream().map(e -> e.getName()).collect(Collectors.toList());
					combo.setItems(ipPrefixs);
				}

				if (value != null && !value.isEmpty() && !"".equals(value))
					combo.setValue(value);

				combo.addFocusListener(event -> errorConfigBands.setVisible(false));

				combo.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter1(listener.getValue());
						search();
					}
				});

				combo.setWidth("22%");

				return combo;
			}

			if (command.equals(IfMatchCommand.MPLSLABEL)) {
				TextField field = new TextField();
//				field.setEnabled(false);

				if (value != null && !value.isEmpty() && !"".equals(value))
					field.setValue(value);

				field.addFocusListener(event -> errorConfigBands.setVisible(false));

				field.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter1(listener.getValue());
						search();
					}
				});

				field.setWidth("22%");

				return field;
			}

			if (command.equals(IfMatchCommand.RDFILTER)) {
				IntegerField field = new IntegerField();
				field.setMax(199);
				field.setMin(0);

				if (value != null && !value.isEmpty() && !"".equals(value))
					field.setValue(Integer.valueOf(value));

				field.addFocusListener(event -> errorConfigBands.setVisible(false));

				field.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter1(listener.getValue().toString());
						search();
					}
				});

				field.setWidth("22%");

				return field;
			}

			if (command.equals(IfMatchCommand.ROUTETYPE)) {
				ComboBox<IfMatchRouteTypeCommands> combo = new ComboBox<IfMatchRouteTypeCommands>();
				combo.setItems(IfMatchRouteTypeCommands.values());

				if (value != null && !value.isEmpty() && !"".equals(value))
					if (IfMatchRouteTypeCommands.values().toString().contains((value)))
						combo.setValue(IfMatchRouteTypeCommands.valueOf(value));

				combo.addFocusListener(event -> errorConfigBands.setVisible(false));

				combo.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter1(listener.getValue().toString());
						search();
					}
				});

				combo.setWidth("22%");

				return combo;
			}

			if (command.equals(IfMatchCommand.IPV6)) {
				ComboBox<IfMatchIpv6Commands> combo = new ComboBox<IfMatchIpv6Commands>();
				combo.setItems(IfMatchIpv6Commands.values());

				if (value != null && !value.isEmpty() && !"".equals(value))
					if (IfMatchIpv6Commands.values().toString().contains((value)))
						combo.setValue(IfMatchIpv6Commands.valueOf(value));

				combo.addFocusListener(event -> errorConfigBands.setVisible(false));

				combo.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter1(listener.getValue().toString());
						search();
					}
				});

				combo.setWidth("22%");

				return combo;
			}
		}

		TextField field = new TextField();

		if (value != null && !value.isEmpty() && !"".equals(value))
			field.setValue(value);

		field.addFocusListener(event -> errorConfigBands.setVisible(false));

		field.addValueChangeListener(listener -> {
			if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
					&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
				values.get(layout).setParameter1(listener.getValue());
				search();
			}
		});

		field.setWidth("22%");
		return field;
	}

	public AbstractField<?,?> fillParameter2(IfMatchCommand command, Object object, String value, HorizontalLayout layout) {
		value = "";
		if (command != null) {
			if (command.equals(IfMatchCommand.IP)) {
				if (object != null) {
					if ((object.toString().equals(IfMatchIpCommands.GROUPADDRESSACL.toString()))
							|| (object.toString().equals(IfMatchIpCommands.NEXTHOPACL.toString()))
							|| (object.toString().equals(IfMatchIpCommands.ROUTESOURCEACL.toString()))) {
						ComboBox<String> combo = new ComboBox<String>();
						combo.setItems("standard", "advanced");

						if (value != null && !value.isEmpty() && !"".equals(value))
							combo.setValue(value);

						combo.addFocusListener(event -> errorConfigBands.setVisible(false));

						combo.addValueChangeListener(listener -> {
							if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
									&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
								values.get(layout).setParameter2(listener.getValue());
								search();
							}
						});

						combo.setWidth("22%");

						return combo;
					}

					if ((object.toString().equals(IfMatchIpCommands.GROUPADDRESSIPPREFIX.toString()))
							|| (object.toString().equals(IfMatchIpCommands.NEXTHOPIPPREFIX.toString()))
							|| (object.toString().equals(IfMatchIpCommands.ROUTESOURCEIPPREFIX.toString()))) {
						ComboBox<String> combo = new ComboBox<String>();

						if (editedElement != null && editedElement.getId() != null) {
							List<String> ipPrefixs = UcmdbServiceProvider.getInstance().getIpPrefixListService()
									.findByVersionIdAndNodeId(UcmdbConstantUtils.getSelectedVersionId(),
											editedElement.getNodeId())
									.stream().map(e -> e.getName()).collect(Collectors.toList());
							combo.setItems(ipPrefixs);
						}

						if (value != null && !value.isEmpty() && !"".equals(value))
							combo.setValue(value);

						combo.addFocusListener(event -> errorConfigBands.setVisible(false));

						combo.addValueChangeListener(listener -> {
							if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
									&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
								values.get(layout).setParameter2(listener.getValue());
								search();
							}
						});
//
						combo.setWidth("22%");

						return combo;
					}
				}
			}

			else if (command.equals(IfMatchCommand.IPV6)) {
				ComboBox<String> combo = new ComboBox<String>();

				if (editedElement != null && editedElement.getId() != null) {
					List<IpPrefixList> ipPrefixs = UcmdbServiceProvider.getInstance().getIpPrefixListService()
							.findByVersionIdAndNodeId(UcmdbConstantUtils.getSelectedVersionId(),
									editedElement.getNodeId());
					for (IpPrefixList ipPrefix : ipPrefixs)
						combo.setItems(ipPrefix.getName());
				}
				if (value != null && !value.isEmpty() && !"".equals(value))
					combo.setValue(value);

				combo.addFocusListener(event -> errorConfigBands.setVisible(false));

				combo.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter2(listener.getValue());
						search();
					}
				});
//
				combo.setWidth("22%");

				return combo;
			} else {
				TextField field = new TextField();
//				field.setEnabled(false);

				if (value != null && !value.isEmpty() && !"".equals(value))
					field.setValue(value);

				field.addFocusListener(event -> errorConfigBands.setVisible(false));

				field.addValueChangeListener(listener -> {
					if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
							&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
						values.get(layout).setParameter2(listener.getValue());
						search();
					}
				});

				field.setWidth("22%");

				return field;
			}
		}

		TextField field = new TextField();

		if (value != null && !value.isEmpty() && !"".equals(value))
			field.setValue(value);

		field.addFocusListener(event -> errorConfigBands.setVisible(false));

		field.addValueChangeListener(listener -> {
			if (listener.getValue() != null && !listener.getValue().toString().isEmpty()
					&& !"".equals(listener.getValue().toString()) && values.get(layout) != null) {
				values.get(layout).setParameter2(listener.getValue());
				search();
			}
		});

		field.setWidth("22%");

		return field;
	}

	private List<String> prepareInterfaces() {
		Router router = null;
		if (editedElement != null && editedElement.getId() != null)
			router = UcmdbServiceProvider.getInstance().getVersionService()
					.getRouter(UcmdbConstantUtils.getSelectedVersionId(), editedElement.getNodeId());

		List<String> physicalInterfaces = new ArrayList<String>();
		List<String> subInterfaces = new ArrayList<String>();
		List<String> logicalInterfaces = new ArrayList<String>();
		List<LogicalInterface> list2 = new ArrayList<LogicalInterface>();

		if (router != null) {
			UcmdbServiceProvider.getInstance().getPhysicalConfigurationService().fillTelPhInfo(router,
					UcmdbConstantUtils.getSelectedVersionId());

			List<NodeInterfaceBean> list = new ArrayList<NodeInterfaceBean>(
					UcmdbServiceProvider.getInstance().getNodeInterfaceService().getAllInterfacesMap(router.getId(),
							PossibleNodeType.Router, UcmdbConstantUtils.getSelectedVersionId()).values());
			Collections.sort(list);

			for (NodeInterfaceBean interfaceBean : list) {
				physicalInterfaces.add(UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.getPortCaption(interfaceBean.getNode(), interfaceBean));
				for (SubInterface subInterface : interfaceBean.getSubInterfaces())
					subInterfaces.add(subInterface.getName());
			}

			if (editedElement != null && editedElement.getId() != null)
				list2 = UcmdbServiceProvider.getInstance().getVersionService().getLogicalInterfacesByNodeId(
						UcmdbConstantUtils.getSelectedVersionId(), editedElement.getNodeId());
		}

		Collections.sort(list2, new Comparator<LogicalInterface>() {

			@Override
			public int compare(LogicalInterface o1, LogicalInterface o2) {
				return o1.getInterfaceName().compareTo(o2.getInterfaceName());
			}
		});

		for (LogicalInterface logicalInterface : list2) {
			logicalInterfaces.add(logicalInterface.getInterfaceName());
		}

		List<String> allInterfaces = new ArrayList<String>();
		allInterfaces.addAll(physicalInterfaces);
		allInterfaces.addAll(logicalInterfaces);
		allInterfaces.addAll(subInterfaces);

		return allInterfaces;
	}
}