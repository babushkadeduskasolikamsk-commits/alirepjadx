package p315j$.util;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class Spliterators {

    /* renamed from: a */
    public static final C17044W f49745a = new C17044W();

    /* renamed from: b */
    public static final C17042U f49746b = new C17042U();

    /* renamed from: c */
    public static final C17043V f49747c = new C17043V();

    /* renamed from: d */
    public static final C17041T f49748d = new C17041T();

    /* renamed from: a */
    public static void m56281a(int i11, int i12, int i13) {
        if (i12 <= i13) {
            if (i12 < 0) {
                throw new ArrayIndexOutOfBoundsException(i12);
            }
            if (i13 > i11) {
                throw new ArrayIndexOutOfBoundsException(i13);
            }
            return;
        }
        throw new ArrayIndexOutOfBoundsException("origin(" + i12 + ") > fence(" + i13 + ")");
    }

    public static <T> Spliterator<T> spliterator(Collection<? extends T> collection, int i11) {
        return new C17046Y((Collection) Objects.requireNonNull(collection), i11);
    }

    public static <T> Spliterator<T> spliteratorUnknownSize(Iterator<? extends T> it, int i11) {
        return new C17046Y((Iterator) Objects.requireNonNull(it), i11);
    }
}
