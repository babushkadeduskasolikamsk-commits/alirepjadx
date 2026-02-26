package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.auth.z1 */
/* loaded from: classes5.dex */
public final class C9111z1 extends AbstractC9105y0 implements RandomAccess, InterfaceC8976a2 {

    /* renamed from: c */
    public static final C9111z1 f28769c;

    /* renamed from: d */
    public static final InterfaceC8976a2 f28770d;

    /* renamed from: b */
    public final List f28771b;

    static {
        C9111z1 c9111z1 = new C9111z1(10);
        f28769c = c9111z1;
        c9111z1.zzb();
        f28770d = c9111z1;
    }

    public C9111z1(int i11) {
        this.f28771b = new ArrayList(i11);
    }

    /* renamed from: f */
    public static String m34611f(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof zzee ? ((zzee) obj).zzm(AbstractC9101x1.f28755b) : AbstractC9101x1.m34599h((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i11, Object obj) {
        m34604b();
        this.f28771b.add(i11, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9105y0, java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection collection) {
        m34604b();
        if (collection instanceof InterfaceC8976a2) {
            collection = ((InterfaceC8976a2) collection).mo34367g();
        }
        boolean zAddAll = this.f28771b.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9105y0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m34604b();
        this.f28771b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String get(int i11) {
        Object obj = this.f28771b.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzee) {
            zzee zzeeVar = (zzee) obj;
            String strZzm = zzeeVar.zzm(AbstractC9101x1.f28755b);
            if (zzeeVar.zzh()) {
                this.f28771b.set(i11, strZzm);
            }
            return strZzm;
        }
        byte[] bArr = (byte[]) obj;
        String strM34599h = AbstractC9101x1.m34599h(bArr);
        if (AbstractC9101x1.m34600i(bArr)) {
            this.f28771b.set(i11, strM34599h);
        }
        return strM34599h;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8976a2
    /* renamed from: e */
    public final InterfaceC8976a2 mo34366e() {
        return mo34588c() ? new C9043l3(this) : this;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8976a2
    /* renamed from: g */
    public final List mo34367g() {
        return Collections.unmodifiableList(this.f28771b);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9096w1
    /* renamed from: n */
    public final /* bridge */ /* synthetic */ InterfaceC9096w1 mo34589n(int i11) {
        if (i11 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i11);
        arrayList.addAll(this.f28771b);
        return new C9111z1(arrayList);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9105y0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i11) {
        m34604b();
        Object objRemove = this.f28771b.remove(i11);
        ((AbstractList) this).modCount++;
        return m34611f(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i11, Object obj) {
        m34604b();
        return m34611f(this.f28771b.set(i11, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28771b.size();
    }

    public C9111z1(ArrayList arrayList) {
        this.f28771b = arrayList;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9105y0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
