package ru.mail.libverify.platform.firebase.sms;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import jg0.InterfaceC17505d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mail.libverify.platform.firebase.AbstractC21231a;
import ru.mail.libverify.platform.firebase.FirebaseCoreService;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lru/mail/libverify/platform/firebase/sms/SmsRetrieverReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "platform-firebase_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class SmsRetrieverReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final /* synthetic */ int f63055a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null || !Intrinsics.areEqual("com.google.android.gms.auth.api.phone.SMS_RETRIEVED", intent.getAction())) {
            return;
        }
        FirebaseCoreService.INSTANCE.getClass();
        FirebaseCoreService.Companion.m68293a().mo52119a("SmsRetrieverReceiver", "sms retrieved action received");
        InterfaceC17505d interfaceC17505d = AbstractC21231a.f63045e;
        if (interfaceC17505d == null) {
            interfaceC17505d = AbstractC21231a.f63046f;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        interfaceC17505d.mo52100a(applicationContext, intent);
    }
}
