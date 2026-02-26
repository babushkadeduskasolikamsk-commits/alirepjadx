package com.aliexpress.aer.login.p077ui;

import android.content.Context;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.login.data.repositories.GetTranslationsRepositoryImpl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TranslationProvider {

    /* renamed from: d */
    public static final C5791a f19863d = new C5791a(null);

    /* renamed from: e */
    public static TranslationProvider f19864e;

    /* renamed from: a */
    public boolean f19865a;

    /* renamed from: b */
    public final Map f19866b;

    /* renamed from: c */
    public final GetTranslationsRepositoryImpl f19867c;

    /* renamed from: com.aliexpress.aer.login.ui.TranslationProvider$a */
    public static final class C5791a {
        public /* synthetic */ C5791a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final TranslationProvider m23380a() {
            TranslationProvider translationProvider = TranslationProvider.f19864e;
            if (translationProvider != null) {
                return translationProvider;
            }
            TranslationProvider translationProvider2 = new TranslationProvider(null);
            TranslationProvider.f19864e = translationProvider2;
            return translationProvider2;
        }

        /* renamed from: b */
        public final Object m23381b(List list, Continuation continuation) {
            return m23380a().m23379i(list, continuation);
        }

        /* renamed from: c */
        public final void m23382c() {
            m23380a().f19866b.clear();
        }

        public C5791a() {
        }
    }

    public /* synthetic */ TranslationProvider(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: e */
    public final void m23375e(Map map) {
        this.f19866b.putAll(map);
    }

    /* renamed from: f */
    public final List m23376f(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!this.f19866b.containsKey((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public final String m23377g(Context context, String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        if (!this.f19865a) {
            String str = (String) this.f19866b.get(token);
            return str == null ? "" : str;
        }
        Integer numM23426a = C5824l.f19905a.m23426a(token);
        if (numM23426a == null) {
            return "";
        }
        String string = context.getString(numM23426a.intValue());
        Intrinsics.checkNotNull(string);
        return string;
    }

    /* renamed from: h */
    public final String m23378h(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        String str = (String) this.f19866b.get(token);
        return str == null ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23379i(java.util.List r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.p077ui.TranslationProvider$loadTranslations$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.ui.TranslationProvider$loadTranslations$1 r0 = (com.aliexpress.aer.login.p077ui.TranslationProvider$loadTranslations$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.TranslationProvider$loadTranslations$1 r0 = new com.aliexpress.aer.login.ui.TranslationProvider$loadTranslations$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.List r6 = r4.m23376f(r5)
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L6c
            com.aliexpress.aer.login.data.repositories.GetTranslationsRepositoryImpl r6 = r4.f19867c
            r0.label = r3
            java.lang.Object r6 = r6.m22840a(r5, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            com.aliexpress.aer.login.data.repositories.q r6 = (com.aliexpress.aer.login.data.repositories.AbstractC5701q) r6
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.AbstractC5701q.a.C23601a
            if (r5 != 0) goto L6a
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.AbstractC5701q.a.b
            if (r5 == 0) goto L56
            goto L6a
        L56:
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.AbstractC5701q.b
            if (r5 == 0) goto L64
            com.aliexpress.aer.login.data.repositories.q$b r6 = (com.aliexpress.aer.login.data.repositories.AbstractC5701q.b) r6
            java.util.Map r5 = r6.m22992a()
            r4.m23375e(r5)
            return r4
        L64:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L6a:
            r5 = 0
            return r5
        L6c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.TranslationProvider.m23379i(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public TranslationProvider() {
        this.f19866b = new LinkedHashMap();
        this.f19867c = new GetTranslationsRepositoryImpl(C4603d.f16735t.m19293p());
    }
}
