package com.nettom.ace.ucmdb.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.ui.form.NeAssociationDto;

@Service
public class NeAssociationService {

    @Autowired
    private VersionService versionService;

    @Autowired
    private CustomerNERelationService customerNERelationService;

    @Autowired
    private ServiceAccountNeRelationService serviceAccountNeRelationService;

    @Autowired
    private SlaNERelationService slaNERelationService;

    @Autowired
    private ConfiguredRingNeRelationService configuredRingNeRelationService;

    @Transactional
    public void saveOrUpdateNeAssociations(NeAssociationDto dto) throws UcmdbException {
        validateNeAssociationFields(dto);

        TelecomNodeBean node = versionService.getTelecomNodeByIdByType(
            dto.getVersionId(),
            dto.getNodeId(),
            dto.getNodeType() != null ? PossibleNodeType.valueOf(dto.getNodeType()) : null
        );

        if (node == null) {
            throw new UcmdbException(
                UcmdbI18nManager.getTextParam("general.exception.doesnotexist", "Node") + " : " + dto.getNodeId()
            );
        }

        // Appels simples aux services spécialisés
        customerNERelationService.saveOrUpdateForNode(node, dto.getCustomer());
        serviceAccountNeRelationService.saveOrUpdateForNode(node, dto.getServiceAccounts());
        slaNERelationService.saveOrUpdateForNode(node, dto.getSlaConfiguration());
        configuredRingNeRelationService.updateOrRemoveForNode(node, dto.getConfiguredRing());
    }

    private void validateNeAssociationFields(NeAssociationDto dto) throws UcmdbException {
        if (dto == null) {
            throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.input", "NeAssociationDto"));
        }
        if (dto.getNodeId() == null || dto.getNodeId().trim().isEmpty()) {
            throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "Node ID"));
        }
        if (dto.getVersionId() == null || dto.getVersionId().trim().isEmpty()) {
            throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "Version ID"));
        }
        if (dto.getNodeType() == null || dto.getNodeType().trim().isEmpty()) {
            throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "Node Type"));
        }
        if (dto.getCustomer() == null) {
            throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "Customer"));
        }
    }
}