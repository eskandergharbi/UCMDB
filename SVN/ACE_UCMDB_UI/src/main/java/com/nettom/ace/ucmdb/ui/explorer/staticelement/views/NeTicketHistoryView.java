package com.nettom.ace.ucmdb.ui.explorer.staticelement.views;

import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.dto.tickets.NeTicketDto;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.staticelement.CrLogsAndTicketManagementPage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TICKETS_HISTORY, layout = CrLogsAndTicketManagementPage.class)
public class NeTicketHistoryView extends VerticalLayout {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Grid<NeTicketDto> grid;
 
	public NeTicketHistoryView() {
 		grid = new Grid<NeTicketDto>();
		grid.setWidthFull();

		add(buildSearchBar());
		setupGrid();
		add(grid);

	}

	private void setupGrid() {
		setupColumns();

	}

	private void setupColumns() {
		getGrid().addColumn(NeTicketDto::getTicketId).setKey("ticket_id").setHeader("Ticket Id").setAutoWidth(true)
				.setFlexGrow(0).setSortable(true);
		getGrid().addColumn(NeTicketDto::getIssueCategory).setKey("issue_cat").setHeader("Issue Category")
				.setAutoWidth(true).setFlexGrow(0).setSortable(true);
		getGrid().addColumn(NeTicketDto::getIssueSubCategory).setKey("issue_sub_cat").setHeader("Issue Sub Category")
				.setAutoWidth(true).setFlexGrow(0).setSortable(true);
		getGrid().addColumn(NeTicketDto::getIssueSeverity).setKey("IssueSeverity").setHeader("Issue Severity")
				.setAutoWidth(true).setFlexGrow(0).setSortable(true);
		getGrid().addColumn(NeTicketDto::getStatus).setKey("Status").setHeader("Status").setAutoWidth(true)
				.setFlexGrow(0).setSortable(true);
		getGrid().addColumn(NeTicketDto::getOpenDate).setKey("OpenDate").setHeader("Open Date").setAutoWidth(true)
				.setFlexGrow(0).setSortable(true);
		getGrid().addColumn(NeTicketDto::getResolvedDate).setKey("ResolvedDate").setHeader("Resolved Date")
				.setAutoWidth(true).setFlexGrow(0).setSortable(true);
		getGrid().addColumn(NeTicketDto::getResolvedBy).setKey("ResolvedBy").setHeader("Resolved By").setAutoWidth(true)
				.setFlexGrow(0).setSortable(true);

		getGrid().addColumn(NeTicketDto::getClosureDate).setKey("ClosureDate").setHeader("Closure Date")
				.setAutoWidth(true).setFlexGrow(0).setSortable(true);
		getGrid().addColumn(NeTicketDto::getClosedBy).setKey("ClosedBy").setHeader("Closed By").setAutoWidth(true)
				.setFlexGrow(0).setSortable(true);
		getGrid().addColumn(NeTicketDto::getClosureCode).setKey("ClosureCode").setHeader("Closure Code")
				.setAutoWidth(true).setFlexGrow(0).setSortable(true);
		getGrid().addColumn(NeTicketDto::getClosureComment).setKey("ClosureComment").setHeader("Closure Comment")
				.setAutoWidth(true).setFlexGrow(0).setSortable(true);

	}

	private Component buildSearchBar() {
		VerticalLayout searchBar = new VerticalLayout();
		searchBar.setAlignItems(Alignment.END);
		searchBar.setJustifyContentMode(JustifyContentMode.END);
		FormLayout formLayout = new FormLayout();
		formLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));

		searchBar.setClassName("border-resize");
		TextField neField = new TextField();
		neField.setLabel("Ne Id/Name");
		neField.setRequired(true);
		DatePicker startDateField = new DatePicker();
		startDateField.setLabel("Start Date");
		DatePicker endDateField = new DatePicker();
		endDateField.setLabel("End Date");

		Button searchButton = new Button("Search");
		
		searchButton.addClickListener(listener -> {
			try {
				Date startDate=null,endDate=null ;
				if(startDateField.getValue()!=null)
					startDate= Date.from(startDateField.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant() );
					
				if(endDateField.getValue()!=null)
					endDate= Date.from(endDateField.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant() );
					
				grid.setItems(UcmdbServiceProvider.getInstance().getNeCrService().getTransferredNeTicketsBySearchCriteria(
						neField.getValue(),startDate,endDate));
			} catch (UcmdbException e) {
				grid.setItems(Arrays.asList());
			}
		});
		formLayout.add(neField);
		formLayout.add(startDateField);
		formLayout.add(endDateField);

		searchBar.add(formLayout, searchButton);
		return searchBar;
	}

	class NeTicketfilter {
		private String neId;
		private Date startDate;
		private Date endDate;

		public Date getEndDate() {
			return endDate;
		}

		public String getNeId() {
			return neId;
		}

		public void setNeId(String neId) {
			this.neId = neId;
		}

		public Date getStartDate() {
			return startDate;
		}

		public void setStartDate(Date startDate) {
			this.startDate = startDate;
		}

		public void setEndDate(Date endDate) {
			this.endDate = endDate;
		}
	}

	public Grid<NeTicketDto> getGrid() {
		return grid;
	}

}
