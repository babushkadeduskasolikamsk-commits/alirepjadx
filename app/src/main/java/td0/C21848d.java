package td0;

import android.util.Log;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: td0.d */
/* loaded from: classes3.dex */
public final class C21848d implements InterfaceC21846b {

    /* renamed from: a */
    public static final a f64902a = new a(null);

    /* renamed from: td0.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // td0.InterfaceC21846b
    /* renamed from: a */
    public void mo69819a(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Log.e("AffiliateReporter", exception.getMessage(), exception);
    }
}
