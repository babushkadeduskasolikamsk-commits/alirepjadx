package com.aliexpress.aer.core.security;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import androidx.datastore.core.InterfaceC1757f;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.AbstractC1794c;
import androidx.datastore.preferences.core.AbstractC1796e;
import androidx.datastore.preferences.core.PreferencesKt;
import com.aliexpress.aer.core.security.util.AbstractC5285a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s30.C21415i;

/* loaded from: classes.dex */
public final class Base64SecureCacheRepository implements InterfaceC5281k {

    /* renamed from: d */
    public static final C5266a f18201d = new C5266a(null);

    /* renamed from: e */
    public static final ReadOnlyProperty f18202e = PreferenceDataStoreDelegateKt.m8048b("cache_data_store_base64", null, null, null, 14, null);

    /* renamed from: a */
    public final Context f18203a;

    /* renamed from: b */
    public final InterfaceC5272b f18204b;

    /* renamed from: c */
    public final String f18205c;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/security/Base64SecureCacheRepository$TokenDecryptFailed;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "core-security_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class TokenDecryptFailed extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TokenDecryptFailed(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/security/Base64SecureCacheRepository$TokenDecryptedAsEmptyString;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "<init>", "(Ljava/lang/String;)V", "core-security_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class TokenDecryptedAsEmptyString extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TokenDecryptedAsEmptyString(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/security/Base64SecureCacheRepository$TokenEncryptFailed;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "core-security_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class TokenEncryptFailed extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TokenEncryptFailed(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/security/Base64SecureCacheRepository$TokenEncryptedAsEmptyString;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "<init>", "(Ljava/lang/String;)V", "core-security_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class TokenEncryptedAsEmptyString extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TokenEncryptedAsEmptyString(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: com.aliexpress.aer.core.security.Base64SecureCacheRepository$a */
    public static final class C5266a {

        /* renamed from: a */
        public static final /* synthetic */ KProperty[] f18218a = {Reflection.property2(new PropertyReference2Impl(C5266a.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ C5266a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final InterfaceC1757f m21451b(Context context) {
            return (InterfaceC1757f) Base64SecureCacheRepository.f18202e.getValue(context, f18218a[0]);
        }

        public C5266a() {
        }
    }

    public Base64SecureCacheRepository(Context context, InterfaceC5272b cypherRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cypherRepository, "cypherRepository");
        this.f18203a = context;
        this.f18204b = cypherRepository;
        this.f18205c = "Base64";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21443a(final java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$5
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$5 r0 = (com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$5) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$5 r0 = new com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$5
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.core.security.Base64SecureCacheRepository$a r6 = com.aliexpress.aer.core.security.Base64SecureCacheRepository.f18201d
            android.content.Context r2 = r4.f18203a
            androidx.datastore.core.f r6 = com.aliexpress.aer.core.security.Base64SecureCacheRepository.C5266a.m21450a(r6, r2)
            kotlinx.coroutines.flow.d r6 = r6.getData()
            com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$2 r2 = new com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$2
            r2.<init>()
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.flow.AbstractC18300f.m58779C(r2, r0)
            if (r6 != r1) goto L4e
            return r1
        L4e:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L57
            java.lang.Boolean r5 = kotlin.text.StringsKt.toBooleanStrictOrNull(r6)
            return r5
        L57:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.security.Base64SecureCacheRepository.mo21443a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: b */
    public Object mo21444b(Continuation continuation) {
        if (AbstractC5285a.m21492a()) {
            Log.e(this.f18205c, "Base64 NOT MAIN - return");
            return Unit.INSTANCE;
        }
        Object objM8102a = PreferencesKt.m8102a(f18201d.m21451b(this.f18203a), new Base64SecureCacheRepository$clearCacheData$2(null), continuation);
        return objM8102a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8102a : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: c */
    public Object mo21445c(String str, String str2, String str3, Continuation continuation) {
        if (AbstractC5285a.m21492a()) {
            Log.e(this.f18205c, "Base64.setCacheData NOT MAIN - return");
            return Unit.INSTANCE;
        }
        Object objM8102a = PreferencesKt.m8102a(f18201d.m21451b(this.f18203a), new Base64SecureCacheRepository$setCacheData$2(this, str, str2, str3, null), continuation);
        return objM8102a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8102a : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: d */
    public Object mo21446d(final String str, final String str2, Continuation continuation) {
        if (AbstractC5285a.m21492a()) {
            Log.e(this.f18205c, "Base64 NOT MAIN - return");
            return "";
        }
        final InterfaceC18294d data = f18201d.m21451b(this.f18203a).getData();
        return AbstractC18300f.m58779C(new InterfaceC18294d() { // from class: com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$1

            /* renamed from: com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$1$2 */
            public static final class C52642 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f18210a;

                /* renamed from: b */
                public final /* synthetic */ Base64SecureCacheRepository f18211b;

                /* renamed from: c */
                public final /* synthetic */ String f18212c;

                /* renamed from: d */
                public final /* synthetic */ String f18213d;

                @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                @DebugMetadata(m58028c = "com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$1$2", m58029f = "Base64SecureCacheRepository.kt", m58030i = {}, m58031l = {223}, m58032m = "emit", m58033n = {}, m58034s = {})
                /* renamed from: com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C52642.this.emit(null, this);
                    }
                }

                public C52642(InterfaceC18297e interfaceC18297e, Base64SecureCacheRepository base64SecureCacheRepository, String str, String str2) {
                    this.f18210a = interfaceC18297e;
                    this.f18211b = base64SecureCacheRepository;
                    this.f18212c = str;
                    this.f18213d = str2;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC18297e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$1.C52642.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$1$2$1 r0 = (com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$1.C52642.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$1$2$1 r0 = new com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L4b
                    L29:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L31:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.e r8 = r6.f18210a
                        androidx.datastore.preferences.core.c r7 = (androidx.datastore.preferences.core.AbstractC1794c) r7
                        com.aliexpress.aer.core.security.Base64SecureCacheRepository r2 = r6.f18211b
                        java.lang.String r4 = r6.f18212c
                        java.lang.String r5 = r6.f18213d
                        java.lang.String r7 = com.aliexpress.aer.core.security.Base64SecureCacheRepository.m21440f(r2, r7, r4, r5)
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r7, r0)
                        if (r7 != r1) goto L4b
                        return r1
                    L4b:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.security.Base64SecureCacheRepository$getCacheData$$inlined$map$1.C52642.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation2) {
                Object objMo7947a = data.mo7947a(new C52642(interfaceC18297e, this, str, str2), continuation2);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        }, continuation);
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: e */
    public Object mo21447e(String str, boolean z11, Continuation continuation) {
        Object objM8102a = PreferencesKt.m8102a(f18201d.m21451b(this.f18203a), new Base64SecureCacheRepository$setCacheData$6(str, z11, null), continuation);
        return objM8102a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8102a : Unit.INSTANCE;
    }

    /* renamed from: i */
    public final String m21448i(AbstractC1794c abstractC1794c, String str, String str2) {
        try {
            Result.Companion companion = Result.INSTANCE;
            String str3 = (String) abstractC1794c.mo8091b(AbstractC1796e.m8118g(str));
            if (str3 == null) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(str3, 0);
            InterfaceC5272b interfaceC5272b = this.f18204b;
            Intrinsics.checkNotNull(bArrDecode);
            String strMo21462a = interfaceC5272b.mo21462a("data-store", str2, bArrDecode);
            if ((strMo21462a != null && strMo21462a.length() == 0) || bArrDecode.length == 0 || str3.length() == 0) {
                C21415i c21415iM68740b = C21415i.m68740b();
                String strValueOf = strMo21462a != null ? Integer.valueOf(strMo21462a.length()) : "null";
                c21415iM68740b.m68743e(new TokenDecryptedAsEmptyString("token: " + str + " value " + strValueOf + " encryptedValueLength: " + bArrDecode.length + " encryptedBase64Value: " + str3.length()));
            }
            return strMo21462a;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(Result.m74317constructorimpl(ResultKt.createFailure(th2)));
            if (thM74320exceptionOrNullimpl != null) {
                C21415i.m68740b().m68743e(new TokenDecryptFailed(thM74320exceptionOrNullimpl));
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0091 A[ORIG_RETURN, RETURN] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Unit m21449j(androidx.datastore.preferences.core.MutablePreferences r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            r6 = this;
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L62
            com.aliexpress.aer.core.security.b r0 = r6.f18204b     // Catch: java.lang.Throwable -> L62
            java.lang.String r1 = "data-store"
            byte[] r10 = r0.mo21463b(r1, r10, r9)     // Catch: java.lang.Throwable -> L62
            r0 = 0
            java.lang.String r0 = android.util.Base64.encodeToString(r10, r0)     // Catch: java.lang.Throwable -> L62
            int r1 = r9.length()     // Catch: java.lang.Throwable -> L62
            if (r1 != 0) goto L16
            goto L23
        L16:
            int r1 = r10.length     // Catch: java.lang.Throwable -> L62
            if (r1 != 0) goto L1a
            goto L23
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L62
            int r1 = r0.length()     // Catch: java.lang.Throwable -> L62
            if (r1 != 0) goto L64
        L23:
            s30.i r1 = s30.C21415i.m68740b()     // Catch: java.lang.Throwable -> L62
            com.aliexpress.aer.core.security.Base64SecureCacheRepository$TokenEncryptedAsEmptyString r2 = new com.aliexpress.aer.core.security.Base64SecureCacheRepository$TokenEncryptedAsEmptyString     // Catch: java.lang.Throwable -> L62
            int r9 = r9.length()     // Catch: java.lang.Throwable -> L62
            int r10 = r10.length     // Catch: java.lang.Throwable -> L62
            int r3 = r0.length()     // Catch: java.lang.Throwable -> L62
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L62
            r4.<init>()     // Catch: java.lang.Throwable -> L62
            java.lang.String r5 = "token: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L62
            r4.append(r8)     // Catch: java.lang.Throwable -> L62
            java.lang.String r5 = " value: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L62
            r4.append(r9)     // Catch: java.lang.Throwable -> L62
            java.lang.String r9 = " encryptedValueLength: "
            r4.append(r9)     // Catch: java.lang.Throwable -> L62
            r4.append(r10)     // Catch: java.lang.Throwable -> L62
            java.lang.String r9 = " encryptedBase64Value: "
            r4.append(r9)     // Catch: java.lang.Throwable -> L62
            r4.append(r3)     // Catch: java.lang.Throwable -> L62
            java.lang.String r9 = r4.toString()     // Catch: java.lang.Throwable -> L62
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L62
            r1.m68743e(r2)     // Catch: java.lang.Throwable -> L62
            goto L64
        L62:
            r7 = move-exception
            goto L72
        L64:
            androidx.datastore.preferences.core.c$a r8 = androidx.datastore.preferences.core.AbstractC1796e.m8118g(r8)     // Catch: java.lang.Throwable -> L62
            r7.m8097j(r8, r0)     // Catch: java.lang.Throwable -> L62
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L62
            java.lang.Object r7 = kotlin.Result.m74317constructorimpl(r7)     // Catch: java.lang.Throwable -> L62
            goto L7c
        L72:
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m74317constructorimpl(r7)
        L7c:
            java.lang.Throwable r7 = kotlin.Result.m74320exceptionOrNullimpl(r7)
            if (r7 == 0) goto L91
            s30.i r8 = s30.C21415i.m68740b()
            com.aliexpress.aer.core.security.Base64SecureCacheRepository$TokenEncryptFailed r9 = new com.aliexpress.aer.core.security.Base64SecureCacheRepository$TokenEncryptFailed
            r9.<init>(r7)
            r8.m68743e(r9)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto L92
        L91:
            r7 = 0
        L92:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.security.Base64SecureCacheRepository.m21449j(androidx.datastore.preferences.core.MutablePreferences, java.lang.String, java.lang.String, java.lang.String):kotlin.Unit");
    }
}
