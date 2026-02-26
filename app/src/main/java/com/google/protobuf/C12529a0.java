package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.a0 */
/* loaded from: classes5.dex */
public class C12529a0 extends AbstractC12534c implements InterfaceC12532b0, RandomAccess {

    /* renamed from: c */
    public static final C12529a0 f37531c;

    /* renamed from: d */
    public static final InterfaceC12532b0 f37532d;

    /* renamed from: b */
    public final List f37533b;

    static {
        C12529a0 c12529a0 = new C12529a0(false);
        f37531c = c12529a0;
        f37532d = c12529a0;
    }

    public C12529a0(boolean z11) {
        super(z11);
        this.f37533b = Collections.EMPTY_LIST;
    }

    /* renamed from: f */
    public static String m45202f(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof ByteString ? ((ByteString) obj).toStringUtf8() : AbstractC12579v.m45715i((byte[]) obj);
    }

    @Override // com.google.protobuf.InterfaceC12532b0
    /* renamed from: G */
    public void mo45203G(ByteString byteString) {
        m45296b();
        this.f37533b.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m45296b();
        this.f37533b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i11, String str) {
        m45296b();
        this.f37533b.add(i11, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.protobuf.InterfaceC12532b0
    public List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f37533b);
    }

    @Override // com.google.protobuf.InterfaceC12532b0
    public InterfaceC12532b0 getUnmodifiableView() {
        return mo45207j() ? new C12551h1(this) : this;
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        Object obj = this.f37533b.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.f37533b.set(i11, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String strM45715i = AbstractC12579v.m45715i(bArr);
        if (AbstractC12579v.m45713g(bArr)) {
            this.f37533b.set(i11, strM45715i);
        }
        return strM45715i;
    }

    @Override // com.google.protobuf.AbstractC12534c, com.google.protobuf.AbstractC12579v.e
    /* renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo45207j() {
        return super.mo45207j();
    }

    @Override // com.google.protobuf.AbstractC12579v.e
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C12529a0 mo45204a(int i11) {
        if (i11 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i11);
        arrayList.addAll(this.f37533b);
        return new C12529a0(arrayList);
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public String remove(int i11) {
        m45296b();
        Object objRemove = this.f37533b.remove(i11);
        ((AbstractList) this).modCount++;
        return m45202f(objRemove);
    }

    @Override // com.google.protobuf.InterfaceC12532b0
    /* renamed from: m */
    public Object mo45210m(int i11) {
        return this.f37533b.get(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public String set(int i11, String str) {
        m45296b();
        return m45202f(this.f37533b.set(i11, str));
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f37533b.size();
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.List
    public boolean addAll(int i11, Collection collection) {
        m45296b();
        if (collection instanceof InterfaceC12532b0) {
            collection = ((InterfaceC12532b0) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f37533b.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public C12529a0(int i11) {
        this(new ArrayList(i11));
    }

    public C12529a0(ArrayList arrayList) {
        this.f37533b = arrayList;
    }
}
