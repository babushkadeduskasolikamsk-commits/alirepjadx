package ru.mail.libverify.p573h;

import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.ipc.IpcMessageService;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;

/* renamed from: ru.mail.libverify.h.k */
/* loaded from: classes6.dex */
public final class HandlerC21141k extends AbstractHandlerC21131a {

    /* renamed from: e */
    public final String f62834e;

    /* renamed from: f */
    public final String f62835f;

    /* renamed from: g */
    public String f62836g;

    /* renamed from: ru.mail.libverify.h.k$a */
    public static class a implements InterfaceC21135e {

        /* renamed from: a */
        public final C21094q f62837a;

        /* renamed from: b */
        public final String f62838b;

        /* renamed from: c */
        public final String f62839c;

        public a(C21094q c21094q, String str, String str2) {
            this.f62837a = c21094q;
            this.f62838b = str;
            this.f62839c = str2;
        }

        @Override // ru.mail.libverify.p573h.InterfaceC21135e
        /* renamed from: a */
        public final Class mo67970a() {
            return IpcMessageService.class;
        }

        @Override // ru.mail.libverify.p573h.InterfaceC21135e
        /* renamed from: b */
        public final AbstractHandlerC21131a mo67971b() {
            return new HandlerC21141k(this.f62837a, this.f62838b, this.f62839c);
        }
    }

    @Override // ru.mail.libverify.p573h.AbstractHandlerC21131a
    /* renamed from: d */
    public final void mo67969d() throws RemoteException {
        try {
            Messenger messenger = this.f62809b;
            Message messageObtain = Message.obtain(this, 1);
            messageObtain.replyTo = m67967b();
            messageObtain.setData(new Bundle());
            messenger.send(messageObtain);
        } catch (Exception e11) {
            AbstractC15131a.m52858g("SmsTextClientHandler", "postDataToService", e11);
        }
    }

    /* renamed from: e */
    public final boolean m67990e(Message message) {
        String string = message.getData().getString("data");
        if (TextUtils.isEmpty(string)) {
            AbstractC15131a.m52857f("SmsTextClientHandler", "validateGetSessionsAckMessage can't parse empty ids");
            return false;
        }
        String[] strArrSplit = string.split(",");
        for (int i11 = 0; i11 < strArrSplit.length && i11 < 5; i11++) {
            if (this.f62836g == null) {
                this.f62836g = AbstractC21229m.m68292v(this.f62834e);
            }
            if (TextUtils.equals(this.f62836g, strArrSplit[i11])) {
                AbstractC15131a.m52863l("SmsTextClientHandler", "validateGetSessionsAckMessage found requested session id %s", this.f62834e);
                return true;
            }
        }
        AbstractC15131a.m52859h("SmsTextClientHandler", "validateGetSessionsAckMessage session id %s not found", this.f62834e);
        return false;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws RemoteException {
        if (m67968c()) {
            return;
        }
        super.handleMessage(message);
        if (message == null) {
            return;
        }
        AbstractC15131a.m52863l("SmsTextClientHandler", "handleMessage %s", message.toString());
        int i11 = message.what;
        if (i11 != 2) {
            if (i11 == 4) {
                this.f62808a.m67989a(true);
                return;
            }
            AbstractC21222f.m68250c("SmsTextClientHandler", "handleMessage", new IllegalArgumentException("Can't process message with type " + message.what));
            this.f62808a.m67989a(false);
            return;
        }
        AbstractC15131a.m52861j("SmsTextClientHandler", "processGetSessionsAckMessage");
        try {
        } catch (Exception e11) {
            AbstractC15131a.m52858g("SmsTextClientHandler", "processGetSessionsAckMessage", e11);
        }
        if (!m67990e(message)) {
            AbstractC15131a.m52857f("SmsTextClientHandler", "processGetSessionsAckMessage - received message is not valid");
            this.f62808a.m67989a(false);
            return;
        }
        Messenger messenger = this.f62809b;
        Message messageObtain = Message.obtain(this, 3);
        messageObtain.replyTo = m67967b();
        Bundle bundle = new Bundle();
        bundle.putString("data", this.f62835f);
        if (this.f62836g == null) {
            this.f62836g = AbstractC21229m.m68292v(this.f62834e);
        }
        bundle.putString("receiver", this.f62836g);
        messageObtain.setData(bundle);
        messenger.send(messageObtain);
    }

    public HandlerC21141k(C21094q c21094q, String str, String str2) {
        super(c21094q);
        this.f62834e = str;
        this.f62835f = str2;
    }
}
