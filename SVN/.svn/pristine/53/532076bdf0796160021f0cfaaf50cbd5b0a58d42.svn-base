package com.nettom.ace.ucmdb.domain.service.network;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.network.IsisAreaPreferences;
import com.nettom.ace.ucmdb.domain.model.network.QIsisAreaPreferences;
import com.nettom.ace.ucmdb.domain.model.network.enums.TemplateType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.network.IsisAreaPreferencesRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvManufacturerService;

@Service
public class IsisAreaPreferencesService extends UcmdbGenericEntityService<IsisAreaPreferences, String, IsisAreaPreferencesRepository> {

	@Autowired
	InvManufacturerService manufacturerService;
	
	public Collection<IsisAreaPreferences> findByTemplateType(List<TemplateType> templateTypeList){
		return findAnyMatching(QIsisAreaPreferences.isisAreaPreferences.templateType.in(templateTypeList));
	}
	
	public IsisAreaPreferences getTelecomNodeAreaPreference(InvNetworkElement node) {
		if (node == null) {
	        getLogger().error("InvNode is null - impossible to determine area preferences");
	        return null;
	    }


	    String model = node.getModel();
	    String manufacturerName = node.getManufacturer();
	    String nodeType = node.getNodeType().toString();

	    // Priority order: highest to lowest
	    List<TemplateType> priorityOrder = Arrays.asList(
	            TemplateType.TEMPLATE_PER_EQUIPEMENTMODEL,
	            TemplateType.TEMPLATE_PER_MANUFACTURE,
	            TemplateType.TEMPLATE_PER_TYPE,
	            TemplateType.TEMPLATE_FOR_ALL
	    );

	    // Fetch only the 4 relevant template types
	    Collection<IsisAreaPreferences> candidates = findByTemplateType(priorityOrder);

	    // Track best match
	    IsisAreaPreferences best = null;
	    int bestRank = Integer.MAX_VALUE;

	    for (IsisAreaPreferences pref : candidates) {
	        TemplateType type = pref.getTemplateType();
	        // smaller index = higher priority
	        int rank = priorityOrder.indexOf(type);

	        // Skip if not valid areaId
	        if (pref.getAreaId() == null || pref.getAreaId().trim().isEmpty()) continue;

	        boolean match = false;

	        switch (type) {
	            case TEMPLATE_PER_EQUIPEMENTMODEL:
	                match = (model != null
	                        && pref.getEquipmentModel() != null
	                        && model.equals(pref.getEquipmentModel()));
	                break;

	            case TEMPLATE_PER_MANUFACTURE:
	                match = (manufacturerName != null
	                        && nodeType != null
	                        && nodeType.equals(pref.getNodeType())
	                        && manufacturerName.equals(pref.getManufacturerName()));
	                break;

	            case TEMPLATE_PER_TYPE:
	                match = (nodeType != null && nodeType.equals(pref.getNodeType()));
	                break;

	            case TEMPLATE_FOR_ALL:
	                match = true; // always applies
	                break;
	        }

	        if (match && rank < bestRank) {
	            best = pref;
	            bestRank = rank;
	        }
	    }

	    return best;
	}
}
