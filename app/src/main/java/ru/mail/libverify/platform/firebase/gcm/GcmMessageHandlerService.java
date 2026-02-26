package ru.mail.libverify.platform.firebase.gcm;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;
import jg0.InterfaceC17502a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mail.libverify.platform.firebase.AbstractC21231a;
import ru.mail.libverify.platform.firebase.FirebaseCoreService;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lru/mail/libverify/platform/firebase/gcm/GcmMessageHandlerService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "platform-firebase_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class GcmMessageHandlerService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(RemoteMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String from = message.getFrom();
        Map<String, String> data = message.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        FirebaseCoreService.INSTANCE.getClass();
        FirebaseCoreService.Companion.m68293a().mo52119a("GcmMessageHandlerService", "message received from " + from + " with data " + data);
        InterfaceC17502a interfaceC17502a = AbstractC21231a.f63043c;
        if (interfaceC17502a == null) {
            interfaceC17502a = AbstractC21231a.f63044d;
        }
        interfaceC17502a.mo52124b(this, from, data);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        FirebaseCoreService.INSTANCE.getClass();
        FirebaseCoreService.Companion.m68293a().mo52119a("GcmMessageHandlerService", "token refresh. onNewToken: " + token);
        InterfaceC17502a interfaceC17502a = AbstractC21231a.f63043c;
        if (interfaceC17502a == null) {
            interfaceC17502a = AbstractC21231a.f63044d;
        }
        interfaceC17502a.mo52123a(this);
    }
}
