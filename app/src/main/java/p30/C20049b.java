package p30;

import android.content.Context;
import android.os.Bundle;
import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.google.android.gms.internal.measurement.C9502r3;
import com.google.android.gms.measurement.internal.AbstractC10530k8;
import com.google.android.gms.measurement.internal.AbstractC10708va;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.AbstractC11926b;
import com.google.firebase.C12096f;
import d00.AbstractC13910m;
import e10.C14118a;
import h40.AbstractC15040a;
import h40.InterfaceC15041b;
import h40.InterfaceC15043d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import p30.InterfaceC20048a;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;
import q30.AbstractC20355b;
import q30.C20357d;
import q30.C20359f;

/* renamed from: p30.b */
/* loaded from: classes.dex */
public class C20049b implements InterfaceC20048a {

    /* renamed from: c */
    public static volatile InterfaceC20048a f58798c;

    /* renamed from: a */
    public final C14118a f58799a;

    /* renamed from: b */
    public final Map f58800b;

    /* renamed from: p30.b$a */
    public class a implements InterfaceC20048a.a {

        /* renamed from: a */
        public final /* synthetic */ String f58801a;

        /* renamed from: b */
        public final /* synthetic */ C20049b f58802b;

        public a(C20049b c20049b, String str) {
            this.f58801a = str;
            Objects.requireNonNull(c20049b);
            this.f58802b = c20049b;
        }
    }

    public C20049b(C14118a c14118a) {
        AbstractC13910m.m49335l(c14118a);
        this.f58799a = c14118a;
        this.f58800b = new ConcurrentHashMap();
    }

