package p268hf;

import com.p125uc.webview.export.media.MessageID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hf.c */
/* loaded from: classes.dex */
public interface InterfaceC15115c {

    /* renamed from: hf.c$a */
    public static final class a implements InterfaceC15115c {

        /* renamed from: a */
        public final String f44741a;

        public a(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.f44741a = title;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f44741a, ((a) obj).f44741a);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return this.f44741a;
        }

        public int hashCode() {
            return this.f44741a.hashCode();
        }

        public String toString() {
            return "Custom(title=" + this.f44741a + ")";
        }
    }

    /* renamed from: hf.c$b */
    public static final class b implements InterfaceC15115c {

        /* renamed from: a */
        public static final b f44742a = new b();

        /* renamed from: b */
        public static final String f44743b = "onAttach";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44743b;
        }

        public int hashCode() {
            return -1623424107;
        }

        public String toString() {
            return "OnAttach";
        }
    }

    /* renamed from: hf.c$c */
    public static final class c implements InterfaceC15115c {

        /* renamed from: a */
        public static final c f44744a = new c();

        /* renamed from: b */
        public static final String f44745b = "onCreate";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44745b;
        }

        public int hashCode() {
            return -1568459188;
        }

        public String toString() {
            return "OnCreate";
        }
    }

    /* renamed from: hf.c$d */
    /* loaded from: classes4.dex */
    public static final class d implements InterfaceC15115c {

        /* renamed from: a */
        public static final d f44746a = new d();

        /* renamed from: b */
        public static final String f44747b = "onCreateView";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44747b;
        }

        public int hashCode() {
            return -1504714991;
        }

        public String toString() {
            return "OnCreateView";
        }
    }

    /* renamed from: hf.c$e */
    public static final class e implements InterfaceC15115c {

        /* renamed from: a */
        public static final e f44748a = new e();

        /* renamed from: b */
        public static final String f44749b = "onDestroy";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof e);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44749b;
        }

        public int hashCode() {
            return -848776022;
        }

        public String toString() {
            return "OnDestroy";
        }
    }

    /* renamed from: hf.c$f */
    public static final class f implements InterfaceC15115c {

        /* renamed from: a */
        public static final f f44750a = new f();

        /* renamed from: b */
        public static final String f44751b = "onDestroyView";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof f);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44751b;
        }

        public int hashCode() {
            return -881656209;
        }

        public String toString() {
            return "OnDestroyView";
        }
    }

    /* renamed from: hf.c$g */
    public static final class g implements InterfaceC15115c {

        /* renamed from: a */
        public static final g f44752a = new g();

        /* renamed from: b */
        public static final String f44753b = "onDetach";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof g);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44753b;
        }

        public int hashCode() {
            return -1551389469;
        }

        public String toString() {
            return "OnDetach";
        }
    }

    /* renamed from: hf.c$h */
    public static final class h implements InterfaceC15115c {

        /* renamed from: a */
        public static final h f44754a = new h();

        /* renamed from: b */
        public static final String f44755b = "onInvisible";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof h);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44755b;
        }

        public int hashCode() {
            return 776431709;
        }

        public String toString() {
            return "OnInvisible";
        }
    }

    /* renamed from: hf.c$i */
    public static final class i implements InterfaceC15115c {

        /* renamed from: a */
        public static final i f44756a = new i();

        /* renamed from: b */
        public static final String f44757b = MessageID.onPause;

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof i);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44757b;
        }

        public int hashCode() {
            return 2039129766;
        }

        public String toString() {
            return "OnPause";
        }
    }

    /* renamed from: hf.c$j */
    public static final class j implements InterfaceC15115c {

        /* renamed from: a */
        public static final j f44758a = new j();

        /* renamed from: b */
        public static final String f44759b = "onResume";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof j);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44759b;
        }

        public int hashCode() {
            return -1150591619;
        }

        public String toString() {
            return "OnResume";
        }
    }

    /* renamed from: hf.c$k */
    public static final class k implements InterfaceC15115c {

        /* renamed from: a */
        public static final k f44760a = new k();

        /* renamed from: b */
        public static final String f44761b = "onStart";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof k);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44761b;
        }

        public int hashCode() {
            return 2042447122;
        }

        public String toString() {
            return "OnStart";
        }
    }

    /* renamed from: hf.c$l */
    public static final class l implements InterfaceC15115c {

        /* renamed from: a */
        public static final l f44762a = new l();

        /* renamed from: b */
        public static final String f44763b = MessageID.onStop;

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof l);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44763b;
        }

        public int hashCode() {
            return -1319587502;
        }

        public String toString() {
            return "OnStop";
        }
    }

    /* renamed from: hf.c$m */
    public static final class m implements InterfaceC15115c {

        /* renamed from: a */
        public static final m f44764a = new m();

        /* renamed from: b */
        public static final String f44765b = "onVisible";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof m);
        }

        @Override // p268hf.InterfaceC15115c
        public String getTitle() {
            return f44765b;
        }

        public int hashCode() {
            return -1939405534;
        }

        public String toString() {
            return "OnVisible";
        }
    }

    String getTitle();
}
