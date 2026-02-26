package com.aliexpress.app;

import com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4167e;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import gb.AbstractC14807a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import p488p8.C20102g;

/* renamed from: com.aliexpress.app.o */
/* loaded from: classes.dex */
public final class C7821o implements InterfaceC8163a {

    /* renamed from: a */
    public static final a f23946a = new a(null);

    /* renamed from: com.aliexpress.app.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m29400a() {
            EventCenter.m30729a().m30735g(new C7821o(null), EventType.build(AbstractC14807a.f43793a, 100), EventType.build(AbstractC14807a.f43793a, 102), EventType.build("SettingsEvent", 1002));
        }

        public a() {
        }
    }

    public /* synthetic */ C7821o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(@Nullable EventBean eventBean) {
        InterfaceC4167e.a.m17535a(C20102g.m64463u(), false, 1, null);
    }

    public C7821o() {
    }
}
