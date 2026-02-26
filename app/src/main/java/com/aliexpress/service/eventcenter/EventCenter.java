package com.aliexpress.service.eventcenter;

import android.content.Context;
import mu.C19239c;

/* loaded from: classes.dex */
public class EventCenter {

    /* renamed from: b */
    public static EventCenter f25158b = new EventCenter();

    /* renamed from: a */
    public final TYPE f25159a = TYPE.TYPE_LBM;

    public enum TYPE {
        TYPE_EVENT_BUS,
        TYPE_LBM
    }

    /* renamed from: a */
    public static EventCenter m30729a() {
        return f25158b;
    }

    /* renamed from: c */
    public static void m30730c(String str, int i11) {
        m30731d(str, i11, false);
    }

    /* renamed from: d */
    public static void m30731d(String str, int i11, boolean z11) {
        m30729a().m30734f(EventBean.build(EventType.build(str, i11)), z11);
    }

    /* renamed from: b */
    public void m30732b(Context context) {
        if (TYPE.TYPE_LBM == this.f25159a) {
            C19239c.m61721f().m61725h(context);
        }
    }

    /* renamed from: e */
    public void m30733e(EventBean eventBean) {
        m30734f(eventBean, false);
    }

    /* renamed from: f */
    public void m30734f(EventBean eventBean, boolean z11) {
        if (TYPE.TYPE_LBM == this.f25159a) {
            C19239c.m61721f().m61728k(eventBean, z11);
        }
    }

    /* renamed from: g */
    public void m30735g(InterfaceC8163a interfaceC8163a, EventType... eventTypeArr) {
        if (TYPE.TYPE_LBM == this.f25159a) {
            C19239c.m61721f().m61729l(interfaceC8163a, eventTypeArr);
        }
    }

    /* renamed from: h */
    public void m30736h(InterfaceC8163a interfaceC8163a, EventType... eventTypeArr) {
        if (TYPE.TYPE_LBM == this.f25159a) {
            C19239c.m61721f().m61730m(interfaceC8163a, eventTypeArr);
        }
    }

    /* renamed from: i */
    public void m30737i(InterfaceC8163a interfaceC8163a) {
        if (TYPE.TYPE_LBM == this.f25159a) {
            C19239c.m61721f().m61731n(interfaceC8163a);
        }
    }

    /* renamed from: j */
    public void m30738j(InterfaceC8163a interfaceC8163a) {
        if (TYPE.TYPE_LBM == this.f25159a) {
            C19239c.m61721f().m61732o(interfaceC8163a);
        }
    }
}
