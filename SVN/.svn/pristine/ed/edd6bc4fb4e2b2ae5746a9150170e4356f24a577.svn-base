package com.nettom.ace.ucmdb.ui.gojs;

/**
 * 
 * 
 * @author Idib

 */
import java.io.Serializable;

import com.vaadin.flow.component.HasElement;

public interface ExecutableFunctions  extends HasElement, HasLogger {
    default void executeJs(String functionName, Serializable... arguments) {
    	getLogger().info("Execute Js function: {}", functionName);
        getElement().callJsFunction(functionName, arguments);
    }
}
