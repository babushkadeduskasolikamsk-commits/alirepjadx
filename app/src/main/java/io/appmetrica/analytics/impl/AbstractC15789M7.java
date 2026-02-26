package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.M7 */
/* loaded from: classes6.dex */
public abstract class AbstractC15789M7 {

    /* renamed from: a */
    public final Context f46493a;

    /* renamed from: b */
    public final ProtobufStateStorage f46494b;

    /* renamed from: c */
    public final AbstractC15837O7 f46495c;

    /* renamed from: d */
    public final InterfaceC16140an f46496d;

    /* renamed from: e */
    public final InterfaceC15970Tl f46497e;

    /* renamed from: f */
    public final InterfaceC16561ri f46498f;

    /* renamed from: g */
    public final InterfaceC16511pi f46499g;

    /* renamed from: h */
    public final InterfaceC15491A6 f46500h;

    /* renamed from: i */
    public InterfaceC15813N7 f46501i;

    public AbstractC15789M7(Context context, ProtobufStateStorage protobufStateStorage, AbstractC15837O7 abstractC15837O7, InterfaceC16140an interfaceC16140an, InterfaceC15970Tl interfaceC15970Tl, InterfaceC16561ri interfaceC16561ri, InterfaceC16511pi interfaceC16511pi, InterfaceC15491A6 interfaceC15491A6, InterfaceC15813N7 interfaceC15813N7) {
        this.f46493a = context;
        this.f46494b = protobufStateStorage;
        this.f46495c = abstractC15837O7;
        this.f46496d = interfaceC16140an;
        this.f46497e = interfaceC15970Tl;
        this.f46498f = interfaceC16561ri;
        this.f46499g = interfaceC16511pi;
        this.f46500h = interfaceC15491A6;
        this.f46501i = interfaceC15813N7;
    }

    @NotNull
    /* renamed from: a */
    public final synchronized InterfaceC15813N7 m54004a() {
        return this.f46501i;
    }

    /* renamed from: b */
    public final synchronized boolean m54007b(@NotNull InterfaceC15885Q7 interfaceC15885Q7) {
        boolean z11;
        try {
            if (interfaceC15885Q7.mo54015a() == EnumC15861P7.f46651b) {
                return false;
            }
            if (Intrinsics.areEqual(interfaceC15885Q7, this.f46501i.mo54075b())) {
                return false;
            }
            List listMo54074a = (List) this.f46496d.invoke(this.f46501i.mo54074a(), interfaceC15885Q7);
            boolean z12 = listMo54074a != null;
            if (listMo54074a == null) {
                listMo54074a = this.f46501i.mo54074a();
            }
            if (this.f46495c.mo53829a(interfaceC15885Q7, this.f46501i.mo54075b())) {
                z11 = true;
            } else {
                interfaceC15885Q7 = (InterfaceC15885Q7) this.f46501i.mo54075b();
                z11 = false;
            }
            if (z11 || z12) {
                InterfaceC15813N7 interfaceC15813N7 = this.f46501i;
                InterfaceC15813N7 interfaceC15813N72 = (InterfaceC15813N7) this.f46497e.invoke(interfaceC15885Q7, listMo54074a);
                this.f46501i = interfaceC15813N72;
                this.f46494b.save(interfaceC15813N72);
                Object[] objArr = {interfaceC15813N7, this.f46501i};
                Pattern pattern = AbstractC15603Ei.f46066a;
                String.format("Update distribution data: %s -> %s", objArr);
            }
            return z11;
        } finally {
        }
    }

    /* renamed from: c */
    public final synchronized InterfaceC15885Q7 m54008c() {
        try {
            if (!this.f46499g.mo53946a()) {
                InterfaceC15885Q7 interfaceC15885Q7 = (InterfaceC15885Q7) this.f46498f.invoke();
                this.f46499g.mo53947b();
                if (interfaceC15885Q7 != null) {
                    m54007b(interfaceC15885Q7);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (InterfaceC15885Q7) this.f46501i.mo54075b();
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC15885Q7 m54005a(@NotNull InterfaceC15885Q7 interfaceC15885Q7) {
        InterfaceC15885Q7 interfaceC15885Q7M54008c;
        this.f46500h.mo53630a(this.f46493a);
        synchronized (this) {
            m54007b(interfaceC15885Q7);
            interfaceC15885Q7M54008c = m54008c();
        }
        return interfaceC15885Q7M54008c;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC15885Q7 m54006b() {
        this.f46500h.mo53630a(this.f46493a);
        return m54008c();
    }
}
