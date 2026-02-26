package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.cache.Striped64;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

@ElementTypesAreNonnullByDefault
@GwtCompatible
/* loaded from: classes5.dex */
final class LongAdder extends Striped64 implements Serializable, InterfaceC11336g {
    private static final long serialVersionUID = 7249069246863182397L;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.busy = 0;
        this.cells = null;
        this.base = objectInputStream.readLong();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(sum());
    }

    @Override // com.google.common.cache.InterfaceC11336g
    public void add(long j11) {
        int length;
        Striped64.C11329b c11329b;
        Striped64.C11329b[] c11329bArr = this.cells;
        if (c11329bArr == null) {
            long j12 = this.base;
            if (casBase(j12, j12 + j11)) {
                return;
            }
        }
        int[] iArr = Striped64.threadHashCode.get();
        boolean zM40757a = true;
        if (iArr != null && c11329bArr != null && (length = c11329bArr.length) >= 1 && (c11329b = c11329bArr[(length - 1) & iArr[0]]) != null) {
            long j13 = c11329b.f35090a;
            zM40757a = c11329b.m40757a(j13, j13 + j11);
            if (zM40757a) {
                return;
            }
        }
        retryUpdate(j11, iArr, zM40757a);
    }

    public void decrement() {
        add(-1L);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return sum();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return sum();
    }

    @Override // com.google.common.cache.Striped64
    /* renamed from: fn */
    public final long mo40755fn(long j11, long j12) {
        return j11 + j12;
    }

    @Override // com.google.common.cache.InterfaceC11336g
    public void increment() {
        add(1L);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) sum();
    }

    @Override // java.lang.Number
    public long longValue() {
        return sum();
    }

    public void reset() {
        internalReset(0L);
    }

    @Override // com.google.common.cache.InterfaceC11336g
    public long sum() {
        long j11 = this.base;
        Striped64.C11329b[] c11329bArr = this.cells;
        if (c11329bArr != null) {
            for (Striped64.C11329b c11329b : c11329bArr) {
                if (c11329b != null) {
                    j11 += c11329b.f35090a;
                }
            }
        }
        return j11;
    }

    public long sumThenReset() {
        long j11 = this.base;
        Striped64.C11329b[] c11329bArr = this.cells;
        this.base = 0L;
        if (c11329bArr != null) {
            for (Striped64.C11329b c11329b : c11329bArr) {
                if (c11329b != null) {
                    j11 += c11329b.f35090a;
                    c11329b.f35090a = 0L;
                }
            }
        }
        return j11;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
