package com.p125uc.webview.export.utility;

import java.util.Formatter;
import java.util.Locale;

/* renamed from: com.uc.webview.export.utility.a */
/* loaded from: classes5.dex */
final class C13273a extends ThreadLocal<Formatter> {

    /* renamed from: a */
    StringBuilder f39586a = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.ThreadLocal
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized Formatter initialValue() {
        return new Formatter(this.f39586a, Locale.getDefault());
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Formatter get() {
        Formatter formatter = (Formatter) super.get();
        this.f39586a.setLength(0);
        return formatter;
    }
}
