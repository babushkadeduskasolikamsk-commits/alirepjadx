package ru.mail.libverify.api;

import android.text.TextUtils;
import ih0.InterfaceC15398a;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p571g.C21128b;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import vg0.AbstractC22499a;

/* renamed from: ru.mail.libverify.api.c0 */
/* loaded from: classes6.dex */
public final class C21053c0 {

    /* renamed from: b */
    public final InterfaceC21117b f62464b;

    /* renamed from: c */
    public final InterfaceC15398a f62465c;

    /* renamed from: a */
    public HashMap f62463a = null;

    /* renamed from: d */
    public final LinkedList f62466d = new LinkedList();

    /* renamed from: e */
    public Runnable f62467e = new a();

    /* renamed from: ru.mail.libverify.api.c0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C21053c0.this.m67459h();
        }
    }

    public C21053c0(InterfaceC21117b interfaceC21117b) {
        this.f62464b = interfaceC21117b;
        this.f62465c = ((C21094q.h) interfaceC21117b).mo67724b();
    }

    /* renamed from: b */
    public final C21128b m67453b(String str) {
        m67458g();
        return (C21128b) this.f62463a.get(str);
    }

    /* renamed from: c */
    public final void m67454c() {
        if (this.f62463a == null) {
            return;
        }
        this.f62466d.clear();
        this.f62466d.addAll(this.f62463a.values());
        this.f62463a.clear();
        m67459h();
    }

    /* renamed from: d */
    public final void m67455d(String str, C21128b c21128b) {
        m67458g();
        C21128b c21128b2 = (C21128b) this.f62463a.put(str, c21128b);
        if (c21128b2 == null) {
            this.f62465c.mo53461a(AbstractC21235e.m68295a(EnumC21234a.POPUP_CONTAINER_NOTIFICATION_ADDED, c21128b));
        } else {
            this.f62465c.mo53461a(AbstractC21235e.m68295a(EnumC21234a.POPUP_CONTAINER_NOTIFICATION_ADDED, c21128b));
            this.f62465c.mo53461a(AbstractC21235e.m68295a(EnumC21234a.POPUP_CONTAINER_NOTIFICATION_REMOVED, c21128b2));
        }
        ((C21094q.h) this.f62464b).mo67723a().removeCallbacks(this.f62467e);
        ((C21094q.h) this.f62464b).mo67723a().postDelayed(this.f62467e, 200L);
    }

    /* renamed from: e */
    public final C21128b m67456e(String str) {
        m67458g();
        C21128b c21128b = (C21128b) this.f62463a.remove(str);
        if (c21128b != null) {
            this.f62466d.add(c21128b);
            ((C21094q.h) this.f62464b).mo67723a().removeCallbacks(this.f62467e);
            ((C21094q.h) this.f62464b).mo67723a().postDelayed(this.f62467e, 200L);
        }
        return c21128b;
    }

    /* renamed from: f */
    public final boolean m67457f() {
        m67458g();
        return this.f62463a.isEmpty();
    }

    /* renamed from: g */
    public final void m67458g() {
        if (this.f62463a != null) {
            return;
        }
        this.f62463a = new HashMap();
        String value = ((C21094q.i) this.f62464b).mo67725c().getValue("api_popup_notifications_data");
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            for (Map.Entry entry : AbstractC22499a.m71807n(value, C21128b.class).entrySet()) {
                long jMo72843b = ((C21094q.h) this.f62464b).mo67727e().getTimeProvider().mo72843b() - ((C21128b) entry.getValue()).m67935f();
                if (jMo72843b >= 0 && jMo72843b <= 43200000) {
                    this.f62463a.put((String) entry.getKey(), (C21128b) entry.getValue());
                    this.f62465c.mo53461a(AbstractC21235e.m68295a(EnumC21234a.POPUP_CONTAINER_NOTIFICATION_ADDED, entry.getValue()));
                }
            }
        } catch (Throwable th2) {
            m67454c();
            AbstractC21222f.m68250c("PopupMessageContainer", "Failed to read popup notifications", th2);
        }
    }

    /* renamed from: h */
    public final void m67459h() {
        HashMap map = this.f62463a;
        if (map == null) {
            return;
        }
        try {
            if (map.isEmpty()) {
                this.f62464b.mo67725c().removeValue("api_popup_notifications_data").commit();
            } else {
                this.f62464b.mo67725c().mo50320d("api_popup_notifications_data", AbstractC22499a.m71810q(this.f62463a)).commit();
            }
        } catch (Exception e11) {
            AbstractC21222f.m68250c("PopupMessageContainer", "Failed to save popup notifications", e11);
        }
        Iterator it = this.f62466d.iterator();
        while (it.hasNext()) {
            this.f62465c.mo53461a(AbstractC21235e.m68295a(EnumC21234a.POPUP_CONTAINER_NOTIFICATION_REMOVED, (C21128b) it.next()));
        }
        this.f62466d.clear();
    }

    /* renamed from: i */
    public final Collection m67460i() {
        m67458g();
        return this.f62463a.values();
    }
}
