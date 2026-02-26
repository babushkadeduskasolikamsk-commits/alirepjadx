package com.google.firebase.sessions.settings;

import androidx.datastore.core.InterfaceC1757f;
import androidx.datastore.preferences.core.AbstractC1794c;
import androidx.datastore.preferences.core.AbstractC1796e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18384i;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes5.dex */
public final class SettingsCache {

    /* renamed from: c */
    public static final C12325a f37063c = new C12325a(null);

    /* renamed from: d */
    public static final AbstractC1794c.a f37064d = AbstractC1796e.m8112a("firebase_sessions_enabled");

    /* renamed from: e */
    public static final AbstractC1794c.a f37065e = AbstractC1796e.m8114c("firebase_sessions_sampling_rate");

    /* renamed from: f */
    public static final AbstractC1794c.a f37066f = AbstractC1796e.m8116e("firebase_sessions_restart_timeout");

    /* renamed from: g */
    public static final AbstractC1794c.a f37067g = AbstractC1796e.m8116e("firebase_sessions_cache_duration");

    /* renamed from: h */
    public static final AbstractC1794c.a f37068h = AbstractC1796e.m8117f("firebase_sessions_cache_updated_time");

    /* renamed from: a */
    public final InterfaceC1757f f37069a;

    /* renamed from: b */
    public C12331f f37070b;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 8, 0})
    @DebugMetadata(m58028c = "com.google.firebase.sessions.settings.SettingsCache$1", m58029f = "SettingsCache.kt", m58030i = {}, m58031l = {52}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.google.firebase.sessions.settings.SettingsCache$1 */
    public static final class C123241 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C123241(Continuation<? super C123241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SettingsCache.this.new C123241(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            SettingsCache settingsCache;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                SettingsCache settingsCache2 = SettingsCache.this;
                InterfaceC18294d data = settingsCache2.f37069a.getData();
                this.L$0 = settingsCache2;
                this.label = 1;
                Object objM58777A = AbstractC18300f.m58777A(data, this);
                if (objM58777A == coroutine_suspended) {
                    return coroutine_suspended;
                }
                settingsCache = settingsCache2;
                obj = objM58777A;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                settingsCache = (SettingsCache) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            settingsCache.m44521m(((AbstractC1794c) obj).m8108d());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
            return ((C123241) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: com.google.firebase.sessions.settings.SettingsCache$a */
    public static final class C12325a {
        public /* synthetic */ C12325a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C12325a() {
        }
    }

    public SettingsCache(InterfaceC1757f dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.f37069a = dataStore;
        AbstractC18384i.m58950b(null, new C123241(null), 1, null);
    }

    /* renamed from: d */
    public final boolean m44512d() {
        C12331f c12331f = this.f37070b;
        C12331f c12331f2 = null;
        if (c12331f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            c12331f = null;
        }
        Long lM44534b = c12331f.m44534b();
        C12331f c12331f3 = this.f37070b;
        if (c12331f3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
        } else {
            c12331f2 = c12331f3;
        }
        Integer numM44533a = c12331f2.m44533a();
        return lM44534b == null || numM44533a == null || (System.currentTimeMillis() - lM44534b.longValue()) / ((long) 1000) >= ((long) numM44533a.intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m44513e(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.google.firebase.sessions.settings.SettingsCache$removeConfigs$1
            if (r0 == 0) goto L13
            r0 = r6
            com.google.firebase.sessions.settings.SettingsCache$removeConfigs$1 r0 = (com.google.firebase.sessions.settings.SettingsCache$removeConfigs$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.settings.SettingsCache$removeConfigs$1 r0 = new com.google.firebase.sessions.settings.SettingsCache$removeConfigs$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.io.IOException -> L29
            goto L4a
        L29:
            r6 = move-exception
            goto L47
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.datastore.core.f r6 = r5.f37069a     // Catch: java.io.IOException -> L29
            com.google.firebase.sessions.settings.SettingsCache$removeConfigs$2 r2 = new com.google.firebase.sessions.settings.SettingsCache$removeConfigs$2     // Catch: java.io.IOException -> L29
            r4 = 0
            r2.<init>(r5, r4)     // Catch: java.io.IOException -> L29
            r0.label = r3     // Catch: java.io.IOException -> L29
            java.lang.Object r6 = androidx.datastore.preferences.core.PreferencesKt.m8102a(r6, r2, r0)     // Catch: java.io.IOException -> L29
            if (r6 != r1) goto L4a
            return r1
        L47:
            r6.toString()
        L4a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.SettingsCache.m44513e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final Integer m44514f() {
        C12331f c12331f = this.f37070b;
        if (c12331f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            c12331f = null;
        }
        return c12331f.m44536d();
    }

    /* renamed from: g */
    public final Double m44515g() {
        C12331f c12331f = this.f37070b;
        if (c12331f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            c12331f = null;
        }
        return c12331f.m44537e();
    }

    /* renamed from: h */
    public final Boolean m44516h() {
        C12331f c12331f = this.f37070b;
        if (c12331f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            c12331f = null;
        }
        return c12331f.m44535c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m44517i(androidx.datastore.preferences.core.AbstractC1794c.a r6, java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$1
            if (r0 == 0) goto L13
            r0 = r8
            com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$1 r0 = (com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$1 r0 = new com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.io.IOException -> L29
            goto L4a
        L29:
            r6 = move-exception
            goto L47
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.datastore.core.f r8 = r5.f37069a     // Catch: java.io.IOException -> L29
            com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2 r2 = new com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2     // Catch: java.io.IOException -> L29
            r4 = 0
            r2.<init>(r7, r6, r5, r4)     // Catch: java.io.IOException -> L29
            r0.label = r3     // Catch: java.io.IOException -> L29
            java.lang.Object r6 = androidx.datastore.preferences.core.PreferencesKt.m8102a(r8, r2, r0)     // Catch: java.io.IOException -> L29
            if (r6 != r1) goto L4a
            return r1
        L47:
            r6.toString()
        L4a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.SettingsCache.m44517i(androidx.datastore.preferences.core.c$a, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: j */
    public final Object m44518j(Double d11, Continuation continuation) {
        Object objM44517i = m44517i(f37065e, d11, continuation);
        return objM44517i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM44517i : Unit.INSTANCE;
    }

    /* renamed from: k */
    public final Object m44519k(Integer num, Continuation continuation) {
        Object objM44517i = m44517i(f37067g, num, continuation);
        return objM44517i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM44517i : Unit.INSTANCE;
    }

    /* renamed from: l */
    public final Object m44520l(Long l11, Continuation continuation) {
        Object objM44517i = m44517i(f37068h, l11, continuation);
        return objM44517i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM44517i : Unit.INSTANCE;
    }

    /* renamed from: m */
    public final void m44521m(AbstractC1794c abstractC1794c) {
        this.f37070b = new C12331f((Boolean) abstractC1794c.mo8091b(f37064d), (Double) abstractC1794c.mo8091b(f37065e), (Integer) abstractC1794c.mo8091b(f37066f), (Integer) abstractC1794c.mo8091b(f37067g), (Long) abstractC1794c.mo8091b(f37068h));
    }

    /* renamed from: n */
    public final Object m44522n(Integer num, Continuation continuation) {
        Object objM44517i = m44517i(f37066f, num, continuation);
        return objM44517i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM44517i : Unit.INSTANCE;
    }

    /* renamed from: o */
    public final Object m44523o(Boolean bool, Continuation continuation) {
        Object objM44517i = m44517i(f37064d, bool, continuation);
        return objM44517i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM44517i : Unit.INSTANCE;
    }
}
