package th0;

import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import th0.InterfaceC21869h;

/* renamed from: th0.d */
/* loaded from: classes6.dex */
public final class C21865d {

    /* renamed from: b */
    public static final a f64946b = new a(null);

    /* renamed from: a */
    public final List f64947a = new ArrayList();

    /* renamed from: th0.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: b */
    public static /* synthetic */ C21865d m69876b(C21865d c21865d, String str, String str2, InterfaceC21869h interfaceC21869h, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return c21865d.m69877a(str, str2, interfaceC21869h);
    }

    /* renamed from: a */
    public final C21865d m69877a(String name, String str, InterfaceC21869h body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f64947a.add(new C21867f(name, str, body.getContentType(), body));
        return this;
    }

    /* renamed from: c */
    public final C21865d m69878c(String name, String content) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(content, "content");
        this.f64947a.add(new C21867f(name, null, null, InterfaceC21869h.a.m69894c(InterfaceC21869h.f64955o0, MimeType.TEXT, content, null, 4, null), 6, null));
        return this;
    }

    /* renamed from: d */
    public final InterfaceC21869h m69879d() {
        String str = String.format("------------%016x", Arrays.copyOf(new Object[]{Long.valueOf(Random.INSTANCE.nextLong())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        return new C21864c(str, CollectionsKt.toList(this.f64947a));
    }
}
