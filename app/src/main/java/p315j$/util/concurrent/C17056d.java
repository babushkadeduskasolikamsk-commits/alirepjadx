package p315j$.util.concurrent;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: j$.util.concurrent.d */
/* loaded from: classes2.dex */
public final class C17056d extends AbstractC17053a implements Iterator {
    @Override // java.util.Iterator
    public final Object next() {
        C17064l c17064l = this.f49818b;
        if (c17064l == null) {
            throw new NoSuchElementException();
        }
        Object obj = c17064l.f49810b;
        Object obj2 = c17064l.f49811c;
        this.f49798j = c17064l;
        m56309a();
        return new C17063k(obj, obj2, this.f49797i);
    }
}
