package com.aliexpress.service.nav;

import android.content.Context;
import android.content.Intent;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import java.net.URISyntaxException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import s30.C21415i;

/* renamed from: com.aliexpress.service.nav.a */
/* loaded from: classes4.dex */
public abstract class AbstractC8172a {
    /* renamed from: a */
    public static final Intent m30778a(String str, Context context) throws URISyntaxException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent uri = Intent.parseUri(str, 0);
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        if (Intrinsics.areEqual(StringsKt.removeSuffix(packageName, (CharSequence) ".debug"), uri.getPackage())) {
            uri.setPackage(context.getPackageName());
        }
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new IntentSchemeException("Processing url " + str), null, 2, null);
        Intrinsics.checkNotNullExpressionValue(uri, "also(...)");
        return uri;
    }
}
