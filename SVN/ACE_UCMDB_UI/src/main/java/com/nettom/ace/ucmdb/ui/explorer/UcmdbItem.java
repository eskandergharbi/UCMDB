/**
 * 
 */
package com.nettom.ace.ucmdb.ui.explorer;

import java.util.Objects;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;

/**
 * @author majouz
 *
 */
public class UcmdbItem {

	final String label;
	final Class<? extends Component> navTarget;
	
	public UcmdbItem(String label, Class<? extends Component> navTarget) {
		this.label = label;
		this.navTarget = navTarget;
	}
	
	public Class<? extends Component> getNavTarget() {
		return navTarget;
	}
	
	public String getLabel() {
		return label;
	}

	@Override
	public int hashCode() {
		return Objects.hash(label);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof UcmdbItem)) {
			return false;
		}
		UcmdbItem other = (UcmdbItem) obj;
		return Objects.equals(label, other.label);
	}

}
