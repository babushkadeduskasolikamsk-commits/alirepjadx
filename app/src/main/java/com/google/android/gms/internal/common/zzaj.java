package com.google.android.gms.internal.common;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.function.UnaryOperator;
import p315j$.util.List;

/* loaded from: classes.dex */
public abstract class zzaj extends zzae implements List, RandomAccess, p315j$.util.List {
    private static final AbstractC9122i zza = new C9119f(zzal.zza, 0);
    public static final /* synthetic */ int zzd = 0;

    public static zzaj zzj() {
        return zzal.zza;
    }

    public static zzaj zzk(Object obj) {
        Object[] objArr = {obj};
        AbstractC9120g.m34624a(objArr, 1);
        return zzq(objArr, 1);
    }

    public static zzaj zzl(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        AbstractC9120g.m34624a(objArr, 2);
        return zzq(objArr, 2);
    }

    public static zzaj zzm(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        AbstractC9120g.m34624a(objArr, 3);
        return zzq(objArr, 3);
    }

    public static zzaj zzn(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5, obj6};
        AbstractC9120g.m34624a(objArr, 6);
        return zzq(objArr, 6);
    }

    public static zzaj zzo(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return zzp((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return zzal.zza;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return zzk(next);
        }
        C9118e c9118e = new C9118e(4);
        c9118e.m34621b(next);
        c9118e.m34622c(it);
        return c9118e.m34623d();
    }

    public static zzaj zzp(Collection collection) {
        if (!(collection instanceof zzae)) {
            Object[] array = collection.toArray();
            int length = array.length;
            AbstractC9120g.m34624a(array, length);
            return zzq(array, length);
        }
        zzaj zzajVarZze = ((zzae) collection).zze();
        if (!zzajVarZze.zzf()) {
            return zzajVarZze;
        }
        Object[] array2 = zzajVarZze.toArray();
        return zzq(array2, array2.length);
    }

    public static zzaj zzq(Object[] objArr, int i11) {
        return i11 == 0 ? zzal.zza : new zzal(objArr, i11);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i11, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i11, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        if (list instanceof RandomAccess) {
            for (int i11 = 0; i11 < size; i11++) {
                if (!AbstractC9129p.m34633a(get(i11), list.get(i11))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = iterator();
        Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !AbstractC9129p.m34633a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i11 = 0; i11 < size; i11++) {
            iHashCode = (iHashCode * 31) + get(i11).hashCode();
        }
        return iHashCode;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (obj.equals(get(i11))) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzae, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, p315j$.util.List
    public /* synthetic */ void replaceAll(UnaryOperator unaryOperator) {
        List.CC.$default$replaceAll(this, unaryOperator);
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i11, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, p315j$.util.List
    public /* synthetic */ void sort(Comparator comparator) {
        List.CC.$default$sort(this, comparator);
    }

    @Override // com.google.android.gms.internal.common.zzae
    /* renamed from: zza */
    public final AbstractC9121h iterator() {
        return listIterator(0);
    }

    @Override // com.google.android.gms.internal.common.zzae
    @Deprecated
    public final zzaj zze() {
        return this;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public int zzg(Object[] objArr, int i11) {
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            objArr[i12] = get(i12);
        }
        return size;
    }

    public zzaj zzh() {
        return size() <= 1 ? this : new zzah(this);
    }

    @Override // java.util.List
    /* renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public zzaj subList(int i11, int i12) {
        AbstractC9130q.m34637d(i11, i12, size());
        int i13 = i12 - i11;
        return i13 == size() ? this : i13 == 0 ? zzal.zza : new zzai(this, i11, i13);
    }

    @Override // java.util.List
    /* renamed from: zzr, reason: merged with bridge method [inline-methods] */
    public final AbstractC9122i listIterator(int i11) {
        AbstractC9130q.m34636c(i11, size(), "index");
        return isEmpty() ? zza : new C9119f(this, i11);
    }
}
