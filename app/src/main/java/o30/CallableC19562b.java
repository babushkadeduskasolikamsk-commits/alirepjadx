package o30;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: o30.b */
/* loaded from: classes5.dex */
public final class CallableC19562b implements Callable {

    /* renamed from: a */
    public final /* synthetic */ FirebaseAnalytics f57464a;

    public CallableC19562b(FirebaseAnalytics firebaseAnalytics) {
        Objects.requireNonNull(firebaseAnalytics);
        this.f57464a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return this.f57464a.m42951c().m35490f();
    }
}
