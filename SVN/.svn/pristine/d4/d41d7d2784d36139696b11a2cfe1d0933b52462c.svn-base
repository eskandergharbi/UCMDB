package com.nettom.ace.ucmdb.domain.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.QServiceAccountNeRelation;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccount;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccountNeRelation;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.repository.view.ServiceAccountNeRelationRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ServiceAccountNeRelationService
        extends UcmdbGenericEntityService<ServiceAccountNeRelation, String, ServiceAccountNeRelationRepository> {

    @Autowired
    private ServiceAccountService serviceAccountService;

    // -------------------------------------------------------------------------
    // Méthodes de lecture
    // -------------------------------------------------------------------------

    public Object getServiceAccountAccountNumber(ServiceAccountNeRelation ent) {
        if (ent == null || ent.getServiceAccount() == null) {
            return null;
        }
        ServiceAccount sa = UcmdbServiceProvider.getInstance().getServiceAccountService()
                .loadById(ent.getServiceAccount());
        return (sa != null) ? sa.getAccountNumber() : null;
    }

    public Object getServiceAccountBandwidth(ServiceAccountNeRelation ent) {
        if (ent == null || ent.getServiceAccount() == null) {
            return null;
        }
        ServiceAccount sa = UcmdbServiceProvider.getInstance().getServiceAccountService()
                .loadById(ent.getServiceAccount());
        return (sa != null) ? sa.getBandwidth() : null;
    }

    public List<ServiceAccountNeRelation> getServiceAccountNeRelationByServiceAccountId(
            String serviceAccountId, String versionId) throws UcmdbException {

        if (serviceAccountId == null || serviceAccountId.trim().isEmpty()) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.account", "serviceAccountId"));
        }
        if (versionId == null || versionId.trim().isEmpty()) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.versionid", "versionId"));
        }

        try {
            return findAnyMatching(
                    QServiceAccountNeRelation.serviceAccountNeRelation.serviceAccount.equalsIgnoreCase(serviceAccountId)
                            .and(QServiceAccountNeRelation.serviceAccountNeRelation.versionId.equalsIgnoreCase(versionId)));
        } catch (Exception e) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.loading", "ServiceAccountNeRelation") +
                            " - " + e.getMessage(), e);
        }
    }

    // -------------------------------------------------------------------------
    // Sauvegarde / mise à jour (version single)
    // -------------------------------------------------------------------------

    @Transactional
    public void saveServiceAccounts(String versionId, ServiceAccountNeRelation relation)
            throws UcmdbException {

        if (versionId == null || versionId.trim().isEmpty()) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.versionid", "versionId"));
        }

        if (relation == null) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.relation", "relation"));
        }

        _validateServiceAccountNeRelationFields(relation);

        try {
            // Récupérer toutes les relations existantes pour cette version
            List<ServiceAccountNeRelation> existingRelations = findAnyMatching(
                    QServiceAccountNeRelation.serviceAccountNeRelation.versionId.eq(versionId));

            Set<String> existingAccountNumbers = new HashSet<>();
            Map<String, ServiceAccountNeRelation> existingByAccount = new HashMap<>();

            for (ServiceAccountNeRelation ex : existingRelations) {
                if (ex.getServiceAccount() != null) {
                    ServiceAccount sa = serviceAccountService.loadById(ex.getServiceAccount());
                    if (sa != null && sa.getAccountNumber() != null) {
                        existingAccountNumbers.add(sa.getAccountNumber());
                        existingByAccount.put(sa.getAccountNumber(), ex);
                    }
                }
            }

            // Vérification doublon par numéro de compte
            ServiceAccount currentSa = serviceAccountService.loadById(relation.getServiceAccount());
            if (currentSa == null) {
                throw new UcmdbException(
                        UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.notfound", relation.getServiceAccount()));
            }

            String accountNumber = currentSa.getAccountNumber();
            if (accountNumber != null && existingAccountNumbers.contains(accountNumber)) {
                // On regarde si c'est le même nœud → mise à jour
                ServiceAccountNeRelation existing = existingByAccount.get(accountNumber);
                if (existing != null && relation.getNeId().equals(existing.getNeId())) {
                    relation.setId(existing.getId()); // mise à jour
                } else {
                    throw new UcmdbException(
                            UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.already.exists.for.node",
                                    accountNumber, relation.getNeId()));
                }
            } else {
                // Nouvelle relation
                relation.setId(getIdStatic());
            }

            save(relation);

        } catch (UcmdbException e) {
            throw e;
        } catch (Exception e) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.saving", "ServiceAccountNeRelation") +
                            " - " + e.getMessage(), e);
        }
    }

    // -------------------------------------------------------------------------
    // Sauvegarde / mise à jour par nœud (batch)
    // -------------------------------------------------------------------------

    @Transactional
    public void saveOrUpdateForNode(TelecomNodeBean node, List<InvServiceAccount> serviceAccounts)
            throws UcmdbException {

        if (node == null) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.node", "Node"));
        }

        String nodeId = node.getID_NPT();
        String versionId = node.getVersionId();

        if (versionId == null || versionId.trim().isEmpty()) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.versionid", "versionId"));
        }

        // Récupérer les relations existantes pour ce nœud
        List<ServiceAccountNeRelation> existingList = findAnyMatching(
                QServiceAccountNeRelation.serviceAccountNeRelation.neId.eq(nodeId)
                        .and(QServiceAccountNeRelation.serviceAccountNeRelation.versionId.eq(versionId)));

        Map<String, ServiceAccountNeRelation> existingMap = existingList.stream()
                .collect(Collectors.toMap(ServiceAccountNeRelation::getServiceAccount, r -> r));

        Set<String> toDelete = new HashSet<>(existingMap.keySet());

        if (serviceAccounts == null || serviceAccounts.isEmpty()) {
            // Suppression complète si liste vide
            if (!existingList.isEmpty()) {
                Set<String> ids = existingList.stream()
                        .map(ServiceAccountNeRelation::getId)
                        .collect(Collectors.toSet());
                deleteByIds(ids);
            }
            return;
        }

        // Traitement des comptes à conserver / créer
        for (InvServiceAccount account : serviceAccounts) {
            if (account == null || account.getId() == null || account.getId().trim().isEmpty()) {
                continue;
            }

            String accountId = account.getId();
            ServiceAccountNeRelation matched = existingMap.get(accountId);

            if (matched == null) {
                matched = new ServiceAccountNeRelation();
                matched.setNeId(nodeId);
                matched.setNeType(node.getNeType());
                matched.setVersionId(versionId);
                matched.setId(getIdStatic());
            }

            matched.setServiceAccount(accountId);
            save(matched);

            toDelete.remove(accountId);
        }

        // Suppression des relations qui ne sont plus présentes
        if (!toDelete.isEmpty()) {
            Set<String> idsToDelete = toDelete.stream()
                    .map(existingMap::get)
                    .map(ServiceAccountNeRelation::getId)
                    .collect(Collectors.toSet());
            deleteByIds(idsToDelete);
        }
    }

    // -------------------------------------------------------------------------
    // Méthodes privées
    // -------------------------------------------------------------------------

    private void _validateServiceAccountNeRelationFields(ServiceAccountNeRelation relation)
            throws UcmdbException {

        if (relation == null) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.relation", "relation"));
        }

        if (relation.getVersionId() == null || relation.getVersionId().trim().isEmpty()) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.versionid", "versionId"));
        }

        if (relation.getServiceAccount() == null || relation.getServiceAccount().trim().isEmpty()) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.account", "serviceAccount"));
        }

        if (relation.getNeId() == null || relation.getNeId().trim().isEmpty()) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.neid", "neId"));
        }

        if (relation.getNeType() == null) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.exception.serviceaccount.missing.netype", "neType"));
        }
    }

    public void deleteByIds(Set<String> ids) throws UcmdbException {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        try {
            getRepository().deleteAllById(ids);
        } catch (Exception e) {
            throw new UcmdbException(
                    UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.deleting", "ServiceAccountNeRelations") +
                            " - " + e.getMessage(), e);
        }
    }
}