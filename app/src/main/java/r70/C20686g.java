package r70;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: r70.g */
/* loaded from: classes4.dex */
public final class C20686g {

    /* renamed from: a */
    public static final C20686g f60888a = new C20686g();

    /* renamed from: d */
    public static final Unit m66178d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "$tag");
        Intrinsics.checkNotNullParameter(msg, "$msg");
        return Unit.INSTANCE;
    }

    /* renamed from: f */
    public static final Unit m66179f(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "$tag");
        Intrinsics.checkNotNullParameter(msg, "$msg");
        Log.e(tag, msg);
        return Unit.INSTANCE;
    }

    /* renamed from: c */
    public final void m66180c(final String tag, final String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        AbstractC20683d.m66175a(new Function0() { // from class: r70.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C20686g.m66178d(tag, msg);
            }
        });
    }

    /* renamed from: e */
    public final void m66181e(final String tag, final String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        AbstractC20683d.m66175a(new Function0() { // from class: r70.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C20686g.m66179f(tag, msg);
            }
        });
    }
}
