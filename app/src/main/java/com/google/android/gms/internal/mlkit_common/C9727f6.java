package com.google.android.gms.internal.mlkit_common;

import android.support.v4.media.AbstractC0272a;
import com.taobao.accs.common.Constants;
import e40.C14146c;
import e40.InterfaceC14147d;

/* renamed from: com.google.android.gms.internal.mlkit_common.f6 */
/* loaded from: classes5.dex */
public final class C9727f6 implements InterfaceC14147d {

    /* renamed from: a */
    public static final C9727f6 f29704a = new C9727f6();

    /* renamed from: b */
    public static final C14146c f29705b;

    /* renamed from: c */
    public static final C14146c f29706c;

    /* renamed from: d */
    public static final C14146c f29707d;

    static {
        C14146c.b bVarM50072a = C14146c.m50072a("languageOption");
        C9950v c9950v = new C9950v();
        c9950v.m36409a(3);
        f29705b = bVarM50072a.m50077b(c9950v.m36410b()).m50076a();
        C14146c.b bVarM50072a2 = C14146c.m50072a("isUsingLegacyApi");
        C9950v c9950v2 = new C9950v();
        c9950v2.m36409a(4);
        f29706c = bVarM50072a2.m50077b(c9950v2.m36410b()).m50076a();
        C14146c.b bVarM50072a3 = C14146c.m50072a(Constants.KEY_SDK_VERSION);
        C9950v c9950v3 = new C9950v();
        c9950v3.m36409a(5);
        f29707d = bVarM50072a3.m50077b(c9950v3.m36410b()).m50076a();
    }

    @Override // e40.InterfaceC14145b
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        AbstractC0272a.m854a(obj);
        throw null;
    }
}
