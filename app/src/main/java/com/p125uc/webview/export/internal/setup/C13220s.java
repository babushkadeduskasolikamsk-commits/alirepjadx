package com.p125uc.webview.export.internal.setup;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;

/* renamed from: com.uc.webview.export.internal.setup.s */
/* loaded from: classes5.dex */
final class C13220s extends HashMap<String, String> {

    /* renamed from: a */
    final /* synthetic */ boolean f39357a;

    /* renamed from: b */
    final /* synthetic */ C13216o f39358b;

    public C13220s(C13216o c13216o, boolean z11) {
        this.f39358b = c13216o;
        this.f39357a = z11;
        put("vmsize_saving_enable", z11 ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
    }
}
