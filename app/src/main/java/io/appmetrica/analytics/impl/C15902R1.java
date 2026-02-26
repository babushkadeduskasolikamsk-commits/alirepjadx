package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.R1 */
/* loaded from: classes6.dex */
public final class C15902R1 {

    /* renamed from: a */
    public final C16328ia f46756a = new C16328ia();

    /* renamed from: b */
    public final LinkedHashMap f46757b = new LinkedHashMap();

    /* renamed from: c */
    public final LinkedHashMap f46758c = new LinkedHashMap();

    /* renamed from: a */
    public final void m54169a(Intent intent, int i11) {
    }

    /* renamed from: b */
    public final void m54173b() {
    }

    /* renamed from: c */
    public final void m54175c() {
    }

    /* renamed from: d */
    public final void m54178d(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.f46756a.m54956a(action, Integer.valueOf(m54166a(intent)));
            }
            for (Map.Entry entry : this.f46757b.entrySet()) {
                if (((InterfaceC15855P1) entry.getValue()).mo54002a(intent)) {
                    ((InterfaceC15879Q1) entry.getKey()).mo53816a(intent);
                }
            }
        }
    }

    /* renamed from: e */
    public final void m54179e(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                C16328ia c16328ia = this.f46756a;
                Integer numValueOf = Integer.valueOf(m54166a(intent));
                Collection collection = (Collection) c16328ia.f47904a.get(action);
                if (collection != null && collection.remove(numValueOf)) {
                    if (collection.isEmpty() && c16328ia.f47905b) {
                        c16328ia.f47904a.remove(action);
                    }
                    new ArrayList(collection);
                }
            }
            for (Map.Entry entry : this.f46758c.entrySet()) {
                if (((InterfaceC15855P1) entry.getValue()).mo54002a(intent)) {
                    ((InterfaceC15879Q1) entry.getKey()).mo53816a(intent);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m54170a(Intent intent, int i11, int i12) {
    }

    /* renamed from: b */
    public final void m54174b(@NonNull InterfaceC15879Q1 interfaceC15879Q1) {
        this.f46757b.put(interfaceC15879Q1, new C15783M1(this));
    }

    /* renamed from: c */
    public final void m54176c(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.f46756a.m54956a(action, Integer.valueOf(m54166a(intent)));
            }
            for (Map.Entry entry : this.f46757b.entrySet()) {
                if (((InterfaceC15855P1) entry.getValue()).mo54002a(intent)) {
                    ((InterfaceC15879Q1) entry.getKey()).mo53816a(intent);
                }
            }
        }
    }

    /* renamed from: b */
    public static boolean m54167b(Intent intent) {
        if ("io.appmetrica.analytics.IAppMetricaService".equals(intent.getAction())) {
            return !(m54166a(intent) == Process.myPid());
        }
        return false;
    }

    /* renamed from: a */
    public final void m54171a(Configuration configuration) {
    }

    /* renamed from: a */
    public final void m54172a(@NonNull InterfaceC15879Q1 interfaceC15879Q1) {
        this.f46758c.put(interfaceC15879Q1, new C15831O1(this));
    }

    /* renamed from: a */
    public final int m54168a() {
        Collection collection = (Collection) this.f46756a.f47904a.get("io.appmetrica.analytics.IAppMetricaService");
        int i11 = 0;
        if (!AbstractC16391kn.m55074a(collection)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (((Integer) it.next()).intValue() != Process.myPid()) {
                    i11++;
                }
            }
        }
        return i11;
    }

    /* renamed from: c */
    public final void m54177c(@NonNull InterfaceC15879Q1 interfaceC15879Q1) {
        this.f46757b.put(interfaceC15879Q1, new C15807N1(this));
    }

    /* renamed from: a */
    public static int m54166a(Intent intent) {
        Uri data = intent.getData();
        if (data == null || !data.getPath().equals("/client")) {
            return -1;
        }
        try {
            return Integer.parseInt(data.getQueryParameter(IpcMessageConstants.EXTRA_PID));
        } catch (Throwable unused) {
            return -1;
        }
    }
}
