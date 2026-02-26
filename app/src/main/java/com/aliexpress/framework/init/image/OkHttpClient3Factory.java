package com.aliexpress.framework.init.image;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpress.painter.cache.dns.C4093a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.AbstractC19727q;
import okhttp3.C19687a0;
import okhttp3.C19719j;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19697i;
import okhttp3.InterfaceC19726p;
import okhttp3.InterfaceC19766u;
import okhttp3.Protocol;
import okhttp3.internal.connection.RealConnection;
import p149d7.C13977a;
import p149d7.C13978b;
import p163dq.C14074a;
import p211f8.C14453b;
import p315j$.util.DesugarCollections;
import p670v7.InterfaceC22420a;

/* loaded from: classes.dex */
public class OkHttpClient3Factory implements InterfaceC22420a {

    /* renamed from: f */
    public static InterfaceC19726p f24442f = new C7929c();

    /* renamed from: a */
    public C19769x f24443a;

    /* renamed from: c */
    public volatile int f24445c;

    /* renamed from: b */
    public Map f24444b = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: d */
    public final AtomicInteger f24446d = new AtomicInteger(1);

    /* renamed from: e */
    public C19719j f24447e = new C19719j(30, 3600000, TimeUnit.MILLISECONDS);

    /* renamed from: com.aliexpress.framework.init.image.OkHttpClient3Factory$a */
    /* loaded from: classes4.dex */
    public class C7927a extends AbstractC19727q {
        public C7927a() {
        }

        @Override // okhttp3.AbstractC19727q
        /* renamed from: f */
        public void mo29862f(InterfaceC19693e interfaceC19693e) {
            super.mo29862f(interfaceC19693e);
        }

        @Override // okhttp3.AbstractC19727q
        /* renamed from: i */
        public void mo29863i(InterfaceC19693e interfaceC19693e, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
            C19770y c19770yMo62953b;
            C14453b c14453b = (interfaceC19693e == null || (c19770yMo62953b = interfaceC19693e.mo62953b()) == null || c19770yMo62953b.m63664j() == null || !(c19770yMo62953b.m63664j() instanceof C14453b)) ? null : (C14453b) c19770yMo62953b.m63664j();
            if (c14453b == null || inetSocketAddress == null || inetSocketAddress.getAddress().getHostAddress() == null) {
                return;
            }
            String str = C4093a.m17195n().m17207o() ? "httpdns" : "lookup";
            String hostAddress = inetSocketAddress.getAddress().getHostAddress();
            if (TextUtils.isEmpty(hostAddress)) {
                return;
            }
            c14453b.m50882a("ip", hostAddress);
            c14453b.m50882a("lookUpfrom", str);
        }
    }

    /* renamed from: com.aliexpress.framework.init.image.OkHttpClient3Factory$b */
    /* loaded from: classes4.dex */
    public class C7928b implements InterfaceC19766u {
        public C7928b() {
        }

