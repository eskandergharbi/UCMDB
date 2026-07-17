package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NodeCabinetService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.TransmissionLinkService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.ElementCustomizedAttributeService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeShelfService;

public class SiteComponentServerCsvHandler extends ElementAdditionalInfoServerCsvHandler {

    private static final Log log = LogFactory.getLog(SiteComponentServerCsvHandler.class);
    private final StringBuffer buffer = new StringBuffer();

    public SiteComponentServerCsvHandler(
            Attribute[] attribute, String versionId,
            InvNodeShelfService invNodeShelfService,
            NodeCabinetService nodeCabinetService,
            LogicalInterfaceService logicalInterfaceService,
            TransmissionLinkService transmissionLinkService,
            OspPathwayService ospPathwayService,
            ElementCustomizedAttributeService elementCustomizedAttributeService,
            ElementAdditionalInfoService elementAdditionalInfoService,
            NodeInterfaceService nodeInterfaceService
    ) {
        super(attribute, versionId, invNodeShelfService, nodeCabinetService, logicalInterfaceService,
              transmissionLinkService, ospPathwayService, elementCustomizedAttributeService,
              elementAdditionalInfoService, nodeInterfaceService);
    }

    @Override
    public void line(String[] _cols, int _lineNumber) {
        try {
           
            if (_lineNumber == 1) {
                checkColumnForAttribute(_cols);

                log.info("=== CSV COLUMN MAPPING ===");
                for (Attribute attr : attribute) {
                    log.info(attr.getName() + " mapped to column index " + attr.getCol());
                }
            }

            
            if (falseColumnAffectation) {
                log.warn("Column affectation error detected — skipping line " + _lineNumber);
                return;
            }

          
            if (_lineNumber == 1 && ignoreHeader) {
                log.info("Skipping CSV header line...");
                return;
            }

            
            valueTab = new String[attribute.length];
            for (int i = 0; i < attribute.length; i++) {
                Attribute attrib = attribute[i];
                try {
                    int colIndex = attrib.getCol();
                    valueTab[i] = (colIndex < 0 || colIndex >= _cols.length) ? "" : _cols[colIndex];
                } catch (Exception e) {
                    buffer.append(UcmdbI18nManager.getTextParam(
                            "exception.missingdata.line.noColumn.affected",
                            _lineNumber, attrib.getName()));
                    valueTab[i] = "";
                }
            }

            
            log.info("Line " + _lineNumber + " parsed values: " + Arrays.toString(valueTab));

            
            String objectId = _cols[attribute[0].getCol()];
            String objectType = _cols[attribute[1].getCol()];

            if (objectId == null || objectId.isEmpty()) {
                buffer.append("Node not found at line " + _lineNumber + "\n");
                return;
            }

            
            ElementType elementType = null;
            try {
                PossibleNodeType type = PossibleNodeType.valueOfType(objectType);
                if (type != null) {
                    elementType = type.toElementType();
                    if (elementType == ElementType.CopperDistributionFrame)
                        elementType = ElementType.MDF;
                }
            } catch (Exception e) {
                buffer.append(objectType + " type at line " + _lineNumber + " not found\n");
            }

            if (elementType == null)
                return;

            
            for (int i = 2; i < attribute.length; i++) {
                String att = attribute[i].getName();
                String value = _cols[attribute[i].getCol()];

                if (value == null || value.isEmpty()) {
                    buffer.append("Value field should be filled at line " + _lineNumber + "\n");
                    continue;
                }

                String infoAttribute = (att != null && !att.isEmpty()) ? att.trim() : "";
                if (infoAttribute.isEmpty()) {
                    buffer.append("Attribute field should be filled at line " + _lineNumber + "\n");
                    continue;
                }

                if (applyPermissionFilter &&
                    ElementAdditionalInfoPermissionHelper.isRestrictedToEdit(infoAttribute, appUser)) {
                    buffer.append("You don't have permission to modify " + infoAttribute + " at line " + _lineNumber + "\n");
                    continue;
                }

                
                Map<String, List<ElementAdditionalInfo>> map2 = map.get(elementType);
                if (map2 == null) {
                    map2 = new HashMap<>();
                    map.put(elementType, map2);
                }

                
                ElementAdditionalInfo additionalInfo = createElementAdditionalInfoAndValidate(infoAttribute, elementType, value);
                additionalInfo.setAttribute(infoAttribute);
                additionalInfo.setValue(value);
                additionalInfo.setCategory(null);
                additionalInfo.setNote(null);
                additionalInfo.setElementType(elementType);
                additionalInfo.setVersionId(versionId);

                
                List<ElementAdditionalInfo> list = map2.get(objectId);
                if (list == null) {
                    list = new ArrayList<>();
                    map2.put(objectId, list);
                }
                list.add(additionalInfo);
            }

        } catch (Exception e) {
            buffer.append("Unexpected error at line " + _lineNumber + ": " + e.getMessage() + "\n");
            log.error("Error processing line " + _lineNumber, e);
        }
    }

}

