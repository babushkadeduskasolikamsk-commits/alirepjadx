package df0;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.browser.customtabs.CustomTabsIntent;
import ef0.AbstractC14232b;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import ru.mail.auth.sdk.C21025c;

/* renamed from: df0.c */
/* loaded from: classes6.dex */
public class C14027c {

    /* renamed from: a */
    public static final String f41554a = ConstantDeviceInfo.APP_PLATFORM + ".support.customtabs.extra.TITLE_VISIBILITY";

    /* renamed from: b */
    public static final List f41555b = Arrays.asList(C14034j.f41569f, C14034j.f41568e, C14034j.f41570g, C14034j.f41571h, C14034j.f41572i, C14034j.f41574k);

    /* renamed from: a */
    public final C14025a m49623a(Context context) {
        try {
            List<C14025a> listM49625a = AbstractC14028d.m49625a(context);
            for (C14025a c14025a : listM49625a) {
                Iterator it = f41555b.iterator();
                while (it.hasNext()) {
                    if (((C14034j) it.next()).m49633a(c14025a)) {
                        return c14025a;
                    }
                }
            }
            if (listM49625a.isEmpty()) {
                return null;
            }
            return (C14025a) listM49625a.get(0);
        } catch (Exception e11) {
            Log.e("BrowserSelector", "Exception in select browser", e11);
            return null;
        }
    }

    /* renamed from: b */
    public void m49624b(C21025c c21025c, Context context) {
        Intent intent;
        C14025a c14025aM49623a = m49623a(context);
        if (c14025aM49623a == null) {
            throw new ActivityNotFoundException("no suitable browser found");
        }
        if (c14025aM49623a.f41553d.booleanValue()) {
            CustomTabsIntent.C0686a c0686a = new CustomTabsIntent.C0686a();
            c0686a.m2514e(context.getResources().getColor(AbstractC14232b.f42045a));
            intent = c0686a.m2510a().f2531a;
            intent.putExtra(f41554a, 0);
        } else {
            intent = new Intent("android.intent.action.VIEW");
        }
        intent.setPackage(c14025aM49623a.f41550a);
        intent.setData(c21025c.m67369i());
        context.startActivity(intent);
    }
}
