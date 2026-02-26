package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.datetime.internal.format.w */
/* loaded from: classes6.dex */
public final class C18652w extends AbstractC18612a {

    /* renamed from: a */
    public final InterfaceC18613b f54138a;

    /* renamed from: b */
    public final int f54139b;

    /* renamed from: c */
    public final int f54140c;

    /* renamed from: d */
    public final String f54141d;

    /* renamed from: e */
    public final Integer f54142e;

    /* renamed from: f */
    public final InterfaceC18623l f54143f;

    /* renamed from: g */
    public final int f54144g;

    public /* synthetic */ C18652w(InterfaceC18613b interfaceC18613b, int i11, int i12, String str, Integer num, InterfaceC18623l interfaceC18623l, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC18613b, i11, i12, (i13 & 8) != 0 ? interfaceC18613b.getName() : str, (i13 & 16) != 0 ? null : num, (i13 & 32) != 0 ? null : interfaceC18623l);
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18624m
    /* renamed from: a */
    public InterfaceC18613b mo59866a() {
        return this.f54138a;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18624m
    /* renamed from: b */
    public InterfaceC18623l mo59867b() {
        return this.f54143f;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18624m
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Integer getDefaultValue() {
        return this.f54142e;
    }

    /* renamed from: d */
    public final int m59921d() {
        return this.f54144g;
    }

    /* renamed from: e */
    public final int m59922e() {
        return this.f54140c;
    }

    /* renamed from: f */
    public final int m59923f() {
        return this.f54139b;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18624m
    public String getName() {
        return this.f54141d;
    }

    public C18652w(InterfaceC18613b accessor, int i11, int i12, String name, Integer num, InterfaceC18623l interfaceC18623l) {
        int i13;
        Intrinsics.checkNotNullParameter(accessor, "accessor");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f54138a = accessor;
        this.f54139b = i11;
        this.f54140c = i12;
        this.f54141d = name;
        this.f54142e = num;
        this.f54143f = interfaceC18623l;
        if (i12 < 10) {
            i13 = 1;
        } else if (i12 < 100) {
            i13 = 2;
        } else {
            if (i12 >= 1000) {
                throw new IllegalArgumentException("Max value " + i12 + " is too large");
            }
            i13 = 3;
        }
        this.f54144g = i13;
    }
}
