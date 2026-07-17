package com.nettom.ace.ucmdb.domain.service;


import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.QCircuit;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBtsPiece;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Component
public class RouteDependencyCalculator {

    public Map<String, Set<String>> calculate(
            String versionId) {

        Map<String, Set<String>> dependentSites = new HashMap<>();
        Set<String> processedCircuits = new HashSet<>();
        List<String> btss = UcmdbServiceProvider.getInstance().getBtsService().findAnyMatching(QBts.bts.versionId.eq(versionId)).stream().map(Bts::getId).collect(Collectors.toList());
      List<BtsPiece> btsPieces=  UcmdbServiceProvider.getInstance().getBtsPieceService().findAnyMatching(QBtsPiece.btsPiece.bts.in(btss)).stream().collect(Collectors.toList());
        // BTS Pieces
        for (BtsPiece bts : btsPieces) {
            if (!bts.hasRoute()) continue;
            
          /*NEED MORE INFO
           *   List<RouteBean> routes =
          
                    UcmdbServiceProvider.getPieceRoute(bts.getID_NPT(), versionId); 

            if (routes != null && !routes.isEmpty()) {
                processRoute(routes.get(0), bts.getName(), dependentSites, false);
            }*/
        }
     List<Circuit>  circuits= UcmdbServiceProvider.getInstance().getCircuitService()
        .findAnyMatching(QCircuit.circuit.versionId.eq(versionId).and(QCircuit.circuit.protectedId.isNull())).stream().collect(Collectors.toList());
        // Circuits
        for (Circuit circuit : circuits) {
            if (!circuit.hasRoute() || processedCircuits.contains(circuit.getGroupName()))
                continue;

            processedCircuits.add(circuit.getGroupName());

           /* NEED MORE INFO List<RouteBean> routes =
                    UcmdbServiceProvider.getInstance().getRoutingManager().getPieceRoute(circuit.getID_NPT(), null);

            if (routes != null && !routes.isEmpty()) {
                processRoute(routes.get(0), circuit.getName(), dependentSites, false);
            }*/
        }

        return dependentSites;
    }

    private void processRoute(
          //  RouteBean routeBean,
            String referenceName,
            Map<String, Set<String>> dependentSites,
            boolean excludeBoundaries) {

    	/*  LinkedList<HopBean> hops = routeBean.getRouteHops();

        if (excludeBoundaries && hops.size() > 1) {
            hops.removeFirst();
            hops.removeLast();
        }

        for (int i = hops.size() - 1; i >= 0; i--) {
            HopBean hop = hops.get(i);

            if (!(hop.getFromNode() instanceof TelecomNodeBean) ||
                !(hop.getToNode() instanceof TelecomNodeBean)) {
                continue;
            }

            InvNetworkElement from = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(hop.getFromNode());
            InvNetworkElement to = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(hop.getToNode());

            String toSite =UcmdbServiceProvider.getInstance().getSiteService().loadById( to.getSiteId()).getName();
            String fromSite = UcmdbServiceProvider.getInstance().getSiteService().loadById( from.getSiteId()).getName();

            dependentSites
                .computeIfAbsent(toSite, k -> new HashSet<>())
                .add(fromSite);
        }*/
    }
}
