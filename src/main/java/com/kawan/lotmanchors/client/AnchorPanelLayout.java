package com.kawan.lotmanchors.client;

/** Coordinates are GUI-scaled pixels, not physical window pixels. */
public record AnchorPanelLayout(int left, int top, int width, int height) {
    public static AnchorPanelLayout fit(int screenWidth, int screenHeight, int maxWidth, int maxHeight) {
        int width = Math.max(1, Math.min(maxWidth, screenWidth - 16));
        int height = Math.max(1, Math.min(maxHeight, screenHeight - 16));
        return new AnchorPanelLayout((screenWidth - width) / 2, (screenHeight - height) / 2, width, height);
    }
    public boolean storageInventoryVisible(){return height>=330;}
    public int storageRows(){return Math.max(1,Math.min(6,(height-(storageInventoryVisible()?228:144))/18));}
    public int sourcePageSize() { return Math.max(1, (height - 180) / 32); }
    public int altarPageSize() { return Math.max(1, (height - 190) / 34); }
    public int altarMissionPageSize() { return Math.max(1, (height - 160) / 34); }
    public int altarMemberPageSize() { return Math.max(1, (height - 166) / 18); }
    public int journalRows() { return Math.max(1, (height - 78) / 18); }
    public int altarLibraryRowHeight() { return height >= 256 ? 34 : 22; }
    public int altarLibraryPageSize() { return Math.max(1, Math.min(3, (height - 154) / altarLibraryRowHeight())); }
    public int sourceBodyOffset(int categories) { return categories > 3 ? 22 : 0; }
    public int sourcePageSize(int categories) { return Math.max(1, (height - 180 - sourceBodyOffset(categories)) / 32); }
    public int scrollLimit(int contentHeight, int viewportHeight) { return Math.max(0, contentHeight - viewportHeight); }
}
