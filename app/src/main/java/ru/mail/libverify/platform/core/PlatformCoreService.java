package ru.mail.libverify.platform.core;

import android.content.Context;
import android.os.Bundle;
import jg0.C17508g;
import jg0.InterfaceC17502a;
import jg0.InterfaceC17503b;
import jg0.InterfaceC17504c;
import jg0.InterfaceC17505d;
import jg0.InterfaceC17506e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pg0.InterfaceC20185a;
import pg0.InterfaceC20186b;
import qg0.InterfaceC20477b;
import rg0.InterfaceC20816a;

@Metadata(m57990d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\b\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\b\u0010\u0012J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001aH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b \u0010!R\u0016\u0010%\u001a\u0004\u0018\u00010\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00108\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, m57991d2 = {"Lru/mail/libverify/platform/core/PlatformCoreService;", "", "Ljg0/b;", "log", "", "setLog", "(Ljg0/b;)V", "Ljg0/d;", "smsRetrieverService", "setSmsRetrieverService", "(Ljg0/d;)V", "Ljg0/a;", "internalFactory", "setInternalFactory", "(Ljg0/a;)V", "Landroid/os/Bundle;", "extras", "Ljg0/g;", "(Landroid/os/Bundle;)Ljg0/g;", "Landroid/content/Context;", "context", "Lrg0/a;", "settings", "", "obtainAdvertisingId", "(Landroid/content/Context;Lrg0/a;)Ljava/lang/String;", "Lkotlin/Function1;", "callback", "", "isServiceAvailable", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Z", "Lpg0/a;", "getIDv2ProviderService", "(Landroid/content/Context;)Lpg0/a;", "Ljg0/c;", "getUtils", "()Ljg0/c;", "utils", "Lpg0/b;", "getIdProviderService", "()Lpg0/b;", "idProviderService", "Lqg0/b;", "getSmsRetrieverPlatformManager", "()Lqg0/b;", "smsRetrieverPlatformManager", "Ljg0/e;", "getJwsService", "()Ljg0/e;", "jwsService", "Lru/mail/libverify/platform/core/ServiceType;", "getServiceType", "()Lru/mail/libverify/platform/core/ServiceType;", "serviceType", "getPushSenderId", "()Ljava/lang/String;", "pushSenderId", "platform-core_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public interface PlatformCoreService {
    @NotNull
    InterfaceC20185a getIDv2ProviderService(@NotNull Context context);

    @NotNull
    InterfaceC20186b getIdProviderService();

    @NotNull
    InterfaceC17506e getJwsService();

    @NotNull
    String getPushSenderId();

    @NotNull
    ServiceType getServiceType();

    @NotNull
    InterfaceC20477b getSmsRetrieverPlatformManager();

    @Nullable
    InterfaceC17504c getUtils();

    boolean isServiceAvailable(@NotNull Context context, @Nullable Function1<? super String, Unit> callback);

    @Nullable
    String obtainAdvertisingId(@NotNull Context context, @NotNull InterfaceC20816a settings);

    void setInternalFactory(@Nullable InterfaceC17502a internalFactory);

    void setLog(@Nullable InterfaceC17503b log);

    void setSmsRetrieverService(@Nullable InterfaceC17505d smsRetrieverService);

    @Nullable
    C17508g smsRetrieverService(@NotNull Bundle extras);
}
