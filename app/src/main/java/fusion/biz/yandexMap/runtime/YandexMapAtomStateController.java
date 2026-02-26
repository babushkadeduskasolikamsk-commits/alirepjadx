package fusion.biz.yandexMap.runtime;

import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.BizAtomTypes;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p310iw.InterfaceC16873a;
import r90.C20697a;
import r90.C20699c;
import r90.C20700d;
import r90.C20702f;
import r90.C20704h;
import r90.C20707k;
import r90.C20708l;
import r90.C20709m;
import r90.C20710n;
import s90.C21483a;

/* loaded from: classes4.dex */
public final class YandexMapAtomStateController implements InterfaceC16873a {

    /* renamed from: b */
    public static final C14572a f43064b = new C14572a(null);

    /* renamed from: c */
    public static final C21483a f43065c = BizAtomTypes.f43015d.m51163n();

    /* renamed from: a */
    public InterfaceC14573a f43066a;

    /* renamed from: fusion.biz.yandexMap.runtime.YandexMapAtomStateController$a */
    public static final class C14572a {
        public /* synthetic */ C14572a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C14572a() {
        }
    }

    public YandexMapAtomStateController(InterfaceC14573a functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.f43066a = functionHandler;
    }

    @Override // p310iw.InterfaceC16873a
    /* renamed from: a */
    public Object mo51185a(long j11, FusionScope fusionScope, FusionFunction.Args args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (j11 != f43065c.m68959s().m68544a()) {
            return InterfaceC16873a.a.m55867a(this, j11, fusionScope, args);
        }
        m51188d(fusionScope, args);
        return null;
    }

    @Override // p310iw.InterfaceC16873a
    /* renamed from: b */
    public Object mo51186b(long j11, List args) {
        C20704h c20704hM51190f;
        C20704h c20704hMo51215h;
        C20707k c20707kMo51209b;
        Intrinsics.checkNotNullParameter(args, "args");
        C21483a c21483a = f43065c;
        if (j11 == c21483a.m68942B().m68544a()) {
            return Boolean.valueOf(m51191g(args));
        }
        if (j11 == c21483a.m68966z().m68544a()) {
            this.f43066a.resetMapStyles();
            return null;
        }
        if (j11 == c21483a.m68948H().m68544a()) {
            this.f43066a.wipe();
            return null;
        }
        if (j11 == c21483a.m68947G().m68544a()) {
            C20709m c20709mM51193i = m51193i(args);
            if (c20709mM51193i != null) {
                return c20709mM51193i.m66274a();
            }
            return null;
        }
        if (j11 == c21483a.m68951k().m68544a()) {
            C20700d c20700dM51187c = m51187c(args);
            if (c20700dM51187c != null) {
                return c20700dM51187c.m66238e();
            }
            return null;
        }
        if (j11 == c21483a.m68949I().m68544a()) {
            C20704h c20704hM66261a = C20704h.f60949c.m66261a(CollectionsKt.getOrNull(args, 0));
            if (c20704hM66261a == null || (c20707kMo51209b = this.f43066a.mo51209b(c20704hM66261a)) == null) {
                return null;
            }
            return c20707kMo51209b.m66269c();
        }
        if (j11 == c21483a.m68941A().m68544a()) {
            C20707k c20707kM66270a = C20707k.f60957c.m66270a(CollectionsKt.getOrNull(args, 0));
            if (c20707kM66270a == null || (c20704hMo51215h = this.f43066a.mo51215h(c20707kM66270a)) == null) {
                return null;
            }
            return c20704hMo51215h.m66260c();
        }
        if (j11 == c21483a.m68953m().m68544a()) {
            C20709m focusRegion = this.f43066a.getFocusRegion();
            if (focusRegion != null) {
                return focusRegion.m66274a();
            }
            return null;
        }
        if (j11 == c21483a.m68943C().m68544a()) {
            C20700d c20700dCameraPosition = this.f43066a.mo51212e().cameraPosition();
            if (c20700dCameraPosition != null) {
                return c20700dCameraPosition.m66238e();
            }
            return null;
        }
        if (j11 == c21483a.m68944D().m68544a()) {
            return this.f43066a.mo51212e().isAnchorEnabled();
        }
        if (j11 == c21483a.m68946F().m68544a()) {
            m51192h(args);
            return null;
        }
        if (j11 == c21483a.m68945E().m68544a()) {
            this.f43066a.mo51212e().resetAnchor();
            return null;
        }
        if (j11 == c21483a.m68964x().m68544a()) {
            C20710n c20710nM51189e = m51189e(args);
            if (c20710nM51189e != null) {
                return c20710nM51189e.m66277c();
            }
            return null;
        }
        if (j11 != c21483a.m68965y().m68544a() || (c20704hM51190f = m51190f(args)) == null) {
            return null;
        }
        return c20704hM51190f.m66260c();
    }

