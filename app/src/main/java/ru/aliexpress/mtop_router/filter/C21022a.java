package ru.aliexpress.mtop_router.filter;

import ab0.C0172a;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import bb0.InterfaceC3343b;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import java.lang.reflect.Field;
import java.net.URI;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import yb0.C23175a;
import ye0.AbstractC23204c;

/* renamed from: ru.aliexpress.mtop_router.filter.a */
/* loaded from: classes6.dex */
public final class C21022a implements InterfaceC3343b {

    /* renamed from: a */
    public static final C21022a f62355a = new C21022a();

    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a context) {
        StringBuilder sb2;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            String strM17016x = GdmNetConfig.m16987v().m17016x();
            if (strM17016x != null) {
                C23175a c23175a = context.f439k;
                Field fieldM73534a = AbstractC23204c.m73534a(c23175a.getClass(), "url", true);
                String str = c23175a.f68789a;
                String str2 = "tb_eagleeyex_scm_project=" + strM17016x;
                if (URI.create(str).getQuery() == null) {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(WVUtils.URL_DATA_CHAR);
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append("&");
                }
                sb2.append(str2);
                fieldM73534a.set(c23175a, sb2.toString());
            }
            Result.m74317constructorimpl(Unit.INSTANCE);
            return "CONTINUE";
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
            return "CONTINUE";
        }
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "QueryFilter";
    }
}
