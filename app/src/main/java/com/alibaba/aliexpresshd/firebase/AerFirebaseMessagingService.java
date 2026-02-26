package com.alibaba.aliexpresshd.firebase;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4165c;
import com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4167e;
import com.aliexpress.aer.module.push.analytics.presentation.C7050b;
import com.aliexpress.module.push.service.IPushService;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import io.appmetrica.analytics.impl.C15856P2;
import io.appmetrica.analytics.impl.C16127aa;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p271hi.AbstractC15138b;
import p427n8.InterfaceC19399a;
import p488p8.C20102g;
import p548r9.AbstractC20694c;
import p736x8.C22931a;
import p736x8.C22938h;
import ru.mail.libverify.api.AbstractC21064g;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\rR\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010'¨\u0006)"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/AerFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "handleIntent", "(Landroid/content/Intent;)V", "Lcom/google/firebase/messaging/RemoteMessage;", "remoteMessage", "onMessageReceived", "(Lcom/google/firebase/messaging/RemoteMessage;)V", "", "token", "onNewToken", "(Ljava/lang/String;)V", "onDeletedMessages", "Landroid/os/Bundle;", "bundle", "d", "(Landroid/os/Bundle;)V", "e", "message", "f", "Lcom/alibaba/aliexpresshd/firebase/repositories/c;", "a", "Lcom/alibaba/aliexpresshd/firebase/repositories/c;", "firebaseTokenRepository", "Lcom/alibaba/aliexpresshd/firebase/repositories/e;", "b", "Lcom/alibaba/aliexpresshd/firebase/repositories/e;", "sendFirebaseMobileData", "Ln8/a;", "c", "Ln8/a;", "pushNotificationAnalytic", "Ls30/i;", "()Ls30/i;", "crashlytics", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AerFirebaseMessagingService extends FirebaseMessagingService {

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC4165c firebaseTokenRepository;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC4167e sendFirebaseMobileData;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC19399a pushNotificationAnalytic;

    /* renamed from: c */
    public final C21415i m17444c() {
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        return c21415iM68740b;
    }

    /* renamed from: d */
    public final void m17445d(Bundle bundle) {
        Map mapM52869a = AbstractC15138b.m52869a(bundle);
        String strJoinToString$default = CollectionsKt.joinToString$default(mapM52869a.entrySet(), " ", "{", "}", 0, null, null, 56, null);
        C22931a c22931a = C22931a.f67895a;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        String packageName = getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        boolean zM72730a = c22931a.m72730a(baseContext, packageName);
        C22938h c22938h = C22938h.f67907a;
        c22938h.m72753a("aer_firebase", "onPushMessageReceived");
        c22938h.m72753a("aer_firebase", "Application is " + (zM72730a ? C16127aa.f47294g : C15856P2.f46649g));
        c22938h.m72753a("aer_firebase", "pushMsg: " + strJoinToString$default);
        C7050b c7050b = C7050b.f22194a;
        String str = (String) mapM52869a.get("pushMsgId");
        if (str == null) {
            str = "";
        }
        c7050b.m26898d(str, zM72730a);
        InterfaceC19399a interfaceC19399a = this.pushNotificationAnalytic;
        if (interfaceC19399a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushNotificationAnalytic");
            interfaceC19399a = null;
        }
        interfaceC19399a.mo62161a(mapM52869a, zM72730a);
    }

    /* renamed from: e */
    public final void m17446e(RemoteMessage remoteMessage) {
        IPushService iPushService;
        if (remoteMessage.getNotification() == null || (iPushService = (IPushService) AbstractC20694c.getServiceInstance(IPushService.class)) == null) {
            return;
        }
        String str = remoteMessage.getData().get("url");
        RemoteMessage.Notification notification = remoteMessage.getNotification();
        String title = notification != null ? notification.getTitle() : null;
        RemoteMessage.Notification notification2 = remoteMessage.getNotification();
        iPushService.simpleCallNotification(this, str, title, notification2 != null ? notification2.getBody() : null, remoteMessage.getData());
    }

    /* renamed from: f */
    public final void m17447f(RemoteMessage message) {
        if (message.getOriginalPriority() == message.getPriority()) {
            return;
        }
        m17444c().m68742d("original priority: " + message.getOriginalPriority());
        m17444c().m68742d("priority: " + message.getPriority());
        m17444c().m68742d("data: " + message.getData());
        m17444c().m68742d("message type: " + message.getMessageType());
        m17444c().m68743e(new IllegalStateException("AerFirebaseMessagingService deprioritization of message"));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService
    public void handleIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras != null && extras.containsKey("pushMsgId") && intent.getStringExtra(Constants.MessageNotificationKeys.LINK) == null && intent.getStringExtra(Constants.MessageNotificationKeys.LINK_ANDROID) == null) {
            intent.putExtra(Constants.MessageNotificationKeys.LINK_ANDROID, extras.getString("url"));
        }
        super.handleIntent(intent);
        C22938h.f67907a.m72753a("aer_firebase", "handleIndent");
        if (extras == null || !extras.containsKey("pushMsgId")) {
            return;
        }
        m17445d(extras);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C22938h.f67907a.m72753a("aer_firebase", "onCreate");
        this.firebaseTokenRepository = C20102g.m64460r();
        this.sendFirebaseMobileData = C20102g.m64463u();
        this.pushNotificationAnalytic = C20102g.m64462t();
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onDeletedMessages() {
        m17444c().m68743e(new IllegalStateException("onDeletedMessages called in AerFirebaseMessagingService"));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        C22938h.f67907a.m72753a("aer_firebase", "onMessageReceived " + remoteMessage.getFrom());
        m17447f(remoteMessage);
        m17446e(remoteMessage);
        AbstractC21064g.m67478c(this, remoteMessage.getFrom(), remoteMessage.getData());
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        InterfaceC4165c interfaceC4165c = this.firebaseTokenRepository;
        if (interfaceC4165c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firebaseTokenRepository");
            interfaceC4165c = null;
        }
        interfaceC4165c.mo17534c(token);
        InterfaceC4167e interfaceC4167e = this.sendFirebaseMobileData;
        if (interfaceC4167e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendFirebaseMobileData");
            interfaceC4167e = null;
        }
        InterfaceC4167e.a.m17535a(interfaceC4167e, false, 1, null);
        C22938h.f67907a.m72753a("aer_firebase", "onNewToken " + token);
        AbstractC21064g.m67484i(this);
    }
}
