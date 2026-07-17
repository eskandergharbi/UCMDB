package com.nettom.ace.ucmdb.ui.explorer;

import java.util.function.Consumer;
import java.util.function.Supplier;

import com.mobinets.nep.client.backend.service.EntityService;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.mobinets.nep.vaadin.custom.ui.common.css.Css;
import com.querydsl.core.types.EntityPath;
import com.vaadin.flow.component.crud.BinderCrudEditor;


public abstract class UcmdbAbstractCrudQuerydslView<E extends PersistentEntity<ID>, ID> 
					extends UcmdbCrudQuerydslView<E, ID> {

	/** generated serialVersionUID */
	private static final long serialVersionUID = -8430794868225185991L;

//================================================================================================================
// THE PART OF GIS GOOGLE MAP PART TO BE IMPLEMENTED IN ABSTRACT CLASS or CUSTOM CLASS in the SPECIFIC APPLICATION
//================================================================================================================

//	private static final int MAIN_SPLITTER_POSITION = 65;
//	private static final int DETAILS_SPLIT_POSITION= 70;
//	
//	private SplitLayout mainSplit;
//	private EntityGisView<E, ID> gisView;
//	private Optional<EntityDetailsView<E, ID>> detailsView = Optional.empty();
//	private Layerable layerable;
	

//	public UcmdbAbstractCrudQuerydslView(
//			EntityPath<E> entityPath, 
//			EntityService<E, ID> service,
//			Supplier<BinderCrudEditor<E>> editor, 
//			String key, 
//			String displayName, 
//			Consumer<String> actionEventConsumer,
//			GMapOverlay googleMap, 
//			Layerable layerable) {
//		super(entityPath, service, editor, key, displayName, actionEventConsumer);
//
//		
//		this.gisView = new EntityGisView<>(googleMap, layerable, this);
//		this.detailsView = Optional.of(new EntityDetailsView<>(this, getEntityPresenter()));
//		this.layerable = layerable;
//		this.getCrud().setSizeFull();
//		
//		
//		this.mainSplit = new SplitLayout(getCrud(), buildDetailsSplitContent(detailsView.get(), gisView));
//		mainSplit.setOrientation(Orientation.VERTICAL);
//		mainSplit.setSizeFull();
//		mainSplit.setSplitterPosition(MAIN_SPLITTER_POSITION);
//		
//		getGrid().setSelectionMode(SelectionMode.SINGLE);
//		getGrid().asSingleSelect().addValueChangeListener(event -> {
//			setSelEntity(event.getValue());
//		});		
//		Css.flexDirection.columnReverse(getCrud());
//		
//		Css.padding.set(this, "5px");
//		add(this.mainSplit);
//		setFlexGrow(1, this.mainSplit);
//		setSizeFull();
//	}
//	
//	public UcmdbAbstractCrudQuerydslView(
//			EntityPath<E> entityPath, 
//			EntityService<E, ID> service,
//			Supplier<BinderCrudEditor<E>> editor, 
//			String key, 
//			String displayName, 
//			Consumer<String> actionEventConsumer,
//			GMap googleMap, 
//			Consumer<E> selectGisEntity) {
//		super(entityPath, service, editor, key, displayName, actionEventConsumer);
//
//		
//		this.gisView = new EntityGisView<>(googleMap, selectGisEntity);
//		this.getCrud().setSizeFull();
//		
//		
//		this.mainSplit = new SplitLayout(getCrud(), gisView);
//		mainSplit.setOrientation(Orientation.VERTICAL);
//		mainSplit.setSizeFull();
//		mainSplit.setSplitterPosition(MAIN_SPLITTER_POSITION);
//		
//		getGrid().setSelectionMode(SelectionMode.SINGLE);
//		getGrid().asSingleSelect().addValueChangeListener(event -> {
//			setSelEntity(event.getValue());
//		});		
//		Css.flexDirection.columnReverse(getCrud());
//		
//		Css.padding.set(this, "5px");
//		add(this.mainSplit);
//		setFlexGrow(1, this.mainSplit);
//		setSizeFull();
//	}
	
	public UcmdbAbstractCrudQuerydslView(
			EntityPath<E> entityPath, 
			EntityService<E, ID> service, 
			Supplier<BinderCrudEditor<E>> editor, 
			String key, 
			String displayName , 
			Consumer<String> actionEventConsumer) {

		super(entityPath, service, editor, key, displayName, actionEventConsumer);

		Css.padding.set(this, "5px");
	    add(getCrud());
		setFlexGrow(1, getCrud());
		setSizeFull();
	}


//	private Component buildDetailsSplitContent(EntityDetailsView<E, ID> detailsView, EntityGisView<E, ID> gisView) {
//		SplitLayout detailsSplit = new SplitLayout(detailsView, gisView);
//		detailsSplit.setSizeFull();
//		detailsSplit.setSplitterPosition(DETAILS_SPLIT_POSITION);
//		return detailsSplit;
//	}
//	
//	@Override
//	public Optional<String> getIcon() {
//		return Optional.ofNullable(layerable)
//				.map(Layerable::icon);
//	}
//	
//	private void setSelEntity(E entity) {
//		try {
//			detailsView.ifPresent(view -> view.setEntity(entity));
//			gisView.setEntity(entity);
//		}
//		catch(Exception e) {
//			detailsView.ifPresent(view -> view.setEntity(null));
//			gisView.setEntity(null);
//			Notification.show(ExceptionsUtil.getSummaryTrace(e), 4000, Position.TOP_END);
//			getLogger().error("", e);
//		}
//	}
	

	
	
}
