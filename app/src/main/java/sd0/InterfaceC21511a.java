package sd0;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import pd0.AbstractC20153b;

/* renamed from: sd0.a */
/* loaded from: classes6.dex */
public interface InterfaceC21511a {

    /* renamed from: a */
    public static final c f63769a = c.f63770a;

    /* renamed from: sd0.a$a */
    public static final class a implements InterfaceC21511a {
        @Override // sd0.InterfaceC21511a
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            AbstractC20153b.m64596d(activity, bundle);
        }

        @Override // sd0.InterfaceC21511a
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            AbstractC20153b.m64597e(activity, bundle);
        }
    }

    /* renamed from: sd0.a$b */
    public static final class b implements InterfaceC21511a {
        @Override // sd0.InterfaceC21511a
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // sd0.InterfaceC21511a
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }
    }

    /* renamed from: sd0.a$c */
    public static final class c {

        /* renamed from: a */
        public static final /* synthetic */ c f63770a = new c();

        /* renamed from: a */
        public final InterfaceC21511a m69040a() {
            return Build.VERSION.SDK_INT >= 29 ? new b() : new a();
        }
    }

    void onActivityPostCreated(Activity activity, Bundle bundle);

    void onActivityPreCreated(Activity activity, Bundle bundle);
}
