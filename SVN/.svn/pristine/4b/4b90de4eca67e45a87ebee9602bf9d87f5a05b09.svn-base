package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.OdfPortDto;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfPort;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;

public class OdfPortView extends GenericView<OdfPortDto> {

	private static final long serialVersionUID = -5265815293811958485L;
	private String odfId;
	
	public OdfPortView(String odfId) {
		super();
		this.odfId = odfId;
	}
	
	@Override
	protected List<Expression<?>> getExpression() {
		return Arrays.asList();
	}

	@Override
	public long count(Predicate... filters) {
		QOdfPort odfPort = QOdfPort.odfPort;
		QOdfMagazine odfMagazine = QOdfMagazine.odfMagazine;
		QOdfCabinet odfCabinet = QOdfCabinet.odfCabinet;
		QOdf odf = QOdf.odf;
		
		BooleanExpression predicate = odf.versionId.eq(getSelectedVersionId());
		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}
		
		return UcmdbServiceProvider.getInstance().getMdfPortService().getJPAQueryFactory()
				.from(odfPort)
				.innerJoin(odfMagazine).on(odfPort.magazine.eq(odfMagazine.id))
				.innerJoin(odfCabinet).on(odfMagazine.cabinet.eq(odfCabinet.id))
				.innerJoin(odf).on(odfCabinet.odfId.eq(odf.id))
				.where(odfId != null ? odf.objectId.eq(odfId).and(predicate) : predicate)
				.fetchCount();
	}

	@Override
	public List<OdfPortDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		QOdfPort odfPort = QOdfPort.odfPort;
		QOdfMagazine odfMagazine = QOdfMagazine.odfMagazine;
		QOdfCabinet odfCabinet = QOdfCabinet.odfCabinet;
		QOdf odf = QOdf.odf;
			
		BooleanExpression predicate = odf.versionId.eq(getSelectedVersionId());
		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}
		
		return UcmdbServiceProvider.getInstance().getMdfPortService().getJPAQueryFactory()
				.select(Projections.constructor(OdfPortDto.class, odfPort.portName, odfPort.rowIndex, odfPort.columnIndex, odfPort.color, 
						odfPort.atbName, odfPort.atbLongitude, odfPort.atbLatitude, odfPort.atbSize,
						odfMagazine.name, odfCabinet.name, odf.name, odfPort.description))
				.from(odfPort)
				.innerJoin(odfMagazine).on(odfPort.magazine.eq(odfMagazine.id))
				.innerJoin(odfCabinet).on(odfMagazine.cabinet.eq(odfCabinet.id))
				.innerJoin(odf).on(odfCabinet.odfId.eq(odf.id))
				.where(odfId != null ? odf.objectId.eq(odfId).and(predicate) : predicate)
				.limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();
	}
	
	@Override
	protected void setupGrid() {
		QOdfPort odfPort = QOdfPort.odfPort;
		QOdfMagazine odfMagazine = QOdfMagazine.odfMagazine;
		QOdfCabinet odfCabinet = QOdfCabinet.odfCabinet;
		QOdf odf = QOdf.odf;
			
		addColumn(OdfPortDto::getName, "Port Name", "Port Name", odfPort.portName);
		addColumn(OdfPortDto::getRowIndex, "Row Index", "Row Index", odfPort.rowIndex);
		addColumn(OdfPortDto::getColumnIndex, "Column Index", "Column Index", odfPort.columnIndex);
		
		addColumn(OdfPortDto::getColor, "Color", "Color", odfPort.color);
		addColumn(OdfPortDto::getAtbName, "Atb Name", "Atb Name", odfPort.atbName);
		addColumn(OdfPortDto::getAtbLongitude, "Atb Longitude", "Atb Longitude", odfPort.atbLongitude);
		addColumn(OdfPortDto::getAtbLatitude, "Atb Latitude", "Atb Latitude", odfPort.atbLatitude);
		addColumn(OdfPortDto::getAtbSize, "Atb Size", "Atb Size", odfPort.atbSize);
		
		addColumn(OdfPortDto::getMagazineName, "Magazine Name", "Magazine Name", odfMagazine.name);
		addColumn(OdfPortDto::getCabinetName, "Cabinet Name", "Cabinet Name", odfCabinet.name);
		addColumn(OdfPortDto::getOdfName, "Odf Name", "Odf Name", odf.name);
		
		addColumn(OdfPortDto::getDescription, "Description", "Description", odfPort.description);
		super.setupGrid();
	}
}
