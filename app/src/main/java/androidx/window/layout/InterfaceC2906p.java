package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* renamed from: androidx.window.layout.p */
/* loaded from: classes3.dex */
public interface InterfaceC2906p {

    /* renamed from: a */
    public static final a f10531a = a.f10532a;

    /* renamed from: androidx.window.layout.p$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f10532a = new a();

        /* renamed from: b */
        public static final String f10533b = Reflection.getOrCreateKotlinClass(InterfaceC2906p.class).getSimpleName();

        /* renamed from: c */
        public static InterfaceC2907q f10534c = C2896f.f10493a;

        /* renamed from: a */
        public final InterfaceC2906p m13686a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return f10534c.mo13651a(new WindowInfoTrackerImpl(C2914x.f10538a, m13687b(context)));
        }

        /* renamed from: b */
        public final InterfaceC2904n m13687b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C2898h c2898h = null;
            try {
                WindowLayoutComponent windowLayoutComponentM13604m = SafeWindowLayoutComponentProvider.f10462a.m13604m();
                if (windowLayoutComponentM13604m != null) {
                    c2898h = new C2898h(windowLayoutComponentM13604m);
                }
            } catch (Throwable unused) {
            }
            return c2898h == null ? C2902l.f10519c.m13676a(context) : c2898h;
        }
    }

    /* renamed from: a */
    InterfaceC18294d mo13642a(Activity activity);
}
