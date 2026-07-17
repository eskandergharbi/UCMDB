package com.nettom.ace.ucmdb.domain.service.cr;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mobinets.nep.client.UttApiClient;
import com.mobinets.nep.client.UttApiClientConfig;
import com.mobinets.nep.client.UttApiClientImpl;
import com.mobinets.nep.model.FetchTTDetailsOutput;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dao.clientapiconfig.ClientApiConfigDao;
import com.nettom.ace.ucmdb.domain.dao.customer.NepLongIdGenerator;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NeIdType;
import com.nettom.ace.ucmdb.domain.model.cr.CrLog;
import com.nettom.ace.ucmdb.domain.model.cr.NeCrLog;
import com.nettom.ace.ucmdb.domain.model.cr.QCrLog;
import com.nettom.ace.ucmdb.domain.model.cr.QNeCrLog;
import com.nettom.ace.ucmdb.domain.model.dto.tickets.NeCrLogDto;
import com.nettom.ace.ucmdb.domain.model.dto.tickets.NeTicketDto;
import com.nettom.ace.ucmdb.domain.service.IdGeneratorService;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;

@Service
public class NeCrService {
	@Autowired
	private ClientApiConfigDao clientApiConfigDao;
	@Autowired
	private IdGeneratorService idGeneratorService;
	@Autowired
	private CrLogService crLogService;

	public List<NeTicketDto> getTransferredNeTicketsBySearchCriteria(String neObjectId, Date startDate, Date endDate)
			throws UcmdbException {

		try {
			UttApiClientConfig apiClientConfig = clientApiConfigDao
					.loadApiClientConfig(ClientApiConfigDao.NETWORK_INCIDENT);
			UttApiClient resourceManagementClientImpl = new UttApiClientImpl(apiClientConfig);
			List<FetchTTDetailsOutput> fetchTTDetailsOutputs = resourceManagementClientImpl.fetchTTDetails(neObjectId,
					startDate, endDate, idGeneratorService.reserveId(NepLongIdGenerator.UTT_FETSH_TICKET_ID));
			List<NeTicketDto> result = new ArrayList<>();
			if (fetchTTDetailsOutputs != null) {
				for (FetchTTDetailsOutput fetchTTDetailsOutput : fetchTTDetailsOutputs) {
					result.add(
							new NeTicketDto(fetchTTDetailsOutput.getTicketID(), fetchTTDetailsOutput.getIssuecategory(),
									fetchTTDetailsOutput.getIssuesubcategory(), fetchTTDetailsOutput.getIssueSeverity(),
									fetchTTDetailsOutput.getStatus(), fetchTTDetailsOutput.getOpenDate(),
									fetchTTDetailsOutput.getResolvedDate(), fetchTTDetailsOutput.getResolvedBy(),
									fetchTTDetailsOutput.getClosedBy(), fetchTTDetailsOutput.getClosedDate(),
									fetchTTDetailsOutput.getClosureCode(), fetchTTDetailsOutput.getClosureComment()));
				}
			}
			return result;
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", " Ne Tickets ") + e.getMessage());
		}
	}

	public long count(Predicate[] filters) {
		return crLogService.getJPAQueryFactory().from(QCrLog.crLog).leftJoin(QNeCrLog.neCrLog)
				.on(QCrLog.crLog.id.eq(QNeCrLog.neCrLog.crLogId))
				.where(QCrLog.crLog.taskId.isNotNull().and(QCrLog.crLog.taskId.isNotEmpty())).fetchCount();
	}

	public List<NeCrLogDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate[] filters) {
		return crLogService.getJPAQueryFactory()
				.select(Projections.constructor(NeCrLogDto.class, QCrLog.crLog.crId, QCrLog.crLog.taskId,
						QNeCrLog.neCrLog.neObjectId, QNeCrLog.neCrLog.neName, QCrLog.crLog.taskDescription,
						QCrLog.crLog.implStartDate, QCrLog.crLog.implEndDate, QCrLog.crLog.status,
						QCrLog.crLog.requestor, QNeCrLog.neCrLog.failureReason))
				.from(QCrLog.crLog).leftJoin(QNeCrLog.neCrLog).on(QCrLog.crLog.id.eq(QNeCrLog.neCrLog.crLogId))
				.where(QCrLog.crLog.taskId.isNotNull().and(QCrLog.crLog.taskId.isNotEmpty())).fetch();
	}

	public CrLog getcrlogifexists(String crId) {
		return crLogService.findByCrId(crId);
	}

	public CrLog getcrlogifexists(String crId, String taskId) {
		return crLogService.getJPAQueryFactory().selectFrom(QCrLog.crLog)
				.where(QCrLog.crLog.crId.eq(crId).and(QCrLog.crLog.taskId.eq(taskId))).fetchOne();
	}

	@Transactional
	public CrLog updateCrStatus(CrLog crLog, String status, Boolean backUpRequired) throws UcmdbException {
		CrLog crlog = crLogService.findByCrId(crLog.getCrId());
		crlog.setTaskId(crLog.getTaskId());
		crlog.setStatus(status);
		crlog.setImplStartDate(crLog.getImplStartDate());
		crlog.setImplEndDate(crLog.getImplEndDate());
		crlog.setTaskDescription(crLog.getTaskDescription());
		crlog.setBackupRequired(backUpRequired);

		return crLogService.save(crlog);
	}

	public CrLog validateCrOverlapping(List<String> ciIds, Date startDate, Date endDate)  throws UcmdbException {
		List<CrLog> overlappingCrLogs = crLogService.getJPAQueryFactory().selectFrom(QCrLog.crLog)
				.where(QCrLog.crLog.implStartDate.before(endDate).and(QCrLog.crLog.implEndDate.after(startDate))
						.and(QCrLog.crLog.crId.in(ciIds)))
				.fetch();

		if (overlappingCrLogs.isEmpty()) {
			return null;
		} else {
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cr.overlapping"));
		}
	}
	
	public void saveLogCr(CrLog crLog) throws UcmdbException {
		if (crLog.getCrId() == null || crLog.getCrId().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cr.id.required"));
		}
		if (crLog.getTaskId() == null || crLog.getTaskId().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cr.task.id.required"));
		}
		crLogService.saveCrLog(crLog);
	}
	
	public List<NeCrLog> validateCIs(List<String> ciIds, String versionId, Boolean backUpRequired) throws UcmdbException {
		return null;// to be implemented

	}
}
