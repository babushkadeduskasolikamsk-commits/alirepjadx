package com.aliexpress.aer.core.mixer.p074ab.storage;

import com.aliexpress.aer.core.mixer.p074ab.storage.dto.MixerAB;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: com.aliexpress.aer.core.mixer.ab.storage.h */
/* loaded from: classes.dex */
public final class C4953h extends AbstractC4950e {

    /* renamed from: b */
    public final InterfaceC4948c f17518b;

    /* renamed from: c */
    public List f17519c;

    /* renamed from: d */
    public final ReentrantReadWriteLock f17520d;

    public C4953h(InterfaceC4948c delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f17518b = delegate;
        this.f17520d = new ReentrantReadWriteLock();
    }

    @Override // com.aliexpress.aer.core.mixer.p074ab.storage.InterfaceC4948c
    /* renamed from: a */
    public void mo20482a(List abTestValues) {
        ReentrantReadWriteLock.ReadLock lock;
        int readHoldCount;
        ReentrantReadWriteLock.WriteLock writeLock;
        Intrinsics.checkNotNullParameter(abTestValues, "abTestValues");
        int i11 = 0;
        if (this.f17516a.isEmpty()) {
            ReentrantReadWriteLock reentrantReadWriteLock = this.f17520d;
            lock = reentrantReadWriteLock.readLock();
            readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i12 = 0; i12 < readHoldCount; i12++) {
                lock.unlock();
            }
            writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                this.f17519c = abTestValues;
                this.f17518b.mo20482a(abTestValues);
                Unit unit = Unit.INSTANCE;
                return;
            } finally {
                while (i11 < readHoldCount) {
                    lock.lock();
                    i11++;
                }
                writeLock.unlock();
            }
        }
        List list = get();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((MixerAB) obj).getAlias(), obj);
        }
        ReentrantReadWriteLock reentrantReadWriteLock2 = this.f17520d;
        lock = reentrantReadWriteLock2.readLock();
        readHoldCount = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
        for (int i13 = 0; i13 < readHoldCount; i13++) {
            lock.unlock();
        }
        writeLock = reentrantReadWriteLock2.writeLock();
        writeLock.lock();
        try {
            this.f17519c = abTestValues;
            this.f17518b.mo20482a(abTestValues);
            Unit unit2 = Unit.INSTANCE;
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
            writeLock.unlock();
            List list2 = get();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(list2.size());
            for (Object obj2 : list2) {
                linkedHashMap2.put(((MixerAB) obj2).getAlias(), obj2);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                MixerAB mixerAB = (MixerAB) entry.getValue();
                MixerAB mixerAB2 = (MixerAB) linkedHashMap2.remove(str);
                if (!Intrinsics.areEqual(mixerAB.getValue(), mixerAB2 != null ? mixerAB2.getValue() : null)) {
                    linkedHashSet.add(str);
                }
            }
            CollectionsKt.addAll(linkedHashSet, linkedHashMap2.keySet());
            m20493e(linkedHashSet);
        } finally {
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.aliexpress.aer.core.mixer.p074ab.storage.InterfaceC4948c
    public List get() {
        ReentrantReadWriteLock.ReadLock lock = this.f17520d.readLock();
        lock.lock();
        try {
            if (this.f17519c == null) {
                ReentrantReadWriteLock reentrantReadWriteLock = this.f17520d;
                ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
                int i11 = 0;
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i12 = 0; i12 < readHoldCount; i12++) {
                    lock2.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    if (this.f17519c == null) {
                        this.f17519c = this.f17518b.get();
                    }
                    Unit unit = Unit.INSTANCE;
                    while (i11 < readHoldCount) {
                        lock2.lock();
                        i11++;
                    }
                    writeLock.unlock();
                } finally {
                    while (i11 < readHoldCount) {
                        lock2.lock();
                        i11++;
                    }
                    writeLock.unlock();
                }
            }
            List list = this.f17519c;
            Intrinsics.checkNotNull(list);
            lock.unlock();
            return list;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }
}
