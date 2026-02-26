package p315j$.util.concurrent;

/* renamed from: j$.util.concurrent.a */
/* loaded from: classes2.dex */
public abstract class AbstractC17053a extends C17068p {

    /* renamed from: i */
    public final ConcurrentHashMap f49797i;

    /* renamed from: j */
    public C17064l f49798j;

    public AbstractC17053a(C17064l[] c17064lArr, int i11, int i12, ConcurrentHashMap concurrentHashMap) {
        super(c17064lArr, i11, 0, i12);
        this.f49797i = concurrentHashMap;
        m56309a();
    }

    public final boolean hasNext() {
        return this.f49818b != null;
    }

    public final boolean hasMoreElements() {
        return this.f49818b != null;
    }

    public final void remove() {
        C17064l c17064l = this.f49798j;
        if (c17064l == null) {
            throw new IllegalStateException();
        }
        this.f49798j = null;
        this.f49797i.m56296g(c17064l.f49810b, null, null);
    }
}