    /* renamed from: c */
    public final C20700d m51187c(List args) {
        Intrinsics.checkNotNullParameter(args, "args");
        C20702f c20702fM66255g = C20702f.f60940g.m66255g(CollectionsKt.getOrNull(args, 0));
        Object orNull = CollectionsKt.getOrNull(args, 1);
        Double dM60511f = orNull != null ? AbstractC18807q.m60511f(orNull) : null;
        Object orNull2 = CollectionsKt.getOrNull(args, 2);
        Double dM60511f2 = orNull2 != null ? AbstractC18807q.m60511f(orNull2) : null;
        C20708l c20708lM66273a = C20708l.f60960c.m66273a(CollectionsKt.getOrNull(args, 3));
        if (c20702fM66255g == null) {
            return this.f43066a.cameraPosition();
        }
        if (dM60511f == null && dM60511f2 == null) {
            return this.f43066a.mo51214g(c20702fM66255g, c20708lM66273a);
        }
        if (dM60511f == null || dM60511f2 == null) {
            return null;
        }
        return this.f43066a.mo51216i(c20702fM66255g, dM60511f.doubleValue(), dM60511f2.doubleValue(), c20708lM66273a);
    }

    /* renamed from: d */
    public final void m51188d(final FusionScope fusionScope, final FusionFunction.Args args) {
        C20700d c20700dM66239a = C20700d.f60932e.m66239a(args.m32868b(0, fusionScope));
        if (c20700dM66239a == null) {
            return;
        }
        this.f43066a.mo51213f(c20700dM66239a, C20699c.f60929c.m66233a(args.m32868b(1, fusionScope)), new Function1<Boolean, Unit>() { // from class: fusion.biz.yandexMap.runtime.YandexMapAtomStateController$handleMoveFunction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z11) {
                args.m32868b(2, FusionScope.f27302j.m33138b(fusionScope, Boolean.valueOf(z11)));
            }
        });
    }

    /* renamed from: e */
    public final C20710n m51189e(List list) {
        Object orNull;
        Long lM60512g;
        C20704h c20704hM66261a = C20704h.f60949c.m66261a(CollectionsKt.getOrNull(list, 0));
        if (c20704hM66261a == null || (orNull = CollectionsKt.getOrNull(list, 1)) == null || (lM60512g = AbstractC18807q.m60512g(orNull)) == null) {
            return null;
        }
        return this.f43066a.mo51210c().mo51218b(c20704hM66261a, lM60512g.longValue());
    }

    /* renamed from: f */
    public final C20704h m51190f(List list) {
        Object orNull;
        Long lM60512g;
        C20710n c20710nM66278a = C20710n.f60968c.m66278a(CollectionsKt.getOrNull(list, 0));
        if (c20710nM66278a == null || (orNull = CollectionsKt.getOrNull(list, 1)) == null || (lM60512g = AbstractC18807q.m60512g(orNull)) == null) {
            return null;
        }
        return this.f43066a.mo51210c().mo51217a(c20710nM66278a, lM60512g.longValue());
    }

    /* renamed from: g */
    public final boolean m51191g(List list) {
        String strM60513h = AbstractC18807q.m60513h(CollectionsKt.getOrNull(list, 0));
        if (strM60513h == null) {
            return false;
        }
        Long lM60512g = AbstractC18807q.m60512g(CollectionsKt.getOrNull(list, 1));
        return this.f43066a.mo51208a(lM60512g != null ? Integer.valueOf((int) lM60512g.longValue()) : null, strM60513h);
    }

    /* renamed from: h */
    public final void m51192h(List list) {
        C20697a c20697aM66227a;
        C20697a.a aVar = C20697a.f60923c;
        C20697a c20697aM66227a2 = aVar.m66227a(CollectionsKt.getOrNull(list, 0));
        if (c20697aM66227a2 == null || (c20697aM66227a = aVar.m66227a(CollectionsKt.getOrNull(list, 1))) == null) {
            return;
        }
        this.f43066a.mo51212e().mo51219a(c20697aM66227a2, c20697aM66227a);
    }

    /* renamed from: i */
    public final C20709m m51193i(List args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.f43066a.mo51211d(C20700d.f60932e.m66239a(CollectionsKt.getOrNull(args, 0)));
    }

    /* renamed from: j */
    public final void m51194j(InterfaceC14573a interfaceC14573a) {
        Intrinsics.checkNotNullParameter(interfaceC14573a, "<set-?>");
        this.f43066a = interfaceC14573a;
    }
}
