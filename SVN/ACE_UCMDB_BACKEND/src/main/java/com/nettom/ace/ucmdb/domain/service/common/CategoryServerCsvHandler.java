package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.AttributeType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.BooleanAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.DateAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.DecimalAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.IntegerAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.TextAttribute;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.repository.version.CategoryService;
import com.nettom.ace.ucmdb.domain.utils.SerializationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class CategoryServerCsvHandler extends ServerCsvHandler {

	private Map<CategoryType, Map<String, Category>> validLines;
	@Autowired
	private CategoryService categoryService;
	private Map<String, List<com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute>> attributesByCategory = new HashMap<>();
	
	public CategoryServerCsvHandler(Attribute[] attribute, String versionId, CategoryService categoryService) {
		super(attribute, versionId);
		this.categoryService = categoryService;
	}

	@Override
	public void startDocument() {
		super.startDocument();
		validLines = new LinkedHashMap<>();
		validLines.put(CategoryType.CATALOG, new HashMap<>());
		validLines.put(CategoryType.NODE, new HashMap<>());
		attributesByCategory.clear();
	}
	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				boolean isOk = true;
				
				String name = valueTab[0];
				String description = valueTab[1];
				String catalogStr = valueTab[2];
				String typeStr = valueTab[3];
				String attributeName = valueTab[4];
				String attributeTypeStr = valueTab[5];
				String mandatoryStr = valueTab[6];
				
				CategoryType categoryType = null;
				AttributeType attributeType = null;
				Category catalogCategory = null;
				boolean mandatory = false;
				
				if(name == null || name.trim().isEmpty())
				{
					isOk = false;
					addError("The Category name should not be empty in the line: " + _lineNumber, NeTypes.PASSIVECATALOGCATEGORY, 
							com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE);
				}
				if(typeStr == null || typeStr.trim().isEmpty())
				{
					isOk = false;
					addError("The Category type should not be empty in the line: " + _lineNumber, NeTypes.PASSIVECATALOGCATEGORY, 
							com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE);
				}
				else
				{
					try
					{
						categoryType = CategoryType.valueOf(typeStr.toUpperCase());
					}
					catch(IllegalArgumentException ex)
					{
						isOk = false;
						addError("The Category type  is not valid in the line: " + _lineNumber, NeTypes.PASSIVECATALOGCATEGORY, 
								com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE);
					}
					
					if(categoryType != null && categoryType == CategoryType.CATALOG)
					{
						if(catalogStr != null && !catalogStr.trim().isEmpty())
						{
							isOk = false;
							addError("The Parent Category should be empty in the line: " + _lineNumber, NeTypes.PASSIVECATALOGCATEGORY, 
									com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE);
						}
					}
					
					if(categoryType != null && categoryType == CategoryType.NODE)
					{
						if(catalogStr == null || catalogStr.trim().isEmpty())
						{
							isOk = false;
							addError("The Parent Category should not be empty in the line: " + _lineNumber, NeTypes.PASSIVENODECATEGORY,
									com.nettom.ace.ucmdb.domain.model.autoimporter.Category.MISSING_PARENT_CATEGORY);
						}
						else
						{
							catalogCategory = UcmdbServiceProvider.getInstance().getCategoryService().findCategoryByNameAndType(catalogStr, CategoryType.CATALOG);
							if(catalogCategory == null)
							{
								isOk = false;
								addError("The catalog category not found '" + catalogStr + "' line: " + _lineNumber, NeTypes.PASSIVENODECATEGORY,
										com.nettom.ace.ucmdb.domain.model.autoimporter.Category.MISSING_PARENT_CATEGORY);
							}
						}
					}
				}
				
				if(isOk)
				{
					if(attributeName != null && !attributeName.trim().isEmpty())
					{
						if(mandatoryStr.isEmpty())
						{
							isOk = false;
							addError("The Mandatory field for the attribute " + attributeName + " should not be empty in line: " + _lineNumber, NeTypes.PASSIVENODECATEGORY,
									com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE);
						}
						else
						{
							if(!mandatoryStr.equalsIgnoreCase(Boolean.TRUE.toString()) && !mandatoryStr.toLowerCase().equals(Boolean.FALSE.toString().toLowerCase()))
							{
								isOk = false;
								addError("The Mandatory field for the attribute " + attributeName + " should have a boolean value in line: " + _lineNumber, NeTypes.PASSIVENODECATEGORY,
										com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE);
							}
							else
								mandatory = Boolean.valueOf(mandatoryStr);
						}
						if(attributeTypeStr.isEmpty())
						{
							isOk = false;
							addError("The Attribute Type field for the attribute " + attributeName + " should not be empty in line: " + _lineNumber, NeTypes.PASSIVENODECATEGORY,
									com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE);
						}
						else
						{
							attributeType = getAttributeType(attributeTypeStr);
							if(attributeType == null)
							{
								isOk = false;
								addError("The attribute type '" + attributeTypeStr + "'  for the attribute " + attributeName + " should have a valid value in line: " + _lineNumber,
										NeTypes.PASSIVENODECATEGORY, 
										com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE);
							}
						}
					}
					else
					{
						isOk = false;
						addError("The attribute name field should not be empty in line: " + _lineNumber, NeTypes.PASSIVENODECATEGORY, 
								com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE);
					}
				}
				
				if(isOk)
				{
					Map<String, Category> e1 = validLines.get(categoryType);
					if(e1 == null)
					{
						e1 = new HashMap<>();
						validLines.put(categoryType, e1);
					}
					
					Category c = e1.get(name.trim().toLowerCase());
					if(c == null)
					{
						c = new Category();
						c.setType(categoryType);
						c.setName(name.trim());
						c.setDescription(description);
						c.setCatalogCategory(catalogCategory.getId());
						e1.put(name.trim().toLowerCase(), c);
					}
					
					com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute a = new com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute();
					a.setId(UUID.randomUUID().toString().replaceAll("-", "").toUpperCase());
					a.setName(attributeName.trim());
					a.setAttributeType(attributeType);
					a.setMandatory(mandatory);
					String categoryKey = name.trim().toLowerCase();

					try {
						attributesByCategory
					    .computeIfAbsent(categoryKey, k -> new ArrayList<>())
					    .add(a);
					} catch (Exception e) {
						e.printStackTrace();
					}

				}
			} catch (Exception e) {
				addError("ucmdb.exception.category.importerror", 
						com.nettom.ace.ucmdb.domain.model.autoimporter.Category.UNKNOWN_CATEGORY, _lineNumber,
						e.getMessage());
			}
		}
	}
	
	@Override
	public void endDocument() {

		try {
			if (validLines.size() > 0) {

				for (Entry<CategoryType, Map<String, Category>> e : validLines.entrySet()) {
					try {

						Map<String, Category> existingCategories = UcmdbServiceProvider.getInstance()
								.getCategoryService().findCategoriesByType(e.getKey());

						for (Entry<String, Category> e2 : e.getValue().entrySet()) {

							Category newCategory = e2.getValue();
							Category existingCategory = existingCategories.get(e2.getKey());

							if (existingCategory != null) {
								newCategory.setId(existingCategory.getId());
							}

							Map<String, com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> existingAttributes = existingCategory != null
									? UcmdbServiceProvider.getInstance().getAttributeService()
											.findAttributeByCategory(existingCategory.getId()).stream()
											.collect(Collectors.toMap(a -> a.getName().toLowerCase(),
													Function.identity(), (a1, a2) -> a1, LinkedHashMap::new))
									: new LinkedHashMap<>();

							Map<String, com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> newAttributes = new LinkedHashMap<>();

							if (newCategory.getId() != null) {
								newAttributes = UcmdbServiceProvider.getInstance().getAttributeService()
										.findAnyMatching(QAttribute.attribute.category.eq(newCategory.getId())).stream()
										.collect(Collectors.toMap(a -> a.getName().toLowerCase(), Function.identity(),
												(a1, a2) -> a1, LinkedHashMap::new));
							}

							List<com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> attributesToSave = new ArrayList<>();

							for (Entry<String, com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> ea : existingAttributes
									.entrySet()) {

								if (!newAttributes.containsKey(ea.getKey())) {

									attributesToSave.add(ea.getValue());
								} else {

									com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute newAtt = newAttributes
											.get(ea.getKey());
									newAtt.setId(ea.getValue().getId());
									attributesToSave.add(newAtt);
								}
							}

							for (Entry<String, com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> ea : newAttributes
									.entrySet()) {

								if (!existingAttributes.containsKey(ea.getKey())) {
									attributesToSave.add(ea.getValue());
								}
							}

							// Index
							int index = 1;
							for (com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute a : attributesToSave) {
								a.setIndex(index++);
							}

							UcmdbServiceProvider.getInstance().getAttributeService().saveAll(attributesToSave);
						}

						List<InvPassiveCategory> categoriesToSave = e.getValue().values().stream()
								.map(Category::toCategory).collect(Collectors.toList());

						existingCategories.entrySet().forEach(c -> {
							if (!e.getValue().containsKey(c.getKey())) {
								categoriesToSave.add(c.getValue().toCategory());
							}
						});

						categoryService.saveCategories(categoriesToSave, e.getKey());
						
						for (Category category : e.getValue().values()) {

							if (category.getId() == null) {
								continue;
							}

							List<com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> attrs =
									attributesByCategory.get(category.getName().toLowerCase());

							if (attrs == null || attrs.isEmpty()) {
								continue;
							}

							int index = 1;
							for (com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute a : attrs) {
								a.setCategory(category.getId());
								a.setIndex(index++); 
							}

							UcmdbServiceProvider.getInstance()
									.getAttributeService()
									.saveAll(attrs);
						}
					} catch (Exception ex) {
						 addError("ucmdb.exception.category.importerror",
						com.nettom.ace.ucmdb.domain.model.autoimporter.Category.UNKNOWN_CATEGORY,
						ex.getMessage());
					}
				}
			}

			if (!getErrorList().isEmpty()) {
				ucmdbErrorImportLineService.saveAll(getErrorList());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private AttributeType getAttributeType(String simpleName) {
		
		try
		{
			AttributeType type = SerializationUtils.readJackson(simpleName, AttributeType.class);
			
			if(type == null)
				throw new UcmdbException("type not detected");
			
			return type;
		}
		catch(Exception e)
		{
			if("Text".equalsIgnoreCase(simpleName))
				return new TextAttribute();
			else if("Integer".equalsIgnoreCase(simpleName))
				return new IntegerAttribute();
			else if("Decimal".equalsIgnoreCase(simpleName) || "Float".equalsIgnoreCase(simpleName) || "Double".equalsIgnoreCase(simpleName))
				return new DecimalAttribute();
			else if("Date".equalsIgnoreCase(simpleName))
				return new DateAttribute();
			else if("Boolean".equalsIgnoreCase(simpleName))
				return new BooleanAttribute();
			else
				return null;
		}
	}
}
