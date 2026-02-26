package p220fh;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import p744xg.InterfaceC22985a;

/* renamed from: fh.b */
/* loaded from: classes.dex */
public final class C14493b implements InterfaceC22985a {

    /* renamed from: a */
    public final Gson f42852a;

    public C14493b(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f42852a = gson;
    }

    @Override // p744xg.InterfaceC22985a
    /* renamed from: a */
    public String mo51004a(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.f42852a.m44593w(data);
    }
}
