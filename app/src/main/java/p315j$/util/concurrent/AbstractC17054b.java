package p315j$.util.concurrent;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: j$.util.concurrent.b */
/* loaded from: classes2.dex */
public abstract class AbstractC17054b implements Collection, Serializable {
    private static final long serialVersionUID = 7249069246763182397L;

    /* renamed from: a */
    public final ConcurrentHashMap f49799a;

    @Override // java.util.Collection
    public abstract boolean contains(Object obj);

    @Override // java.util.Collection, java.lang.Iterable
    public abstract Iterator iterator();

    @Override // java.util.Collection
    public abstract boolean remove(Object obj);

    public AbstractC17054b(ConcurrentHashMap concurrentHashMap) {
        this.f49799a = concurrentHashMap;
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f49799a.clear();
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f49799a.size();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f49799a.isEmpty();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        long jM56297j = this.f49799a.m56297j();
        if (jM56297j < 0) {
            jM56297j = 0;
        }
        if (jM56297j > 2147483639) {
            throw new OutOfMemoryError("Required array size too large");
        }
        int i11 = (int) jM56297j;
        Object[] objArrCopyOf = new Object[i11];
        Iterator it = iterator();
        int i12 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (i12 == i11) {
                if (i11 >= 2147483639) {
                    throw new OutOfMemoryError("Required array size too large");
                }
                int i13 = i11 < 1073741819 ? (i11 >>> 1) + 1 + i11 : 2147483639;
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i13);
                i11 = i13;
            }
            objArrCopyOf[i12] = next;
            i12++;
        }
        return i12 == i11 ? objArrCopyOf : Arrays.copyOf(objArrCopyOf, i12);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        long jM56297j = this.f49799a.m56297j();
        if (jM56297j < 0) {
            jM56297j = 0;
        }
        if (jM56297j > 2147483639) {
            throw new OutOfMemoryError("Required array size too large");
        }
        int i11 = (int) jM56297j;
        Object[] objArrCopyOf = objArr.length >= i11 ? objArr : (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i11);
        int length = objArrCopyOf.length;
        Iterator it = iterator();
        int i12 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (i12 == length) {
                if (length >= 2147483639) {
                    throw new OutOfMemoryError("Required array size too large");
                }
                int i13 = length < 1073741819 ? (length >>> 1) + 1 + length : 2147483639;
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i13);
                length = i13;
            }
            objArrCopyOf[i12] = next;
            i12++;
        }
        if (objArr != objArrCopyOf || i12 >= length) {
            return i12 == length ? objArrCopyOf : Arrays.copyOf(objArrCopyOf, i12);
        }
        objArrCopyOf[i12] = null;
        return objArrCopyOf;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator it = iterator();
        if (it.hasNext()) {
            while (true) {
                Object next = it.next();
                if (next == this) {
                    next = "(this Collection)";
                }
                sb2.append(next);
                if (!it.hasNext()) {
                    break;
                }
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        if (collection == this) {
            return true;
        }
        for (Object obj : collection) {
            if (obj == null || !contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        collection.getClass();
        C17064l[] c17064lArr = this.f49799a.f49784a;
        boolean zRemove = false;
        if (c17064lArr == null) {
            return false;
        }
        if ((collection instanceof Set) && collection.size() > c17064lArr.length) {
            Iterator it = iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    zRemove = true;
                }
            }
            return zRemove;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            zRemove |= remove(it2.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        Iterator it = iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }
}
