package p315j$.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.M */
/* loaded from: classes2.dex */
public final class C17035M implements Iterator, Consumer {

    /* renamed from: a */
    public boolean f49722a = false;

    /* renamed from: b */
    public Object f49723b;

    /* renamed from: c */
    public final /* synthetic */ Spliterator f49724c;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public C17035M(Spliterator spliterator) {
        this.f49724c = spliterator;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f49722a = true;
        this.f49723b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f49722a) {
            this.f49724c.tryAdvance(this);
        }
        return this.f49722a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f49722a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f49722a = false;
        return this.f49723b;
    }
}
