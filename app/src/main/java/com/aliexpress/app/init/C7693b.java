package com.aliexpress.app.init;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.aliexpress.service.nav.Nav;
import java.util.Locale;
import p563rq.AbstractC20856a;
import p625tp.AbstractC21913a;

/* renamed from: com.aliexpress.app.init.b */
/* loaded from: classes.dex */
public class C7693b implements Nav.InterfaceC8166c {
    @Override // com.aliexpress.service.nav.Nav.InterfaceC8166c
    /* renamed from: a */
    public void mo29148a(Context context, String str) {
        try {
            Uri uri = !TextUtils.isEmpty(str) ? Uri.parse(str) : null;
            if (uri != null) {
                String queryParameter = uri.getQueryParameter(AbstractC21913a.f65247g);
                if (!TextUtils.isEmpty(queryParameter) && queryParameter.toLowerCase(Locale.ENGLISH).equalsIgnoreCase("present") && (context instanceof Activity)) {
                    ((Activity) context).overridePendingTransition(AbstractC20856a.f61723j, AbstractC20856a.f61724k);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
