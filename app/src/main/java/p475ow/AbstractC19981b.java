package p475ow;

import com.fusion.datetime.runtime.functions.C8577n;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import mw.C19252a;
import p345jw.InterfaceC17555e;
import p345jw.InterfaceC17556f;
import p345jw.InterfaceC17557g;
import p592rx.AbstractC21315f;
import p724wx.AbstractC22842c;
import p761xx.C23049b;

/* renamed from: ow.b */
/* loaded from: classes.dex */
public abstract class AbstractC19981b implements InterfaceC17556f {

    /* renamed from: a */
    public final AbstractC22842c f58688a = C19252a.f56374d;

    /* renamed from: b */
    public final AbstractC21315f f58689b;

    /* renamed from: c */
    public final byte f58690c;

    /* renamed from: ow.b$a */
    /* loaded from: classes4.dex */
    public static final class a extends AbstractC21315f {
        public a(byte b11) {
            super(b11, null);
        }
    }

    public AbstractC19981b() {
        C23049b c23049b = C23049b.f68420a;
        this.f58689b = new a(c23049b.m73016c());
        this.f58690c = c23049b.m73016c();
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
        return C8577n.f26608a.m32477b();
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: c */
    public Map mo685c(AbstractC21315f ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return MapsKt.emptyMap();
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: e */
    public List mo687e(InterfaceC17557g interfaceC17557g) {
        return InterfaceC17556f.a.m57350b(this, interfaceC17557g);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: f */
    public byte mo688f() {
        return this.f58690c;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: i */
    public AbstractC21315f mo691i() {
        return this.f58689b;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: j */
    public AbstractC22842c mo692j() {
        return this.f58688a;
    }
}
