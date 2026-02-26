package yf0;

import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.mail.libverify.api.InterfaceC21073j;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import uf0.InterfaceC22225d;

/* renamed from: yf0.c */
/* loaded from: classes6.dex */
public final class HandlerC23210c extends AbstractHandlerC23208a {
    public HandlerC23210c(InterfaceC22225d interfaceC22225d, InterfaceC21073j interfaceC21073j) {
        super(interfaceC22225d, interfaceC21073j);
    }

    @Override // yf0.AbstractHandlerC23208a
    /* renamed from: b */
    public final void mo73541b(Message message) throws RemoteException {
        AbstractC15131a.m52863l("SmsTextServiceHandler", "handleMessage %s", message.toString());
        int i11 = message.what;
        if (i11 == 1) {
            AbstractC15131a.m52861j("SmsTextServiceHandler", "processGetSessionsMessage");
            ArrayList arrayListMo67497c = this.f69158b.mo67497c();
            if (arrayListMo67497c.isEmpty()) {
                AbstractC15131a.m52857f("SmsTextServiceHandler", "processGetSessionsMessage skipped");
                return;
            }
            try {
                message.replyTo.send(m73542c(arrayListMo67497c));
                return;
            } catch (Exception e11) {
                AbstractC15131a.m52858g("SmsTextServiceHandler", "processGetSessionsMessage", e11);
                return;
            }
        }
        if (i11 != 3) {
            AbstractC21222f.m68250c("SmsTextServiceHandler", "handleMessage", new IllegalArgumentException("Can't process message with type " + message.what));
            return;
        }
        try {
            String string = message.getData().getString("data");
            String string2 = message.getData().getString("receiver");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                AbstractC15131a.m52863l("SmsTextServiceHandler", "processPostSmsTextMessage sms %s for receiver %s", string, string2);
                this.f69157a.mo52131a(AbstractC21235e.m68296b(EnumC21234a.SERVICE_IPC_SMS_MESSAGE_RECEIVED, string2, string));
                Messenger messenger = message.replyTo;
                Message messageObtain = Message.obtain(this, 4);
                messageObtain.replyTo = m73540a();
                messageObtain.setData(new Bundle());
                messenger.send(messageObtain);
                return;
            }
            AbstractC15131a.m52857f("SmsTextServiceHandler", "processPostSmsTextMessage smsText and receiver shouldn't be empty");
        } catch (Exception e12) {
            AbstractC15131a.m52858g("SmsTextServiceHandler", "processPostSmsTextMessage", e12);
        }
    }

    /* renamed from: c */
    public final Message m73542c(List list) {
        Message messageObtain = Message.obtain(this, 2);
        messageObtain.replyTo = m73540a();
        Bundle bundle = new Bundle();
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb2.length() != 0) {
                sb2.append(",");
            }
            sb2.append(AbstractC21229m.m68292v(str));
        }
        bundle.putString("data", sb2.toString());
        messageObtain.setData(bundle);
        return messageObtain;
    }
}
