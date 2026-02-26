package p315j$.util.concurrent;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: j$.util.concurrent.h */
/* loaded from: classes2.dex */
public final class C17060h extends AbstractC17053a implements Iterator, Enumeration {

    /* renamed from: k */
    public final /* synthetic */ int f49803k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17060h(C17064l[] c17064lArr, int i11, int i12, ConcurrentHashMap concurrentHashMap, int i13) {
        super(c17064lArr, i11, i12, concurrentHashMap);
        this.f49803k = i13;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f49803k) {
            case 0:
                C17064l c17064l = this.f49818b;
                if (c17064l == null) {
                    throw new NoSuchElementException();
                }
                Object obj = c17064l.f49810b;
                this.f49798j = c17064l;
                m56309a();
                return obj;
            default:
                C17064l c17064l2 = this.f49818b;
                if (c17064l2 == null) {
                    throw new NoSuchElementException();
                }
                Object obj2 = c17064l2.f49811c;
                this.f49798j = c17064l2;
                m56309a();
                return obj2;
        }
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        switch (this.f49803k) {
        }
        return next();
    }
}
