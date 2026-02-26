package fd0;

import android.os.Bundle;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fd0.c */
/* loaded from: classes6.dex */
public abstract class AbstractC14471c {
    /* renamed from: a */
    public static final boolean m50947a(Nav nav, AbstractC14470b screen) {
        Intrinsics.checkNotNullParameter(nav, "<this>");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Nav navM30756J = nav.m30756J(603979776);
        Bundle bundle = new Bundle();
        screen.m50942b(bundle);
        return navM30756J.m30755I(bundle).m30750D("alipromotions://");
    }
}
