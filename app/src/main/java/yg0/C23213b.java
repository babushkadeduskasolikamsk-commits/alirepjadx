package yg0;

import android.content.Context;
import f90.InterfaceC14459a;
import java.util.Locale;
import java.util.Map;
import ru.mail.libverify.p568c.C21121g;
import ru.mail.libverify.p582o0.AbstractC21229m;

/* renamed from: yg0.b */
/* loaded from: classes6.dex */
public final class C23213b extends C23216e {

    /* renamed from: B */
    public final String f69165B;

    /* renamed from: C */
    public final Locale f69166C;

    /* renamed from: D */
    public final String f69167D;

    /* renamed from: E */
    public final Map f69168E;

    public C23213b(C23216e c23216e, Context context, C21121g c21121g, InterfaceC14459a interfaceC14459a, InterfaceC14459a interfaceC14459a2, InterfaceC14459a interfaceC14459a3, InterfaceC14459a interfaceC14459a4, InterfaceC14459a interfaceC14459a5, InterfaceC14459a interfaceC14459a6, InterfaceC14459a interfaceC14459a7, InterfaceC14459a interfaceC14459a8) {
        super(context, c21121g, interfaceC14459a, interfaceC14459a2, interfaceC14459a3, interfaceC14459a4, interfaceC14459a5, interfaceC14459a6, interfaceC14459a7, interfaceC14459a8);
        this.f69165B = c23216e.getId();
        this.f69166C = c23216e.getCurrentLocale();
        this.f69167D = c23216e.getServerKey();
        this.f69168E = c23216e.getApiEndpoints();
    }

    @Override // yg0.C23216e, ru.mail.libverify.storage.InstanceConfig
    public final Map getApiEndpoints() {
        return this.f69168E;
    }

    @Override // qf0.AbstractC20472a, ru.mail.libverify.storage.InstanceConfig
    public final Locale getCurrentLocale() {
        return this.f69166C;
    }

    @Override // yg0.C23216e, ru.mail.libverify.storage.InstanceConfig
    public final String getHashedId() {
        return AbstractC21229m.m68292v(this.f69165B);
    }

    @Override // yg0.C23216e, ru.mail.libverify.storage.InstanceConfig
    public final String getId() {
        return this.f69165B;
    }

    @Override // yg0.C23216e, ru.mail.libverify.storage.InstanceConfig
    public final String getServerKey() {
        return this.f69167D;
    }
}
