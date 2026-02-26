package com.aliexpress.aer.core.mixer.experimental.view.functions;

import ag.AbstractC0216h;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import fusion.biz.common.InterfaceC14551a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p818zj.C23423c;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.i */
/* loaded from: classes.dex */
public final class C5034i implements InterfaceC14551a {

    /* renamed from: a */
    public final Context f17765a;

    public C5034i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17765a = context;
    }

    @Override // fusion.biz.common.InterfaceC14551a
    /* renamed from: a */
    public void mo20866a(String text, String toastText) {
        ClipData.Item itemAt;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        Object systemService = this.f17765a.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        clipboardManager.setPrimaryClip(ClipData.newPlainText("text", text));
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        CharSequence text2 = (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null) ? null : itemAt.getText();
        C23423c c23423c = C23423c.f69808a;
        Context context = this.f17765a;
        if (StringsKt.isBlank(toastText)) {
            toastText = this.f17765a.getString(AbstractC0216h.f524a, text2);
            Intrinsics.checkNotNullExpressionValue(toastText, "getString(...)");
        }
        C23423c.m74136k(c23423c, context, toastText, 0, false, 12, null);
    }
}
