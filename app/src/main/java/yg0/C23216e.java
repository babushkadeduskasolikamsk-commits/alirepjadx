package yg0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import dg0.C14047l;
import eh0.C14255b;
import eh0.C14256c;
import f90.InterfaceC14459a;
import gf0.AbstractC14834h;
import hh0.AbstractC15131a;
import hh0.AbstractC15136f;
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import p599s3.C21406a;
import qf0.AbstractC20472a;
import rg0.InterfaceC20816a;
import ru.mail.libverify.fetcher.FetcherService;
import ru.mail.libverify.p568c.C21121g;
import ru.mail.libverify.p579m.C21157d;
import ru.mail.libverify.p579m.InterfaceC21156c;
import ru.mail.libverify.p580n.InterfaceC21179e;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p588t.AbstractC21266x;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.libverify.storage.InstanceConfig;
import ru.mail.libverify.utils.BatteryLevelReceiver;
import ru.mail.libverify.utils.ScreenStateReceiver;
import ru.mail.libverify.utils.network.NetworkCheckService;
import ru.mail.verify.core.storage.InstanceConfig$PropertyType;
import ru.mail.verify.core.utils.json.JsonParseException;
import sf0.C21529a;
import sf0.InterfaceC21531c;
import tf0.AbstractC21855a;
import uf0.InterfaceC22236o;
import vf0.InterfaceC22497a;
import vg0.AbstractC22499a;
import xf0.C22984b;
import xf0.InterfaceC22983a;

/* renamed from: yg0.e */
/* loaded from: classes6.dex */
public class C23216e extends AbstractC20472a implements InterfaceC21267y {

    /* renamed from: A */
    public volatile HashMap f69173A;

    /* renamed from: o */
    public final InterfaceC14459a f69174o;

    /* renamed from: p */
    public final InterfaceC14459a f69175p;

    /* renamed from: q */
    public final InterfaceC14459a f69176q;

    /* renamed from: r */
    public final InterfaceC14459a f69177r;

    /* renamed from: s */
    public final InterfaceC14459a f69178s;

    /* renamed from: t */
    public final InterfaceC14459a f69179t;

    /* renamed from: u */
    public final InterfaceC14459a f69180u;

    /* renamed from: v */
    public final C21121g f69181v;

    /* renamed from: w */
    public volatile String f69182w;

    /* renamed from: x */
    public volatile C23218g f69183x;

    /* renamed from: y */
    public volatile C21157d f69184y;

    /* renamed from: z */
    public volatile C23220i f69185z;

