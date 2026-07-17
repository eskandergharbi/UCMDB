package com.nettom.ace.ucmdb.ui.explorer.views;

import javax.servlet.http.HttpServletResponse;

import com.nettom.ace.ucmdb.ui.MainLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ErrorParameter;
import com.vaadin.flow.router.NotFoundException;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RouteNotFoundError;

@ParentLayout(MainLayout.class)
public class NoRouteFoundView extends RouteNotFoundError {

    /**
	 * 
	 */
	private static final long serialVersionUID = 8721183227855824954L;
	private final boolean devMode = false;

    public NoRouteFoundView() {}

    @Override
    public int setErrorParameter(BeforeEnterEvent event, 
                                 ErrorParameter<NotFoundException> parameter) {
        if (devMode) {
            // default vaadin behavior
            return super.setErrorParameter(event, parameter);
        } else {
            // for production
            getElement().setText("The page you are looking for does not exist.");
            return HttpServletResponse.SC_NOT_FOUND;
        }
    }
}