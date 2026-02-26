package ru.mail.libverify.p573h;

import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import hh0.AbstractC15131a;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.ipc.IpcNotificationService;

/* renamed from: ru.mail.libverify.h.b */
/* loaded from: classes6.dex */
public final class HandlerC21132b extends AbstractHandlerC21131a {

    /* renamed from: e */
    public final String f62812e;

    /* renamed from: f */
    public final long f62813f;

    /* renamed from: ru.mail.libverify.h.b$a */
    public static class a implements InterfaceC21135e {

        /* renamed from: a */
        public final C21094q f62814a;

        /* renamed from: b */
        public final long f62815b;

        /* renamed from: c */
        public final String f62816c;

        public a(C21094q c21094q, String str, long j11) {
            this.f62814a = c21094q;
            this.f62816c = str;
            this.f62815b = j11;
        }

        @Override // ru.mail.libverify.p573h.InterfaceC21135e
        /* renamed from: a */
        public final Class mo67970a() {
            return IpcNotificationService.class;
        }

        @Override // ru.mail.libverify.p573h.InterfaceC21135e
        /* renamed from: b */
        public final AbstractHandlerC21131a mo67971b() {
            return new HandlerC21132b(this.f62814a, this.f62816c, this.f62815b);
        }
    }

    @Override // ru.mail.libverify.p573h.AbstractHandlerC21131a
    /* renamed from: d */
    public final void mo67969d() throws RemoteException {
        try {
            Messenger messenger = this.f62809b;
            String str = this.f62812e;
            Message messageObtain = Message.obtain(this, 5);
            messageObtain.replyTo = m67967b();
            Bundle bundle = new Bundle();
            bundle.putString("data", str);
            bundle.putLong(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, this.f62813f);
            messageObtain.setData(bundle);
            messenger.send(messageObtain);
            this.f62808a.m67989a(true);
        } catch (Exception e11) {
            AbstractC15131a.m52858g("CancelNotification", "postDataToService", e11);
        }
    }

    public HandlerC21132b(C21094q c21094q, String str, long j11) {
        super(c21094q);
        this.f62812e = str;
        this.f62813f = j11;
    }
}
