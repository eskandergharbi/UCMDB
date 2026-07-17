package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import java.util.Objects;

import com.nettom.ace.ucmdb.domain.dto.LightInterfaceDTO;
import com.nettom.ace.ucmdb.domain.dto.LightWdmDTO;

public final class RouteStep {

    private final LightWdmDTO fromNode;
    private final LightInterfaceDTO fromInterface;
    private final LightWdmDTO toNode;
    private final LightInterfaceDTO toInterface;

    private RouteStep(Builder builder) {
        this.fromNode = Objects.requireNonNull(builder.fromNode);
        this.fromInterface = Objects.requireNonNull(builder.fromInterface);
        this.toNode = Objects.requireNonNull(builder.toNode);
        this.toInterface = Objects.requireNonNull(builder.toInterface);
    }

    public static Builder builder() {
        return new Builder();
    }

    public LightWdmDTO getFromNode() {
        return fromNode;
    }

    public LightInterfaceDTO getFromInterface() {
        return fromInterface;
    }

    public LightWdmDTO getToNode() {
        return toNode;
    }

    public LightInterfaceDTO getToInterface() {
        return toInterface;
    }

    public boolean isCrossNodeStep() {
        return !fromNode.getId().equals(toNode.getId());
    }

    @Override
    public String toString() {
        return String.format("%s/%s -> %s/%s",
            fromNode.getName(), fromInterface.getInterfaceName(),
            toNode.getName(), toInterface.getInterfaceName());
    }

    public static final class Builder {

        private LightWdmDTO fromNode;
        private LightInterfaceDTO fromInterface;
        private LightWdmDTO toNode;
        private LightInterfaceDTO toInterface;

        private Builder() {}

        public Builder fromNode(LightWdmDTO fromNode) {
            this.fromNode = fromNode;
            return this;
        }

        public Builder fromInterface(LightInterfaceDTO fromInterface) {
            this.fromInterface = fromInterface;
            return this;
        }

        public Builder toNode(LightWdmDTO toNode) {
            this.toNode = toNode;
            return this;
        }

        public Builder toInterface(LightInterfaceDTO toInterface) {
            this.toInterface = toInterface;
            return this;
        }

        public RouteStep build() {
            return new RouteStep(this);
        }
    }
}