        @Override // okhttp3.InterfaceC19766u
        public C19687a0 intercept(InterfaceC19766u.a aVar) {
            InterfaceC19697i interfaceC19697iMo57732c = aVar.mo57732c();
            if (interfaceC19697iMo57732c != null && (interfaceC19697iMo57732c instanceof RealConnection)) {
                RealConnection realConnection = (RealConnection) interfaceC19697iMo57732c;
                if (!realConnection.m63066s()) {
                    String strM63298i = interfaceC19697iMo57732c.mo62969b().m62930a().m62849l().m63298i();
                    ReuseObject reuseObjectM29854g = (ReuseObject) OkHttpClient3Factory.this.f24444b.get(strM63298i);
                    if (reuseObjectM29854g == null) {
                        OkHttpClient3Factory.this.f24444b.put(strM63298i, OkHttpClient3Factory.m29854g(realConnection));
                        byte[] bytes = C14074a.m49734c().getBytes("reuse", strM63298i);
                        synchronized ("reuse") {
                            OkHttpClient3Factory.this.f24445c = 0;
                        }
                        if (bytes != null && bytes.length > 0) {
                            Parcel parcelObtain = Parcel.obtain();
                            parcelObtain.unmarshall(bytes, 0, bytes.length);
                            parcelObtain.setDataPosition(0);
                            ReuseObject reuseObject = new ReuseObject(parcelObtain);
                            parcelObtain.recycle();
                            if (reuseObject.f24448a != realConnection.hashCode()) {
                                OkHttpClient3Factory.m29855j(strM63298i, reuseObject.f24449b, reuseObject.f24450c);
                            }
                        }
                    } else {
                        if (realConnection.hashCode() != reuseObjectM29854g.f24448a) {
                            OkHttpClient3Factory.m29855j(strM63298i, reuseObjectM29854g.f24449b, reuseObjectM29854g.f24450c);
                            synchronized ("reuse") {
                                OkHttpClient3Factory.this.f24445c = 0;
                            }
                            reuseObjectM29854g = OkHttpClient3Factory.m29854g(realConnection);
                            OkHttpClient3Factory.this.f24444b.put(strM63298i, reuseObjectM29854g);
                        } else {
                            synchronized ("reuse") {
                                reuseObjectM29854g.f24449b = realConnection.m63064q().m63154e();
                            }
                        }
                        int iM63154e = realConnection.m63064q().m63154e() / 10;
                        if (iM63154e > OkHttpClient3Factory.this.f24445c) {
                            synchronized ("reuse") {
                                OkHttpClient3Factory.this.f24445c = iM63154e;
                                AbstractC8190i.m30863a("OkHttpClientFactory", "reuse:" + realConnection.m63064q().m63154e(), new Object[0]);
                            }
                            Parcel parcelObtain2 = Parcel.obtain();
                            reuseObjectM29854g.writeToParcel(parcelObtain2, 0);
                            synchronized ("reuse") {
                                C14074a.m49734c().put("reuse", strM63298i, parcelObtain2.marshall());
                                C14074a.m49734c().flush();
                            }
                            parcelObtain2.recycle();
                        }
                    }
                    AbstractC8190i.m30863a("OkHttpClientFactory", Integer.toHexString(interfaceC19697iMo57732c.hashCode()) + " MultiplexedCount:" + realConnection.m63064q().m63154e(), new Object[0]);
                }
            }
            String str = C4093a.m17195n().m17207o() ? "httpdns" : "lookup";
            AbstractC8190i.m30863a("OkHttpClientFactory", "use connect by : " + str, new Object[0]);
            C19770y c19770yMo57731b = aVar.mo57731b();
            C19687a0 c19687a0Mo57730a = null;
            C14453b c14453b = (c19770yMo57731b.m63664j() == null || !(c19770yMo57731b.m63664j() instanceof C14453b)) ? null : (C14453b) c19770yMo57731b.m63664j();
            int andIncrement = OkHttpClient3Factory.this.f24446d.getAndIncrement();
            try {
                c19687a0Mo57730a = aVar.mo57730a(aVar.mo57731b());
                C19687a0 c19687a0M62873c = c19687a0Mo57730a.m62852E().m62872b(new C7932c(c19687a0Mo57730a.m62859a(), andIncrement)).m62873c();
                if (c14453b != null) {
                    c14453b.m50882a("ip", interfaceC19697iMo57732c.mo62969b().m62933d().getAddress().getHostAddress());
                    c14453b.m50882a("lookUpfrom", str);
                }
                return c19687a0M62873c;
            } finally {
            }
        }
    }

