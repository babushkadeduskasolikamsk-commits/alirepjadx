package pf0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ru.mail.libverify.api.VerifyRoute;
import ru.mail.libverify.p569e.EnumC21125b;
import ru.mail.libverify.p576k.C21149q;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: pf0.f */
/* loaded from: classes6.dex */
public class C20181f implements Gsonable {

    @NonNull
    final EnumC21125b authMethod;

    @NonNull
    final C21149q.a authType;

    @Nullable
    final VerifyRoute verifyRoute;

    private C20181f() {
        this.authMethod = EnumC21125b.DEFAULT;
        this.authType = C21149q.a.EMPTY;
        this.verifyRoute = null;
    }

    /* renamed from: a */
    public static C20181f m64648a() {
        return new C20181f(EnumC21125b.DEFAULT, C21149q.a.EMPTY, null, null);
    }

    /* renamed from: b */
    public static C20181f m64649b(VerifyRoute verifyRoute) {
        return new C20181f(EnumC21125b.MANUAL, C21149q.a.EMPTY, verifyRoute, null);
    }

    /* renamed from: c */
    public static C20181f m64650c() {
        return new C20181f(EnumC21125b.RESEND, C21149q.a.EMPTY, null, null);
    }

    /* renamed from: d */
    public static C20181f m64651d() {
        return new C20181f(EnumC21125b.VKCONNECT, C21149q.a.VKCONNECT, null, null);
    }

    /* renamed from: e */
    public final EnumC21125b m64652e() {
        return this.authMethod;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C20181f c20181f = (C20181f) obj;
            if (this.authMethod == c20181f.authMethod && this.authType == c20181f.authType && this.verifyRoute == c20181f.verifyRoute) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final C21149q.a m64653f() {
        return this.authType;
    }

    /* renamed from: g */
    public final VerifyRoute m64654g() {
        return this.verifyRoute;
    }

    public final int hashCode() {
        int iHashCode = (this.authType.hashCode() + (this.authMethod.hashCode() * 31)) * 31;
        VerifyRoute verifyRoute = this.verifyRoute;
        return iHashCode + (verifyRoute != null ? verifyRoute.hashCode() : 0);
    }

    private C20181f(@NonNull EnumC21125b enumC21125b, @NonNull C21149q.a aVar, @Nullable VerifyRoute verifyRoute, @Nullable C21149q.b bVar) {
        this.authMethod = enumC21125b;
        this.authType = aVar;
        this.verifyRoute = verifyRoute;
    }
}
