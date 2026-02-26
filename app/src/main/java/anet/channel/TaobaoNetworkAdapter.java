package anet.channel;

import anet.channel.C3010c;
import anet.channel.entity.ENV;
import anet.channel.strategy.C3056l;
import anet.channel.strategy.ConnProtocol;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p051c5.C3602a;
import p178e5.AbstractC14154d;
import p601s5.AbstractC21441n;
import p601s5.C21434g;
import p698w5.AbstractC22676a;
import p698w5.InterfaceC22677b;

/* loaded from: classes3.dex */
public class TaobaoNetworkAdapter implements Serializable {
    private static final String TAG = "awcn.TaobaoNetworkAdapter";
    public static AtomicBoolean isInited = new AtomicBoolean();

    /* renamed from: anet.channel.TaobaoNetworkAdapter$a */
    public static class RunnableC3007a implements Runnable {

        /* renamed from: anet.channel.TaobaoNetworkAdapter$a$a */
        public class a implements InterfaceC22677b {
            public a() {
            }

            @Override // p698w5.InterfaceC22677b
            /* renamed from: a */
            public boolean mo14093a(String str, Map map) {
                return "weex".equals(map.get("f-refer"));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3602a c3602a = new C3602a();
                c3602a.m15698c();
                AbstractC22676a.m72233a(c3602a, new a(), 1);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void init(android.content.Context r13, java.util.HashMap<java.lang.String, java.lang.Object> r14) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: anet.channel.TaobaoNetworkAdapter.init(android.content.Context, java.util.HashMap):void");
    }

    private static void registerPresetSession(String str, String str2, ConnProtocol connProtocol, boolean z11, boolean z12) {
        C3056l.m14352b().m14354c(str, connProtocol);
        if (z11) {
            if (!z12) {
                SessionCenter.getInstance(new C3010c.a().m14141c(str2).m14143e(ENV.ONLINE).m14139a()).registerSessionInfo(C3024k.m14218a(str, z11, false, null, null, null));
            } else {
                SessionCenter.getInstance(new C3010c.a().m14141c(str2).m14143e(ENV.ONLINE).m14139a()).get(C21434g.m68817g(AbstractC21441n.m68856e("https", "://", str)), AbstractC14154d.f41843a, 0L);
            }
        }
    }
}
