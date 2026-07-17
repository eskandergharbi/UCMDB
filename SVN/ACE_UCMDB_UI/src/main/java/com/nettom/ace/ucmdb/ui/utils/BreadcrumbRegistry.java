package com.nettom.ace.ucmdb.ui.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.vaadin.flow.component.Component;


/**
 * Singleton registry to map each View class to its breadcrumb path.
 */
public class BreadcrumbRegistry {

    private static BreadcrumbRegistry instance;

    private final Map<Class<?>, List<String>> registry = new HashMap<>();

    private BreadcrumbRegistry() {}

    public static synchronized BreadcrumbRegistry getInstance() {
        if (instance == null) {
            instance = new BreadcrumbRegistry();
        }
        return instance;
    }

    public void register(Class<? extends Component> viewClass, List<String> path) {
        registry.put(viewClass, new ArrayList<>(path));
    }

    public void register(Class<? extends Component> viewClass, String... path) {
        register(viewClass, Arrays.asList(path));
    }

    /**
     * Accepts Class<?> to avoid generics mismatch with getNavigationTarget().
     * Attempts exact match first, then a best-guess using assignability.
     */
    
    public List<String> getPath(Class<?> viewClass) {
        if (viewClass == null) {
            return null;
        }

        List<String> path = registry.get(viewClass);
        if (path != null) {
            return Collections.unmodifiableList(path);
        }

        for (Map.Entry<Class<?>, List<String>> entry : registry.entrySet()) {
            Class<?> registered = entry.getKey();
            if (registered != null) {
                if (registered.isAssignableFrom(viewClass) || viewClass.isAssignableFrom(registered)) {
                    return Collections.unmodifiableList(entry.getValue());
                }
            }
        }

        return null;
    }

	public List<String> getPath(Class<?> viewClass, Map<String, List<String>> parameters) {
		  if (viewClass == null) {
	            return null;
	        }

	        List<String> path = registry.get(viewClass);
	        if (path != null) {
	        	if(parameters==null || (parameters!=null && !parameters.containsKey(AppConst.TYPE_CATEGORY))) {
                    return Collections.unmodifiableList(path);}
                    else
	                {
						 
						
	                	 String typeCategory=parameters.get(AppConst.TYPE_CATEGORY).get(0);
	                	  
	                	 List<String> newPath=new ArrayList<>(path);
	                	 newPath.add(typeCategory);
	                	 return Collections.unmodifiableList(newPath);
	                }
	        }

	        for (Map.Entry<Class<?>, List<String>> entry : registry.entrySet()) {
	            Class<?> registered = entry.getKey();
	            if (registered != null) {
	                if (registered.isAssignableFrom(viewClass) || viewClass.isAssignableFrom(registered)) {
	                	if(parameters==null || (parameters!=null && !parameters.containsKey(AppConst.TYPE_CATEGORY))) {
	                    return Collections.unmodifiableList(entry.getValue());
	                }else
	                {
						 
						
	                	 String typeCategory=parameters.get(AppConst.TYPE_CATEGORY).get(0);
	                	 path= entry.getValue();
	                	 path.add(typeCategory);
	                }
	            }
	        }
	        }
	        return null;
	}
}
