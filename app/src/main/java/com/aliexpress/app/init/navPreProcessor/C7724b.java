package com.aliexpress.app.init.navPreProcessor;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.app.init.navPreProcessor.b */
/* loaded from: classes.dex */
public final class C7724b extends AbstractC7723a {

    /* renamed from: a */
    public final String f23799a = "https://m.aliexpress.com/aer/search/imageResult.html";

    /* renamed from: b */
    public final String[] f23800b = {"m.aliexpress.com", "m.aliexpress.ru"};

    /* renamed from: c */
    public final String f23801c = "aer/search/imageResult.html";

    @Override // com.aliexpress.service.nav.Nav.InterfaceC8169f
    /* renamed from: a */
    public boolean mo29152a(Context context, Intent intent) {
        if (intent == null) {
            return true;
        }
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        if (m29185b(dataString)) {
            List<String> queryParameters = Uri.parse(dataString).getQueryParameters("imageurl");
            Intrinsics.checkNotNullExpressionValue(queryParameters, "getQueryParameters(...)");
            String str = (String) CollectionsKt.firstOrNull((List) queryParameters);
            if (str == null) {
                return false;
            }
            intent.putExtra("imageurl", str);
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m29185b(String str) {
        boolean z11;
        Uri uri = Uri.parse(str);
        String[] strArr = this.f23800b;
        int length = strArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                z11 = false;
                break;
            }
            if (Intrinsics.areEqual(strArr[i11], uri.getHost())) {
                z11 = true;
                break;
            }
            i11++;
        }
        String str2 = this.f23801c;
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        return z11 && Intrinsics.areEqual(str2, CollectionsKt.joinToString$default(pathSegments, "/", null, null, 0, null, null, 62, null));
    }
}
