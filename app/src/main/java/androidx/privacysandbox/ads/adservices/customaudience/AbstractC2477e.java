package androidx.privacysandbox.ads.adservices.customaudience;

import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.LeaveCustomAudienceRequest;
import androidx.core.os.AbstractC1596n;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;
import p696w3.C22629a;

/* renamed from: androidx.privacysandbox.ads.adservices.customaudience.e */
/* loaded from: classes3.dex */
public abstract class AbstractC2477e extends AbstractC2473a {

    /* renamed from: b */
    public final CustomAudienceManager f8931b;

    /* renamed from: androidx.privacysandbox.ads.adservices.customaudience.e$a */
    public static final class a {

        /* renamed from: a */
        public static final C23506a f8932a = new C23506a(null);

        /* renamed from: androidx.privacysandbox.ads.adservices.customaudience.e$a$a, reason: collision with other inner class name */
        public static final class C23506a {
            public /* synthetic */ C23506a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final Object m11513a(CustomAudienceManager customAudienceManager, AbstractC2478f abstractC2478f, Continuation continuation) {
                new C18451o(IntrinsicsKt.intercepted(continuation), 1).m59156I();
                throw null;
            }

            public C23506a() {
            }
        }
    }

    public AbstractC2477e(CustomAudienceManager customAudienceManager) {
        Intrinsics.checkNotNullParameter(customAudienceManager, "customAudienceManager");
        this.f8931b = customAudienceManager;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m11507h(AbstractC2477e abstractC2477e, AbstractC2478f abstractC2478f, Continuation continuation) {
        C22629a c22629a = C22629a.f67263a;
        if (c22629a.m72051a() < 10 && c22629a.m72052b() < 10) {
            throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
        }
        Object objM11513a = a.f8932a.m11513a(abstractC2477e.f8931b, abstractC2478f, continuation);
        return objM11513a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11513a : Unit.INSTANCE;
    }

    /* renamed from: j */
    public static /* synthetic */ Object m11508j(AbstractC2477e abstractC2477e, AbstractC2479g abstractC2479g, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        abstractC2477e.m11512i().joinCustomAudience(abstractC2477e.m11510f(abstractC2479g), new ExecutorC2452e(), AbstractC1596n.m7097a(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
    }

    /* renamed from: k */
    public static /* synthetic */ Object m11509k(AbstractC2477e abstractC2477e, AbstractC2480h abstractC2480h, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        abstractC2477e.m11512i().leaveCustomAudience(abstractC2477e.m11511g(abstractC2480h), new ExecutorC2452e(), AbstractC1596n.m7097a(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
    }

    @Override // androidx.privacysandbox.ads.adservices.customaudience.AbstractC2473a
    /* renamed from: a */
    public Object mo11500a(AbstractC2478f abstractC2478f, Continuation continuation) {
        return m11507h(this, abstractC2478f, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.customaudience.AbstractC2473a
    /* renamed from: b */
    public Object mo11501b(AbstractC2479g abstractC2479g, Continuation continuation) {
        return m11508j(this, abstractC2479g, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.customaudience.AbstractC2473a
    /* renamed from: c */
    public Object mo11502c(AbstractC2480h abstractC2480h, Continuation continuation) {
        return m11509k(this, abstractC2480h, continuation);
    }

    /* renamed from: f */
    public final JoinCustomAudienceRequest m11510f(AbstractC2479g abstractC2479g) {
        AbstractC2476d.m11504a();
        throw null;
    }

    /* renamed from: g */
    public final LeaveCustomAudienceRequest m11511g(AbstractC2480h abstractC2480h) {
        AbstractC2475c.m11503a();
        throw null;
    }

    /* renamed from: i */
    public final CustomAudienceManager m11512i() {
        return this.f8931b;
    }
}
