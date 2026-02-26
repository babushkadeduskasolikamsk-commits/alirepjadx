package p677vj;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: vj.c */
/* loaded from: classes4.dex */
public final class C22516c {

    /* renamed from: a */
    public final String f66882a;

    /* renamed from: b */
    public final Drawable f66883b;

    /* renamed from: c */
    public final Drawable f66884c;

    /* renamed from: d */
    public final CharSequence f66885d;

    /* renamed from: e */
    public final Integer f66886e;

    public C22516c(String str, Drawable drawable, Drawable drawable2, CharSequence charSequence, Integer num) {
        this.f66882a = str;
        this.f66883b = drawable;
        this.f66884c = drawable2;
        this.f66885d = charSequence;
        this.f66886e = num;
    }

    /* renamed from: a */
    public final Integer m71833a() {
        return this.f66886e;
    }

    /* renamed from: b */
    public final Drawable m71834b() {
        return this.f66883b;
    }

    /* renamed from: c */
    public final CharSequence m71835c() {
        return this.f66885d;
    }

    /* renamed from: d */
    public final Drawable m71836d() {
        return this.f66884c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22516c)) {
            return false;
        }
        C22516c c22516c = (C22516c) obj;
        return Intrinsics.areEqual(this.f66882a, c22516c.f66882a) && Intrinsics.areEqual(this.f66883b, c22516c.f66883b) && Intrinsics.areEqual(this.f66884c, c22516c.f66884c) && Intrinsics.areEqual(this.f66885d, c22516c.f66885d) && Intrinsics.areEqual(this.f66886e, c22516c.f66886e);
    }

    public int hashCode() {
        String str = this.f66882a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Drawable drawable = this.f66883b;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.f66884c;
        int iHashCode3 = (iHashCode2 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        CharSequence charSequence = this.f66885d;
        int iHashCode4 = (iHashCode3 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Integer num = this.f66886e;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.f66882a;
        Drawable drawable = this.f66883b;
        Drawable drawable2 = this.f66884c;
        CharSequence charSequence = this.f66885d;
        return "FilterData(id=" + str + ", leftIcon=" + drawable + ", rightIcon=" + drawable2 + ", mainText=" + ((Object) charSequence) + ", counter=" + this.f66886e + ")";
    }
}
