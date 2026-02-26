package androidx.recyclerview.widget;

import android.view.View;
import com.alibaba.wireless.security.SecExceptionCode;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class ViewBoundsCheck {

    /* renamed from: a */
    public final InterfaceC2592b f9303a;

    /* renamed from: b */
    public C2591a f9304b = new C2591a();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes3.dex */
    public @interface ViewBounds {
    }

    /* renamed from: androidx.recyclerview.widget.ViewBoundsCheck$a */
    public static class C2591a {

        /* renamed from: a */
        public int f9305a = 0;

        /* renamed from: b */
        public int f9306b;

        /* renamed from: c */
        public int f9307c;

        /* renamed from: d */
        public int f9308d;

        /* renamed from: e */
        public int f9309e;

        /* renamed from: a */
        public void m12232a(int i11) {
            this.f9305a = i11 | this.f9305a;
        }

        /* renamed from: b */
        public boolean m12233b() {
            int i11 = this.f9305a;
            if ((i11 & 7) != 0 && (i11 & m12234c(this.f9308d, this.f9306b)) == 0) {
                return false;
            }
            int i12 = this.f9305a;
            if ((i12 & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) != 0 && (i12 & (m12234c(this.f9308d, this.f9307c) << 4)) == 0) {
                return false;
            }
            int i13 = this.f9305a;
            if ((i13 & 1792) != 0 && (i13 & (m12234c(this.f9309e, this.f9306b) << 8)) == 0) {
                return false;
            }
            int i14 = this.f9305a;
            return (i14 & 28672) == 0 || (i14 & (m12234c(this.f9309e, this.f9307c) << 12)) != 0;
        }

        /* renamed from: c */
        public int m12234c(int i11, int i12) {
            if (i11 > i12) {
                return 1;
            }
            return i11 == i12 ? 2 : 4;
        }

        /* renamed from: d */
        public void m12235d() {
            this.f9305a = 0;
        }

        /* renamed from: e */
        public void m12236e(int i11, int i12, int i13, int i14) {
            this.f9306b = i11;
            this.f9307c = i12;
            this.f9308d = i13;
            this.f9309e = i14;
        }
    }

    /* renamed from: androidx.recyclerview.widget.ViewBoundsCheck$b */
    public interface InterfaceC2592b {
        /* renamed from: a */
        View mo11930a(int i11);

        /* renamed from: b */
        int mo11931b(View view);

        /* renamed from: c */
        int mo11932c();

        /* renamed from: d */
        int mo11933d();

        /* renamed from: e */
        int mo11934e(View view);
    }

    public ViewBoundsCheck(InterfaceC2592b interfaceC2592b) {
        this.f9303a = interfaceC2592b;
    }

    /* renamed from: a */
    public View m12230a(int i11, int i12, int i13, int i14) {
        int iMo11932c = this.f9303a.mo11932c();
        int iMo11933d = this.f9303a.mo11933d();
        int i15 = i12 > i11 ? 1 : -1;
        View view = null;
        while (i11 != i12) {
            View viewMo11930a = this.f9303a.mo11930a(i11);
            this.f9304b.m12236e(iMo11932c, iMo11933d, this.f9303a.mo11931b(viewMo11930a), this.f9303a.mo11934e(viewMo11930a));
            if (i13 != 0) {
                this.f9304b.m12235d();
                this.f9304b.m12232a(i13);
                if (this.f9304b.m12233b()) {
                    return viewMo11930a;
                }
            }
            if (i14 != 0) {
                this.f9304b.m12235d();
                this.f9304b.m12232a(i14);
                if (this.f9304b.m12233b()) {
                    view = viewMo11930a;
                }
            }
            i11 += i15;
        }
        return view;
    }

    /* renamed from: b */
    public boolean m12231b(View view, int i11) {
        this.f9304b.m12236e(this.f9303a.mo11932c(), this.f9303a.mo11933d(), this.f9303a.mo11931b(view), this.f9303a.mo11934e(view));
        if (i11 == 0) {
            return false;
        }
        this.f9304b.m12235d();
        this.f9304b.m12232a(i11);
        return this.f9304b.m12233b();
    }
}
