package p831zy;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import az.AbstractC3107a;
import az.AbstractC3116j;
import az.AbstractC3117k;
import az.AbstractC3118l;
import az.AbstractC3119m;
import az.AbstractC3120n;
import az.AbstractC3121o;
import az.AbstractC3122p;
import bz.AbstractC3478i;
import bz.C3477h;
import com.adjust.sdk.Constants;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.ComplianceData;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.firebase.encoders.EncodingException;
import cz.AbstractC13859e;
import cz.InterfaceC13865k;
import e40.InterfaceC14144a;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p233fz.AbstractC14656a;
import p251gz.AbstractC14979b;
import p251gz.InterfaceC14978a;
import p251gz.InterfaceC14980c;
import p402lz.InterfaceC19001a;
import p797yy.C23271c;
import p831zy.C23457d;

/* renamed from: zy.d */
/* loaded from: classes.dex */
public final class C23457d implements InterfaceC13865k {

    /* renamed from: a */
    public final InterfaceC14144a f69886a;

    /* renamed from: b */
    public final ConnectivityManager f69887b;

    /* renamed from: c */
    public final Context f69888c;

    /* renamed from: d */
    public final URL f69889d;

    /* renamed from: e */
    public final InterfaceC19001a f69890e;

    /* renamed from: f */
    public final InterfaceC19001a f69891f;

    /* renamed from: g */
    public final int f69892g;

    /* renamed from: zy.d$a */
    public static final class a {

        /* renamed from: a */
        public final URL f69893a;

        /* renamed from: b */
        public final AbstractC3116j f69894b;

        /* renamed from: c */
        public final String f69895c;

        public a(URL url, AbstractC3116j abstractC3116j, String str) {
            this.f69893a = url;
            this.f69894b = abstractC3116j;
            this.f69895c = str;
        }

        /* renamed from: a */
        public a m74227a(URL url) {
            return new a(url, this.f69894b, this.f69895c);
        }
    }

    /* renamed from: zy.d$b */
    public static final class b {

        /* renamed from: a */
        public final int f69896a;

        /* renamed from: b */
        public final URL f69897b;

        /* renamed from: c */
        public final long f69898c;

        public b(int i11, URL url, long j11) {
            this.f69896a = i11;
            this.f69897b = url;
            this.f69898c = j11;
        }
    }

    public C23457d(Context context, InterfaceC19001a interfaceC19001a, InterfaceC19001a interfaceC19001a2, int i11) {
        this.f69886a = AbstractC3116j.m14544b();
        this.f69888c = context;
        this.f69887b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f69889d = m74224n(C23454a.f69877c);
        this.f69890e = interfaceC19001a2;
        this.f69891f = interfaceC19001a;
        this.f69892g = i11;
    }

    /* renamed from: d */
    public static /* synthetic */ a m74216d(a aVar, b bVar) {
        URL url = bVar.f69897b;
        if (url == null) {
            return null;
        }
        AbstractC14656a.m51651b("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.m74227a(bVar.f69897b);
    }

    /* renamed from: f */
    public static String m74217f(Context context) {
        String simOperator = m74221k(context).getSimOperator();
        return simOperator != null ? simOperator : "";
    }

    /* renamed from: g */
    public static int m74218g(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return NetworkConnectionInfo.MobileSubtype.COMBINED.getValue();
        }
        if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    /* renamed from: h */
    public static int m74219h(NetworkInfo networkInfo) {
        return networkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : networkInfo.getType();
    }

    /* renamed from: i */
    public static int m74220i(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e11) {
            AbstractC14656a.m51653d("CctTransportBackend", "Unable to find version code for package", e11);
            return -1;
        }
    }

    /* renamed from: k */
    public static TelephonyManager m74221k(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* renamed from: l */
    public static long m74222l() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* renamed from: m */
    public static InputStream m74223m(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    /* renamed from: n */
    public static URL m74224n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e11) {
            throw new IllegalArgumentException("Invalid url: " + str, e11);
        }
    }

