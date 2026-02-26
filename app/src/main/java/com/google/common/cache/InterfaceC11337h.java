package com.google.common.cache;

import com.google.common.cache.LocalCache;

/* renamed from: com.google.common.cache.h */
/* loaded from: classes5.dex */
public interface InterfaceC11337h {
    long getAccessTime();

    int getHash();

    Object getKey();

    InterfaceC11337h getNext();

    InterfaceC11337h getNextInAccessQueue();

    InterfaceC11337h getNextInWriteQueue();

    InterfaceC11337h getPreviousInAccessQueue();

    InterfaceC11337h getPreviousInWriteQueue();

    LocalCache.InterfaceC11313s getValueReference();

    long getWriteTime();

    void setAccessTime(long j11);

    void setNextInAccessQueue(InterfaceC11337h interfaceC11337h);

    void setNextInWriteQueue(InterfaceC11337h interfaceC11337h);

    void setPreviousInAccessQueue(InterfaceC11337h interfaceC11337h);

    void setPreviousInWriteQueue(InterfaceC11337h interfaceC11337h);

    void setValueReference(LocalCache.InterfaceC11313s interfaceC11313s);

    void setWriteTime(long j11);
}