    public C23216e(Context context, C21121g c21121g, InterfaceC14459a interfaceC14459a, InterfaceC14459a interfaceC14459a2, InterfaceC14459a interfaceC14459a3, InterfaceC14459a interfaceC14459a4, InterfaceC14459a interfaceC14459a5, InterfaceC14459a interfaceC14459a6, InterfaceC14459a interfaceC14459a7, InterfaceC14459a interfaceC14459a8) {
        super(context, interfaceC14459a5);
        this.f69174o = interfaceC14459a4;
        this.f69181v = c21121g;
        this.f69175p = interfaceC14459a3;
        this.f69176q = interfaceC14459a2;
        this.f69177r = interfaceC14459a;
        this.f69178s = interfaceC14459a6;
        this.f69179t = interfaceC14459a7;
        this.f69180u = interfaceC14459a8;
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: a */
    public final void mo68326a(Object obj, boolean z11, int i11) {
        AbstractC15136f.m52867c(this.f60212m, obj, z11);
        if (m73556u().m70873d("instance_broadcast_on_demand")) {
            AbstractC23212a.m73545b(this.f60212m, obj, i11);
        }
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: b */
    public final boolean mo68330b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ((InterfaceC20816a) this.f60213n.get()).mo50320d("instance_api_proxy_domain", str).commit();
        return true;
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: c */
    public final InterfaceC20816a mo68331c() {
        return (InterfaceC20816a) this.f60213n.get();
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final boolean checkInstanceHasNewerVersion(String str) {
        return C14255b.m50332d(this.f60212m, str);
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: d */
    public final C14047l mo68332d() {
        return AbstractC23219h.m73562a(this.f60212m);
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final String decryptServerMessage(String str, String str2) {
        return m73557v().m73560b(str, str2);
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: e */
    public final void mo68333e() {
        ((InterfaceC20816a) this.f60213n.get()).removeValue("instance_api_proxy_domain").commit();
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: f */
    public final void mo68334f() {
        if (m73556u().m70873d("instance_broadcast_on_demand")) {
            AbstractC23212a.m73545b(this.f60212m, FetcherService.class, 56);
        }
        AbstractC21855a.m69836a(this.f60212m);
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: g */
    public final void mo68335g() {
        AbstractC15131a.m52861j("InstanceData", "prepare internal members");
        ScreenStateReceiver.m68349b(this.f60212m);
        getId();
        getStringProperty(InstanceConfig$PropertyType.ADVERTISING_ID);
        getStringProperty(InstanceConfig$PropertyType.SYSTEM_ID);
        getServerKey();
        m73556u().m73564e();
    }

    public Map getApiEndpoints() {
        HashMap map = this.f69173A;
        if (map != null) {
            return map;
        }
        String value = ((InterfaceC20816a) this.f60213n.get()).getValue("instance_api_endpoints");
        if (this.f69173A == null) {
            synchronized (this) {
                try {
                    if (this.f69173A == null) {
                        if (TextUtils.isEmpty(value)) {
                            this.f69173A = new HashMap();
                        } else {
                            this.f69173A = AbstractC22499a.m71807n(value, String.class);
                        }
                    }
                } catch (JsonParseException e11) {
                    AbstractC15131a.m52858g("InstanceData", "failed to restore api endpoints", e11);
                    ((InterfaceC20816a) this.f60213n.get()).removeValue("instance_api_endpoints").commit();
                    this.f69173A = new HashMap();
                } finally {
                }
            }
        }
        return this.f69173A;
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final String getApiProxyDomain() {
        return ((InterfaceC20816a) this.f60213n.get()).getValue("instance_api_proxy_domain");
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final String getApplicationKey() {
        return this.f69181v.m67768b();
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final String getApplicationName() {
        return this.f69181v.m67769d();
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final String getExtendedPhoneInfo() {
        if (m73556u().m70873d("instance_send_call_stats")) {
            return AbstractC21266x.m68317b(this, (InterfaceC22236o) this.f69174o.get(), (InterfaceC21179e) this.f69180u.get());
        }
        return null;
    }

    public String getHashedId() {
        if (this.f69182w == null) {
            synchronized (this) {
                try {
                    if (this.f69182w == null) {
                        this.f69182w = AbstractC21229m.m68292v(getId());
                    }
                } finally {
                }
            }
        }
        return this.f69182w;
    }

    public String getId() {
        return AbstractC23214c.m73552h(this.f60212m);
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final InterfaceC21156c getKnownSmsFinder() {
        if (this.f69184y == null) {
            synchronized (this) {
                try {
                    if (this.f69184y == null) {
                        this.f69184y = new C21157d(this.f60212m);
                    }
                } finally {
                }
            }
        }
        return this.f69184y;
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final InterfaceC22236o getNetwork() {
        return (InterfaceC22236o) this.f69174o.get();
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final PhoneNumberUtil getPhoneNumberUtil() {
        return (PhoneNumberUtil) this.f69179t.get();
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final InterfaceC22497a getRegistrar() {
        return (InterfaceC22497a) this.f69176q.get();
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final C14256c getScreenState() {
        return ScreenStateReceiver.m68348a(this.f60212m);
    }

    public String getServerKey() {
        return m73557v().m73559a();
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final C21529a getSimCardData() {
        return ((InterfaceC21531c) this.f69178s.get()).getSimCardData();
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final InterfaceC22983a getTimeProvider() {
        return new C22984b((InterfaceC20816a) this.f60213n.get());
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: h */
    public final InstanceConfig mo68336h() {
        AbstractC15131a.m52861j("InstanceData", "create new immutable config");
        return new C23213b(this, this.f60212m, this.f69181v, this.f69177r, this.f69176q, this.f69175p, this.f69174o, this.f60213n, this.f69178s, this.f69179t, this.f69180u);
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: i */
    public final void mo68337i() {
        NetworkCheckService.m68350f(this.f60212m);
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final boolean isCallUiFeatureEnable() {
        return Boolean.parseBoolean(this.f60212m.getString(AbstractC14834h.f43854o));
    }

    @Override // ru.mail.libverify.storage.InstanceConfig
    public final boolean isLowBattery() {
        return BatteryLevelReceiver.m68347a();
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: j */
    public final void mo68338j() {
        synchronized (this) {
            this.f69182w = null;
        }
        AbstractC23214c.m73553i(this.f60212m);
        m73557v().m73561d();
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: l */
    public final void mo68340l(C14047l c14047l) {
        AbstractC23219h.m73563b(this.f60212m, c14047l);
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: m */
    public final void mo68341m(String str, Boolean bool) {
        m73556u().m70871b(str, bool);
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: n */
    public final boolean mo68342n(Map map) {
        Intent intent = new Intent("ru.mail.libverify.gcm_token");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                intent.putExtra((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return C21406a.m68717b(this.f60212m).m68720d(intent);
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: o */
    public final boolean mo68343o(String str) {
        return m73556u().m70873d(str);
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: p */
    public final boolean mo68344p(Map map) {
        try {
            HashMap map2 = new HashMap();
            String[] strArrSplit = "https://clientapi.mail.ru/".split(FixedSizeBlockingDeque.SEPERATOR_1);
            if (strArrSplit.length == 0) {
                throw new IllegalArgumentException("At least one api host must be provided");
            }
            for (String str : strArrSplit) {
                String host = Uri.parse(str).getHost();
                if (TextUtils.isEmpty(host)) {
                    throw new IllegalArgumentException("Host name must be non empty");
                }
                String str2 = (String) map.get(host);
                if (!TextUtils.isEmpty(str2) && !TextUtils.equals(host, str2)) {
                    map2.put(host, str2);
                }
            }
            if (map2.isEmpty()) {
                AbstractC15131a.m52853b("InstanceData", "reset api endpoints");
                this.f69173A = new HashMap();
                ((InterfaceC20816a) this.f60213n.get()).removeValue("instance_api_endpoints").commit();
                return false;
            }
            AbstractC15131a.m52855d("InstanceData", "set api endpoints %s", map2);
            this.f69173A = map2;
            ((InterfaceC20816a) this.f60213n.get()).mo50320d("instance_api_endpoints", AbstractC22499a.m71810q(map2)).commit();
            return true;
        } catch (Exception e11) {
            AbstractC15131a.m52858g("InstanceData", "failed to set api endpoints", e11);
            return false;
        }
    }

    /* renamed from: u */
    public final C23220i m73556u() {
        if (this.f69185z == null) {
            synchronized (this) {
                try {
                    if (this.f69185z == null) {
                        this.f69185z = new C23220i((InterfaceC20816a) this.f60213n.get(), this.f60212m);
                    }
                } finally {
                }
            }
        }
        return this.f69185z;
    }

    /* renamed from: v */
    public final C23218g m73557v() {
        if (this.f69183x == null) {
            synchronized (this) {
                try {
                    if (this.f69183x == null) {
                        this.f69183x = new C23218g((InterfaceC20816a) this.f60213n.get());
                    }
                } finally {
                }
            }
        }
        return this.f69183x;
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: a */
    public final void mo68325a(Object obj) {
        AbstractC15136f.m52866b(this.f60212m, obj);
        if (m73556u().m70873d("instance_broadcast_on_demand")) {
            AbstractC23212a.m73544a(this.f60212m, obj);
        }
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: b */
    public final boolean mo68329b() {
        boolean zExists;
        Context context = this.f60212m;
        synchronized (AbstractC23219h.class) {
            zExists = new File(AbstractC21229m.m68285o(context), "SMS_TEMPLATES").exists();
        }
        return zExists;
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: a */
    public final void mo68324a() {
        AbstractC15136f.m52865a(this.f60212m);
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: a */
    public final void mo68327a(boolean z11) {
        if (m73556u().m70873d("instance_broadcast_on_demand") && z11) {
            AbstractC23212a.m73544a(this.f60212m, FetcherService.class);
        }
        AbstractC21855a.m69837b(this.f60212m);
    }

    @Override // ru.mail.libverify.p588t.InterfaceC21267y
    /* renamed from: a */
    public final boolean mo68328a(String str) {
        C14047l c14047lM73562a;
        if (TextUtils.isEmpty(str) || (c14047lM73562a = AbstractC23219h.m73562a(this.f60212m)) == null || c14047lM73562a.m49675e() == null) {
            return false;
        }
        return c14047lM73562a.m49675e().contains(str);
    }
}