    @Override // cz.InterfaceC13865k
    /* renamed from: a */
    public AbstractC3478i mo49172a(AbstractC3478i abstractC3478i) {
        NetworkInfo activeNetworkInfo = this.f69887b.getActiveNetworkInfo();
        return abstractC3478i.m15427p().m15428a("sdk-version", Build.VERSION.SDK_INT).m15430c("model", Build.MODEL).m15430c("hardware", Build.HARDWARE).m15430c("device", Build.DEVICE).m15430c("product", Build.PRODUCT).m15430c("os-uild", Build.ID).m15430c(CommonUrlParts.MANUFACTURER, Build.MANUFACTURER).m15430c("fingerprint", Build.FINGERPRINT).m15429b("tz-offset", m74222l()).m15428a("net-type", m74219h(activeNetworkInfo)).m15428a("mobile-subtype", m74218g(activeNetworkInfo)).m15430c("country", Locale.getDefault().getCountry()).m15430c(CommonUrlParts.LOCALE, Locale.getDefault().getLanguage()).m15430c("mcc_mnc", m74217f(this.f69888c)).m15430c("application_build", Integer.toString(m74220i(this.f69888c))).mo15383d();
    }

    @Override // cz.InterfaceC13865k
    /* renamed from: b */
    public BackendResponse mo49173b(AbstractC13859e abstractC13859e) {
        AbstractC3116j abstractC3116jM74226j = m74226j(abstractC13859e);
        URL urlM74224n = this.f69889d;
        if (abstractC13859e.mo49151c() != null) {
            try {
                C23454a c23454aM74211c = C23454a.m74211c(abstractC13859e.mo49151c());
                strM74213d = c23454aM74211c.m74213d() != null ? c23454aM74211c.m74213d() : null;
                if (c23454aM74211c.m74214e() != null) {
                    urlM74224n = m74224n(c23454aM74211c.m74214e());
                }
            } catch (IllegalArgumentException unused) {
                return BackendResponse.m33592a();
            }
        }
        try {
            b bVar = (b) AbstractC14979b.m52389a(5, new a(urlM74224n, abstractC3116jM74226j, strM74213d), new InterfaceC14978a() { // from class: zy.b
                @Override // p251gz.InterfaceC14978a
                public final Object apply(Object obj) {
                    return this.f69885a.m74225e((C23457d.a) obj);
                }
            }, new InterfaceC14980c() { // from class: zy.c
                @Override // p251gz.InterfaceC14980c
                /* renamed from: a */
                public final Object mo52390a(Object obj, Object obj2) {
                    return C23457d.m74216d((C23457d.a) obj, (C23457d.b) obj2);
                }
            });
            int i11 = bVar.f69896a;
            if (i11 == 200) {
                return BackendResponse.m33594e(bVar.f69898c);
            }
            if (i11 < 500 && i11 != 404) {
                return i11 == 400 ? BackendResponse.m33593d() : BackendResponse.m33592a();
            }
            return BackendResponse.m33595f();
        } catch (IOException e11) {
            AbstractC14656a.m51653d("CctTransportBackend", "Could not make request to the backend", e11);
            return BackendResponse.m33595f();
        }
    }

