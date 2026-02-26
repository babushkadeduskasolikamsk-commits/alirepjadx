package ru.mail.libverify.api;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import ru.mail.libverify.InternalApi;

@InternalApi
/* renamed from: ru.mail.libverify.api.b */
/* loaded from: classes6.dex */
public class C21049b {
    /* renamed from: a */
    public static boolean m67442a(Context context) throws Exception {
        return !((AccessibilityManager) context.getSystemService("accessibility")).getEnabledAccessibilityServiceList(-1).isEmpty();
    }
}
