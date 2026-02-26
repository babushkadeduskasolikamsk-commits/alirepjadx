package com.aliexpress.aer.core.security;

import android.content.Context;
import androidx.datastore.core.InterfaceC1757f;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.PreferencesKt;
import kotlin.Metadata;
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

/* loaded from: classes.dex */
public final class SecureCacheRepositoryImpl implements InterfaceC5281k {

    /* renamed from: d */
    public static final C5270a f18225d = new C5270a(null);

    /* renamed from: e */
    public static final ReadOnlyProperty f18226e = PreferenceDataStoreDelegateKt.m8048b("cache_data_store", null, null, null, 14, null);

    /* renamed from: a */
    public final Context f18227a;

    /* renamed from: b */
    public final InterfaceC5272b f18228b;

    /* renamed from: c */
    public final String f18229c;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/security/SecureCacheRepositoryImpl$DecryptLegacyException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "core-security_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class DecryptLegacyException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DecryptLegacyException(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/security/SecureCacheRepositoryImpl$EncryptLegacyException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "core-security_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class EncryptLegacyException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EncryptLegacyException(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/security/SecureCacheRepositoryImpl$TokenLegacyDecryptedAsEmptyString;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "<init>", "(Ljava/lang/String;)V", "core-security_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class TokenLegacyDecryptedAsEmptyString extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TokenLegacyDecryptedAsEmptyString(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/security/SecureCacheRepositoryImpl$TokenLegacyEncryptedAsEmptyString;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "<init>", "(Ljava/lang/String;)V", "core-security_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class TokenLegacyEncryptedAsEmptyString extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TokenLegacyEncryptedAsEmptyString(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$a */
    public static final class C5270a {

        /* renamed from: a */
        public static final /* synthetic */ KProperty[] f18242a = {Reflection.property2(new PropertyReference2Impl(C5270a.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ C5270a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final InterfaceC1757f m21474b(Context context) {
            return (InterfaceC1757f) SecureCacheRepositoryImpl.f18226e.getValue(context, f18242a[0]);
        }

        public C5270a() {
        }
    }

    public SecureCacheRepositoryImpl(Context context, InterfaceC5272b cypherRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cypherRepository, "cypherRepository");
        this.f18227a = context;
        this.f18228b = cypherRepository;
        this.f18229c = "|";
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
            boolean r0 = r6 instanceof com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$3
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$3 r0 = (com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$3 r0 = new com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$3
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
            com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$a r6 = com.aliexpress.aer.core.security.SecureCacheRepositoryImpl.f18225d
            android.content.Context r2 = r4.f18227a
            androidx.datastore.core.f r6 = com.aliexpress.aer.core.security.SecureCacheRepositoryImpl.C5270a.m21473a(r6, r2)
            kotlinx.coroutines.flow.d r6 = r6.getData()
            com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$map$1 r2 = new com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$map$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.security.SecureCacheRepositoryImpl.mo21443a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: b */
    public Object mo21444b(Continuation continuation) {
        Object objM8102a = PreferencesKt.m8102a(f18225d.m21474b(this.f18227a), new SecureCacheRepositoryImpl$clearCacheData$2(null), continuation);
        return objM8102a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8102a : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: c */
    public Object mo21445c(String str, String str2, String str3, Continuation continuation) {
        Object objM8102a = PreferencesKt.m8102a(f18225d.m21474b(this.f18227a), new SecureCacheRepositoryImpl$setCacheData$$inlined$editString$1(this, str3, str2, null, str), continuation);
        return objM8102a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8102a : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: d */
    public Object mo21446d(final String str, final String str2, Continuation continuation) {
        final InterfaceC18294d data = f18225d.m21474b(this.f18227a).getData();
        return AbstractC18300f.m58779C(new InterfaceC18294d() { // from class: com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$mapString$1

            /* renamed from: com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$mapString$1$2 */
            public static final class C52692 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f18238a;

                /* renamed from: b */
                public final /* synthetic */ SecureCacheRepositoryImpl f18239b;

                /* renamed from: c */
                public final /* synthetic */ String f18240c;

                /* renamed from: d */
                public final /* synthetic */ String f18241d;

                @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                @DebugMetadata(m58028c = "com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$mapString$1$2", m58029f = "SecureCacheRepositoryImpl.kt", m58030i = {}, m58031l = {223}, m58032m = "emit", m58033n = {}, m58034s = {})
                /* renamed from: com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$mapString$1$2$1, reason: invalid class name */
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
                        return C52692.this.emit(null, this);
                    }
                }

                public C52692(InterfaceC18297e interfaceC18297e, SecureCacheRepositoryImpl secureCacheRepositoryImpl, String str, String str2) {
                    this.f18238a = interfaceC18297e;
                    this.f18239b = secureCacheRepositoryImpl;
                    this.f18240c = str;
                    this.f18241d = str2;
                }

                /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
                @Override // kotlinx.coroutines.flow.InterfaceC18297e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                    /*
                        r11 = this;
                        boolean r0 = r13 instanceof com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$mapString$1.C52692.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r13
                        com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$mapString$1$2$1 r0 = (com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$mapString$1.C52692.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L14
                        int r1 = r1 - r2
                        r0.label = r1
                    L12:
                        r13 = r0
                        goto L1a
                    L14:
                        com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$mapString$1$2$1 r0 = new com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$mapString$1$2$1
                        r0.<init>(r13)
                        goto L12
                    L1a:
                        java.lang.Object r0 = r13.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r13.label
                        r3 = 1
                        if (r2 == 0) goto L34
                        if (r2 != r3) goto L2c
                        kotlin.ResultKt.throwOnFailure(r0)
                        goto Le7
                    L2c:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L34:
                        kotlin.ResultKt.throwOnFailure(r0)
                        kotlinx.coroutines.flow.e r2 = r11.f18238a
                        androidx.datastore.preferences.core.c r12 = (androidx.datastore.preferences.core.AbstractC1794c) r12
                        java.lang.String r0 = r11.f18241d
                        androidx.datastore.preferences.core.c$a r0 = androidx.datastore.preferences.core.AbstractC1796e.m8118g(r0)
                        java.lang.Object r12 = r12.mo8091b(r0)
                        r4 = r12
                        java.lang.String r4 = (java.lang.String) r4
                        if (r4 == 0) goto Ldd
                        com.aliexpress.aer.core.security.SecureCacheRepositoryImpl r12 = r11.f18239b     // Catch: java.lang.Throwable -> L8f
                        com.aliexpress.aer.core.security.b r12 = com.aliexpress.aer.core.security.SecureCacheRepositoryImpl.m21471g(r12)     // Catch: java.lang.Throwable -> L8f
                        java.lang.String r0 = "data-store"
                        java.lang.String r10 = r11.f18240c     // Catch: java.lang.Throwable -> L8f
                        com.aliexpress.aer.core.security.SecureCacheRepositoryImpl r5 = r11.f18239b     // Catch: java.lang.Throwable -> L8f
                        java.lang.String r5 = com.aliexpress.aer.core.security.SecureCacheRepositoryImpl.m21470f(r5)     // Catch: java.lang.Throwable -> L8f
                        java.lang.String[] r5 = new java.lang.String[]{r5}     // Catch: java.lang.Throwable -> L8f
                        r8 = 6
                        r9 = 0
                        r6 = 0
                        r7 = 0
                        java.util.List r5 = kotlin.text.StringsKt.split$default(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L8f
                        java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Throwable -> L8f
                        java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L8f
                        r7 = 10
                        int r7 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r7)     // Catch: java.lang.Throwable -> L8f
                        r6.<init>(r7)     // Catch: java.lang.Throwable -> L8f
                        java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L8f
                    L77:
                        boolean r7 = r5.hasNext()     // Catch: java.lang.Throwable -> L8f
                        if (r7 == 0) goto L92
                        java.lang.Object r7 = r5.next()     // Catch: java.lang.Throwable -> L8f
                        java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L8f
                        byte r7 = java.lang.Byte.parseByte(r7)     // Catch: java.lang.Throwable -> L8f
                        java.lang.Byte r7 = kotlin.coroutines.jvm.internal.Boxing.boxByte(r7)     // Catch: java.lang.Throwable -> L8f
                        r6.add(r7)     // Catch: java.lang.Throwable -> L8f
                        goto L77
                    L8f:
                        r0 = move-exception
                        r12 = r0
                        goto Lce
                    L92:
                        byte[] r5 = kotlin.collections.CollectionsKt.toByteArray(r6)     // Catch: java.lang.Throwable -> L8f
                        java.lang.String r12 = r12.mo21462a(r0, r10, r5)     // Catch: java.lang.Throwable -> L8f
                        if (r12 == 0) goto Lde
                        int r0 = r12.length()     // Catch: java.lang.Throwable -> L8f
                        if (r0 != 0) goto Lde
                        s30.i r0 = s30.C21415i.m68740b()     // Catch: java.lang.Throwable -> L8f
                        com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$TokenLegacyDecryptedAsEmptyString r5 = new com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$TokenLegacyDecryptedAsEmptyString     // Catch: java.lang.Throwable -> L8f
                        java.lang.String r6 = r11.f18240c     // Catch: java.lang.Throwable -> L8f
                        int r4 = r4.length()     // Catch: java.lang.Throwable -> L8f
                        java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8f
                        r7.<init>()     // Catch: java.lang.Throwable -> L8f
                        java.lang.String r8 = "token: "
                        r7.append(r8)     // Catch: java.lang.Throwable -> L8f
                        r7.append(r6)     // Catch: java.lang.Throwable -> L8f
                        java.lang.String r6 = " encryptedValueLength: "
                        r7.append(r6)     // Catch: java.lang.Throwable -> L8f
                        r7.append(r4)     // Catch: java.lang.Throwable -> L8f
                        java.lang.String r4 = r7.toString()     // Catch: java.lang.Throwable -> L8f
                        r5.<init>(r4)     // Catch: java.lang.Throwable -> L8f
                        r0.m68743e(r5)     // Catch: java.lang.Throwable -> L8f
                        goto Lde
                    Lce:
                        com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$DecryptLegacyException r0 = new com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$DecryptLegacyException
                        r0.<init>(r12)
                        s30.i r12 = s30.C21415i.m68740b()
                        r12.m68743e(r0)
                        java.lang.String r12 = ""
                        goto Lde
                    Ldd:
                        r12 = 0
                    Lde:
                        r13.label = r3
                        java.lang.Object r12 = r2.emit(r12, r13)
                        if (r12 != r1) goto Le7
                        return r1
                    Le7:
                        kotlin.Unit r12 = kotlin.Unit.INSTANCE
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$getCacheData$$inlined$mapString$1.C52692.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation2) {
                Object objMo7947a = data.mo7947a(new C52692(interfaceC18297e, this, str2, str), continuation2);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        }, continuation);
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: e */
    public Object mo21447e(String str, boolean z11, Continuation continuation) {
        Object objM8102a = PreferencesKt.m8102a(f18225d.m21474b(this.f18227a), new SecureCacheRepositoryImpl$setCacheData$4(str, z11, null), continuation);
        return objM8102a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8102a : Unit.INSTANCE;
    }
}
