package com.nettom.ace.ucmdb.domain.dto;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class LightInterfaceDTO {

    private final String id;
    private final String interfaceName;
    private final String boardId;
    private final String nodeId;
    private final NodeInterfaceType interfaceType;
    private final Float frequency;
    private final String lambdaName;
    private final Integer interfaceIndex;
    private final String trLinkId;


    public LightInterfaceDTO(String id, String interfaceName, String boardId,
        String nodeId, NodeInterfaceType interfaceType, Float frequency,
        Integer interfaceIndex) {
        this(id, interfaceName, boardId, nodeId, interfaceType, frequency, null, interfaceIndex, null);

    }

    public LightInterfaceDTO(String id, String interfaceName, String boardId,
        String nodeId, NodeInterfaceType interfaceType, Float frequency,
        String lambdaName, Integer interfaceIndex) {
        this(id, interfaceName, boardId, nodeId, interfaceType, frequency, lambdaName, interfaceIndex, null);
    }

    public LightInterfaceDTO(String id, String interfaceName, String boardId,
        String nodeId, NodeInterfaceType interfaceType, Float frequency,
        String lambdaName, Integer interfaceIndex, String trLinkId) {
        this.id = id;
        this.interfaceName = interfaceName;
        this.boardId = boardId;
        this.nodeId = nodeId;
        this.interfaceType = interfaceType;
        this.frequency = frequency;
        this.lambdaName = lambdaName;
        this.interfaceIndex = interfaceIndex;
        this.trLinkId = trLinkId;
    }

    public String getId() {
        return id;
    }

    public String getInterfaceName() {
        return interfaceName;
    }

    public String getBoardId() {
        return boardId;
    }

    public String getNodeId() {
        return nodeId;
    }

    public NodeInterfaceType getInterfaceType() {
        return interfaceType;
    }

    public Float getFrequency() {
        return frequency;
    }

    public String getLambdaName() {
        return lambdaName;
    }

    public Integer getInterfaceIndex() {
        return interfaceIndex;
    }

    public String getTrLinkId() {
        return trLinkId;
    }

    public Set<String> getTrlinkIds() {
        if (trLinkId == null || trLinkId.trim().isEmpty()) {
            return Collections.emptySet();
        }

        Set<String> trLinkIds = new HashSet<>();
        for (String id : trLinkId.split(":")) {
            if (!id.isEmpty() && !id.equals("null")) {
                trLinkIds.add(id);
            }
        }
        return trLinkIds;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LightInterfaceDTO that = (LightInterfaceDTO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return interfaceName != null ? interfaceName : id;
    }
}

