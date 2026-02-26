package ke0;

import com.fusion.FusionContext;
import com.fusion.nodes.FusionScope;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import ne0.AbstractC19439h;
import ne0.C19438g;
import py.C20302a;
import ru.aliexpress.mixer.experimental.C20906a;
import ru.aliexpress.mixer.experimental.C20932j;
import ru.aliexpress.mixer.experimental.InterfaceC20930h;
import ru.aliexpress.mixer.fusion.identifiers.atoms.MixerAtomTypes;

/* renamed from: ke0.b */
/* loaded from: classes3.dex */
public final class C17757b implements InterfaceC20930h {

    /* renamed from: a */
    public final FusionContext f52644a;

    /* renamed from: b */
    public final C20906a f52645b;

    /* renamed from: c */
    public final boolean f52646c;

    /* renamed from: d */
    public final C19438g f52647d;

    /* renamed from: e */
    public boolean f52648e;

    public C17757b(C20302a molecule, FusionContext fusionContext, C20906a widgetContext) {
        Intrinsics.checkNotNullParameter(molecule, "molecule");
        Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
        Intrinsics.checkNotNullParameter(widgetContext, "widgetContext");
        this.f52644a = fusionContext;
        this.f52645b = widgetContext;
        this.f52646c = AbstractC17756a.m57783a(molecule);
        this.f52647d = AbstractC19439h.m62347a(fusionContext);
    }

    @Override // ru.aliexpress.mixer.experimental.InterfaceC20930h
    /* renamed from: a */
    public void mo57787a() {
        C19438g c19438g;
        if (!this.f52646c || (c19438g = this.f52647d) == null) {
            return;
        }
        C19438g.m62345b(c19438g, this.f52644a, null, MixerAtomTypes.f62220d.m67187d().m67193m(), 2, null);
    }

    @Override // ru.aliexpress.mixer.experimental.InterfaceC20930h
    /* renamed from: b */
    public void mo57788b(C20932j params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.f52646c) {
            this.f52644a.m32402H();
            C19438g c19438g = this.f52647d;
            if (c19438g != null) {
                FusionContext fusionContext = this.f52644a;
                FusionScope.C8809a c8809a = FusionScope.f27302j;
                Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                mapCreateMapBuilder.put("isFirstTemplate", Boolean.valueOf(params.m67057a()));
                Unit unit = Unit.INSTANCE;
                c19438g.m62346a(fusionContext, c8809a.m33138b(null, MapsKt.build(mapCreateMapBuilder)), MixerAtomTypes.f62220d.m67187d().m67190j());
            }
            if (this.f52645b.m66950j(null)) {
                return;
            }
            this.f52648e = true;
            C19438g c19438g2 = this.f52647d;
            if (c19438g2 != null) {
                c19438g2.m62346a(this.f52644a, null, MixerAtomTypes.f62220d.m67187d().m67194n());
            }
        }
    }

    @Override // ru.aliexpress.mixer.experimental.InterfaceC20930h
    /* renamed from: c */
    public void mo57789c() {
        C19438g c19438g;
        if (this.f52646c && (c19438g = this.f52647d) != null) {
            C19438g.m62345b(c19438g, this.f52644a, null, MixerAtomTypes.f62220d.m67187d().m67191k(), 2, null);
        }
        this.f52644a.m32430w();
    }

    @Override // ru.aliexpress.mixer.experimental.InterfaceC20930h
    /* renamed from: d */
    public void mo57790d() {
        boolean zM66950j = this.f52645b.m66950j(null);
        if (!zM66950j) {
            this.f52644a.m32400F();
        }
        if (this.f52646c) {
            C19438g c19438g = this.f52647d;
            if (c19438g != null) {
                C19438g.m62345b(c19438g, this.f52644a, null, MixerAtomTypes.f62220d.m67187d().m67195o(), 2, null);
            }
            if (zM66950j || this.f52648e) {
                return;
            }
            this.f52648e = true;
            C19438g c19438g2 = this.f52647d;
            if (c19438g2 != null) {
                c19438g2.m62346a(this.f52644a, null, MixerAtomTypes.f62220d.m67187d().m67194n());
            }
        }
    }

    @Override // ru.aliexpress.mixer.experimental.InterfaceC20930h
    /* renamed from: e */
    public void mo57791e() {
        C19438g c19438g;
        if (!this.f52646c || (c19438g = this.f52647d) == null) {
            return;
        }
        C19438g.m62345b(c19438g, this.f52644a, null, MixerAtomTypes.f62220d.m67187d().m67192l(), 2, null);
    }

    /* renamed from: f */
    public final FusionContext m57792f() {
        return this.f52644a;
    }
}
