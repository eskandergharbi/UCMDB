package com.nettom.ace.ucmdb.domain.model.dto;

import java.util.HashSet;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public class ServedNode {

    private String label;
    private Set<PossibleNodeType> nodeTypeSet;
    
    public ServedNode(String label, PossibleNodeType... nodeTypes) {
        super();
        this.label = label;
        this.nodeTypeSet = new HashSet<>();
        for (PossibleNodeType nodeType : nodeTypes) {
            this.nodeTypeSet.add(nodeType);
        }
    }

    public String getLabel() {
        return label;
    }

    public Set<PossibleNodeType> getNodeTypeSet() {
        return nodeTypeSet;
    }
}

