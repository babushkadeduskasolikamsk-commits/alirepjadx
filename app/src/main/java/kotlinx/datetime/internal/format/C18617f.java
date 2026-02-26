package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18642l;
import pa0.InterfaceC20119e;

/* renamed from: kotlinx.datetime.internal.format.f */
/* loaded from: classes6.dex */
public final class C18617f extends C18619h {

    /* renamed from: b */
    public final InterfaceC20119e f54081b;

    /* renamed from: c */
    public final C18642l f54082c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18617f(List formats) {
        super(formats);
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.f54081b = super.mo59847a();
        this.f54082c = super.mo59848b();
    }

    @Override // kotlinx.datetime.internal.format.C18619h, kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: a */
    public InterfaceC20119e mo59847a() {
        return this.f54081b;
    }

    @Override // kotlinx.datetime.internal.format.C18619h, kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: b */
    public C18642l mo59848b() {
        return this.f54082c;
    }
}
