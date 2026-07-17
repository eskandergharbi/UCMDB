package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QCategory;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveCatalog;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveElementAttributeTypeValue;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveNode;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Role;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvAttribute;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.repository.network.passiveelement.CategoryRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class CategoryService extends UcmdbGenericEntityService<Category, String, CategoryRepository> {
	
	Map<String, InvPassiveCategory> mapPassiveCategory = null;
	public List<Category> findByTypeAndId(CategoryType type, String id){
		return findAnyMatching(
				QCategory.category.type.eq(type)
				.and(QCategory.category.id.eq(id))
		);
	}

	public Category findCategoryByNameAndType(String name,CategoryType type) {
		return findAnyMatching(
				QCategory.category.name.eq(name)
				.and(QCategory.category.type.eq(type))
		)
		.stream()
		.findFirst()
		.orElse(null);
	}
	
	public Map<String, Category> findCategoriesByType(CategoryType type) {
	    return findAnyMatching(QCategory.category.type.eq(type))
	            .stream()
	            .collect(Collectors.toMap(
	                    c -> c.getName().toLowerCase(),
	                    Function.identity()
	            ));
	}

	public List<Category> findCategoryByType(CategoryType type) {
		return getRepository().findCategoryByType(type);
		
	}
	
	@Transactional
	public void saveCategories(List<InvPassiveCategory> categories, CategoryType categoryType) throws UcmdbException {
	    try {
	    	List<Category> beans = new ArrayList<>();
		    Map<String, InvPassiveCategory> mapPassiveCategory = new HashMap<>();

		    for (InvPassiveCategory invPassiveCategory : categories) {
		        beans.add(invPassiveCategory.toInvPassiveCategory(invPassiveCategory));
		    }

		    if (beans != null) {
		        // name validation
		        validateCategoriesAndFixRef(categories, categoryType);

		        // set IDs and type
		        for (Category category : beans) {
		            if (category.getId() == null) {
		                category.setId(getIdStatic());
		            }
		            category.setType(categoryType);
		            
		        }

		        mapPassiveCategory = categories.stream()
		                .collect(Collectors.toMap(InvPassiveCategory::getId, Function.identity()));

		        for (Category category : beans) {
		            InvPassiveCategory invPassiveCategory = mapPassiveCategory.get(category.getId());
		            if (invPassiveCategory != null && invPassiveCategory.getAttributes() != null) {
		                for (InvAttribute att : invPassiveCategory.getAttributes()) {
		                    if (att.getId() == null) {
		                        att.setId(getIdStatic());
		                    }
		                    if (att.getIndex() == null) {
		                        att.setIndex(Integer.MAX_VALUE);
		                    }
		                }
		            }
		        }

		        // Retrieve existing categories from DB
		        Map<String, Category> oldCategoriesMap = new HashMap<>();
		        Iterable<Category> oldCategories = findCategoryByType(categoryType);
		        if (oldCategories != null) {
		            oldCategories.forEach(cat -> oldCategoriesMap.put(cat.getId(), cat));
		        }

		        List<Category> categoriesToAdd = new ArrayList<>();
		        List<Category> categoriesToUpdate = new ArrayList<>();

		        for (Category newCat : beans) {
		            if (!oldCategoriesMap.containsKey(newCat.getId())) {
		                categoriesToAdd.add(newCat);
		            } else {
		                categoriesToUpdate.add(newCat);
		            }
		        }

		        // Save new categories
		        for (Category category : categoriesToAdd) {
		            try {
		               
		                List<Attribute> attributes = new ArrayList<>();
		                InvPassiveCategory invCategory = mapPassiveCategory.get(category.getId());

		                if (invCategory != null && invCategory.getAttributes() != null) {
		                    for (InvAttribute invAttr : invCategory.getAttributes()) {
		                        attributes.add(invAttr.toAttribute());
		                    }
		                }
		                UcmdbServiceProvider.getInstance().getAttributeService().saveAll(attributes);
		                save(category);
		            } catch (Exception e) {
		                e.printStackTrace();
		                throw new UcmdbException("Failed to save new category: " + category.getName(), e);
		            }
		        }

		        // Update existing categories
		        List<String> warnings = new LinkedList<>();

		        for (Category updatedInstance : categoriesToUpdate) {
		            Category serverInstance = oldCategoriesMap.get(updatedInstance.getId());

		            serverInstance.setName(updatedInstance.getName());
		            serverInstance.setCatalogCategory(updatedInstance.getCatalogCategory());
		            serverInstance.setDescription(updatedInstance.getDescription());
		            serverInstance.setPassiveElementStatusDefaultValue(updatedInstance.getPassiveElementStatusDefaultValue());

		            save(serverInstance);

		            // Fetch attributes
		            List<Attribute> existingAttributes = UcmdbServiceProvider.getInstance()
		                    .getAttributeService().findAttributeByCategory(serverInstance.getId());

		            Map<String, Attribute> existingAttributesMap = existingAttributes != null
		                    ? existingAttributes.stream().collect(Collectors.toMap(Attribute::getId, Function.identity()))
		                    : new HashMap<>();

		            InvPassiveCategory invCategory = mapPassiveCategory.get(serverInstance.getId());
		            List<InvAttribute> updatedInvAttributes = invCategory != null && invCategory.getAttributes() != null
		                    ? invCategory.getAttributes()
		                    : new ArrayList<>();

		            int index = 1;
		            for (InvAttribute invAttr : updatedInvAttributes) {
		                Attribute attr = invAttr.toAttribute();
		                attr.setIndex(index++);

		                Attribute existingAttr = existingAttributesMap.get(attr.getId());

		                if (existingAttr != null) {
		                    // Update
		                    existingAttr.setIndex(attr.getIndex());
		                    existingAttr.setName(attr.getName());
		                    existingAttr.setMandatory(attr.getMandatory());
		                    existingAttr.setRole(attr.getRole());

		                    if (!existingAttr.getAttributeType().equals(attr.getAttributeType())) {
		                        warnings.add(String.format("[Category: %s] [Attribute: %s] type changed: existing values might be incompatible!",
		                                updatedInstance.getName(), existingAttr.getName()));
		                    }

		                    existingAttr.setAttributeType(attr.getAttributeType());

		                    UcmdbServiceProvider.getInstance().getAttributeService().save(existingAttr);
		                } else {
		                    // New attribute
		                    UcmdbServiceProvider.getInstance().getAttributeService().save(attr);
		                }
		            }
		        }

		        // Display warnings if needed
		        if (!warnings.isEmpty()) {
		            throw new UcmdbException(String.join("\n", warnings));
		        }
		    }
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	private void validateCategoriesAndFixRef(List<InvPassiveCategory> beans, CategoryType categoryType) throws UcmdbException {
		
		List<String> validation = new LinkedList<>();
	
		// status with empty name are not allowed
		for (InvPassiveCategory o : beans)
		{
			List<InvAttribute> attributes = new ArrayList<InvAttribute>();
				attributes = o.getAttributes();
			if(o.getName() == null || o.getName().trim().isEmpty())
				validation.add("Category shall have a name");
			
			if(attributes != null)
			{
				for (InvAttribute att : attributes)
				{
					if(att.getName() == null || att.getName().trim().isEmpty())
						validation.add(String.format("[Category: %s] missing attribute name.", o.getName()));
					
					if(att.getAttributeType() == null)
						validation.add(String.format("[Category: %s][Attribute: %s] missing attribute type", o.getName(), att.getName()));
					
					if(att.getRole() != null)
					{
						Role role = UcmdbServiceProvider.getInstance().getRoleService().loadById(att.getRole());
						if(role == null)
							validation.add(String.format("[Category: %s][Attribute: %s] role %s not found!", o.getName(), att.getName(), att.getRole()));
						else
							att.setRole(role.getId());
					}
				}
				
				StringBuffer duplicateEntryError = new StringBuffer();
				Map<String, List<InvAttribute>> m = attributes.stream().collect(Collectors.groupingBy(a -> a.getName().trim().toLowerCase()));
				for (Entry<String, List<InvAttribute>> e : m.entrySet())
				{
					if(e.getValue().size() > 1)
						duplicateEntryError.append(e.getKey()).append("\n");
				}
				
				if(duplicateEntryError.length() > 0)
					validation.add(String.format("[Category: %s] duplicated attribute name: %s", o.getName(), duplicateEntryError.toString()));
			}
			
			// validate catalog category and role
			if(categoryType == CategoryType.NODE)
			{
				if(o.getCatalogCategory() == null)
					validation.add(String.format("[Category: %s] missing category type", o.getName(), o.getName()));
				else
				{
					Category catalog = loadById(o.getCatalogCategory());
					if(catalog == null) {
						
						validation.add(String.format("[Category: %s] passive catalog %s not found!", o.getName(), o.getCatalogCategory()));
					}
						
					else
						o.setCatalogCategory(catalog.getCatalogCategory());
				}
				
				if(o.getPassiveElementStatusDefaultValue() != null && !o.getPassiveElementStatusDefaultValue().isEmpty())
				{
					PassiveElementStatus status = null;
					try {
						status = UcmdbServiceProvider.getInstance().getPassiveElementStatusService().loadById(o.getPassiveElementStatusDefaultValue());
					} catch (Exception e) {
						e.printStackTrace();
					}
					if(status == null)
						validation.add(String.format("[Category: %s] status %s not found!", o.getPeStatusName(), o.getPassiveElementStatusDefaultValue()));
					else
						o.setPassiveElementStatusDefaultValue(status.getId());
				}
			}
			else
			{
				o.setCatalogCategory(null);
				o.setPassiveElementStatusDefaultValue(null);
			}
		}
		
		// duplicated name not allowed
		StringBuffer duplicateEntryError = new StringBuffer();
		Map<String, List<InvPassiveCategory>> m = beans.stream().collect(Collectors.groupingBy(o -> o.getName().trim().toLowerCase()));
		for (Entry<String, List<InvPassiveCategory>> e : m.entrySet())
		{
			if(e.getValue().size() > 1)
				duplicateEntryError.append(e.getKey()).append("\n");
		}
		
		if(duplicateEntryError.length() > 0)
			validation.add("Not allowed to have same name for multiple categories: " + duplicateEntryError.toString());
		
		if(validation.size() > 0)
			throw new UcmdbException(validation.stream().collect(Collectors.joining("\n")));	
	}
	
	
	private boolean hasRelatedElement(Category o, CategoryType categoryType) {
		if (categoryType == CategoryType.CATALOG) {
			BooleanExpression exp1 = QPassiveCatalog.passiveCatalog.category.eq(o.getId());
			BooleanExpression exp2 = QCategory.category.catalogCategory.eq(o.getId());

			return UcmdbServiceProvider.getInstance().getPassiveCatalogService().countAnyMatching(exp1) > 0
					|| UcmdbServiceProvider.getInstance().getCategoryService().countAnyMatching(exp2) > 0;

		} else if (categoryType == CategoryType.NODE) {
			BooleanExpression exp3 = QPassiveNode.passiveNode.category.eq(o.getId());

			return UcmdbServiceProvider.getInstance().getPassiveElementService().countAnyMatching(exp3) > 0;
		}

		return false;
	}
	@Transactional
	public void deleteCategory(InvPassiveCategory invPassiveCategory) throws UcmdbException {
		
		Category category = null;
		if (invPassiveCategory != null) {
			
			category = loadById(invPassiveCategory.getId());

			if (category != null) {
				List<Attribute> attributes = UcmdbServiceProvider.getInstance().getAttributeService()
						.findAttributeByCategory(category.getId());
				
				if (hasRelatedElement(category, category.getType())) {
					throw new UcmdbException(
							"The category '" + category.getName() + "' is used and cannot be deleted.");
				}
				 
				if (attributes != null) {
					attributes.forEach(at -> UcmdbServiceProvider.getInstance().getAttributeService().delete(at));
				}
				delete(category);
				
			} else {
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
			}
		}
	}

}
