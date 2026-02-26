package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: io.appmetrica.analytics.impl.Xk */
/* loaded from: classes6.dex */
public final class C16065Xk implements InterfaceC16089Yk {

    /* renamed from: j */
    public static final Map f47105j = Collections.unmodifiableMap(new C15993Uk());

    /* renamed from: a */
    public final List f47106a;

    /* renamed from: b */
    public final C15990Uh f47107b;

    /* renamed from: c */
    public final C16264fl f47108c;

    /* renamed from: d */
    public final Handler f47109d;

    /* renamed from: e */
    public C16408lf f47110e;

    /* renamed from: f */
    public final C16017Vk f47111f;

    /* renamed from: g */
    public final Object f47112g;

    /* renamed from: h */
    public final WeakHashMap f47113h;

    /* renamed from: i */
    public HashMap f47114i;

    public C16065Xk(@NonNull Context context, C15990Uh c15990Uh, C16557re c16557re, @NonNull Handler handler) {
        this(c15990Uh, new C16264fl(context, c16557re), handler);
    }

    /* renamed from: a */
    public final void m54459a(@NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list, @Nullable Map<String, String> map) {
        synchronized (this.f47112g) {
            try {
                C16264fl c16264fl = this.f47108c;
                c16264fl.getClass();
                if (!AbstractC16391kn.m55075a((Map) map) && !AbstractC16391kn.m55073a(map, c16264fl.f47688e)) {
                    c16264fl.f47688e = new HashMap(map);
                    c16264fl.f47690g = true;
                    c16264fl.m54826c();
                }
                m54458a(startupParamsCallback, list);
                if (this.f47108c.m54823a((List) list)) {
                    m54462a(list, new C16041Wk(this, startupParamsCallback), map);
                } else {
                    m54457a(new Bundle(), startupParamsCallback);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final void m54466b(@NonNull Bundle bundle, @Nullable StartupParamsCallback startupParamsCallback) {
        synchronized (this.f47112g) {
            try {
                m54465b(bundle);
                m54474h();
                if (startupParamsCallback != null) {
                    m54457a(bundle, startupParamsCallback);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public final String m54469c() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.f47108c.f47685b.get(StartupParamsCallback.APPMETRICA_DEVICE_ID);
        if (identifiersResult == null) {
            return null;
        }
        return identifiersResult.f48947id;
    }

    @NonNull
    /* renamed from: d */
    public final C15910R9 m54470d() {
        C15863P9 c15863p9;
        C16264fl c16264fl = this.f47108c;
        C15791M9 c15791m9 = c16264fl.f47697n;
        C15815N9 c15815n9 = c16264fl.f47696m;
        synchronized (c15815n9) {
            c15863p9 = c15815n9.f46582b;
        }
        c15791m9.getClass();
        Boolean bool = c15863p9.f46659a;
        return new C15910R9();
    }

    /* renamed from: e */
    public final long m54471e() {
        return this.f47108c.f47689f;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: f */
    public final InterfaceC15516B6 m54472f() {
        return this.f47111f;
    }

    /* renamed from: g */
    public final String m54473g() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.f47108c.f47685b.get(StartupParamsCallback.APPMETRICA_UUID);
        if (identifiersResult == null) {
            return null;
        }
        return identifiersResult.f48947id;
    }

    /* renamed from: h */
    public final void m54474h() {
        WeakHashMap weakHashMap = new WeakHashMap();
        for (Map.Entry entry : this.f47113h.entrySet()) {
            List list = (List) entry.getValue();
            if (this.f47108c.m54822a((Collection) list)) {
                weakHashMap.put(entry.getKey(), list);
            }
        }
        Iterator it = weakHashMap.entrySet().iterator();
        while (it.hasNext()) {
            StartupParamsCallback startupParamsCallback = (StartupParamsCallback) ((Map.Entry) it.next()).getKey();
            if (startupParamsCallback != null) {
                m54457a(new Bundle(), startupParamsCallback);
            }
        }
        weakHashMap.clear();
    }

    /* renamed from: i */
    public final void m54475i() {
        synchronized (this.f47112g) {
            try {
                if (this.f47108c.m54825b()) {
                    m54462a(this.f47106a, this.f47111f, this.f47114i);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C16065Xk(C15990Uh c15990Uh, C16264fl c16264fl, Handler handler) {
        this.f47106a = Arrays.asList(StartupParamsCallback.APPMETRICA_UUID, StartupParamsCallback.APPMETRICA_DEVICE_ID, StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH, "appmetrica_get_ad_url", "appmetrica_report_ad_url", "appmetrica_clids");
        this.f47112g = new Object();
        this.f47113h = new WeakHashMap();
        this.f47107b = c15990Uh;
        this.f47108c = c16264fl;
        this.f47109d = handler;
        this.f47111f = new C16017Vk();
    }

    /* renamed from: b */
    public final void m54465b(Bundle bundle) {
        C16264fl c16264fl = this.f47108c;
        synchronized (c16264fl) {
            c16264fl.m54819a(new C16497p4(C16497p4.m55217a(bundle, "Uuid"), C16497p4.m55217a(bundle, "DeviceId"), C16497p4.m55217a(bundle, "DeviceIdHash"), C16497p4.m55217a(bundle, "AdUrlReport"), C16497p4.m55217a(bundle, "AdUrlGet"), C16497p4.m55217a(bundle, "Clids"), C16497p4.m55217a(bundle, "RequestClids"), C16497p4.m55217a(bundle, "GAID"), C16497p4.m55217a(bundle, "HOAID"), C16497p4.m55217a(bundle, "YANDEX_ADV_ID"), C16497p4.m55217a(bundle, "CUSTOM_SDK_HOSTS"), bundle.getLong("ServerTimeOffset"), bundle.getLong("NextStartupTime"), C16497p4.m55215a(bundle)));
        }
        m54474h();
    }

    /* renamed from: a */
    public final void m54456a(@NonNull Bundle bundle) {
        m54466b(bundle, null);
    }

    /* renamed from: a */
    public final void m54460a(@NonNull C16408lf c16408lf) {
        this.f47110e = c16408lf;
    }

    /* renamed from: a */
    public final void m54462a(List list, InterfaceC15516B6 interfaceC15516B6, Map map) {
        ResultReceiverC15541C6 resultReceiverC15541C6 = new ResultReceiverC15541C6(this.f47109d, interfaceC15516B6);
        C15990Uh c15990Uh = this.f47107b;
        c15990Uh.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.impl.IdentifiersData", new C15888Qa(resultReceiverC15541C6, list, map));
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        HashMap map2 = AbstractC15793Mb.f46502a;
        C16408lf c16408lf = C16408lf.f48101e;
        Set set = AbstractC16577s9.f48544a;
        C16347j4 c16347j4 = new C16347j4("", "", 1536, 0, c16408lf);
        c16347j4.f46879m = bundle;
        C16025W4 c16025w4 = c15990Uh.f46936a;
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16025w4), c16025w4, 1, null);
    }

    /* renamed from: b */
    public final void m54468b(List<String> list) {
        synchronized (this.f47112g) {
            try {
                List list2 = this.f47108c.f47687d;
                if (AbstractC16391kn.m55074a((Collection) list)) {
                    if (!AbstractC16391kn.m55074a((Collection) list2)) {
                        C16264fl c16264fl = this.f47108c;
                        c16264fl.f47687d = null;
                        c16264fl.f47692i.m55317a((List<String>) null);
                        this.f47107b.m54327a((List) null);
                    }
                } else if (!AbstractC16391kn.m55073a(list, list2)) {
                    C16264fl c16264fl2 = this.f47108c;
                    c16264fl2.f47687d = list;
                    c16264fl2.f47692i.m55317a(list);
                    this.f47107b.m54327a(list);
                } else {
                    this.f47107b.m54327a(list2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public final void m54463a(Map<String, String> map) {
        if (AbstractC16391kn.m55075a((Map) map)) {
            return;
        }
        synchronized (this.f47112g) {
            try {
                HashMap mapM54163b = AbstractC15899Ql.m54163b(map);
                this.f47114i = mapM54163b;
                this.f47107b.m54326a(mapM54163b);
                C16264fl c16264fl = this.f47108c;
                c16264fl.getClass();
                if (!AbstractC16391kn.m55075a((Map) mapM54163b) && !AbstractC16391kn.m55073a(mapM54163b, c16264fl.f47688e)) {
                    c16264fl.f47688e = new HashMap(mapM54163b);
                    c16264fl.f47690g = true;
                    c16264fl.m54826c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public final void m54461a(String str) {
        synchronized (this.f47112g) {
            this.f47107b.m54325a(str);
        }
    }

    /* renamed from: b */
    public final void m54467b(@Nullable String str) {
        synchronized (this.f47112g) {
            this.f47107b.m54328b(str);
        }
    }

    /* renamed from: a */
    public final void m54457a(Bundle bundle, StartupParamsCallback startupParamsCallback) {
        EnumC15945Sk enumC15945Sk;
        if (this.f47113h.containsKey(startupParamsCallback)) {
            List list = (List) this.f47113h.get(startupParamsCallback);
            if (this.f47108c.m54822a((Collection) list)) {
                startupParamsCallback.onReceive(m54455a(list));
            } else {
                StartupParamsCallback.Reason reason = null;
                if (bundle.containsKey("startup_error_key_code")) {
                    int i11 = bundle.getInt("startup_error_key_code");
                    enumC15945Sk = EnumC15945Sk.UNKNOWN;
                    if (i11 == 1) {
                        enumC15945Sk = EnumC15945Sk.NETWORK;
                    } else if (i11 == 2) {
                        enumC15945Sk = EnumC15945Sk.PARSE;
                    }
                } else {
                    enumC15945Sk = null;
                }
                if (enumC15945Sk == null) {
                    if (!this.f47108c.m54821a()) {
                        C16408lf c16408lf = this.f47110e;
                        if (c16408lf != null) {
                            c16408lf.m54081a(5, "Clids error. Passed clids: %s, and clids from server are empty.", this.f47114i);
                        }
                        reason = new StartupParamsCallback.Reason("INCONSISTENT_CLIDS");
                    } else {
                        enumC15945Sk = EnumC15945Sk.UNKNOWN;
                    }
                }
                if (reason == null) {
                    reason = (StartupParamsCallback.Reason) CollectionUtils.getOrDefault(f47105j, enumC15945Sk, StartupParamsCallback.Reason.UNKNOWN);
                }
                startupParamsCallback.onRequestError(reason, m54455a(list));
            }
            this.f47113h.remove(startupParamsCallback);
            if (this.f47113h.isEmpty()) {
                C16318i0 c16318i0 = this.f47107b.f46939d;
                synchronized (c16318i0.f47863f) {
                    c16318i0.f47860c = false;
                    c16318i0.m54946c();
                }
            }
        }
    }

    /* renamed from: b */
    public final Map<String, String> m54464b() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.f47108c.f47685b.get("appmetrica_clids");
        String str = identifiersResult == null ? null : identifiersResult.f48947id;
        if (!TextUtils.isEmpty(str)) {
            return AbstractC16055Xa.m54433a(str);
        }
        return this.f47114i;
    }

    /* renamed from: a */
    public final StartupParamsCallback.Result m54455a(List list) {
        HashMap map = new HashMap();
        C16264fl c16264fl = this.f47108c;
        synchronized (c16264fl) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    IdentifiersResult identifiersResult = (IdentifiersResult) c16264fl.f47685b.get(str);
                    if (identifiersResult != null) {
                        map.put(str, c16264fl.f47686c.m54678a(identifiersResult));
                    }
                }
                c16264fl.f47695l.m55579a(list, map);
                c16264fl.f47696m.m54077a(list, map);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new StartupParamsCallback.Result(map);
    }

    /* renamed from: a */
    public final void m54458a(StartupParamsCallback startupParamsCallback, List list) {
        if (this.f47113h.isEmpty()) {
            C16318i0 c16318i0 = this.f47107b.f46939d;
            synchronized (c16318i0.f47863f) {
                c16318i0.f47860c = true;
                c16318i0.m54945b();
            }
        }
        this.f47113h.put(startupParamsCallback, list);
    }

    @NonNull
    /* renamed from: a */
    public final AdvIdentifiersResult m54454a() {
        C16264fl c16264fl = this.f47108c;
        C15709J c15709j = c16264fl.f47693j;
        IdentifiersResult identifiersResult = (IdentifiersResult) c16264fl.f47685b.get("appmetrica_google_adv_id");
        IdentifiersResult identifiersResult2 = (IdentifiersResult) c16264fl.f47685b.get("appmetrica_huawei_oaid");
        IdentifiersResult identifiersResult3 = (IdentifiersResult) c16264fl.f47685b.get("appmetrica_yandex_adv_id");
        c15709j.getClass();
        return new AdvIdentifiersResult(C15709J.m53915a(identifiersResult), C15709J.m53915a(identifiersResult2), C15709J.m53915a(identifiersResult3));
    }
}
