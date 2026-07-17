package com.nettom.ace.ucmdb.ui.views.demands;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.btsDemands.MultiplexingRatioDto; 
import com.nettom.ace.ucmdb.domain.model.network.MultiplexingRatioVw;
import com.nettom.ace.ucmdb.domain.model.network.QMultiplexingRatioVw;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MultiplexingRatioCsvImportContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;

public class MultiplexingRatioView extends GenericView<MultiplexingRatioDto> {


	private static final long serialVersionUID = 1L;
	private   QMultiplexingRatioVw view = QMultiplexingRatioVw.multiplexingRatioVw;
    
	public MultiplexingRatioView() {
		addButtons();
	    }

	    @Override
	    protected List<Expression<?>> getExpression() {
	        return Arrays.asList();
	    }

	    @Override
	    public long count(Predicate... filters) {
	        BooleanExpression base = view.versionId.eq(getSelectedVersionId());
	        Predicate where = ExpressionUtils.allOf(concat(base, filters));
	        return  UcmdbServiceProvider.getInstance()
	                .getMultiplexingRatioVwService()
	                .getJPAQueryFactory()
	                .select(view.count())
	                .from(view)
	                .where(where)
	                .fetchOne();
	    }
	    private Predicate[] concat(Predicate base, Predicate... filters) {
	        Predicate[] all = new Predicate[filters.length + 1];
	        all[0] = base;
	        System.arraycopy(filters, 0, all, 1, filters.length);
	        return all;
	    }

	    @Override
	    public List<MultiplexingRatioDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
	        BooleanExpression base = view.versionId.eq(getSelectedVersionId());
	        Predicate where = ExpressionUtils.allOf(concat(base, filters));

	        List<MultiplexingRatioVw> entities = UcmdbServiceProvider.getInstance()
	                .getMultiplexingRatioVwService()
	                .getJPAQueryFactory()
	                .selectFrom(view)
	                .where(where)
	                .offset((int) pageable.getOffset())
	                .limit(pageable.getPageSize())
	                .fetch();

	        return entities.stream()
	                .map(this::mapToDtoFromView)
	                .collect(Collectors.toList());
	    }

	    private MultiplexingRatioDto mapToDtoFromView(MultiplexingRatioVw entity) {
	        MultiplexingRatioDto dto = new MultiplexingRatioDto();
	        dto.setObjectId(entity.getObjectId());
	        dto.setNodeType(entity.getNeType());
	        dto.setApplyMux(entity.getApplyMux());
	        dto.setMultiplexingMode(entity.getMultiplexingMode());
	        dto.setGeneralMuxRatio(entity.getMultiplexingRatio());
	        dto.setaF11MuxRatio(entity.getAf11MuxRatio());
	        dto.setaF12MuxRatio(entity.getAf12MuxRatio());
	        dto.setbEMuxRatio(entity.getBeMuxRatio());
	        dto.setMuxParam1(entity.getMuxParam1());
	        dto.setMuxParam2(entity.getMuxParam2());
	        return dto;
	    }

	protected void setupGrid() {
		
			
		addColumn(MultiplexingRatioDto::getNodeType, "node_type", getTranslation("ucmdb.conf.mux.nodeType"), view.neType);
		addColumn(MultiplexingRatioDto::getObjectId, "object_id_Key", getTranslation("ucmdb.conf.mux.objectId"),
				view.objectId);
	addColumn(MultiplexingRatioDto::getApplyMux, "apply_mux_key", getTranslation("ucmdb.conf.mux.applyMux"),
			view.applyMux);
		addColumn(MultiplexingRatioDto::getMultiplexingMode, "mux_mode_key", getTranslation("ucmdb.conf.mux.muxMode"), view.multiplexingMode);
		addColumn(MultiplexingRatioDto::getGeneralMuxRatio, "mux_radio_key", getTranslation("ucmdb.conf.mux.muxRatio"), view.multiplexingRatio);
		addColumn(MultiplexingRatioDto::getaF11MuxRatio, "af11_mux_radio_key", getTranslation("ucmdb.conf.mux.af11MuxRatio"), view.af11MuxRatio);

		addColumn(MultiplexingRatioDto::getaF12MuxRatio, "af12_mux_radio_key", getTranslation("ucmdb.conf.mux.af12MuxRatio"),
				view.af12MuxRatio);
			addColumn(MultiplexingRatioDto::getbEMuxRatio, "be_radio_key", getTranslation("ucmdb.conf.mux.beRatio"), view.beMuxRatio);
			addColumn(MultiplexingRatioDto::getMuxParam1, "mux_param1_key", getTranslation("ucmdb.conf.mux.muxParam1"), view.muxParam1);
			addColumn(MultiplexingRatioDto::getMuxParam2, "mux_param2_key", getTranslation("ucmdb.conf.mux.muxParam2"), view.muxParam2);
		
		super.setupGrid();
	}
	
	@Override
	protected boolean canActivate() {
		return true;
	}
	
	protected void addButtons() {
		Button importCsv = new Button("Import");
		importCsv.addClickListener(event -> UcmdbUIUtils.navigate(MultiplexingRatioCsvImportContainer.class));
		addToolbarButton(importCsv);

		if (importPermission != null) {
			if (!SecurityUtils.isAccessGranted(importPermission))
				importCsv.setEnabled(false);
			else
				importCsv.setEnabled(true);
		}

	addToolbarButton(importCsv);
	}
	

}

