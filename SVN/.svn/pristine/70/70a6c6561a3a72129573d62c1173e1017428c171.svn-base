package com.nettom.ace.ucmdb.domain.dto;

import java.util.Objects;

public class LightWdmDTO {

    private final String id;
    private final String objectId;
    private final String name;

    public LightWdmDTO(String id, String objectId, String name) {
        this.id = id;
        this.objectId = objectId;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getObjectId() {
        return objectId;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LightWdmDTO that = (LightWdmDTO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return objectId != null ? objectId : name;
    }
}
