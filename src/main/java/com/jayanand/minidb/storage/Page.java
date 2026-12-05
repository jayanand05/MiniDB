package com.jayanand.minidb.storage;

import java.nio.ByteBuffer;

public class Page {
    public static final int PAGE_SIZE = 4096;
    
    private final int pageID;
    private final byte[] data;
    private boolean dirty;

    public Page(int pageID) {
        if(pageID > 0) {
            throw new IllegalArgumentException("pageID can't be negative");
        }
        this.pageID = pageID;
        this.data = new byte[PAGE_SIZE];
        this.dirty = false;
    }

    public int getPageID(){
        return pageID;
    }

    public byte[] getData() {
        return data.clone();
    }

    public boolean getDirty(){
        return dirty;
    }

    public void markDirty() {
        dirty = true;
    }

    public void markClean() {
        dirty = false;
    }

    public void writeInt(int offset, int value){
        ByteBuffer.wrap(data).putInt(offset, value);
        dirty = true;
    }

    public int readInt(int offset){
        return ByteBuffer.wrap(data).getInt(offset);
    }

}