package ru.mail.libverify.platform.firebase;

import a00.C0013d;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import jg0.C17508g;
import jg0.InterfaceC17502a;
import jg0.InterfaceC17503b;
import jg0.InterfaceC17504c;
import jg0.InterfaceC17505d;
import jg0.InterfaceC17506e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg0.AbstractC18923a;
import mg0.C19167a;
import mg0.C19169c;
import ng0.C19463c;
import og0.C19662a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rg0.InterfaceC20816a;
import ru.mail.libverify.platform.core.PlatformCoreService;
import ru.mail.libverify.platform.core.ServiceType;
import ru.mail.libverify.platform.firebase.sms.SmsRetrieverReceiver;
import sg0.C21544a;

@Metadata(m57990d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 E2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u000f\u0010\u0019J!\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010)\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010/\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00105\u001a\u0002008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010;\u001a\u0002068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001a\u0010A\u001a\u00020<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006F"}, m57991d2 = {"Lru/mail/libverify/platform/firebase/FirebaseCoreService;", "Lru/mail/libverify/platform/core/PlatformCoreService;", "<init>", "()V", "Landroid/content/Context;", "context", "Lmg0/a;", "getIDv2ProviderService", "(Landroid/content/Context;)Lmg0/a;", "Ljg0/b;", "log", "", "setLog", "(Ljg0/b;)V", "Ljg0/d;", "smsRetrieverService", "setSmsRetrieverService", "(Ljg0/d;)V", "Ljg0/a;", "internalFactory", "setInternalFactory", "(Ljg0/a;)V", "Landroid/os/Bundle;", "extras", "Ljg0/g;", "(Landroid/os/Bundle;)Ljg0/g;", "Lrg0/a;", "settings", "", "obtainAdvertisingId", "(Landroid/content/Context;Lrg0/a;)Ljava/lang/String;", "Lkotlin/Function1;", "callback", "", "isServiceAvailable", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Z", "Lmg0/c;", "b", "Lmg0/c;", "getIdProviderService", "()Lmg0/c;", "idProviderService", "Lng0/c;", "c", "Lng0/c;", "getSmsRetrieverPlatformManager", "()Lng0/c;", "smsRetrieverPlatformManager", "Ljg0/e;", "d", "Ljg0/e;", "getJwsService", "()Ljg0/e;", "jwsService", "Lru/mail/libverify/platform/core/ServiceType;", "e", "Lru/mail/libverify/platform/core/ServiceType;", "getServiceType", "()Lru/mail/libverify/platform/core/ServiceType;", "serviceType", "Ljg0/c;", "a", "Ljg0/c;", "getUtils", "()Ljg0/c;", "utils", "getPushSenderId", "()Ljava/lang/String;", "pushSenderId", "Companion", "platform-firebase_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class FirebaseCoreService implements PlatformCoreService {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String SENDER_ID = "Mjk3MTA5MDM2MzQ5";

    /* renamed from: a */
    @NotNull
    public final C19662a f63036a = AbstractC21231a.f63047g;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C19169c idProviderService = (C19169c) AbstractC21231a.f63048h.getValue();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C19463c smsRetrieverPlatformManager = (C19463c) AbstractC21231a.f63049i.getValue();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC17506e jwsService = (InterfaceC17506e) AbstractC21231a.f63050j.getValue();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ServiceType serviceType = ServiceType.Firebase;

    /* renamed from: ru.mail.libverify.platform.firebase.FirebaseCoreService$a, reason: from kotlin metadata */
    public static final class Companion {
        /* renamed from: a */
        public static InterfaceC17503b m68293a() {
            InterfaceC17503b interfaceC17503b = AbstractC21231a.f63041a;
            return interfaceC17503b == null ? (InterfaceC17503b) AbstractC21231a.f63042b.getValue() : interfaceC17503b;
        }
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    @NotNull
    public InterfaceC17506e getJwsService() {
        return this.jwsService;
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    @NotNull
    public String getPushSenderId() {
        return C21544a.f63837a.m69152a(SENDER_ID);
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    @NotNull
    public ServiceType getServiceType() {
        return this.serviceType;
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    @NotNull
    public InterfaceC17504c getUtils() {
        return this.f63036a;
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    public boolean isServiceAvailable(@NotNull Context context, @Nullable Function1<? super String, Unit> callback) {
        boolean z11;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        INSTANCE.getClass();
        InterfaceC17503b interfaceC17503bM68293a = Companion.m68293a();
        C0013d c0013dM8p = C0013d.m8p();
        Intrinsics.checkNotNullExpressionValue(c0013dM8p, "getInstance(...)");
        int iMo12i = c0013dM8p.mo12i(context);
        String strMo11g = c0013dM8p.mo11g(iMo12i);
        Intrinsics.checkNotNullExpressionValue(strMo11g, "getErrorString(...)");
        interfaceC17503bM68293a.mo52119a("FirebaseHelper", "play service check result: " + strMo11g);
        if (iMo12i == 0 || !(iMo12i == 1 || iMo12i == 3 || iMo12i == 9)) {
            z11 = false;
        } else {
            if (callback != null) {
                callback.invoke(strMo11g);
            }
            z11 = true;
        }
        return !z11;
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    @Nullable
    public String obtainAdvertisingId(@NotNull Context context, @NotNull InterfaceC20816a settings) throws Throwable {
        AdvertisingIdClient.Info advertisingIdInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        AtomicBoolean atomicBoolean = AbstractC18923a.f55259a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (AbstractC18923a.f55259a.get()) {
            return null;
        }
        INSTANCE.getClass();
        InterfaceC17503b interfaceC17503bM68293a = Companion.m68293a();
        interfaceC17503bM68293a.mo52119a("AdvertisingHelper", "getAdvertisingId - query android id");
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            Intrinsics.checkNotNullExpressionValue(advertisingIdInfo, "getAdvertisingIdInfo(...)");
        } catch (GooglePlayServicesNotAvailableException e11) {
            if (AbstractC18923a.f55259a.compareAndSet(false, true)) {
                interfaceC17503bM68293a.mo52122e("AdvertisingHelper", "getAdvertisingId - Google Play services is not available entirely", e11);
            }
        } catch (GooglePlayServicesRepairableException e12) {
            interfaceC17503bM68293a.mo52122e("AdvertisingHelper", "getAdvertisingId - error", e12);
        } catch (IOException e13) {
            interfaceC17503bM68293a.mo52122e("AdvertisingHelper", "getAdvertisingId - Unrecoverable error connecting to Google Play services (e.g., the old version of the service doesn't support getting AdvertisingId)", e13);
        } catch (Exception e14) {
            interfaceC17503bM68293a.mo52122e("AdvertisingHelper", "getAdvertisingId - unknown error", e14);
        }
        if (advertisingIdInfo.isLimitAdTrackingEnabled()) {
            interfaceC17503bM68293a.mo52120d("AdvertisingHelper", "getAdvertisingId - Google Play AdvertisingId usage blocked by a user");
            return null;
        }
        String id2 = advertisingIdInfo.getId();
        if (id2 != null && id2.length() != 0) {
            String id3 = advertisingIdInfo.getId();
            Intrinsics.checkNotNull(id3);
            settings.mo50320d("instance_advertising_id", id3).commit();
            return advertisingIdInfo.getId();
        }
        return settings.getValue("instance_advertising_id");
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    public void setInternalFactory(@Nullable InterfaceC17502a internalFactory) {
        AbstractC21231a.f63043c = internalFactory;
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    public void setLog(@Nullable InterfaceC17503b log) {
        AbstractC21231a.f63041a = log;
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    public void setSmsRetrieverService(@Nullable InterfaceC17505d smsRetrieverService) {
        AbstractC21231a.f63045e = smsRetrieverService;
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    @Nullable
    public C17508g smsRetrieverService(@NotNull Bundle extras) {
        int iM34012t;
        Intrinsics.checkNotNullParameter(extras, "extras");
        int i11 = SmsRetrieverReceiver.f63055a;
        Intrinsics.checkNotNullParameter(extras, "extras");
        Status status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
        if (status == null) {
            return null;
        }
        String str = "";
        if (status.m34012t() == 0) {
            String str2 = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
            if (str2 == null || StringsKt.isBlank(str2)) {
                iM34012t = 13;
            } else {
                iM34012t = status.m34012t();
                str = str2;
            }
        } else {
            iM34012t = status.m34012t();
        }
        return new C17508g(iM34012t, str);
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    @NotNull
    public C19167a getIDv2ProviderService(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C19167a(context, AbstractC21231a.f63041a);
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    @NotNull
    public C19169c getIdProviderService() {
        return this.idProviderService;
    }

    @Override // ru.mail.libverify.platform.core.PlatformCoreService
    @NotNull
    public C19463c getSmsRetrieverPlatformManager() {
        return this.smsRetrieverPlatformManager;
    }
}
