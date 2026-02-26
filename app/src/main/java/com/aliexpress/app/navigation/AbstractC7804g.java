package com.aliexpress.app.navigation;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.aer.core.utils.AbstractC5289a;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import sg.InterfaceC21538e;

/* renamed from: com.aliexpress.app.navigation.g */
/* loaded from: classes4.dex */
public abstract class AbstractC7804g {
    /* renamed from: a */
    public static final boolean m29388a(InterfaceC21538e interfaceC21538e, Intent intent) {
        Intrinsics.checkNotNullParameter(interfaceC21538e, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Uri data = intent.getData();
        if (data == null) {
            String stringExtra = intent.getStringExtra("url");
            data = stringExtra != null ? Uri.parse(stringExtra) : null;
            if (data == null) {
                return false;
            }
        }
        Bundle extras = intent.getExtras();
        Map mapM21514a = extras != null ? AbstractC5289a.m21514a(extras) : null;
        if (mapM21514a == null) {
            mapM21514a = MapsKt.emptyMap();
        }
        return interfaceC21538e.mo69135a(data, MapsKt.plus(mapM21514a, TuplesKt.m57998to("navigationFromIntent", Boolean.TRUE)), null);
    }
}
