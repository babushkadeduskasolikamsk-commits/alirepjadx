package ir;

import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.InterfaceC18801k;

/* renamed from: ir.c */
/* loaded from: classes.dex */
public final class C16863c implements InterfaceC8684c {

    /* renamed from: a */
    public final String f49267a = "sendChangeShipToEvent";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build("SettingsEvent", 1002)));
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f49267a;
    }
}
