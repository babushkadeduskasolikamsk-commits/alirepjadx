package t20;

import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.splitinstall.internal.AbstractC11183i0;
import com.google.android.play.core.splitinstall.internal.AbstractC11189l0;
import com.google.android.play.core.splitinstall.internal.C11166a1;
import com.google.android.play.core.splitinstall.internal.C11170c;

/* renamed from: t20.r */
/* loaded from: classes5.dex */
public final class C21712r {

    /* renamed from: c */
    public static final C11166a1 f64112c = new C11166a1("SplitInstallService");

    /* renamed from: d */
    public static final Intent f64113d = new Intent("com.google.android.play.core.splitinstall.BIND_SPLIT_INSTALL_SERVICE").setPackage("com.android.vending");

    /* renamed from: a */
    public final String f64114a;

    /* renamed from: b */
    public C11170c f64115b;

    public C21712r(Context context, String str) {
        this.f64114a = str;
        if (AbstractC11189l0.m40488a(context)) {
            this.f64115b = new C11170c(AbstractC11183i0.m40484a(context), f64112c, "SplitInstallService", f64113d, C21708p.f64103a, null);
        }
    }
}
