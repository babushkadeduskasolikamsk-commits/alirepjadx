package bd;

import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: bd.a */
/* loaded from: classes.dex */
public final class C3350a implements InterfaceC19766u {

    /* renamed from: a */
    public static final a f11878a = new a(null);

    /* renamed from: bd.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C19770y c19770yMo57731b = chain.mo57731b();
        C19770y.a aVarM63663i = c19770yMo57731b.m63663i();
        if (CollectionsKt.listOf((Object[]) new String[]{"GET", "HEAD", "OPTIONS", "DELETE"}).contains(c19770yMo57731b.m63662h())) {
            aVarM63663i.m63675i("Content-Type");
        } else if (c19770yMo57731b.m63660f().m63262b("Content-Type") == null) {
            aVarM63663i.m63671e("Content-Type", MimeType.JSON);
        }
        return chain.mo57730a(aVarM63663i.m63668b());
    }
}