    /* renamed from: e */
    public final b m74225e(a aVar) throws IOException {
        AbstractC14656a.m51655f("CctTransportBackend", "Making request to: %s", aVar.f69893a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f69893a.openConnection();
        httpURLConnection.setConnectTimeout(SnsAuthErrorInfo.VK_AUTH_FAILED_GET_TOKEN_FAILED);
        httpURLConnection.setReadTimeout(this.f69892g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", MimeType.JSON);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f69895c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f69886a.mo50070a(aVar.f69894b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    AbstractC14656a.m51655f("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    AbstractC14656a.m51651b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    AbstractC14656a.m51651b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM74223m = m74223m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, AbstractC3122p.m14555b(new BufferedReader(new InputStreamReader(inputStreamM74223m))).mo14542c());
                            if (inputStreamM74223m != null) {
                                inputStreamM74223m.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } finally {
                        }
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } finally {
                }
            } catch (Throwable th4) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                }
                throw th4;
            }
        } catch (EncodingException e11) {
            e = e11;
            AbstractC14656a.m51653d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (ConnectException e12) {
            e = e12;
            AbstractC14656a.m51653d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e13) {
            e = e13;
            AbstractC14656a.m51653d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e14) {
            e = e14;
            AbstractC14656a.m51653d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    /* renamed from: j */
    public final AbstractC3116j m74226j(AbstractC13859e abstractC13859e) {
        AbstractC3120n.a aVarM14550l;
        HashMap map = new HashMap();
        for (AbstractC3478i abstractC3478i : abstractC13859e.mo49150b()) {
            String strMo15381n = abstractC3478i.mo15381n();
            if (map.containsKey(strMo15381n)) {
                ((List) map.get(strMo15381n)).add(abstractC3478i);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(abstractC3478i);
                map.put(strMo15381n, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            AbstractC3478i abstractC3478i2 = (AbstractC3478i) ((List) entry.getValue()).get(0);
            AbstractC3121o.a aVarMo14535b = AbstractC3121o.m14551a().mo14539f(QosTier.DEFAULT).mo14540g(this.f69891f.mo60954a()).mo14541h(this.f69890e.mo60954a()).mo14535b(ClientInfo.m33564a().mo33569c(ClientInfo.ClientType.ANDROID_FIREBASE).mo33568b(AbstractC3107a.m14470a().mo14495m(Integer.valueOf(abstractC3478i2.m15424i("sdk-version"))).mo14492j(abstractC3478i2.m15423b("model")).mo14488f(abstractC3478i2.m15423b("hardware")).mo14486d(abstractC3478i2.m15423b("device")).mo14494l(abstractC3478i2.m15423b("product")).mo14493k(abstractC3478i2.m15423b("os-uild")).mo14490h(abstractC3478i2.m15423b(CommonUrlParts.MANUFACTURER)).mo14487e(abstractC3478i2.m15423b("fingerprint")).mo14485c(abstractC3478i2.m15423b("country")).mo14489g(abstractC3478i2.m15423b(CommonUrlParts.LOCALE)).mo14491i(abstractC3478i2.m15423b("mcc_mnc")).mo14484b(abstractC3478i2.m15423b("application_build")).mo14483a()).mo33567a());
            try {
                aVarMo14535b.m14552i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarMo14535b.m14553j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (AbstractC3478i abstractC3478i3 : (List) entry.getValue()) {
                C3477h c3477hMo15375e = abstractC3478i3.mo15375e();
                C23271c c23271cM15421b = c3477hMo15375e.m15421b();
                if (c23271cM15421b.equals(C23271c.m73650b("proto"))) {
                    aVarM14550l = AbstractC3120n.m14550l(c3477hMo15375e.m15420a());
                } else if (c23271cM15421b.equals(C23271c.m73650b("json"))) {
                    aVarM14550l = AbstractC3120n.m14549k(new String(c3477hMo15375e.m15420a(), Charset.forName(Constants.ENCODING)));
                } else {
                    AbstractC14656a.m51656g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", c23271cM15421b);
                }
                aVarM14550l.mo14520d(abstractC3478i3.mo15376f()).mo14521e(abstractC3478i3.mo15382o()).mo14526j(abstractC3478i3.m15425j("tz-offset")).mo14523g(NetworkConnectionInfo.m33576a().mo33581c(NetworkConnectionInfo.NetworkType.forNumber(abstractC3478i3.m15424i("net-type"))).mo33580b(NetworkConnectionInfo.MobileSubtype.forNumber(abstractC3478i3.m15424i("mobile-subtype"))).mo33579a());
                if (abstractC3478i3.mo15374d() != null) {
                    aVarM14550l.mo14519c(abstractC3478i3.mo15374d());
                }
                if (abstractC3478i3.mo15379l() != null) {
                    aVarM14550l.mo14518b(ComplianceData.m33570a().mo33574b(AbstractC3119m.m14547a().mo14507b(AbstractC3118l.m14546a().mo14504b(abstractC3478i3.mo15379l()).mo14503a()).mo14506a()).mo33575c(ComplianceData.ProductIdOrigin.EVENT_OVERRIDE).mo33573a());
                }
                if (abstractC3478i3.mo15377g() != null || abstractC3478i3.mo15378h() != null) {
                    AbstractC3117k.a aVarM14545a = AbstractC3117k.m14545a();
                    if (abstractC3478i3.mo15377g() != null) {
                        aVarM14545a.mo14500b(abstractC3478i3.mo15377g());
                    }
                    if (abstractC3478i3.mo15378h() != null) {
                        aVarM14545a.mo14501c(abstractC3478i3.mo15378h());
                    }
                    aVarM14550l.mo14522f(aVarM14545a.mo14499a());
                }
                arrayList3.add(aVarM14550l.mo14517a());
            }
            aVarMo14535b.mo14536c(arrayList3);
            arrayList2.add(aVarMo14535b.mo14534a());
        }
        return AbstractC3116j.m14543a(arrayList2);
    }

    public C23457d(Context context, InterfaceC19001a interfaceC19001a, InterfaceC19001a interfaceC19001a2) {
        this(context, interfaceC19001a, interfaceC19001a2, 130000);
    }
}
