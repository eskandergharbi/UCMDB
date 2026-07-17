package com.nettom.ace.ucmdb.ui.common;

import java.util.List;
import java.util.stream.Collectors;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

/**
 * 
 * @author Manita
 *
 */
public abstract class UcmdbAbstractCsvLayout extends VerticalLayout implements HasLogger {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	protected final static String save=getTranslation("ucmdb.view.form.save");
	protected final static String cancel=getTranslation("ucmdb.dialog.cancel");
	protected HorizontalLayout headerLayout;
	protected HorizontalLayout footerLayout;
	protected VerticalLayout mainLayout;
	private HorizontalLayout titleBar ;
    protected static final String DEFAULT_WIDTH="70%";
	public UcmdbAbstractCsvLayout() {
		super();
		setWidth(DEFAULT_WIDTH);
		add(addTitleBar());
		this.mainLayout=new VerticalLayout();
	}

	public void setContent(Component ... component) {
		mainLayout.getStyle().set("margin-top", "2px");
		mainLayout.add(component);
		mainLayout.getElement().getStyle().set("overflow", "auto");
		mainLayout.setHeight("90%");
		mainLayout.getStyle().set("border", "2px solid #E6EAEE");
		mainLayout.setFlexGrow(0, this);
		add(mainLayout);
	}

	protected void initFooter() {
		footerLayout = new HorizontalLayout();
		footerLayout.setAlignItems(Alignment.END);
		footerLayout.setJustifyContentMode(JustifyContentMode.END);
		footerLayout.setHeight("50px");
		footerLayout.getStyle().set("padding-right", "10px");
		footerLayout.setWidthFull();
		footerLayout.setAlignItems(Alignment.END);
		add(footerLayout);
	}
    
	public HorizontalLayout addTitleBar() {
		titleBar = new HorizontalLayout();
		titleBar.addClassName("csv-title-bar");
		Span titleSpan = new Span(getTitle());
		titleSpan.getStyle().set("white-space", "nowrap"); 
		titleSpan.getStyle().set("margin-left", "30px");
		titleBar.add(titleSpan); 
		titleBar.setWidthFull(); 
 		
		return titleBar;
	}

	protected abstract String getTitle();

	@Override
	public void removeAll() {
		super.removeAll();
		add(addTitleBar());
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	protected void refresh() {
		initUI();
		initListeners();
	}

	protected void initListeners() {

	}

	protected void initUI() {

	}
	protected void addToFooter(Component ... component){
		if(footerLayout==null)
		{
			footerLayout=new HorizontalLayout();
		    List<Component>  existingComponents=	this.getChildren().collect(Collectors.toList());
			for (Component comp : existingComponents) {
				add(comp);
			}
			add(footerLayout);
		}
		footerLayout.add(component);
		
	}
	private void addToHeader(Component ... component){
		List<Component>  existingComponents=	this.getChildren().collect(Collectors.toList());
		if(headerLayout==null)
		{
			headerLayout=new HorizontalLayout();
		}
		headerLayout.add(component);
		
		for (Component comp : existingComponents) {
			add(comp);
		}
 	}
	public HorizontalLayout getTitleBar() {
		return titleBar;
	}
	public void resetUI() {
		this.remove(this.titleBar);
		this.removeAll();
		this.titleBar=null;
		setWidth(DEFAULT_WIDTH);
		add(addTitleBar());
	}
}

