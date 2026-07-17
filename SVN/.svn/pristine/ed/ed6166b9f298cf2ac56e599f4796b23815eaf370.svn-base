package com.nettom.ace.ucmdb.ui.common;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.router.BeforeEnterEvent;

public class AbstractReportComponent<E extends PersistentEntity<ID>,ID> extends AbstractDetailsComponent {

	
	private static final long serialVersionUID = 1L;
	private GenericEntityCrudView<E, ID> genericEntityCrudView;

	protected Button fullscreenButton;
	public AbstractReportComponent(GenericEntityCrudView<E, ID> genericEntityCrudView) {
		this.genericEntityCrudView = genericEntityCrudView;

		genericEntityCrudView.setSizeFull();
		genericEntityCrudView.setHeightFull();
		add(genericEntityCrudView);
		setSizeFull();
		setHeightFull();

	}
	
	public GenericEntityCrudView<E, ID> getGenericEntityCrudView() {
		return genericEntityCrudView;
	}
	
	private void addFullScreenBtn() {
		Image fullscreenIcon = new Image("/images/fullscreen.png", "Floppy Disk Iconn");
		   
		fullscreenButton = new Button(fullscreenIcon, event -> toggleFullScreen(this));
		fullscreenButton.setId("TT_ADD_SITE");
		fullscreenButton.addClassName("icon-button");
		//fullscreenButton.getElement().setProperty("title", "Toggle fullscreen");
		fullscreenButton.getStyle().set("background-color", "none");
	//	addToolbarButton(fullscreenButton);
	}
	private void toggleFullScreen(Component component) {
	    component.getElement().executeJs(
	        "if (!document.fullscreenElement) {" +
	        "   this.requestFullscreen();" +
	        "} else if (document.exitFullscreen) {" +
	        "   document.exitFullscreen();" +
	        "}"
	    );

	    
	    component.getElement().executeJs(
	        "this.style.backgroundColor = 'white';" +
	        "this.style.width = '100%';" +
	        "this.style.height = '100%';"
	    );
	}

	@Override
	public boolean isDirty() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected Component getContent() {
		// TODO Auto-generated method stub
		return null;
	}
}
