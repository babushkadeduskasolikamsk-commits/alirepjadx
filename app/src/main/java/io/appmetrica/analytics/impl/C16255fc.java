package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.BillingType;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import java.lang.reflect.Field;
import java.util.concurrent.Executor;
import kotlin.text.StringsKt;
import p315j$.util.Objects;

/* renamed from: io.appmetrica.analytics.impl.fc */
/* loaded from: classes6.dex */
public final class C16255fc extends C16473o5 {

    /* renamed from: m */
    public final C15504Aj f47671m;

    public C16255fc(@NonNull Context context, @NonNull C16173c5 c16173c5, @NonNull C15614F4 c15614f4, @NonNull AbstractC16298h5 abstractC16298h5, @NonNull C16539ql c16539ql, @NonNull InterfaceC15726Jg interfaceC15726Jg, @NonNull ICommonExecutor iCommonExecutor, int i11, @NonNull C15504Aj c15504Aj, @NonNull C16554rb c16554rb) {
        super(context, c16173c5, c15614f4, abstractC16298h5, c16539ql, interfaceC15726Jg, iCommonExecutor, i11, c16554rb);
        this.f47671m = c15504Aj;
    }

    @NonNull
    /* renamed from: a */
    public final C16546r3 m54811a(@NonNull C16230ec c16230ec) {
        String str;
        Field field;
        Context context = this.f48263c;
        IHandlerExecutor iHandlerExecutorM53641a = this.f47671m.m53641a();
        Executor executorM53646f = this.f47671m.m53646f();
        try {
            Class<?> clsFindClass = ReflectionUtils.findClass("com.android.billingclient.BuildConfig");
            str = (String) ((clsFindClass == null || (field = clsFindClass.getField("VERSION_NAME")) == null) ? null : field.get(null));
        } catch (Throwable unused) {
            str = null;
        }
        BillingType billingType = (str == null || StringsKt.isBlank(str) || StringsKt.startsWith$default(str, "2.", false, 2, (Object) null) || StringsKt.startsWith$default(str, "3.", false, 2, (Object) null) || StringsKt.startsWith$default(str, "4.", false, 2, (Object) null)) ? BillingType.NONE : (!StringsKt.startsWith$default(str, "5.", false, 2, (Object) null) && StringsKt.startsWith$default(str, "6.", false, 2, (Object) null)) ? BillingType.LIBRARY_V6 : BillingType.LIBRARY_V6;
        return new C16546r3(context, iHandlerExecutorM53641a, executorM53646f, billingType, new C16446n3(C16165bm.m54643a(C16720y2.class).m54679a(this.f48263c)), new C16421m3(c16230ec, C16278ga.m54855h().m54876u().m53645e()));
    }

    @NonNull
    /* renamed from: b */
    public final C15845Of m54812b(@NonNull C16230ec c16230ec) {
        C15673Hd c15673Hd = new C15673Hd(c16230ec);
        Objects.requireNonNull(c16230ec);
        return new C15845Of(c15673Hd, new C16205dc(c16230ec), c16230ec);
    }
}
