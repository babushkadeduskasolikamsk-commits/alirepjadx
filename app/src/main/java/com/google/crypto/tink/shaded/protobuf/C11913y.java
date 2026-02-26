package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.crypto.tink.shaded.protobuf.y */
/* loaded from: classes5.dex */
public class C11913y extends AbstractC11864c implements InterfaceC11915z, RandomAccess {

    /* renamed from: c */
    public static final C11913y f36029c;

    /* renamed from: d */
    public static final InterfaceC11915z f36030d;

    /* renamed from: b */
    public final List f36031b;

    static {
        C11913y c11913y = new C11913y();
        f36029c = c11913y;
        c11913y.mo42336h();
        f36030d = c11913y;
    }

    public C11913y() {
        this(10);
    }

    /* renamed from: f */
    public static String m42844f(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof ByteString ? ((ByteString) obj).toStringUtf8() : AbstractC11909w.m42841j((byte[]) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11915z
    /* renamed from: I1 */
    public void mo42453I1(ByteString byteString) {
        m42335b();
        this.f36031b.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m42335b();
        this.f36031b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i11, String str) {
        m42335b();
        this.f36031b.add(i11, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11915z
    public List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f36031b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11915z
    public InterfaceC11915z getUnmodifiableView() {
        return mo42337j() ? new C11875f1(this) : this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        Object obj = this.f36031b.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.f36031b.set(i11, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String strM42841j = AbstractC11909w.m42841j(bArr);
        if (AbstractC11909w.m42838g(bArr)) {
            this.f36031b.set(i11, strM42841j);
        }
        return strM42841j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, com.google.crypto.tink.shaded.protobuf.AbstractC11909w.d
    /* renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo42337j() {
        return super.mo42337j();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.d
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C11913y mo42827a(int i11) {
        if (i11 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i11);
        arrayList.addAll(this.f36031b);
        return new C11913y(arrayList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractList, java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public String remove(int i11) {
        m42335b();
        Object objRemove = this.f36031b.remove(i11);
        ((AbstractList) this).modCount++;
        return m42844f(objRemove);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11915z
    /* renamed from: m */
    public Object mo42455m(int i11) {
        return this.f36031b.get(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public String set(int i11, String str) {
        m42335b();
        return m42844f(this.f36031b.set(i11, str));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36031b.size();
    }

    public C11913y(int i11) {
        this(new ArrayList(i11));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractList, java.util.List
    public boolean addAll(int i11, Collection collection) {
        m42335b();
        if (collection instanceof InterfaceC11915z) {
            collection = ((InterfaceC11915z) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f36031b.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public C11913y(ArrayList arrayList) {
        this.f36031b = arrayList;
    }
}