    /* renamed from: com.aliexpress.framework.init.image.OkHttpClient3Factory$c */
    public class C7929c implements InterfaceC19726p {
        @Override // okhttp3.InterfaceC19726p
        /* renamed from: a */
        public List mo29864a(String str) throws UnknownHostException {
            if (str == null) {
                throw new UnknownHostException("host == null");
            }
            InetAddress[] inetAddressArrM17201h = C4093a.m17195n().m17201h(str);
            if (inetAddressArrM17201h != null && inetAddressArrM17201h.length != 0) {
                return Arrays.asList(inetAddressArrM17201h);
            }
            throw new UnknownHostException("Unable to resolve host \"" + str + "\"");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016 A[PHI: r1
  0x0016: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v2 java.lang.String) binds: [B:5:0x0014, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.aliexpress.framework.init.image.OkHttpClient3Factory.ReuseObject m29854g(okhttp3.internal.connection.RealConnection r3) {
        /*
            okhttp3.Protocol r0 = r3.mo62968a()
            java.lang.String r0 = r0.getProtocol()
            if (r0 == 0) goto L23
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r1 = "h2"
            boolean r2 = r0.contains(r1)
            if (r2 == 0) goto L18
        L16:
            r0 = r1
            goto L23
        L18:
            java.lang.String r1 = "spdy"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L21
            goto L16
        L21:
            java.lang.String r0 = "other"
        L23:
            com.aliexpress.framework.init.image.OkHttpClient3Factory$ReuseObject r1 = new com.aliexpress.framework.init.image.OkHttpClient3Factory$ReuseObject
            int r2 = r3.hashCode()
            okhttp3.internal.connection.g r3 = r3.m63064q()
            int r3 = r3.m63154e()
            r1.<init>(r2, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.framework.init.image.OkHttpClient3Factory.m29854g(okhttp3.internal.connection.RealConnection):com.aliexpress.framework.init.image.OkHttpClient3Factory$ReuseObject");
    }

    /* renamed from: j */
    public static void m29855j(String str, int i11, String str2) {
        if (i11 <= 0) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("reusecount", i11 + "");
            map.put(Constants.KEY_HOST, str);
            map.put("protocol", str2);
            TrackUtil.onCommitEvent("IMAGE_PROTOCOL_RESUSE", map);
            AbstractC8190i.m30865c("OkHttpClientFactory", map.toString(), new Object[0]);
            synchronized ("reuse") {
                C14074a.m49734c().remove("reuse", str);
            }
        } catch (Throwable th2) {
            AbstractC8190i.m30865c("OkHttpClientFactory", th2.getMessage(), th2.getMessage());
        }
    }

    @Override // p670v7.InterfaceC22420a
    /* renamed from: b */
    public boolean mo29857b() {
        this.f24447e.m63172a();
        AbstractC8190i.m30863a("OkHttpClientFactory", "clearConnections", new Object[0]);
        return true;
    }

    @Override // p670v7.InterfaceC22420a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C19769x mo29856a() {
        if (this.f24443a == null) {
            synchronized (OkHttpClient3Factory.class) {
                try {
                    if (this.f24443a == null) {
                        C19769x.a aVarM63625W = new C19769x.a().m63623U(m29859i()).m63628b(new C7928b()).m63625W(C13977a.m49505b().m49506a(), new C13978b());
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        this.f24443a = aVarM63625W.m63633g(10000L, timeUnit).m63622T(20000L, timeUnit).m63636j(f24442f).m63631e(null).m63634h(this.f24447e).m63637k(new C7927a()).m63630d();
                    }
                } finally {
                }
            }
        }
        return this.f24443a;
    }

    /* renamed from: i */
    public final boolean m29859i() {
        return MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("painter", "retry_on_failure", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }

    /* loaded from: classes4.dex */
    public static class ReuseObject implements Parcelable {
        public static final Parcelable.Creator<ReuseObject> CREATOR = new C7926a();

        /* renamed from: a */
        public int f24448a;

        /* renamed from: b */
        public int f24449b;

        /* renamed from: c */
        public String f24450c;

        /* renamed from: com.aliexpress.framework.init.image.OkHttpClient3Factory$ReuseObject$a */
        public class C7926a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ReuseObject createFromParcel(Parcel parcel) {
                return new ReuseObject(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ReuseObject[] newArray(int i11) {
                return new ReuseObject[i11];
            }
        }

        public ReuseObject(int i11, int i12, String str) {
            this.f24448a = i11;
            this.f24449b = i12;
            this.f24450c = str;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f24448a);
            parcel.writeInt(this.f24449b);
            parcel.writeString(this.f24450c);
        }

        public ReuseObject(Parcel parcel) {
            this.f24448a = parcel.readInt();
            this.f24449b = parcel.readInt();
            this.f24450c = parcel.readString();
        }
    }
}
