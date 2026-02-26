package p470or;

import android.os.Bundle;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: or.b */
/* loaded from: classes4.dex */
public abstract class AbstractC19846b {
    /* renamed from: a */
    public static final boolean m64086a(Nav nav, AbstractC19845a screen) {
        Intrinsics.checkNotNullParameter(nav, "<this>");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Nav navM30756J = nav.m30756J(603979776);
        Bundle bundle = new Bundle();
        screen.m64073b(bundle);
        return navM30756J.m30755I(bundle).m30750D("alitab://");
    }
}
