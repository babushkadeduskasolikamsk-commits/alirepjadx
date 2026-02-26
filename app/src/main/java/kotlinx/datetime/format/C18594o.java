package kotlinx.datetime.format;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.DecimalFractionFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.o */
/* loaded from: classes6.dex */
public final class C18594o extends DecimalFractionFieldFormatDirective {

    /* renamed from: g */
    public static final a f54012g = new a(null);

    /* renamed from: h */
    public static final List f54013h = CollectionsKt.listOf((Object[]) new Integer[]{0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* renamed from: i */
    public static final List f54014i = CollectionsKt.listOf((Object[]) new Integer[]{2, 1, 0, 2, 1, 0, 2, 1, 0});

    /* renamed from: e */
    public final int f54015e;

    /* renamed from: f */
    public final int f54016f;

    /* renamed from: kotlinx.datetime.format.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ C18594o(int i11, int i12, List list, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, (i13 & 4) != 0 ? f54013h : list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18594o)) {
            return false;
        }
        C18594o c18594o = (C18594o) obj;
        return this.f54015e == c18594o.f54015e && this.f54016f == c18594o.f54016f;
    }

    public int hashCode() {
        return (this.f54015e * 31) + this.f54016f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18594o(int i11, int i12, List zerosToAdd) {
        super(TimeFields.f53901a.m59604a(), i11, i12, zerosToAdd);
        Intrinsics.checkNotNullParameter(zerosToAdd, "zerosToAdd");
        this.f54015e = i11;
        this.f54016f = i12;
    }
}
