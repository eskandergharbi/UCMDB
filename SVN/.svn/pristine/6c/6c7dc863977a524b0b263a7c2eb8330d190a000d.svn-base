package com.nettom.ace.ucmdb.domain.utils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustConfConstraint;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustConfConstraint.CustomizedProperyElement;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute.ElementCustomizedAttributeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QElementCustConfConstraint;
import com.nettom.ace.ucmdb.domain.validation.BeanConverter;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

/**
 * @author ttalib
 *
 */
public class ElementCustomizableAttributeUtils {

	/**
	 * return List of Object following desc
	 * 
	 * @param desc
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public static <T extends Serializable> List<T> getComboListValues(CustomizedProperyElement desc,
			ElementCustomizedAttribute customizedAttribute) {
		List<T> list = new ArrayList<T>();
		if (desc != null && desc == CustomizedProperyElement.STRING_COMBO) {
			List<String> items = new ArrayList<String>();
			for (ElementCustConfConstraint property : UcmdbServiceProvider.getInstance()
					.getElementCustConfConstraintService()
					.findAnyMatching(QElementCustConfConstraint.elementCustConfConstraint.customizedAttribute
							.eq(customizedAttribute.getId())))
				if (CustomizedProperyElement.STRING_COMBO == property.getCustomizedProperyElement()
						&& property.getValue() != null)
					items.add(property.getValue());

			return (List<T>) items;
		}

		return list;
	}

	/**
	 * Return a map has key ElementCustomizedProperty description and value
	 * ElementCustomizedProperty value but converter to needed number the map
	 * contains only Min and max value.if min or max or both not found map isn;t
	 * populated with.
	 * 
	 * @param customizedAttribute
	 * @param clazz               clazz to convert string to
	 * @param desc                all ElementCustomizedProperty description we check
	 *                            is exist then add to map after convert it to clazz
	 * @return
	 */
	public static <T extends Number> Map<CustomizedProperyElement, T> getMinMaxValue(
			ElementCustomizedAttribute customizedAttribute, Class<T> clazz, CustomizedProperyElement... desc) {
		Map<CustomizedProperyElement, T> valuesMap = new HashMap<CustomizedProperyElement, T>();

		if (customizedAttribute == null)
			return valuesMap;

		// loop all ElementCustomizedProperty description in desc array
		for (CustomizedProperyElement val : desc) {
			// return ElementCustomizedProperty by description
			ElementCustConfConstraint property = getPropertByDesc(val, customizedAttribute);

			// check ElementCustomizedProperty is found
			if (property != null) {
				// Convert to desired clazz
				T num = BeanConverter.toNumber(property.getValue(), clazz);

				// null means that value is null or cannot cast to desired class
				if (num != null)
					// add ElementCustomizedProperty to map
					valuesMap.put(property.getCustomizedProperyElement(), num);
			}
		}

		return valuesMap;
	}

	/**
	 * find ElementCustomizedProperty by description
	 * 
	 * @param desc
	 * @return
	 */
	public static ElementCustConfConstraint getPropertByDesc(CustomizedProperyElement desc,
			ElementCustomizedAttribute customizedAttribute) {
		if (desc != null)
			for (ElementCustConfConstraint property : UcmdbServiceProvider.getInstance()
					.getElementCustConfConstraintService()
					.findAnyMatching(QElementCustConfConstraint.elementCustConfConstraint.customizedAttribute
							.eq(customizedAttribute.getId())))
				if (desc == property.getCustomizedProperyElement())
					return property;

		return null;
	}

	public static void checkIntegerMinMax(ElementCustomizedAttribute attribute, Integer num) {
		Map<CustomizedProperyElement, Integer> valuesMap = ElementCustomizableAttributeUtils.getMinMaxValue(attribute,
				Integer.class, CustomizedProperyElement.INTEGER_MIN, CustomizedProperyElement.INTEGER_MAX);
		Integer min = valuesMap.get(CustomizedProperyElement.INTEGER_MIN);
		Integer max = valuesMap.get(CustomizedProperyElement.INTEGER_MAX);
		checkNumberRange(num, min, max);
	}

	public static void checkFloatMinMax(ElementCustomizedAttribute attribute, Float num) {
		Map<CustomizedProperyElement, Float> valuesMap = ElementCustomizableAttributeUtils.getMinMaxValue(attribute,
				Float.class, CustomizedProperyElement.FLOAT_MIN, CustomizedProperyElement.FLOAT_MAX);
		Float min = valuesMap.get(CustomizedProperyElement.FLOAT_MIN);
		Float max = valuesMap.get(CustomizedProperyElement.FLOAT_MAX);
		checkNumberRange(num, min, max);
	}

	public static void checkNumberRange(Number num, Number min, Number max) {

		if (num != null) {
			if (min != null && new BigDecimal(min.toString()).compareTo(new BigDecimal(num.toString())) > 0)
				throw new RuntimeException(
						"The number " + num + " should be greater than or equal to minimum number " + min);
			if (max != null && new BigDecimal(max.toString()).compareTo(new BigDecimal(num.toString())) < 0)
				throw new RuntimeException("The number " + num + " should be less than or equal to number " + max);
		}
	}

	/**
	 * Each ElementCustomizedAttribute has a special values if user want. Integer
	 * type has only two special cases "Min" and "Max" value(Boundry). If user
	 * create new ElementCustomizedAttribute as Integer type and identify the min
	 * and max value then save data.After saving data he decide to change type to
	 * String type what's happened. We use this method to remove Min and Max
	 * property from special case belonged to String type.
	 * 
	 * @param clientElementCustomizedPropertyList
	 * @param type
	 */
	public static void cleanElementCustomizedPropertyList(
			List<ElementCustConfConstraint> clientElementCustomizedPropertyList, ElementCustomizedAttributeType type) {

		if (type != null)
			switch (type) {
			case Real:

				// check if clientElementCustomizedPropertyList contains
				// ElementCustomizedProperty not compatible with ElementCustomizedProperty
				Iterator<ElementCustConfConstraint> iter = clientElementCustomizedPropertyList.iterator();
				while (iter.hasNext()) {
					CustomizedProperyElement desc = iter.next().getCustomizedProperyElement();
					if (!CustomizedProperyElement.FLOAT_MIN.equals(desc)
							&& !CustomizedProperyElement.FLOAT_MAX.equals(desc))
						iter.remove();
				}
				break;
			case Integer:
				Iterator<ElementCustConfConstraint> iter2 = clientElementCustomizedPropertyList.iterator();
				while (iter2.hasNext()) {
					CustomizedProperyElement desc = iter2.next().getCustomizedProperyElement();
					if (!CustomizedProperyElement.INTEGER_MIN.equals(desc)
							&& !CustomizedProperyElement.INTEGER_MAX.equals(desc))
						iter2.remove();
				}
				break;
			case String:
				Iterator<ElementCustConfConstraint> iter3 = clientElementCustomizedPropertyList.iterator();
				while (iter3.hasNext()) {
					CustomizedProperyElement desc = iter3.next().getCustomizedProperyElement();
					if (!CustomizedProperyElement.STRING_COMBO.equals(desc))
						iter3.remove();
				}
				break;

			// no ElementCustomizedProperty to save
			case Boolean:
			case Date:
				clientElementCustomizedPropertyList = new ArrayList<ElementCustConfConstraint>();
				break;
			default:
				break;
			}
	}

}