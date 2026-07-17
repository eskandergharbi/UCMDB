package com.nettom.ace.ucmdb.ui.common;

import com.vaadin.flow.component.AbstractSinglePropertyField;
import com.vaadin.flow.component.Tag;

@Tag("input")
public class ColorPicker extends AbstractSinglePropertyField<ColorPicker, String> {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ColorPicker() {
        super("value", "", false);
        getElement().setAttribute("type", "color");
        // By default AbstractSinglePropertyField listens to a "value-changed" event,
        // but input type=color fires "change"
        setSynchronizedEvent("change");
    }
	@Override
	public String getValue() {
 		String value= super.getValue();
 		  if (value.startsWith("#")) {
 			 value = value.substring(1);
 			 int r = Integer.parseInt(value.substring(0, 2), 16);
  	        int g = Integer.parseInt(value.substring(2, 4), 16);
  	        int b = Integer.parseInt(value.substring(4, 6), 16);
  	        return "rgb("+r+"-"+g+"-"+b+")";
 	        }

 	return value ;
	}
	@Override
	protected void setPresentationValue(String newPresentationValue) {
		newPresentationValue = newPresentationValue.replace("rgb(", "").replace(")", "");
	        // Split the string by the hyphen to get individual components
	        String[] components = newPresentationValue.split("-");
	        // Parse the individual components to integers
	        int r = Integer.parseInt(components[0]);
	        int g = Integer.parseInt(components[1]);
	        int b = Integer.parseInt(components[2]);
		if ((r < 0 || r > 255) || (g < 0 || g > 255) || (b < 0 || b > 255)) {
            throw new IllegalArgumentException("RGB values must be between 0 and 255");
        }

        // Convert RGB values to a hex string
		newPresentationValue= String.format("#%02X%02X%02X", r, g, b);
 		super.setPresentationValue(newPresentationValue);
	}
}