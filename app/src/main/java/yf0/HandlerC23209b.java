package yf0;

import android.os.Message;
import android.text.TextUtils;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import hh0.AbstractC15131a;
import ru.mail.libverify.api.InterfaceC21073j;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import uf0.InterfaceC22225d;

/* renamed from: yf0.b */
/* loaded from: classes6.dex */
public final class HandlerC23209b extends AbstractHandlerC23208a {
    public HandlerC23209b(InterfaceC22225d interfaceC22225d, InterfaceC21073j interfaceC21073j) {
        super(interfaceC22225d, interfaceC21073j);
    }

    @Override // yf0.AbstractHandlerC23208a
    /* renamed from: b */
    public final void mo73541b(Message message) {
        AbstractC15131a.m52863l("IpcNotifyHandler", "handleMessage %s", message.toString());
        int i11 = message.what;
        if (i11 == 5) {
            try {
                String string = message.getData().getString("data");
                long j11 = message.getData().getLong(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP);
                if (TextUtils.isEmpty(string)) {
                    AbstractC15131a.m52857f("IpcNotifyHandler", "serverNotificationId can't be empty");
                    return;
                } else {
                    AbstractC15131a.m52863l("IpcNotifyHandler", "process cancel message from %s", string);
                    this.f69157a.mo52131a(AbstractC21235e.m68296b(EnumC21234a.SERVICE_IPC_CANCEL_NOTIFICATION_RECEIVED, string, Long.valueOf(j11)));
                    return;
                }
            } catch (Exception e11) {
                AbstractC15131a.m52858g("IpcNotifyHandler", "process cancel message failed", e11);
                return;
            }
        }
        if (i11 == 6) {
            try {
                String string2 = message.getData().getString("data");
                if (TextUtils.isEmpty(string2)) {
                    AbstractC15131a.m52857f("IpcNotifyHandler", "fetcher package name can't be empty");
                    return;
                } else {
                    AbstractC15131a.m52863l("IpcNotifyHandler", "fetcher started from %s", string2);
                    this.f69157a.mo52131a(AbstractC21235e.m68295a(EnumC21234a.SERVICE_IPC_FETCHER_STARTED_RECEIVED, string2));
                    return;
                }
            } catch (Exception e12) {
                AbstractC15131a.m52858g("IpcNotifyHandler", "process fetcher started message failed", e12);
                return;
            }
        }
        if (i11 != 7) {
            AbstractC15131a.m52857f("IpcNotifyHandler", "Can't process message with type " + message.what);
            return;
        }
        try {
            String string3 = message.getData().getString("data");
            if (TextUtils.isEmpty(string3)) {
                AbstractC15131a.m52857f("IpcNotifyHandler", "fetcher package name can't be empty");
            } else {
                AbstractC15131a.m52863l("IpcNotifyHandler", "fetcher stopped from %s", string3);
                this.f69157a.mo52131a(AbstractC21235e.m68295a(EnumC21234a.SERVICE_IPC_FETCHER_STOPPED_RECEIVED, string3));
            }
        } catch (Exception e13) {
            AbstractC15131a.m52858g("IpcNotifyHandler", "process fetcher stopped message failed", e13);
        }
    }
}
