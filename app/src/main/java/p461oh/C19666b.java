package p461oh;

import com.aliexpress.aer.core.network.model.request.Request;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p187eh.C14253c;
import p220fh.C14492a;
import p220fh.C14495d;
import p744xg.InterfaceC22986b;
import p744xg.InterfaceC22988d;

/* renamed from: oh.b */
/* loaded from: classes.dex */
public final class C19666b implements InterfaceC22986b {

    /* renamed from: d */
    public static final a f57652d = new a(null);

    /* renamed from: a */
    public final Gson f57653a;

    /* renamed from: b */
    public final C14492a f57654b;

    /* renamed from: c */
    public final Map f57655c;

    /* renamed from: oh.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C19666b(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f57653a = gson;
        this.f57654b = new C14492a(gson);
        this.f57655c = MapsKt.mapOf(TuplesKt.m57998to(C14253c.f42083a.getKey(), new C14495d(gson)));
    }

    @Override // p744xg.InterfaceC22986b
    /* renamed from: a */
    public InterfaceC22988d mo62788a(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!m62789b(request)) {
            return this.f57654b;
        }
        C14495d c14495d = (C14495d) this.f57655c.get(request.getConfiguration().getKey());
        return c14495d != null ? c14495d : this.f57654b;
    }

    /* renamed from: b */
    public final boolean m62789b(Request request) {
        return Intrinsics.areEqual(CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) request.getPath(), new String[]{"/"}, false, 0, 6, (Object) null)), "aer-jsonapi");
    }
}
