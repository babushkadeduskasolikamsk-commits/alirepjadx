package com.google.firebase.sessions.settings;

import com.google.firebase.sessions.C12290b;
import j50.InterfaceC17436a;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;
import l40.InterfaceC18858g;

/* loaded from: classes5.dex */
public final class RemoteSettings implements InterfaceC12334i {

    /* renamed from: g */
    public static final C12321a f37050g = new C12321a(null);

    /* renamed from: a */
    public final CoroutineContext f37051a;

    /* renamed from: b */
    public final InterfaceC18858g f37052b;

    /* renamed from: c */
    public final C12290b f37053c;

    /* renamed from: d */
    public final InterfaceC12326a f37054d;

    /* renamed from: e */
    public final InterfaceC17436a f37055e;

    /* renamed from: f */
    public final InterfaceC18492a f37056f;

    /* renamed from: com.google.firebase.sessions.settings.RemoteSettings$a */
    public static final class C12321a {
        public /* synthetic */ C12321a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C12321a() {
        }
    }

    public RemoteSettings(CoroutineContext backgroundDispatcher, InterfaceC18858g firebaseInstallationsApi, C12290b appInfo, InterfaceC12326a configsFetcher, InterfaceC17436a lazySettingsCache) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(configsFetcher, "configsFetcher");
        Intrinsics.checkNotNullParameter(lazySettingsCache, "lazySettingsCache");
        this.f37051a = backgroundDispatcher;
        this.f37052b = firebaseInstallationsApi;
        this.f37053c = appInfo;
        this.f37054d = configsFetcher;
        this.f37055e = lazySettingsCache;
        this.f37056f = MutexKt.m59323b(false, 1, null);
    }

    @Override // com.google.firebase.sessions.settings.InterfaceC12334i
    /* renamed from: a */
    public Boolean mo44493a() {
        return m44497f().m44516h();
    }

    @Override // com.google.firebase.sessions.settings.InterfaceC12334i
    /* renamed from: b */
    public Duration mo44494b() {
        Integer numM44514f = m44497f().m44514f();
        if (numM44514f == null) {
            return null;
        }
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m75654boximpl(DurationKt.toDuration(numM44514f.intValue(), DurationUnit.SECONDS));
    }

    @Override // com.google.firebase.sessions.settings.InterfaceC12334i
    /* renamed from: c */
    public Double mo44495c() {
        return m44497f().m44515g();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:21:0x004c, B:44:0x00ac, B:46:0x00ba, B:49:0x00c0, B:36:0x008a, B:38:0x0094, B:41:0x009a), top: B:58:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0 A[Catch: all -> 0x0050, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:21:0x004c, B:44:0x00ac, B:46:0x00ba, B:49:0x00c0, B:36:0x008a, B:38:0x0094, B:41:0x009a), top: B:58:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    @Override // com.google.firebase.sessions.settings.InterfaceC12334i
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo44496d(kotlin.coroutines.Continuation r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.RemoteSettings.mo44496d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final SettingsCache m44497f() {
        Object obj = this.f37055e.get();
        Intrinsics.checkNotNullExpressionValue(obj, "lazySettingsCache.get()");
        return (SettingsCache) obj;
    }

    /* renamed from: g */
    public final String m44498g(String str) {
        return new Regex("/").replace(str, "");
    }
}
