package p005a1;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import p315j$.util.Objects;

/* renamed from: a1.i */
/* loaded from: classes3.dex */
public final class C0049i {

    /* renamed from: a */
    public final c f72a;

    /* renamed from: a1.i$a */
    public static class a implements c {

        /* renamed from: a */
        public final InputConfiguration f73a;

        public a(Object obj) {
            this.f73a = (InputConfiguration) obj;
        }

        @Override // p005a1.C0049i.c
        /* renamed from: a */
        public Object mo107a() {
            return this.f73a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Objects.equals(this.f73a, ((c) obj).mo107a());
            }
            return false;
        }

        public int hashCode() {
            return this.f73a.hashCode();
        }

        public String toString() {
            return this.f73a.toString();
        }
    }

    /* renamed from: a1.i$b */
    public static final class b extends a {
        public b(Object obj) {
            super(obj);
        }
    }

    /* renamed from: a1.i$c */
    public interface c {
        /* renamed from: a */
        Object mo107a();
    }

    public C0049i(c cVar) {
        this.f72a = cVar;
    }

    /* renamed from: b */
    public static C0049i m105b(Object obj) {
        int i11;
        if (obj != null && (i11 = Build.VERSION.SDK_INT) >= 23) {
            return i11 >= 31 ? new C0049i(new b(obj)) : new C0049i(new a(obj));
        }
        return null;
    }

    /* renamed from: a */
    public Object m106a() {
        return this.f72a.mo107a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0049i) {
            return this.f72a.equals(((C0049i) obj).f72a);
        }
        return false;
    }

    public int hashCode() {
        return this.f72a.hashCode();
    }

    public String toString() {
        return this.f72a.toString();
    }
}
