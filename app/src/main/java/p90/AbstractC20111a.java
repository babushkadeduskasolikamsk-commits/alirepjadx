package p90;

import com.fusion.functions.FusionFunction;
import fusion.biz.common.C14557c;
import fusion.biz.common.C14558d;
import fusion.biz.common.C14560f;
import fusion.biz.common.C14561g;
import fusion.biz.common.C14562h;
import fusion.biz.common.authorization.C14554c;
import fusion.biz.common.authorization.C14555d;
import fusion.biz.common.authorization.Login;
import fusion.biz.common.time.C14563a;
import fusion.biz.common.time.Delay;
import fusion.biz.common.time.Timer;
import fusion.biz.example.ExampleNodeFactory;
import fusion.biz.htmlText.HTMLTextNodeFactory;
import fusion.biz.parser.factory.C14566a;
import fusion.biz.parser.factory.C14567b;
import fusion.biz.parser.factory.C14568c;
import fusion.biz.parser.factory.CircleProgressBarNodeFactory;
import fusion.biz.parser.factory.HomeColumnNodeFactory;
import fusion.biz.parser.factory.HomepageColumnNodeFactory;
import fusion.biz.parser.factory.PdpVideoNodeFactory;
import fusion.biz.structure.BizAtomTypes;
import fusion.biz.structure.C14569a;
import fusion.biz.video.VideoNodeFactory;
import fusion.biz.yandexMap.runtime.YandexMapNodeFactory;
import g90.C14793b;
import g90.C14794c;
import g90.C14795d;
import g90.C14796e;
import j90.C17477a;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import m90.C19062a;
import m90.C19063b;
import n90.C19410c;
import p345jw.InterfaceC17555e;
import p345jw.InterfaceC17556f;
import p345jw.InterfaceC17557g;
import p536qy.InterfaceC20557c;
import p592rx.AbstractC21315f;
import p724wx.AbstractC22842c;
import p761xx.C23049b;

/* renamed from: p90.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20111a implements InterfaceC17556f {

    /* renamed from: a */
    public final byte f59023a = C23049b.f68420a.m73014a();

    /* renamed from: b */
    public final BizAtomTypes f59024b = BizAtomTypes.f43015d;

    /* renamed from: c */
    public final C14569a f59025c = C14569a.f43033d;

    /* renamed from: p90.a$a */
    public /* synthetic */ class a implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final a f59026a = new a();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final VideoNodeFactory mo61809a(int i11, int i12) {
            return new VideoNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, VideoNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: p90.a$b */
    public /* synthetic */ class b implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final b f59027a = new b();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final YandexMapNodeFactory mo61809a(int i11, int i12) {
            return new YandexMapNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, YandexMapNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: p90.a$c */
    public /* synthetic */ class c implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final c f59028a = new c();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ExampleNodeFactory mo61809a(int i11, int i12) {
            return new ExampleNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, ExampleNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: p90.a$d */
    public /* synthetic */ class d implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final d f59029a = new d();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C14567b mo61809a(int i11, int i12) {
            return new C14567b(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, C14567b.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: p90.a$e */
    public /* synthetic */ class e implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final e f59030a = new e();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HomepageColumnNodeFactory mo61809a(int i11, int i12) {
            return new HomepageColumnNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, HomepageColumnNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: p90.a$f */
    public /* synthetic */ class f implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final f f59031a = new f();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C14568c mo61809a(int i11, int i12) {
            return new C14568c(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, C14568c.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: p90.a$g */
    public /* synthetic */ class g implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final g f59032a = new g();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CircleProgressBarNodeFactory mo61809a(int i11, int i12) {
            return new CircleProgressBarNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, CircleProgressBarNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: p90.a$h */
    public /* synthetic */ class h implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final h f59033a = new h();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HomeColumnNodeFactory mo61809a(int i11, int i12) {
            return new HomeColumnNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, HomeColumnNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: p90.a$i */
    public /* synthetic */ class i implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final i f59034a = new i();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C14566a mo61809a(int i11, int i12) {
            return new C14566a(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, C14566a.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: p90.a$j */
    public /* synthetic */ class j implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final j f59035a = new j();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PdpVideoNodeFactory mo61809a(int i11, int i12) {
            return new PdpVideoNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, PdpVideoNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: p90.a$k */
    public /* synthetic */ class k implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final k f59036a = new k();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HTMLTextNodeFactory mo61809a(int i11, int i12) {
            return new HTMLTextNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, HTMLTextNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: a */
    public InterfaceC17555e mo683a() {
        return InterfaceC17556f.a.m57352d(this);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: b */
    public List mo684b(AbstractC22842c ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return CollectionsKt.listOf((Object[]) new FusionFunction[]{C19063b.f55529a, C14794c.f43742a, C14793b.f43739a, C14795d.f43745a, C19062a.f55526a, C19410c.f56933a, C14557c.f42966a, Login.f42957a, C14555d.f42963a, Delay.f42981a, C17477a.f50531a, C14561g.f42975a, C14562h.f42978a, C14558d.f42969a, C14796e.f43748a, C14560f.f42972a, C14554c.f42960a, Timer.f42985a});
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: c */
    public Map mo685c(AbstractC21315f ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        BizAtomTypes bizAtomTypes = BizAtomTypes.f43015d;
        return MapsKt.mapOf(TuplesKt.m57998to(bizAtomTypes.m51154e().mo493g(), c.f59028a), TuplesKt.m57998to(bizAtomTypes.m51158i().mo493g(), d.f59029a), TuplesKt.m57998to(bizAtomTypes.m51157h().mo493g(), e.f59030a), TuplesKt.m57998to(bizAtomTypes.m51160k().mo493g(), f.f59031a), TuplesKt.m57998to(bizAtomTypes.m51153d().mo493g(), g.f59032a), TuplesKt.m57998to(bizAtomTypes.m51155f().mo493g(), h.f59033a), TuplesKt.m57998to(bizAtomTypes.m51156g().mo493g(), i.f59034a), TuplesKt.m57998to(bizAtomTypes.m51161l().mo493g(), j.f59035a), TuplesKt.m57998to(bizAtomTypes.m51159j().mo493g(), k.f59036a), TuplesKt.m57998to(bizAtomTypes.m51162m().mo493g(), a.f59026a), TuplesKt.m57998to(bizAtomTypes.m51163n().mo493g(), b.f59027a));
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: e */
    public List mo687e(InterfaceC17557g registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        return CollectionsKt.listOf(C14563a.f42988a);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: f */
    public byte mo688f() {
        return this.f59023a;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public BizAtomTypes mo691i() {
        return this.f59024b;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C14569a mo692j() {
        return this.f59025c;
    }
}
