package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.AbstractC18430z;

/* renamed from: kotlinx.coroutines.sync.j */
/* loaded from: classes3.dex */
public final class C18501j extends AbstractC18430z {

    /* renamed from: e */
    public final /* synthetic */ AtomicReferenceArray f53772e;

    public C18501j(long j11, C18501j c18501j, int i11) {
        super(j11, c18501j, i11);
        this.f53772e = new AtomicReferenceArray(SemaphoreKt.f53755f);
    }

    @Override // kotlinx.coroutines.internal.AbstractC18430z
    /* renamed from: r */
    public int mo58567r() {
        return SemaphoreKt.f53755f;
    }

    @Override // kotlinx.coroutines.internal.AbstractC18430z
    /* renamed from: s */
    public void mo58568s(int i11, Throwable th2, CoroutineContext coroutineContext) {
        m59385v().set(i11, SemaphoreKt.f53754e);
        m59111t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f53653c + ", hashCode=" + hashCode() + ']';
    }

    /* renamed from: v */
    public final /* synthetic */ AtomicReferenceArray m59385v() {
        return this.f53772e;
    }
}
