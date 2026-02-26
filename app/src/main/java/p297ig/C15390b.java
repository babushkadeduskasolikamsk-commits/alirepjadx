package p297ig;

import com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ig.b */
/* loaded from: classes.dex */
public final class C15390b implements InterfaceC15389a {

    /* renamed from: a */
    public int f45459a;

    /* renamed from: b */
    public int f45460b;

    /* renamed from: c */
    public ColorSystemElementsChanger.BarStyle f45461c;

    public C15390b(int i11, int i12, ColorSystemElementsChanger.BarStyle statusBarStyle) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        this.f45459a = i11;
        this.f45460b = i12;
        this.f45461c = statusBarStyle;
    }

    @Override // p297ig.InterfaceC15389a
    /* renamed from: a */
    public void mo20837a(int i11) {
        this.f45460b = i11;
    }

    /* renamed from: b */
    public int m53444b() {
        return this.f45460b;
    }

    @Override // p297ig.InterfaceC15389a
    /* renamed from: c */
    public void mo20838c(ColorSystemElementsChanger.BarStyle barStyle) {
        Intrinsics.checkNotNullParameter(barStyle, "<set-?>");
        this.f45461c = barStyle;
    }

    @Override // p297ig.InterfaceC15389a
    /* renamed from: d */
    public void mo20839d(int i11) {
        this.f45459a = i11;
    }

    /* renamed from: e */
    public int m53445e() {
        return this.f45459a;
    }

    /* renamed from: f */
    public ColorSystemElementsChanger.BarStyle m53446f() {
        return this.f45461c;
    }

    public /* synthetic */ C15390b(int i11, int i12, ColorSystemElementsChanger.BarStyle barStyle, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12, (i13 & 4) != 0 ? ColorSystemElementsChanger.BarStyle.Default : barStyle);
    }
}
