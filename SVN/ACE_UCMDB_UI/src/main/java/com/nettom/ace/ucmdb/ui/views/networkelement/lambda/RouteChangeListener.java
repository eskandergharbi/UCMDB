package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import java.util.List;

@FunctionalInterface
public interface RouteChangeListener {

    void onRouteChanged(List<RouteStep> steps);
}
