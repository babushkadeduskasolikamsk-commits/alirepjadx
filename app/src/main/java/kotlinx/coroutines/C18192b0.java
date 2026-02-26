package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: kotlinx.coroutines.b0 */
/* loaded from: classes3.dex */
public class C18192b0 {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53311b = AtomicIntegerFieldUpdater.newUpdater(C18192b0.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a */
    public final Throwable f53312a;

    public C18192b0(Throwable th2, boolean z11) {
        this.f53312a = th2;
        this._handled$volatile = z11 ? 1 : 0;
    }

    /* renamed from: a */
    public final boolean m58322a() {
        return f53311b.get(this) == 1;
    }

    /* renamed from: c */
    public final boolean m58323c() {
        return f53311b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return AbstractC18456p0.m59194a(this) + '[' + this.f53312a + ']';
    }

    public /* synthetic */ C18192b0(Throwable th2, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(th2, (i11 & 2) != 0 ? false : z11);
    }
}
