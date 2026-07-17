package com.nettom.ace.ucmdb.ui.darkMode;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.page.Page;
import com.vaadin.flow.component.page.PendingJavaScriptResult;
import com.vaadin.flow.theme.lumo.Lumo;

public  class DarkModeSwitcher extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	Button darkModeToggle;

	public DarkModeSwitcher() {

		darkModeToggle = new Button(new Icon(VaadinIcon.ADJUST));
		Page page = UI.getCurrent().getPage();
		PendingJavaScriptResult j = page.executeJs("return localStorage.getItem('darkMode') === 'true'");
		j.then(result -> {
			boolean isDarkMode = result.asBoolean();
			applyTheme(isDarkMode);
			// Use the 'isDarkMode' value here
		}, error -> {
			// Handle error if execution fails
		});
		add(darkModeToggle);
		getStyle().set("width", "70px");
	}

    public void applyTheme(boolean isDarkMode) {
        if (isDarkMode) {
            UI.getCurrent().getElement().setAttribute("theme", Lumo.DARK);
        } else {
            UI.getCurrent().getElement().setAttribute("theme", Lumo.LIGHT);
        }
    }

    public Button getDarkModeToggle() {
        return darkModeToggle;
    }

    public void setDarkModeToggle(Button darkModeToggle) {
        this.darkModeToggle = darkModeToggle;
    }

}
