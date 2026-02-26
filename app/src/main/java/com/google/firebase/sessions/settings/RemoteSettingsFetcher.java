package com.google.firebase.sessions.settings;

import android.net.Uri;
import com.google.firebase.sessions.C12290b;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.net.URL;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;

/* loaded from: classes5.dex */
public final class RemoteSettingsFetcher implements InterfaceC12326a {

    /* renamed from: c */
    public static final C12322a f37057c = new C12322a(null);

    /* renamed from: a */
    public final C12290b f37058a;

    /* renamed from: b */
    public final CoroutineContext f37059b;

    /* renamed from: com.google.firebase.sessions.settings.RemoteSettingsFetcher$a */
    public static final class C12322a {
        public /* synthetic */ C12322a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C12322a() {
        }
    }

    public RemoteSettingsFetcher(C12290b appInfo, CoroutineContext blockingDispatcher) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        this.f37058a = appInfo;
        this.f37059b = blockingDispatcher;
    }

    @Override // com.google.firebase.sessions.settings.InterfaceC12326a
    /* renamed from: a */
    public Object mo44500a(Map map, Function2 function2, Function2 function22, Continuation continuation) {
        Object objM58946g = AbstractC18380h.m58946g(this.f37059b, new RemoteSettingsFetcher$doConfigFetch$2(this, map, function2, function22, null), continuation);
        return objM58946g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58946g : Unit.INSTANCE;
    }

    /* renamed from: c */
    public final URL m44501c() {
        return new URL(new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath(ConstantDeviceInfo.APP_PLATFORM).appendPath("gmp").appendPath(this.f37058a.m44418b()).appendPath("settings").appendQueryParameter("build_version", this.f37058a.m44417a().m44398a()).appendQueryParameter("display_version", this.f37058a.m44417a().m44403f()).build().toString());
    }
}
