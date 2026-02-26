package re0;

import com.fusion.InterfaceC8680f;
import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.standard.MixerWidgetNodeFactory;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import le0.C18918a;
import me0.C19106b;
import me0.C19107c;
import me0.C19108d;
import me0.C19109e;
import me0.C19110f;
import me0.C19111g;
import me0.C19112h;
import me0.C19113i;
import me0.C19115k;
import me0.C19116l;
import me0.C19117m;
import me0.C19118n;
import me0.C19119o;
import me0.C19120p;
import me0.C19121q;
import me0.C19122r;
import ne0.C19438g;
import p345jw.InterfaceC17555e;
import p345jw.InterfaceC17556f;
import p345jw.InterfaceC17557g;
import p536qy.InterfaceC20557c;
import p592rx.AbstractC21315f;
import p592rx.C21316g;
import p661ux.C22296b;
import p724wx.AbstractC22842c;
import p761xx.C23049b;
import pe0.C20172a;
import pe0.C20173b;
import qe0.C20469a;
import qe0.C20470b;
import ru.aliexpress.mixer.fusion.functions.C20944a;
import ru.aliexpress.mixer.fusion.functions.C20945b;
import ru.aliexpress.mixer.fusion.functions.C20946c;
import ru.aliexpress.mixer.fusion.functions.C20947d;
import ru.aliexpress.mixer.fusion.functions.C20948e;
import ru.aliexpress.mixer.fusion.functions.C20949f;
import ru.aliexpress.mixer.fusion.functions.C20950g;
import ru.aliexpress.mixer.fusion.functions.C20951h;
import ru.aliexpress.mixer.fusion.functions.C20952i;
import ru.aliexpress.mixer.fusion.functions.C20953j;
import ru.aliexpress.mixer.fusion.functions.C20954k;
import ru.aliexpress.mixer.fusion.functions.C20955l;
import ru.aliexpress.mixer.fusion.functions.C20956m;
import ru.aliexpress.mixer.fusion.functions.C20957n;
import ru.aliexpress.mixer.fusion.functions.C20958o;
import ru.aliexpress.mixer.fusion.functions.C20959p;
import ru.aliexpress.mixer.fusion.functions.C20960q;
import ru.aliexpress.mixer.fusion.functions.C20961r;
import ru.aliexpress.mixer.fusion.functions.C20962s;
import ru.aliexpress.mixer.fusion.functions.C20963t;
import ru.aliexpress.mixer.fusion.functions.C20964u;
import ru.aliexpress.mixer.fusion.functions.C20965v;
import ru.aliexpress.mixer.fusion.functions.C20966w;
import ru.aliexpress.mixer.fusion.functions.HandleDeepLink;
import ru.aliexpress.mixer.fusion.functions.SubscribeOnMixerEvent;
import ru.aliexpress.mixer.fusion.functions.SubscribeToKeyboardHeight;
import ru.aliexpress.mixer.fusion.identifiers.atoms.MixerAtomTypes;

/* renamed from: re0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC20772b implements InterfaceC17556f {

    /* renamed from: a */
    public final AbstractC22842c f61368a = C22296b.f66285d;

    /* renamed from: b */
    public final AbstractC21315f f61369b = MixerAtomTypes.f62220d;

    /* renamed from: c */
    public final byte f61370c = C23049b.f68420a.m73019f();

    /* renamed from: d */
    public final List f61371d = CollectionsKt.listOf((Object[]) new FusionFunction[]{C20469a.f60194a, C20470b.f60197a, C20944a.f62154a});

    /* renamed from: re0.b$a */
    public /* synthetic */ class a implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final a f61372a = new a();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final MixerWidgetNodeFactory mo61809a(int i11, int i12) {
            return new MixerWidgetNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, MixerWidgetNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: re0.b$b */
    public /* synthetic */ class b implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final b f61373a = new b();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C18918a mo61809a(int i11, int i12) {
            return new C18918a(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, C18918a.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: re0.b$c */
    public static final class c implements InterfaceC17555e {

        /* renamed from: a */
        public final C8810a f61374a = new C8810a(MixerAtomTypes.f62220d.m67187d());

        @Override // p345jw.InterfaceC17555e
        /* renamed from: a */
        public void mo57340a(InterfaceC8680f extensions) {
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            if (this.f61374a.m33147d() != null) {
                extensions.mo32423o(Reflection.getOrCreateKotlinClass(C19438g.class), new C19438g(this.f61374a));
            }
        }

        @Override // p345jw.InterfaceC17555e
        /* renamed from: b */
        public void mo57341b(C21316g attributeId, InterfaceC8820b node) {
            Intrinsics.checkNotNullParameter(attributeId, "attributeId");
            Intrinsics.checkNotNullParameter(node, "node");
            this.f61374a.m33149f(attributeId, node);
        }
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: a */
    public InterfaceC17555e mo683a() {
        return new c();
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: b */
    public List mo684b(AbstractC22842c ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return CollectionsKt.flatten(CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf((Object[]) new FusionFunction[]{C20173b.f59131a, C20172a.f59128a, C20945b.f62157a, C20947d.f62163a, C20951h.f62175a, C20950g.f62172a, C20949f.f62169a, C20948e.f62166a, C20960q.f62202a, C20962s.f62208a, C20963t.f62209a, C20946c.f62160a, SubscribeToKeyboardHeight.f62151a, C20965v.f62214a, C20961r.f62205a, C20964u.f62212a, SubscribeOnMixerEvent.f62148a, HandleDeepLink.f62145a, C20966w.f62217a, C20957n.f62193a, C20959p.f62199a, C20955l.f62187a, C20956m.f62190a, C20954k.f62184a, C20952i.f62178a, C20953j.f62181a, C20958o.f62196a}), this.f61371d}));
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: c */
    public Map mo685c(AbstractC21315f ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        MixerAtomTypes mixerAtomTypes = MixerAtomTypes.f62220d;
        return MapsKt.mapOf(TuplesKt.m57998to(mixerAtomTypes.m67189f().mo493g(), a.f61372a), TuplesKt.m57998to(mixerAtomTypes.m67188e().mo493g(), b.f61373a));
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: e */
    public List mo687e(InterfaceC17557g registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        return CollectionsKt.listOf((Object[]) new InterfaceC8556a[]{C19116l.f55819a, C19111g.f55815a, C19115k.f55818a, C19117m.f55820a, C19112h.f55816a, C19109e.f55813a, C19122r.f55825a, C19106b.f55810a, C19113i.f55817a, C19110f.f55814a, C19108d.f55812a, C19107c.f55811a, C19121q.f55824a, C19120p.f55823a, C19118n.f55821a, C19119o.f55822a});
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: f */
    public byte mo688f() {
        return this.f61370c;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: i */
    public AbstractC21315f mo691i() {
        return this.f61369b;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: j */
    public AbstractC22842c mo692j() {
        return this.f61368a;
    }
}
