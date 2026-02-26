package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.sl */
/* loaded from: classes6.dex */
public final class C16589sl implements InterfaceC16664vl {

    /* renamed from: a */
    public volatile C16539ql f48587a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f48588b = new CopyOnWriteArrayList();

    @Override // io.appmetrica.analytics.impl.InterfaceC16664vl
    /* renamed from: a */
    public final void mo53935a(@NotNull C16539ql c16539ql) {
        this.f48587a = c16539ql;
        Iterator it = this.f48588b.iterator();
        while (it.hasNext()) {
            ((InterfaceC16664vl) it.next()).mo53935a(c16539ql);
        }
    }

    /* renamed from: b */
    public final void m55401b(@NotNull InterfaceC16664vl interfaceC16664vl) {
        this.f48588b.remove(interfaceC16664vl);
    }

    /* renamed from: b */
    public final void m55400b(@NotNull Context context) {
        String strOptStringOrNull;
        ProtobufStateStorage<Object> protobufStateStorageM54679a = C16165bm.m54643a(C16639ul.class).m54679a(context);
        C16691wn c16691wnM53695a = C16278ga.m54855h().m54881z().m53695a();
        synchronized (c16691wnM53695a) {
            strOptStringOrNull = JsonUtils.optStringOrNull(c16691wnM53695a.f48834a.m55623a(), "device_id");
        }
        mo53935a(new C16539ql(strOptStringOrNull, c16691wnM53695a.m55552a(), (C16639ul) protobufStateStorageM54679a.read()));
    }

    @NotNull
    /* renamed from: a */
    public final C16539ql m55398a() {
        C16539ql c16539ql = this.f48587a;
        if (c16539ql != null) {
            return c16539ql;
        }
        Intrinsics.throwUninitializedPropertyAccessException("startupState");
        return null;
    }

    /* renamed from: a */
    public final void m55399a(@NotNull InterfaceC16664vl interfaceC16664vl) {
        this.f48588b.add(interfaceC16664vl);
        if (this.f48587a != null) {
            C16539ql c16539ql = this.f48587a;
            if (c16539ql == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startupState");
                c16539ql = null;
            }
            interfaceC16664vl.mo53935a(c16539ql);
        }
    }
}
