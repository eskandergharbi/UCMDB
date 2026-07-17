package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.QNetStatus;
import com.nettom.ace.ucmdb.domain.model.dto.transceiver.TransceiverDto;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QTranceiver;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeInterface;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TRANSCEIVER, layout = InventoryLayout.class)
public class TransceiverView extends GenericView<TransceiverDto> {

	private static final long serialVersionUID = 1L;

	public TransceiverView() {

	}

	@Override
	protected List<Expression<?>> getExpression() {
		QTranceiver transceiver = QTranceiver.tranceiver;
		return Arrays.asList(transceiver.tranceiverCode, transceiver.acronym, transceiver.transceiverMeduimType,
				transceiver.mode, transceiver.partNumber, transceiver.softwareVersion,
				QInvNodeInterface.invNodeInterface.interfaceType, transceiver.realType,
				QInvNodeInterface.invNodeInterface.siteName, QInvNodeInterface.invNodeInterface.nodeName,
				QInvNodeInterface.invNodeInterface.zoneName);
	}

	@Override
	public long count(Predicate... filters) {
		BooleanExpression predicate = QInvNodeInterface.invNodeInterface.versionId.eq(getSelectedVersionId());

		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}

		return (int) UcmdbServiceProvider.getInstance().getTranceiverService().getJPAQueryFactory()
				.from(QTranceiver.tranceiver).innerJoin(QInvNodeInterface.invNodeInterface)
				.on(QTranceiver.tranceiver.tranceiverCode
						.equalsIgnoreCase(QInvNodeInterface.invNodeInterface.sfpDescription))
				.where(predicate).fetchCount();
	}

	@Override
	public List<TransceiverDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		QTranceiver transceiver = QTranceiver.tranceiver;
		QNodeInterface nodeInterface = QNodeInterface.nodeInterface;
		QNodeBoard board = QNodeBoard.nodeBoard;

		BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(getSelectedVersionId())
				.and(nodeInterface.sfpDescription.isNotNull());
		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}

		List<TransceiverDto> results = UcmdbServiceProvider.getInstance().getTranceiverService().getJPAQueryFactory()
				.select(Projections.constructor(TransceiverDto.class, transceiver.id, transceiver.tranceiverCode,
						transceiver.acronym, transceiver.transceiverMeduimType, transceiver.mode, nodeInterface,
						transceiver.partNumber, transceiver.softwareVersion, nodeInterface.interfaceType,
						transceiver.realType, QInvNetworkElement.invNetworkElement.siteName,
						QInvNetworkElement.invNetworkElement.nodeName, QInvNetworkElement.invNetworkElement.nodeName,
						QInvNetworkElement.invNetworkElement.netStatusName, transceiver.frequency, transceiver.lambda,
						transceiver.channel, transceiver.connector, transceiver.loss, transceiver.osnrTolerance,
						transceiver.dispersionTolerance, transceiver.minOptPwrOutput, transceiver.maxOpPwrOutput,
						transceiver.minOptRecSensibility, transceiver.maxOptRecSensibility,
						transceiver.minOutExtinction, transceiver.maxOutExtinction, transceiver.minPwrConsumption,
						transceiver.maxPwrConsumption, transceiver.distance))
				.from(transceiver).innerJoin(nodeInterface)
				.on(transceiver.tranceiverCode.equalsIgnoreCase(nodeInterface.sfpDescription)).leftJoin(board)
				.on(board.id.eq(nodeInterface.nodeBoardId)).innerJoin(QNodeSlot.nodeSlot)
				.on(board.slotId.eq(QNodeSlot.nodeSlot.id)).leftJoin(QInvNetworkElement.invNetworkElement)
				.on(QInvNetworkElement.invNetworkElement.id.eq(QNodeSlot.nodeSlot.nodeId)).where(predicate)
				.limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();

		return results;
	}

	protected void setupGrid() {
		addColumn(TransceiverDto::getTranceiverCode, "transceiver_code_key", "Transceiver Code",
				QTranceiver.tranceiver.tranceiverCode);
		addColumn(TransceiverDto::getAcronym, "acronym_Key", "Acronym", QTranceiver.tranceiver.acronym);
		addColumn(TransceiverDto::getTransceiverMeduimType, "transceiver_medium_type_Key", "Medium Type",
				QTranceiver.tranceiver.transceiverMeduimType);
		addColumn(TransceiverDto::getMode, "transceiver_mode_Key", "Mode", QTranceiver.tranceiver.mode);
		addColumn(TransceiverDto::getTransceiverState, "transceiver_state_key", "Transceiver State",
				QInvNodeInterface.invNodeInterface);
		addColumn(TransceiverDto::getPartNumber, "part_number_Key", "Part Number", QTranceiver.tranceiver.partNumber);
		addColumn(TransceiverDto::getSoftwareVersion, "software_version_Key", "Software Version",
				QTranceiver.tranceiver.softwareVersion);
		addColumn(TransceiverDto::getModelIdentifier, "model_identifier_key", "Selected Type",
				QInvNodeInterface.invNodeInterface.modelIdentifier);
		addColumn(TransceiverDto::getRealType, "transmission_type_key", "Transmission Type",
				QTranceiver.tranceiver.realType);
		addColumn(TransceiverDto::getSiteName, "site_name_key", "Site", QInvNodeInterface.invNodeInterface.siteName);
		addColumn(TransceiverDto::getNodeName, "node_name_key", "Node", QInvNodeInterface.invNodeInterface.nodeName);
		addColumn(TransceiverDto::getZoneName, "zone_name_key", "Zone", QInvNodeInterface.invNodeInterface.zoneName);
		addColumn(TransceiverDto::getNetStatus, "net_status_key", "Status", QNetStatus.netStatus.name);
		addColumn(TransceiverDto::getFrequency, "frequency_key", "Lambda Frequency (Thz)",
				QTranceiver.tranceiver.frequency);
		addColumn(TransceiverDto::getLambda, "lambda_key", "Lambda Wavelength (nm)", QTranceiver.tranceiver.lambda);
		addColumn(TransceiverDto::getChannel, "channel_key", "Channel", QTranceiver.tranceiver.channel);
		addColumn(TransceiverDto::getConnector, "connector_key", "Connector", QTranceiver.tranceiver.connector);
		addColumn(TransceiverDto::getLoss, "loss_key", "Max Insertion Loss (dB)", QTranceiver.tranceiver.loss);
		addColumn(TransceiverDto::getOsnrTolerance, "osnr_tolerance_key", "OSNR Tolerance (dB)",
				QTranceiver.tranceiver.osnrTolerance);
		addColumn(TransceiverDto::getDispersionTolerance, "dispersion_tolerance_key", "Dispertion Tolerance (ps/nm)",
				QTranceiver.tranceiver.dispersionTolerance);
		addColumn(TransceiverDto::getMinOptPwrOutput, "min_opt_pwr_output_key", "Min Optical Power Output(dbm)",
				QTranceiver.tranceiver.minOptPwrOutput);
		addColumn(TransceiverDto::getMaxOpPwrOutput, "max_op_pwr_output_key", "Max Optical Power Output(dbm)",
				QTranceiver.tranceiver.maxOpPwrOutput);
		addColumn(TransceiverDto::getMinOptRecSensibility, "min_opt_rec_sensibility_key",
				"Min Optical Receiver Sensibility(dbm)", QTranceiver.tranceiver.minOptRecSensibility);
		addColumn(TransceiverDto::getMaxOptRecSensibility, "max_opt_rec_sensibility_key",
				"Max Optical Receiver Sensibility(dbm)", QTranceiver.tranceiver.maxOptRecSensibility);
		addColumn(TransceiverDto::getMinOutExtinction, "min_out_extinction_key", "Min Output Extinction(db)",
				QTranceiver.tranceiver.minOutExtinction);
		addColumn(TransceiverDto::getMaxOutExtinction, "max_out_extinction_key", "Max Output Extinction(db)",
				QTranceiver.tranceiver.maxOutExtinction);
		addColumn(TransceiverDto::getMinPwrConsumption, "min_power_consumption_key", "Min Power Consumption(W)",
				QTranceiver.tranceiver.minPwrConsumption);
		addColumn(TransceiverDto::getMaxPwrConsumption, "max_power_consumption_key", "Max Power Consumption(W)",
				QTranceiver.tranceiver.maxPwrConsumption);
		addColumn(TransceiverDto::getDistance, "distance_key", "Distance(Km)", QTranceiver.tranceiver.distance);

		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TRANSCEIVER_DETAILS_SHOW_REPORT);
	}
}
