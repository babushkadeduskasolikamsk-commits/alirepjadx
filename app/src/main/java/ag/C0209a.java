package ag;

import com.fusion.core.runtime.rendering.FusionAtomRenderingProvider;
import com.fusion.engine.FusionEngine;
import com.fusion.engine.FusionView;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import mg.C19166a;
import p345jw.InterfaceC17553c;
import p345jw.InterfaceC17555e;
import p345jw.InterfaceC17557g;
import p592rx.AbstractC21315f;
import p724wx.AbstractC22842c;

/* renamed from: ag.a */
/* loaded from: classes4.dex */
public final class C0209a implements InterfaceC17553c {

    /* renamed from: a */
    public final AbstractC21315f f505a = new a(AbstractC0210b.f507a);

    /* renamed from: b */
    public final AbstractC22842c f506b = new b(AbstractC0210b.f507a);

    /* renamed from: ag.a$a */
    public static final class a extends AbstractC21315f {
        public a(byte b11) {
            super(b11, null);
        }
    }

    /* renamed from: ag.a$b */
    public static final class b extends AbstractC22842c {
        public b(byte b11) {
            super(b11, null);
        }
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: a */
    public InterfaceC17555e mo683a() {
        return InterfaceC17553c.a.m57347f(this);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: b */
    public List mo684b(AbstractC22842c abstractC22842c) {
        return InterfaceC17553c.a.m57346e(this, abstractC22842c);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: c */
    public Map mo685c(AbstractC21315f abstractC21315f) {
        return InterfaceC17553c.a.m57344c(this, abstractC21315f);
    }

    @Override // p345jw.InterfaceC17553c
    /* renamed from: d */
    public FusionAtomRenderingProvider mo686d() {
        return InterfaceC17553c.a.m57348g(this);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: e */
    public List mo687e(InterfaceC17557g interfaceC17557g) {
        return InterfaceC17553c.a.m57345d(this, interfaceC17557g);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: f */
    public byte mo688f() {
        return AbstractC0210b.f507a;
    }

    @Override // p345jw.InterfaceC17553c
    /* renamed from: g */
    public void mo689g(FusionEngine fusionEngine) {
        InterfaceC17553c.a.m57342a(this, fusionEngine);
    }

    @Override // p345jw.InterfaceC17553c
    /* renamed from: h */
    public void mo690h(FusionView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTestIdsGenerationEnabled(C19166a.m61459a());
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: i */
    public AbstractC21315f mo691i() {
        return this.f505a;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: j */
    public AbstractC22842c mo692j() {
        return this.f506b;
    }
}
