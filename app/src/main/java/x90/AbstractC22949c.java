package x90;

import ba0.C3340a;
import ca0.C3637a;
import fusion.p228ds.parser.factory.laimonFresh.LFButtonNodeFactory;
import fusion.p228ds.parser.factory.laimonFresh.LFCheckboxNodeFactory;
import fusion.p228ds.parser.factory.laimonFresh.LFInputLabelNodeFactory;
import fusion.p228ds.parser.factory.laimonFresh.LFLoaderNodeFactory;
import fusion.p228ds.parser.factory.laimonFresh.LFRadioButtonNodeFactory;
import fusion.p228ds.parser.factory.old.CheckboxNodeFactory;
import fusion.p228ds.parser.factory.old.LoaderNodeFactory;
import fusion.p228ds.parser.factory.old.OldButtonNodeFactory;
import fusion.p228ds.parser.factory.old.PagingRowNodeFactory;
import fusion.p228ds.parser.factory.old.RadioButtonNodeFactory;
import fusion.p228ds.parser.factory.old.ShimmerNodeFactory;
import fusion.p228ds.parser.factory.old.SwitchNodeFactory;
import fusion.p228ds.parser.factory.old.TabRowNodeFactory;
import fusion.p228ds.structure.atoms.DSAtomTypes;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.LFAtomTypes;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import p345jw.InterfaceC17555e;
import p345jw.InterfaceC17556f;
import p345jw.InterfaceC17557g;
import p536qy.InterfaceC20557c;
import p592rx.AbstractC21315f;
import p724wx.AbstractC22842c;
import p761xx.C23049b;

/* renamed from: x90.c */
/* loaded from: classes3.dex */
public abstract class AbstractC22949c implements InterfaceC17556f {

    /* renamed from: a */
    public final byte f67939a = C23049b.f68420a.m73017d();

    /* renamed from: b */
    public final AbstractC21315f f67940b = DSAtomTypes.f43403d;

    /* renamed from: c */
    public final AbstractC22842c f67941c = C3340a.f11859d;

    /* renamed from: x90.c$a */
    public /* synthetic */ class a implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final a f67942a = new a();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LFRadioButtonNodeFactory mo61809a(int i11, int i12) {
            return new LFRadioButtonNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, LFRadioButtonNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$b */
    public /* synthetic */ class b implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final b f67943a = new b();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LFCheckboxNodeFactory mo61809a(int i11, int i12) {
            return new LFCheckboxNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, LFCheckboxNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$c */
    public /* synthetic */ class c implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final c f67944a = new c();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LFButtonNodeFactory mo61809a(int i11, int i12) {
            return new LFButtonNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, LFButtonNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$d */
    public /* synthetic */ class d implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final d f67945a = new d();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LFLoaderNodeFactory mo61809a(int i11, int i12) {
            return new LFLoaderNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, LFLoaderNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$e */
    public /* synthetic */ class e implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final e f67946a = new e();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final OldButtonNodeFactory mo61809a(int i11, int i12) {
            return new OldButtonNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, OldButtonNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$f */
    public /* synthetic */ class f implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final f f67947a = new f();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CheckboxNodeFactory mo61809a(int i11, int i12) {
            return new CheckboxNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, CheckboxNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$g */
    public /* synthetic */ class g implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final g f67948a = new g();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LoaderNodeFactory mo61809a(int i11, int i12) {
            return new LoaderNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, LoaderNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$h */
    public /* synthetic */ class h implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final h f67949a = new h();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SwitchNodeFactory mo61809a(int i11, int i12) {
            return new SwitchNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, SwitchNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$i */
    public /* synthetic */ class i implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final i f67950a = new i();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PagingRowNodeFactory mo61809a(int i11, int i12) {
            return new PagingRowNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, PagingRowNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$j */
    public /* synthetic */ class j implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final j f67951a = new j();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final RadioButtonNodeFactory mo61809a(int i11, int i12) {
            return new RadioButtonNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, RadioButtonNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$k */
    public /* synthetic */ class k implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final k f67952a = new k();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TabRowNodeFactory mo61809a(int i11, int i12) {
            return new TabRowNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, TabRowNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$l */
    public /* synthetic */ class l implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final l f67953a = new l();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ShimmerNodeFactory mo61809a(int i11, int i12) {
            return new ShimmerNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, ShimmerNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: x90.c$m */
    public /* synthetic */ class m implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final m f67954a = new m();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LFInputLabelNodeFactory mo61809a(int i11, int i12) {
            return new LFInputLabelNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, LFInputLabelNodeFactory.class, "<init>", "<init>(II)V", 0);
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
        return CollectionsKt.listOf(C3637a.f12495a);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: c */
    public Map mo685c(AbstractC21315f ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        DSAtomTypes dSAtomTypes = DSAtomTypes.f43403d;
        Pair pairM57998to = TuplesKt.m57998to(dSAtomTypes.m51544f().mo493g(), e.f67946a);
        Pair pairM57998to2 = TuplesKt.m57998to(dSAtomTypes.m51542d().mo493g(), f.f67947a);
        Pair pairM57998to3 = TuplesKt.m57998to(dSAtomTypes.m51543e().mo493g(), g.f67948a);
        Pair pairM57998to4 = TuplesKt.m57998to(dSAtomTypes.m51548j().mo493g(), h.f67949a);
        Pair pairM57998to5 = TuplesKt.m57998to(dSAtomTypes.m51545g().mo493g(), i.f67950a);
        Pair pairM57998to6 = TuplesKt.m57998to(dSAtomTypes.m51546h().mo493g(), j.f67951a);
        Pair pairM57998to7 = TuplesKt.m57998to(dSAtomTypes.m51549k().mo493g(), k.f67952a);
        Pair pairM57998to8 = TuplesKt.m57998to(dSAtomTypes.m51547i().mo493g(), l.f67953a);
        LFAtomTypes lFAtomTypes = LFAtomTypes.f43413d;
        return MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, pairM57998to6, pairM57998to7, pairM57998to8, TuplesKt.m57998to(lFAtomTypes.m51552f().mo493g(), m.f67954a), TuplesKt.m57998to(lFAtomTypes.m51554h().mo493g(), a.f67942a), TuplesKt.m57998to(lFAtomTypes.m51551e().mo493g(), b.f67943a), TuplesKt.m57998to(lFAtomTypes.m51550d().mo493g(), c.f67944a), TuplesKt.m57998to(lFAtomTypes.m51553g().mo493g(), d.f67945a));
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: e */
    public List mo687e(InterfaceC17557g interfaceC17557g) {
        return InterfaceC17556f.a.m57350b(this, interfaceC17557g);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: f */
    public byte mo688f() {
        return this.f67939a;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: i */
    public AbstractC21315f mo691i() {
        return this.f67940b;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: j */
    public AbstractC22842c mo692j() {
        return this.f67941c;
    }
}
