package p049c3;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* renamed from: c3.f */
/* loaded from: classes3.dex */
public final class C3587f {

    /* renamed from: a */
    public final c f12339a;

    /* renamed from: c3.f$c */
    public interface c {
        /* renamed from: a */
        Object mo15652a();

        /* renamed from: b */
        Uri mo15653b();

        /* renamed from: c */
        void mo15654c();

        /* renamed from: d */
        Uri mo15655d();

        ClipDescription getDescription();
    }

    public C3587f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f12339a = new a(uri, clipDescription, uri2);
        } else {
            this.f12339a = new b(uri, clipDescription, uri2);
        }
    }

    /* renamed from: f */
    public static C3587f m15646f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new C3587f(new a(obj));
        }
        return null;
    }

    /* renamed from: a */
    public Uri m15647a() {
        return this.f12339a.mo15653b();
    }

    /* renamed from: b */
    public ClipDescription m15648b() {
        return this.f12339a.getDescription();
    }

    /* renamed from: c */
    public Uri m15649c() {
        return this.f12339a.mo15655d();
    }

    /* renamed from: d */
    public void m15650d() {
        this.f12339a.mo15654c();
    }

    /* renamed from: e */
    public Object m15651e() {
        return this.f12339a.mo15652a();
    }

    /* renamed from: c3.f$a */
    public static final class a implements c {

        /* renamed from: a */
        public final InputContentInfo f12340a;

        public a(Object obj) {
            this.f12340a = (InputContentInfo) obj;
        }

        @Override // p049c3.C3587f.c
        /* renamed from: a */
        public Object mo15652a() {
            return this.f12340a;
        }

        @Override // p049c3.C3587f.c
        /* renamed from: b */
        public Uri mo15653b() {
            return this.f12340a.getContentUri();
        }

        @Override // p049c3.C3587f.c
        /* renamed from: c */
        public void mo15654c() {
            this.f12340a.requestPermission();
        }

        @Override // p049c3.C3587f.c
        /* renamed from: d */
        public Uri mo15655d() {
            return this.f12340a.getLinkUri();
        }

        @Override // p049c3.C3587f.c
        public ClipDescription getDescription() {
            return this.f12340a.getDescription();
        }

        public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f12340a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    public C3587f(c cVar) {
        this.f12339a = cVar;
    }

    /* renamed from: c3.f$b */
    public static final class b implements c {

        /* renamed from: a */
        public final Uri f12341a;

        /* renamed from: b */
        public final ClipDescription f12342b;

        /* renamed from: c */
        public final Uri f12343c;

        public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f12341a = uri;
            this.f12342b = clipDescription;
            this.f12343c = uri2;
        }

        @Override // p049c3.C3587f.c
        /* renamed from: a */
        public Object mo15652a() {
            return null;
        }

        @Override // p049c3.C3587f.c
        /* renamed from: b */
        public Uri mo15653b() {
            return this.f12341a;
        }

        @Override // p049c3.C3587f.c
        /* renamed from: d */
        public Uri mo15655d() {
            return this.f12343c;
        }

        @Override // p049c3.C3587f.c
        public ClipDescription getDescription() {
            return this.f12342b;
        }

        @Override // p049c3.C3587f.c
        /* renamed from: c */
        public void mo15654c() {
        }
    }
}
