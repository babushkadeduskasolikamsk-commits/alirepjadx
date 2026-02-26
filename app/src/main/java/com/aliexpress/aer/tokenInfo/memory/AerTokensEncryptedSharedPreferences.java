package com.aliexpress.aer.tokenInfo.memory;

import ai.AbstractC0238b;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.tokenInfo.AerTokenData;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import s30.C21415i;

/* loaded from: classes.dex */
public final class AerTokensEncryptedSharedPreferences {

    /* renamed from: a */
    public static final AerTokensEncryptedSharedPreferences f23226a = new AerTokensEncryptedSharedPreferences();

    /* renamed from: b */
    public static final Lazy f23227b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.tokenInfo.memory.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AerTokensEncryptedSharedPreferences.m28390B();
        }
    });

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/memory/AerTokensEncryptedSharedPreferences$ClearFailedException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class ClearFailedException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClearFailedException(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/memory/AerTokensEncryptedSharedPreferences$GetTokensException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class GetTokensException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetTokensException(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/memory/AerTokensEncryptedSharedPreferences$InitFailedException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class InitFailedException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitFailedException(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/memory/AerTokensEncryptedSharedPreferences$SetTokensException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class SetTokensException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetTokensException(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* renamed from: A */
    public static final Unit m28389A(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C21415i.m68740b().m68743e(new SetTokensException(it));
        return Unit.INSTANCE;
    }

    /* renamed from: B */
    public static final SharedPreferences m28390B() {
        return f23226a.m28412o();
    }

    /* renamed from: m */
    public static final Unit m28402m(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C21415i.m68740b().m68743e(new ClearFailedException(it));
        return Unit.INSTANCE;
    }

    /* renamed from: n */
    public static final Boolean m28403n() {
        SharedPreferences sharedPreferencesM28413r = f23226a.m28413r();
        if (sharedPreferencesM28413r == null) {
            return null;
        }
        return Boolean.valueOf(sharedPreferencesM28413r.edit().clear().commit());
    }

    /* renamed from: p */
    public static final SharedPreferences m28404p() {
        Context contextM30717b = AbstractC8160a.m30717b();
        MasterKey masterKeyM13100a = new MasterKey.C2775b(contextM30717b).m13101b(MasterKey.KeyScheme.AES256_GCM).m13100a();
        Intrinsics.checkNotNullExpressionValue(masterKeyM13100a, "build(...)");
        return EncryptedSharedPreferences.m13088a(contextM30717b, "aertokens", masterKeyM13100a, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
    }

    /* renamed from: q */
    public static final Unit m28405q(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C21415i.m68740b().m68743e(new InitFailedException(it));
        return Unit.INSTANCE;
    }

    /* renamed from: t */
    public static final C7475a m28406t() {
        SharedPreferences sharedPreferencesM28413r = f23226a.m28413r();
        if (sharedPreferencesM28413r == null) {
            return null;
        }
        String string = sharedPreferencesM28413r.getString(InsAccessToken.ACCESS_TOKEN, null);
        long j11 = sharedPreferencesM28413r.getLong("access_token_timeout", 0L);
        String string2 = sharedPreferencesM28413r.getString("refresh_token", null);
        long j12 = sharedPreferencesM28413r.getLong("refresh_token_timeout", 0L);
        boolean z11 = sharedPreferencesM28413r.getBoolean("is_confirmed", false);
        if (string == null || StringsKt.isBlank(string) || j11 <= 0 || string2 == null || StringsKt.isBlank(string2) || j12 <= 0) {
            return null;
        }
        return new C7475a(new AerTokenData(string, j11, string2, j12), z11);
    }

    /* renamed from: u */
    public static final Unit m28407u(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C21415i.m68740b().m68743e(new GetTokensException(it));
        return Unit.INSTANCE;
    }

    /* renamed from: w */
    public static final boolean m28408w() {
        SharedPreferences sharedPreferencesM28413r = f23226a.m28413r();
        if (sharedPreferencesM28413r == null) {
            return false;
        }
        return sharedPreferencesM28413r.edit().putBoolean("is_confirmed", true).commit();
    }

    /* renamed from: x */
    public static final Unit m28409x(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C21415i.m68740b().m68743e(new SetTokensException(it));
        return Unit.INSTANCE;
    }

    /* renamed from: z */
    public static final boolean m28410z(C7475a c7475a) {
        SharedPreferences sharedPreferencesM28413r = f23226a.m28413r();
        if (sharedPreferencesM28413r == null) {
            return false;
        }
        return sharedPreferencesM28413r.edit().putString(InsAccessToken.ACCESS_TOKEN, c7475a.m28438a().getAccessToken()).putLong("access_token_timeout", c7475a.m28438a().getAccessTokenTimeout()).putString("refresh_token", c7475a.m28438a().getRefreshToken()).putLong("refresh_token_timeout", c7475a.m28438a().getRefreshTokenTimeout()).putBoolean("is_confirmed", c7475a.m28439b()).commit();
    }

    /* renamed from: l */
    public synchronized void m28411l() {
        AbstractC0238b.m780b(3, 0L, new Function0() { // from class: com.aliexpress.aer.tokenInfo.memory.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerTokensEncryptedSharedPreferences.m28403n();
            }
        }, 2, null).m776a(new Function1() { // from class: com.aliexpress.aer.tokenInfo.memory.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerTokensEncryptedSharedPreferences.m28402m((Throwable) obj);
            }
        });
    }

    /* renamed from: o */
    public final SharedPreferences m28412o() {
        return (SharedPreferences) AbstractC0238b.m780b(3, 0L, new Function0() { // from class: com.aliexpress.aer.tokenInfo.memory.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerTokensEncryptedSharedPreferences.m28404p();
            }
        }, 2, null).m776a(new Function1() { // from class: com.aliexpress.aer.tokenInfo.memory.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerTokensEncryptedSharedPreferences.m28405q((Throwable) obj);
            }
        }).m777b();
    }

    /* renamed from: r */
    public final SharedPreferences m28413r() {
        return (SharedPreferences) f23227b.getValue();
    }

    /* renamed from: s */
    public synchronized C7475a m28414s() {
        return (C7475a) AbstractC0238b.m780b(3, 0L, new Function0() { // from class: com.aliexpress.aer.tokenInfo.memory.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerTokensEncryptedSharedPreferences.m28406t();
            }
        }, 2, null).m776a(new Function1() { // from class: com.aliexpress.aer.tokenInfo.memory.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerTokensEncryptedSharedPreferences.m28407u((Throwable) obj);
            }
        }).m777b();
    }

    /* renamed from: v */
    public synchronized boolean m28415v() {
        Boolean bool;
        bool = (Boolean) AbstractC0238b.m780b(3, 0L, new Function0() { // from class: com.aliexpress.aer.tokenInfo.memory.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AerTokensEncryptedSharedPreferences.m28408w());
            }
        }, 2, null).m776a(new Function1() { // from class: com.aliexpress.aer.tokenInfo.memory.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerTokensEncryptedSharedPreferences.m28409x((Throwable) obj);
            }
        }).m777b();
        return bool != null ? bool.booleanValue() : false;
    }

    /* renamed from: y */
    public synchronized boolean m28416y(final C7475a tokens) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        bool = (Boolean) AbstractC0238b.m780b(3, 0L, new Function0() { // from class: com.aliexpress.aer.tokenInfo.memory.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AerTokensEncryptedSharedPreferences.m28410z(tokens));
            }
        }, 2, null).m776a(new Function1() { // from class: com.aliexpress.aer.tokenInfo.memory.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerTokensEncryptedSharedPreferences.m28389A((Throwable) obj);
            }
        }).m777b();
        return bool != null ? bool.booleanValue() : false;
    }
}
