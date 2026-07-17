package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.MdfPortDto;
import com.nettom.ace.ucmdb.domain.model.dto.nodeinterface.PortChannelDto;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPDataV6;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.QMdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfPort;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QPortChannelInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeInterface;
import com.nettom.ace.ucmdb.domain.service.network.MdfPortService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;

public class MdfPortView extends GenericView<MdfPortDto>{

	private static final long serialVersionUID = -155061277953177778L;
	private String mdfId;
	
	public MdfPortView(String mdfId) {
		super();
		this.mdfId = mdfId;
	}
	
	@Override
	protected List<Expression<?>> getExpression() {
		return Arrays.asList();
	}

	@Override
	public long count(Predicate... filters) {
		QMdfPort mdfPort = QMdfPort.mdfPort;
		QMdfMagazine mdfMagazine = QMdfMagazine.mdfMagazine;
		QMdfCabinet mdfCabinet = QMdfCabinet.mdfCabinet;
		QMdf mdf = QMdf.mdf;
		BooleanExpression predicate = mdf.versionId.eq(getSelectedVersionId());
		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}
		
		return UcmdbServiceProvider.getInstance().getMdfPortService().getJPAQueryFactory()
				.from(mdfPort)
				.innerJoin(mdfMagazine).on(mdfPort.magazine.eq(mdfMagazine.id))
				.innerJoin(mdfCabinet).on(mdfMagazine.cabinet.eq(mdfCabinet.id))
				.innerJoin(mdf).on(mdfCabinet.mdfId.eq(mdf.id))
				.where(mdfId != null ? QMdf.mdf.objectId.eq(mdfId).and(predicate) : predicate)
				.fetchCount();
	}

	@Override
	public List<MdfPortDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		QMdfPort mdfPort = QMdfPort.mdfPort;
		QMdfMagazine mdfMagazine = QMdfMagazine.mdfMagazine;
		QMdfCabinet mdfCabinet = QMdfCabinet.mdfCabinet;
		QMdf mdf = QMdf.mdf;
			
		BooleanExpression predicate = mdf.versionId.eq(getSelectedVersionId());
		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}
		
		return UcmdbServiceProvider.getInstance().getMdfPortService().getJPAQueryFactory()
				.select(Projections.constructor(MdfPortDto.class, mdfPort.portName, mdfPort.rowIndex, mdfPort.columnIndex, mdfPort.color,
						mdfPort.bsw, mdfPort.bswPair, mdfMagazine.name, mdfCabinet.name, mdf.name, mdfPort.description))
				.from(mdfPort)
				.innerJoin(mdfMagazine).on(mdfPort.magazine.eq(mdfMagazine.id))
				.innerJoin(mdfCabinet).on(mdfMagazine.cabinet.eq(mdfCabinet.id))
				.innerJoin(mdf).on(mdfCabinet.mdfId.eq(mdf.id))
				.where(mdfId != null ? QMdf.mdf.objectId.eq(mdfId).and(predicate) : predicate)
				.limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();
	}
	
	@Override
	protected void setupGrid() {
		QMdfPort mdfPort = QMdfPort.mdfPort;
		QMdfMagazine mdfMagazine = QMdfMagazine.mdfMagazine;
		QMdfCabinet mdfCabinet = QMdfCabinet.mdfCabinet;
		QMdf mdf = QMdf.mdf;
			
		addColumn(MdfPortDto::getPortName, "Port Name", "Port Name", mdfPort.portName);
		addColumn(MdfPortDto::getRowIndex, "Row Index", "Row Index", mdfPort.rowIndex);
		addColumn(MdfPortDto::getColumnIndex, "Column Index", "Column Index", mdfPort.columnIndex);
		
		addColumn(MdfPortDto::getColor, "Color", "Color", mdfPort.color);
		addColumn(MdfPortDto::getBsw, "Bsw", "Bsw", mdfPort.bsw);
		addColumn(MdfPortDto::getBswPair, "BswPair", "BswPair", mdfPort.bswPair);
		
		addColumn(MdfPortDto::getMagazineName, "Magazine Name", "Magazine Name", mdfMagazine.name);
		addColumn(MdfPortDto::getCabinetName, "Cabinet Name", "Cabinet Name", mdfCabinet.name);
		addColumn(MdfPortDto::getMdfName, "MDF Name", "MDF Name", mdf.name);
		
		addColumn(MdfPortDto::getDescription, "Description", "Description", mdfPort.description);
		super.setupGrid();
	}
	
	
}
