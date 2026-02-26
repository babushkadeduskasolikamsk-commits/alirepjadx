package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.datetime.internal.format.p */
/* loaded from: classes6.dex */
public final class C18627p extends AbstractC18612a {

    /* renamed from: a */
    public final InterfaceC18613b f54088a;

    /* renamed from: b */
    public final String f54089b;

    /* renamed from: c */
    public final Object f54090c;

    /* renamed from: d */
    public final InterfaceC18623l f54091d;

    public /* synthetic */ C18627p(InterfaceC18613b interfaceC18613b, String str, Object obj, InterfaceC18623l interfaceC18623l, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC18613b, (i11 & 2) != 0 ? interfaceC18613b.getName() : str, (i11 & 4) != 0 ? null : obj, (i11 & 8) != 0 ? null : interfaceC18623l);
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18624m
    /* renamed from: a */
    public InterfaceC18613b mo59866a() {
        return this.f54088a;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18624m
    /* renamed from: b */
    public InterfaceC18623l mo59867b() {
        return this.f54091d;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18624m
    public Object getDefaultValue() {
        return this.f54090c;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18624m
    public String getName() {
        return this.f54089b;
    }

    public C18627p(InterfaceC18613b accessor, String name, Object obj, InterfaceC18623l interfaceC18623l) {
        Intrinsics.checkNotNullParameter(accessor, "accessor");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f54088a = accessor;
        this.f54089b = name;
        this.f54090c = obj;
        this.f54091d = interfaceC18623l;
    }
}
