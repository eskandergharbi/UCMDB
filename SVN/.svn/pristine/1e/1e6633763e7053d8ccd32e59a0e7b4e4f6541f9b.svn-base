package com.nettom.ace.ucmdb.ui.explorer.staticelement.views;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.cr.QCrLog;
import com.nettom.ace.ucmdb.domain.model.cr.QNeCrLog;
import com.nettom.ace.ucmdb.domain.model.dto.tickets.NeCrLogDto;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.staticelement.CrLogsAndTicketManagementPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CR_LOGS_TICKETS, layout = CrLogsAndTicketManagementPage.class)
public class CrLogsTicketsHistoryView extends GenericView<NeCrLogDto> {

	private static final long serialVersionUID = 1L;

	public void setupColumns() {
		addColumn(NeCrLogDto::getCrLogId, "cr_logs_id", "Cr Id", QCrLog.crLog.crId);
		addColumn(NeCrLogDto::getTaskId, "ticket_id", "Ticket Id", QCrLog.crLog.taskId);
		addColumn(NeCrLogDto::getNeId, "ne_id", "Ne Id", QNeCrLog.neCrLog.neObjectId);
		addColumn(NeCrLogDto::getNeName, "ne_name", "Ne Name", QNeCrLog.neCrLog.neName);
		addColumn(NeCrLogDto::getTaskDescription, "task_desc", "Task Description", QCrLog.crLog.taskDescription);
		addColumn(NeCrLogDto::getImplStartDate, "impl_start_date", "Impl Start Date", QCrLog.crLog.implStartDate);
		addColumn(NeCrLogDto::getImplEndDate, "impl_end_date", "Impl End Date", QCrLog.crLog.implEndDate);
		addColumn(NeCrLogDto::getStatus, "status", "Status", QCrLog.crLog.status);
		addColumn(NeCrLogDto::getRequestor, "requestor", "Requestor", QCrLog.crLog.requestor);
		addColumn(NeCrLogDto::getFailureReason, "failure_raison", "Failure Reason", QNeCrLog.neCrLog.failureReason);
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
		TextField ticketIdField = new TextField();
		ticketIdField.setLabel("Ticket Id");
		TextField crIdField = new TextField();
		crIdField.setLabel("Cr Id");
		DatePicker startDateField = new DatePicker();
		startDateField.setLabel("Start Date");
		DatePicker endDateField = new DatePicker();
		endDateField.setLabel("End Date");

		Button searchButton = new Button("Search");

		searchButton.addClickListener(listener -> {

		});
		formLayout.add(neField);
		formLayout.add(crIdField, ticketIdField);
		formLayout.add(startDateField);
		formLayout.add(endDateField);

		searchBar.add(formLayout, searchButton);
		return searchBar;
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Arrays.asList(QCrLog.crLog.crId, QCrLog.crLog.taskId, QNeCrLog.neCrLog.neObjectId,
				QNeCrLog.neCrLog.neName, QCrLog.crLog.taskDescription, QCrLog.crLog.implStartDate,
				QCrLog.crLog.implEndDate, QCrLog.crLog.status, QCrLog.crLog.requestor, QNeCrLog.neCrLog.failureReason);
	}

	@Override
	public long count(Predicate... filters) {
		return UcmdbServiceProvider.getInstance().getNeCrService().count(filters);
	}

	@Override
	public List<NeCrLogDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		return UcmdbServiceProvider.getInstance().getNeCrService().fetch(projection, pageable, filters);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CR_LOG_HISTORY_SHOW_REPORT);
	}
}
