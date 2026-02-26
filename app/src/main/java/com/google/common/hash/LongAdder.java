package com.google.common.hash;

import com.google.common.hash.Striped64;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class LongAdder extends Striped64 implements Serializable, InterfaceC11671j {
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

    @Override // com.google.common.hash.InterfaceC11671j
    public void add(long j11) {
        int length;
        Striped64.C11661b c11661b;
        Striped64.C11661b[] c11661bArr = this.cells;
        if (c11661bArr == null) {
            long j12 = this.base;
            if (casBase(j12, j12 + j11)) {
                return;
            }
        }
        int[] iArr = Striped64.threadHashCode.get();
        boolean zM41597a = true;
        if (iArr != null && c11661bArr != null && (length = c11661bArr.length) >= 1 && (c11661b = c11661bArr[(length - 1) & iArr[0]]) != null) {
            long j13 = c11661b.f35613a;
            zM41597a = c11661b.m41597a(j13, j13 + j11);
            if (zM41597a) {
                return;
            }
        }
        retryUpdate(j11, iArr, zM41597a);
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

    @Override // com.google.common.hash.Striped64
    /* renamed from: fn */
    public final long mo41576fn(long j11, long j12) {
        return j11 + j12;
    }

    @Override // com.google.common.hash.InterfaceC11671j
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

    @Override // com.google.common.hash.InterfaceC11671j
    public long sum() {
        long j11 = this.base;
        Striped64.C11661b[] c11661bArr = this.cells;
        if (c11661bArr != null) {
            for (Striped64.C11661b c11661b : c11661bArr) {
                if (c11661b != null) {
                    j11 += c11661b.f35613a;
                }
            }
        }
        return j11;
    }

    public long sumThenReset() {
        long j11 = this.base;
        Striped64.C11661b[] c11661bArr = this.cells;
        this.base = 0L;
        if (c11661bArr != null) {
            for (Striped64.C11661b c11661b : c11661bArr) {
                if (c11661b != null) {
                    j11 += c11661b.f35613a;
                    c11661b.f35613a = 0L;
                }
            }
        }
        return j11;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
