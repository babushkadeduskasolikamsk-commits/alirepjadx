package ru.mail.libverify.notifications;

import android.content.Context;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import rg0.InterfaceC20816a;
import ru.mail.libverify.p571g.C21128b;
import ru.mail.libverify.p581n0.AbstractC21192g;
import ru.mail.libverify.p588t.InterfaceC21267y;
import vg0.AbstractC22499a;
import wf0.InterfaceC22748a;

/* renamed from: ru.mail.libverify.notifications.i */
/* loaded from: classes6.dex */
public final class C21208i implements InterfaceC22748a {

    /* renamed from: a */
    public final Context f62997a;

    /* renamed from: b */
    public final InterfaceC20816a f62998b;

    public C21208i(Context context, InterfaceC21267y interfaceC21267y) {
        this.f62997a = context;
        this.f62998b = interfaceC21267y.mo68331c();
    }

    @Override // wf0.InterfaceC22748a
    /* renamed from: a */
    public final Map mo68209a() {
        return m68212b();
    }

    @Override // wf0.InterfaceC22748a
    /* renamed from: b */
    public final C21213n mo68213b(String str) {
        Map mapM68212b = m68212b();
        C21213n c21213n = (C21213n) mapM68212b.remove(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapM68212b.size()));
        for (Map.Entry entry : mapM68212b.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((C21213n) entry.getValue()).m68221m());
        }
        this.f62998b.mo50320d("server_notification_message_data", AbstractC22499a.m71810q(linkedHashMap)).mo50310f();
        return c21213n;
    }

    @Override // wf0.InterfaceC22748a
    public final void clear() {
        this.f62998b.removeValue("server_notification_message_data").mo50310f();
    }

    @Override // wf0.InterfaceC22748a
    /* renamed from: a */
    public final C21213n mo68210a(String str) {
        return (C21213n) m68212b().get(str);
    }

    @Override // wf0.InterfaceC22748a
    /* renamed from: a */
    public final C21213n mo68211a(String str, AbstractC21192g abstractC21192g) {
        if (!(abstractC21192g instanceof C21213n)) {
            return null;
        }
        Map mapM68212b = m68212b();
        C21213n c21213n = (C21213n) mapM68212b.put(str, abstractC21192g);
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapM68212b.size()));
        for (Map.Entry entry : mapM68212b.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((C21213n) entry.getValue()).m68221m());
        }
        this.f62998b.mo50320d("server_notification_message_data", AbstractC22499a.m71810q(linkedHashMap)).mo50310f();
        return c21213n;
    }

    /* renamed from: b */
    public final Map m68212b() {
        try {
            String value = this.f62998b.getValue("server_notification_message_data");
            if (value == null) {
                return new LinkedHashMap();
            }
            HashMap mapM71807n = AbstractC22499a.m71807n(value, C21128b.class);
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapM71807n.size()));
            for (Object obj : mapM71807n.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj).getKey(), new C21213n(this.f62997a, (C21128b) ((Map.Entry) obj).getValue(), true));
            }
            return MapsKt.toMutableMap(linkedHashMap);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return new LinkedHashMap();
        }
    }
}