    /* renamed from: h */
    public static InterfaceC20048a m64341h(C12096f c12096f, Context context, InterfaceC15043d interfaceC15043d) {
        AbstractC13910m.m49335l(c12096f);
        AbstractC13910m.m49335l(context);
        AbstractC13910m.m49335l(interfaceC15043d);
        AbstractC13910m.m49335l(context.getApplicationContext());
        if (f58798c == null) {
            synchronized (C20049b.class) {
                try {
                    if (f58798c == null) {
                        Bundle bundle = new Bundle(1);
                        if (c12096f.m43504w()) {
                            interfaceC15043d.mo43056b(AbstractC11926b.class, new Executor() { // from class: p30.d
                                @Override // java.util.concurrent.Executor
                                public final /* synthetic */ void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new InterfaceC15041b() { // from class: p30.c
                                @Override // h40.InterfaceC15041b
                                /* renamed from: a */
                                public final /* synthetic */ void mo43670a(AbstractC15040a abstractC15040a) {
                                    C20049b.m64342i(abstractC15040a);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", c12096f.m43503v());
                        }
                        f58798c = new C20049b(C9502r3.m35478p(context, bundle).m35500q());
                    }
                } finally {
                }
            }
        }
        return f58798c;
    }

    /* renamed from: i */
    public static /* synthetic */ void m64342i(AbstractC15040a abstractC15040a) {
        throw null;
    }

    @Override // p30.InterfaceC20048a
    /* renamed from: a */
    public void mo64333a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (AbstractC20355b.m65168a(str) && AbstractC20355b.m65169b(str2, bundle) && AbstractC20355b.m65172e(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.f58799a.m49887e(str, str2, bundle);
        }
    }

    @Override // p30.InterfaceC20048a
    /* renamed from: b */
    public void mo64334b(String str, String str2, Object obj) {
        if (AbstractC20355b.m65168a(str) && AbstractC20355b.m65171d(str, str2)) {
            this.f58799a.m49890h(str, str2, obj);
        }
    }

    @Override // p30.InterfaceC20048a
    /* renamed from: c */
    public void mo64335c(InterfaceC20048a.c cVar) {
        String str;
        ImmutableSet immutableSet = AbstractC20355b.f59943a;
        if (cVar == null || (str = cVar.f58783a) == null || str.isEmpty()) {
            return;
        }
        Object obj = cVar.f58785c;
        if ((obj == null || AbstractC10708va.m37636b(obj) != null) && AbstractC20355b.m65168a(str) && AbstractC20355b.m65171d(str, cVar.f58784b)) {
            String str2 = cVar.f58793k;
            if (str2 == null || (AbstractC20355b.m65169b(str2, cVar.f58794l) && AbstractC20355b.m65172e(str, cVar.f58793k, cVar.f58794l))) {
                String str3 = cVar.f58790h;
                if (str3 == null || (AbstractC20355b.m65169b(str3, cVar.f58791i) && AbstractC20355b.m65172e(str, cVar.f58790h, cVar.f58791i))) {
                    String str4 = cVar.f58788f;
                    if (str4 == null || (AbstractC20355b.m65169b(str4, cVar.f58789g) && AbstractC20355b.m65172e(str, cVar.f58788f, cVar.f58789g))) {
                        C14118a c14118a = this.f58799a;
                        Bundle bundle = new Bundle();
                        String str5 = cVar.f58783a;
                        if (str5 != null) {
                            bundle.putString(AerWebViewHeaders.HEADER_KEY_ORIGIN, str5);
                        }
                        String str6 = cVar.f58784b;
                        if (str6 != null) {
                            bundle.putString("name", str6);
                        }
                        Object obj2 = cVar.f58785c;
                        if (obj2 != null) {
                            AbstractC10530k8.m37167a(bundle, obj2);
                        }
                        String str7 = cVar.f58786d;
                        if (str7 != null) {
                            bundle.putString("trigger_event_name", str7);
                        }
                        bundle.putLong("trigger_timeout", cVar.f58787e);
                        String str8 = cVar.f58788f;
                        if (str8 != null) {
                            bundle.putString("timed_out_event_name", str8);
                        }
                        Bundle bundle2 = cVar.f58789g;
                        if (bundle2 != null) {
                            bundle.putBundle("timed_out_event_params", bundle2);
                        }
                        String str9 = cVar.f58790h;
                        if (str9 != null) {
                            bundle.putString("triggered_event_name", str9);
                        }
                        Bundle bundle3 = cVar.f58791i;
                        if (bundle3 != null) {
                            bundle.putBundle("triggered_event_params", bundle3);
                        }
                        bundle.putLong("time_to_live", cVar.f58792j);
                        String str10 = cVar.f58793k;
                        if (str10 != null) {
                            bundle.putString("expired_event_name", str10);
                        }
                        Bundle bundle4 = cVar.f58794l;
                        if (bundle4 != null) {
                            bundle.putBundle("expired_event_params", bundle4);
                        }
                        bundle.putLong("creation_timestamp", cVar.f58795m);
                        bundle.putBoolean("active", cVar.f58796n);
                        bundle.putLong("triggered_timestamp", cVar.f58797o);
                        c14118a.m49889g(bundle);
                    }
                }
            }
        }
    }

    @Override // p30.InterfaceC20048a
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (str2 == null || AbstractC20355b.m65169b(str2, bundle)) {
            this.f58799a.m49883a(str, str2, bundle);
        }
    }

    @Override // p30.InterfaceC20048a
    /* renamed from: d */
    public Map mo64336d(boolean z11) {
        return this.f58799a.m49886d(null, null, z11);
    }

    @Override // p30.InterfaceC20048a
    /* renamed from: e */
    public int mo64337e(String str) {
        return this.f58799a.m49885c(str);
    }

    @Override // p30.InterfaceC20048a
    /* renamed from: f */
    public List mo64338f(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : this.f58799a.m49884b(str, str2)) {
            ImmutableSet immutableSet = AbstractC20355b.f59943a;
            AbstractC13910m.m49335l(bundle);
            InterfaceC20048a.c cVar = new InterfaceC20048a.c();
            cVar.f58783a = (String) AbstractC13910m.m49335l((String) AbstractC10530k8.m37168b(bundle, AerWebViewHeaders.HEADER_KEY_ORIGIN, String.class, null));
            cVar.f58784b = (String) AbstractC13910m.m49335l((String) AbstractC10530k8.m37168b(bundle, "name", String.class, null));
            cVar.f58785c = AbstractC10530k8.m37168b(bundle, "value", Object.class, null);
            cVar.f58786d = (String) AbstractC10530k8.m37168b(bundle, "trigger_event_name", String.class, null);
            cVar.f58787e = ((Long) AbstractC10530k8.m37168b(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            cVar.f58788f = (String) AbstractC10530k8.m37168b(bundle, "timed_out_event_name", String.class, null);
            cVar.f58789g = (Bundle) AbstractC10530k8.m37168b(bundle, "timed_out_event_params", Bundle.class, null);
            cVar.f58790h = (String) AbstractC10530k8.m37168b(bundle, "triggered_event_name", String.class, null);
            cVar.f58791i = (Bundle) AbstractC10530k8.m37168b(bundle, "triggered_event_params", Bundle.class, null);
            cVar.f58792j = ((Long) AbstractC10530k8.m37168b(bundle, "time_to_live", Long.class, 0L)).longValue();
            cVar.f58793k = (String) AbstractC10530k8.m37168b(bundle, "expired_event_name", String.class, null);
            cVar.f58794l = (Bundle) AbstractC10530k8.m37168b(bundle, "expired_event_params", Bundle.class, null);
            cVar.f58796n = ((Boolean) AbstractC10530k8.m37168b(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            cVar.f58795m = ((Long) AbstractC10530k8.m37168b(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            cVar.f58797o = ((Long) AbstractC10530k8.m37168b(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(cVar);
        }
        return arrayList;
    }

    @Override // p30.InterfaceC20048a
    /* renamed from: g */
    public InterfaceC20048a.a mo64339g(String str, InterfaceC20048a.b bVar) {
        AbstractC13910m.m49335l(bVar);
        if (AbstractC20355b.m65168a(str) && !m64343j(str)) {
            C14118a c14118a = this.f58799a;
            Object c20357d = "fiam".equals(str) ? new C20357d(c14118a, bVar) : "clx".equals(str) ? new C20359f(c14118a, bVar) : null;
            if (c20357d != null) {
                this.f58800b.put(str, c20357d);
                return new a(this, str);
            }
        }
        return null;
    }

    /* renamed from: j */
    public final boolean m64343j(String str) {
        if (str.isEmpty()) {
            return false;
        }
        Map map = this.f58800b;
        return map.containsKey(str) && map.get(str) != null;
    }
}
