package ru.p590ok.tracer.lite;

import android.content.Context;
import android.util.Log;
import di0.C14055a;
import gi0.C14876b;
import hi0.InterfaceC15147b;
import ia0.InterfaceC15348a;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.p590ok.tracer.base.manifest.TracerLiteManifestUtils;
import ru.p590ok.tracer.lite.upload.TracerLiteHttpClientHolder;
import uh0.AbstractC22246a;

/* loaded from: classes6.dex */
public final class TracerLite {

    /* renamed from: a */
    public final String f63178a;

    /* renamed from: b */
    public final C21289a f63179b;

    /* renamed from: c */
    public final Context f63180c;

    /* renamed from: d */
    public final Lazy f63181d;

    /* renamed from: e */
    public final Lazy f63182e;

    /* renamed from: f */
    public final C21290a f63183f;

    /* renamed from: g */
    public final TracerLiteHttpClientHolder f63184g;

    /* renamed from: h */
    public final C14876b f63185h;

    /* renamed from: i */
    public final C14055a f63186i;

    /* renamed from: ru.ok.tracer.lite.TracerLite$a */
    public static final class C21289a {

        /* renamed from: e */
        public static final b f63187e = new b(null);

        /* renamed from: a */
        public final InterfaceC15348a f63188a;

        /* renamed from: b */
        public final int f63189b;

        /* renamed from: c */
        public final InterfaceC15348a f63190c;

        /* renamed from: d */
        public final Executor f63191d;

        /* renamed from: ru.ok.tracer.lite.TracerLite$a$a */
        public static final class a {

            /* renamed from: a */
            public InterfaceC15348a f63192a = AbstractC22246a.m70888a("https://sdk-api.apptracer.ru");

            /* renamed from: b */
            public InterfaceC15348a f63193b = AbstractC22246a.m70888a(null);

            /* renamed from: c */
            public int f63194c = -1;

            /* renamed from: d */
            public Executor f63195d;

            /* renamed from: a */
            public final C21289a m68452a() {
                return new C21289a(this, null);
            }

            /* renamed from: b */
            public final InterfaceC15348a m68453b() {
                return this.f63192a;
            }

            /* renamed from: c */
            public final Executor m68454c() {
                return this.f63195d;
            }

            /* renamed from: d */
            public final InterfaceC15348a m68455d() {
                return this.f63193b;
            }

            /* renamed from: e */
            public final int m68456e() {
                return this.f63194c;
            }

            /* renamed from: f */
            public final void m68457f(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.f63192a = AbstractC22246a.m70888a(value);
            }
        }

        /* renamed from: ru.ok.tracer.lite.TracerLite$a$b */
        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final C21289a m68458a(Function1 block) {
                Intrinsics.checkNotNullParameter(block, "block");
                a aVar = new a();
                block.invoke(aVar);
                return aVar.m68452a();
            }

            public b() {
            }
        }

        public /* synthetic */ C21289a(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar);
        }

        /* renamed from: a */
        public final String m68448a() {
            Object obj = this.f63188a.get();
            Intrinsics.checkNotNullExpressionValue(obj, "apiUrlProvider.get()");
            return (String) obj;
        }

        /* renamed from: b */
        public final Executor m68449b() {
            return this.f63191d;
        }

        /* renamed from: c */
        public final InterfaceC15348a m68450c() {
            return this.f63190c;
        }

        /* renamed from: d */
        public final int m68451d() {
            return this.f63189b;
        }

        public C21289a(a aVar) {
            this.f63188a = aVar.m68453b();
            this.f63189b = aVar.m68456e();
            this.f63190c = aVar.m68455d();
            this.f63191d = aVar.m68454c();
        }
    }

    public TracerLite(Context context, String libraryPackageName, C21289a configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f63178a = libraryPackageName;
        this.f63179b = configuration;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f63180c = applicationContext;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f63181d = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<InterfaceC15147b>() { // from class: ru.ok.tracer.lite.TracerLite$manifest$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final InterfaceC15147b invoke() {
                try {
                    return TracerLiteManifestUtils.m68433b(this.this$0.m68443h());
                } catch (Exception unused) {
                    Log.e("Tracer", "Could not find manifest for library " + this.this$0.m68443h());
                    return null;
                }
            }
        });
        this.f63182e = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<C21291b>() { // from class: ru.ok.tracer.lite.TracerLite$libraryInfo$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C21291b invoke() {
                String strMo52840b;
                String strM68443h = this.this$0.m68443h();
                InterfaceC15147b interfaceC15147bM68445j = this.this$0.m68445j();
                if (interfaceC15147bM68445j == null || (strMo52840b = interfaceC15147bM68445j.mo52840b()) == null) {
                    strMo52840b = "NA";
                }
                InterfaceC15147b interfaceC15147bM68445j2 = this.this$0.m68445j();
                return new C21291b(strM68443h, strMo52840b, interfaceC15147bM68445j2 != null ? interfaceC15147bM68445j2.mo52839a() : null);
            }
        });
        this.f63183f = new C21290a();
        this.f63184g = new TracerLiteHttpClientHolder(context, libraryPackageName, configuration.m68451d());
        this.f63185h = new C14876b(configuration.m68449b(), libraryPackageName);
        this.f63186i = new C14055a(context, libraryPackageName);
    }

    /* renamed from: b */
    public final C21289a m68437b() {
        return this.f63179b;
    }

    /* renamed from: c */
    public final Context m68438c() {
        return this.f63180c;
    }

    /* renamed from: d */
    public final C14876b m68439d() {
        return this.f63185h;
    }

    /* renamed from: e */
    public final TracerLiteHttpClientHolder m68440e() {
        return this.f63184g;
    }

    /* renamed from: f */
    public final String m68441f() {
        String str = (String) this.f63179b.m68450c().get();
        if (str != null) {
            return str;
        }
        InterfaceC15147b interfaceC15147bM68445j = m68445j();
        if (interfaceC15147bM68445j != null) {
            return interfaceC15147bM68445j.mo52842d();
        }
        return null;
    }

    /* renamed from: g */
    public final C21291b m68442g() {
        return (C21291b) this.f63182e.getValue();
    }

    /* renamed from: h */
    public final String m68443h() {
        return this.f63178a;
    }

    /* renamed from: i */
    public final C14055a m68444i() {
        return this.f63186i;
    }

    /* renamed from: j */
    public final InterfaceC15147b m68445j() {
        return (InterfaceC15147b) this.f63181d.getValue();
    }

    /* renamed from: k */
    public final C21290a m68446k() {
        return this.f63183f;
    }

    /* renamed from: l */
    public final void m68447l(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f63183f.m68460b(key, str);
    }
}
