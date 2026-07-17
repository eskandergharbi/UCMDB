package com.nettom.ace.ucmdb.domain.dto;

import java.util.Objects;

public class LightBoardDTO {

    private final String id;
    private final String caption;
    private final int cabinetIndex;
    private final int shelfIndex;
    private final Integer indexOnCartRidge;
    private final int slotIndex;
    private final int boardIndexOnSlot;
    private final String boardTypeCode;

    public LightBoardDTO(String id, String caption, int cabinetIndex, int shelfIndex, int slotIndex,
                    int boardIndexOnSlot, String boardTypeCode) {
        this(id, caption, cabinetIndex, shelfIndex, null, slotIndex, boardIndexOnSlot, boardTypeCode);
    }

    public LightBoardDTO(String id, String caption, int cabinetIndex, int shelfIndex, Integer indexOnCartRidge,
                    int slotIndex, int boardIndexOnSlot, String boardTypeCode) {
        this.id = id;
        this.caption = caption;
        this.cabinetIndex = cabinetIndex;
        this.shelfIndex = shelfIndex;
        this.indexOnCartRidge = indexOnCartRidge;
        this.slotIndex = slotIndex;
        this.boardIndexOnSlot = boardIndexOnSlot;
        this.boardTypeCode = boardTypeCode;
    }

    public String getId() {
        return id;
    }

    public String getCaption() {
        return caption;
    }

    public int getCabinetIndex() {
        return cabinetIndex;
    }

    public int getShelfIndex() {
        return shelfIndex;
    }

    public int getSlotIndex() {
        return slotIndex;
    }

    public int getBoardIndexOnSlot() {
        return boardIndexOnSlot;
    }

    public Integer getIndexOnCartRidge() {
        return indexOnCartRidge;
    }

    public String getBoardTypeCode() {
        return boardTypeCode;
    }

    public String getDisplayText() {
        StringBuilder display = new StringBuilder();

        if (boardTypeCode != null) {
            display.append(boardTypeCode).append(" , ");
        }

        display.append("c: '").append(cabinetIndex).append("'");
        display.append(" - s: '").append(shelfIndex).append("'");
        if (indexOnCartRidge != null) {
            display.append(" - cr: '").append(indexOnCartRidge).append("'");
        }
        display.append(" - s: '").append(slotIndex).append("'");
        display.append(" - b: '").append(boardIndexOnSlot).append("'");

        return display.toString();
    }

    @Override
    public String toString() {
        return getDisplayText();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LightBoardDTO boardDTO = (LightBoardDTO) o;
        return Objects.equals(id, boardDTO.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
