package com.aliexpress.aer.core.mixer.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import ng.InterfaceC19460a;
import p599s3.C21406a;

/* loaded from: classes.dex */
public final class AerMixerNotificationManager {

    /* renamed from: a */
    public static final AerMixerNotificationManager f17877a = new AerMixerNotificationManager();

    /* renamed from: b */
    public static final C21406a f17878b;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/notifications/AerMixerNotificationManager$Receiver;", "Landroid/content/BroadcastReceiver;", "Lng/a;", "<init>", "()V", "", "cancel", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static abstract class Receiver extends BroadcastReceiver implements InterfaceC19460a {
        @Override // ng.InterfaceC19460a
        public void cancel() {
            AerMixerNotificationManager.f17878b.m68722f(this);
        }
    }

    static {
        C21406a c21406aM68717b = C21406a.m68717b(AbstractC8160a.m30717b());
        Intrinsics.checkNotNullExpressionValue(c21406aM68717b, "getInstance(...)");
        f17878b = c21406aM68717b;
    }

    /* renamed from: b */
    public void m20950b(MixerNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intent intent = new Intent(notification.getName());
        intent.putExtra("notification_payload", notification);
        f17878b.m68720d(intent);
    }

    /* renamed from: c */
    public InterfaceC19460a m20951c(KClass notification, final Function1 action) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(action, "action");
        IntentFilter intentFilter = new IntentFilter(JvmClassMappingKt.getJavaClass(notification).getName());
        Receiver receiver = new Receiver() { // from class: com.aliexpress.aer.core.mixer.notifications.AerMixerNotificationManager$subscribe$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                MixerNotification mixerNotification = intent != null ? (MixerNotification) intent.getParcelableExtra("notification_payload") : null;
                if (mixerNotification != null) {
                    action.invoke(mixerNotification);
                }
            }
        };
        f17878b.m68719c(receiver, intentFilter);
        return receiver;
    }
}
