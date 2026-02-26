package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMutableIterator;
import p237g2.AbstractC14691d;

/* renamed from: androidx.collection.g */
/* loaded from: classes.dex */
public abstract class AbstractC1389g implements Iterator, KMutableIterator {

    /* renamed from: a */
    public int f4804a;

    /* renamed from: b */
    public int f4805b;

    /* renamed from: c */
    public boolean f4806c;

    public AbstractC1389g(int i11) {
        this.f4804a = i11;
    }

    /* renamed from: a */
    public abstract Object mo5471a(int i11);

    /* renamed from: b */
    public abstract void mo5472b(int i11);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4805b < this.f4804a;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objMo5471a = mo5471a(this.f4805b);
        this.f4805b++;
        this.f4806c = true;
        return objMo5471a;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f4806c) {
            AbstractC14691d.m51788b("Call next() before removing an element.");
        }
        int i11 = this.f4805b - 1;
        this.f4805b = i11;
        mo5472b(i11);
        this.f4804a--;
        this.f4806c = false;
    }
}
