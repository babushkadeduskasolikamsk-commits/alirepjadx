package p239g4;

import android.os.Build;
import android.view.ViewGroup;

/* renamed from: g4.o */
/* loaded from: classes3.dex */
public abstract class AbstractC14731o {

    /* renamed from: a */
    public static boolean f43600a = true;

    /* renamed from: a */
    public static InterfaceC14730n m51847a(ViewGroup viewGroup) {
        return new C14729m(viewGroup);
    }

    /* renamed from: b */
    public static void m51848b(ViewGroup viewGroup, boolean z11) {
        if (f43600a) {
            try {
                viewGroup.suppressLayout(z11);
            } catch (NoSuchMethodError unused) {
                f43600a = false;
            }
        }
    }

    /* renamed from: c */
    public static void m51849c(ViewGroup viewGroup, boolean z11) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z11);
        } else {
            m51848b(viewGroup, z11);
        }
    }
}
