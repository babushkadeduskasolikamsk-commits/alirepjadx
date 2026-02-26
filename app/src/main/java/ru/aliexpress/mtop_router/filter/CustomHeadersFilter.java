package ru.aliexpress.mtop_router.filter;

import ab0.C0172a;
import bb0.InterfaceC3343b;
import com.aliexpress.aer.core.network.shared.headers.C5197c;
import com.aliexpress.aer.core.network.shared.headers.InterfaceC5195a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.InterfaceC18448n0;

/* loaded from: classes6.dex */
public final class CustomHeadersFilter implements InterfaceC3343b {

    /* renamed from: a */
    public static final CustomHeadersFilter f62352a = new CustomHeadersFilter();

    /* renamed from: b */
    public static final InterfaceC18448n0 f62353b = AbstractC18452o0.m59180a(AbstractC18450n2.m59144b(null, 1, null));

    /* renamed from: c */
    public static final InterfaceC5195a f62354c = C5197c.f18042a.m21174d();

    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m74317constructorimpl(AbstractC18431j.m59116d(f62353b, null, null, new CustomHeadersFilter$doBefore$1$1(context, null), 3, null));
            return "CONTINUE";
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
            return "CONTINUE";
        }
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "CustomHeadersFilter";
    }
}
