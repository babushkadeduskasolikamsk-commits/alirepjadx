package p310iw;

import com.fusion.functions.FusionFunction;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.FusionScope;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p310iw.InterfaceC16873a;
import p535qx.C20547k;
import uy.AbstractC22301e;

/* renamed from: iw.b */
/* loaded from: classes.dex */
public final class C16874b implements InterfaceC16873a {

    /* renamed from: d */
    public static final a f49307d = new a(null);

    /* renamed from: e */
    public static final C20547k f49308e = AtomTypes.f27163d.m32980l();

    /* renamed from: a */
    public InterfaceC16875c f49309a;

    /* renamed from: b */
    public int f49310b;

    /* renamed from: c */
    public AbstractC22301e.b f49311c;

    /* renamed from: iw.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C16874b(InterfaceC16875c functionHandler, int i11) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.f49309a = functionHandler;
        this.f49310b = i11;
    }

    @Override // p310iw.InterfaceC16873a
    /* renamed from: a */
    public Object mo51185a(long j11, FusionScope fusionScope, FusionFunction.Args args) {
        return InterfaceC16873a.a.m55867a(this, j11, fusionScope, args);
    }

    @Override // p310iw.InterfaceC16873a
    /* renamed from: b */
    public Object mo51186b(long j11, List args) {
        Intrinsics.checkNotNullParameter(args, "args");
        C20547k c20547k = f49308e;
        if (j11 == c20547k.m65664o().m68544a()) {
            Long lM60512g = AbstractC18807q.m60512g(CollectionsKt.getOrNull(args, 0));
            if (lM60512g == null) {
                return null;
            }
            int iLongValue = (int) lM60512g.longValue();
            Object orNull = CollectionsKt.getOrNull(args, 1);
            Object objM60518m = orNull != null ? AbstractC18807q.m60518m(orNull) : null;
            AbstractC22301e.b bVar = objM60518m instanceof AbstractC22301e.b ? (AbstractC22301e.b) objM60518m : null;
            this.f49310b = iLongValue;
            this.f49311c = bVar;
            if (bVar != null) {
                this.f49309a.mo32674b(iLongValue, bVar);
            } else {
                this.f49309a.mo32673a(iLongValue);
            }
        } else if (j11 == c20547k.m65659j().m68544a()) {
            Long lM60512g2 = AbstractC18807q.m60512g(CollectionsKt.getOrNull(args, 0));
            if (lM60512g2 == null) {
                return null;
            }
            int iLongValue2 = (int) lM60512g2.longValue();
            Object orNull2 = CollectionsKt.getOrNull(args, 1);
            Object objM60518m2 = orNull2 != null ? AbstractC18807q.m60518m(orNull2) : null;
            AbstractC22301e.b bVar2 = objM60518m2 instanceof AbstractC22301e.b ? (AbstractC22301e.b) objM60518m2 : null;
            this.f49310b = iLongValue2;
            this.f49311c = bVar2;
            if (bVar2 != null) {
                this.f49309a.mo32676d(iLongValue2, bVar2);
            } else {
                this.f49309a.mo32675c(iLongValue2);
            }
        } else if (j11 == c20547k.m65660k().m68544a()) {
            return Integer.valueOf(this.f49309a.getItemCount());
        }
        return null;
    }

    /* renamed from: c */
    public final int m55868c() {
        return this.f49310b;
    }

    /* renamed from: d */
    public final void m55869d() {
        AbstractC22301e.b bVar = this.f49311c;
        if (bVar != null) {
            this.f49309a.mo32674b(this.f49310b, bVar);
        } else {
            this.f49309a.mo32673a(this.f49310b);
        }
    }

    /* renamed from: e */
    public final void m55870e(InterfaceC16875c interfaceC16875c) {
        Intrinsics.checkNotNullParameter(interfaceC16875c, "<set-?>");
        this.f49309a = interfaceC16875c;
    }

    /* renamed from: f */
    public final void m55871f(int i11) {
        this.f49310b = i11;
    }

    /* renamed from: g */
    public final void m55872g(AbstractC22301e.b bVar) {
        this.f49311c = bVar;
    }
}
