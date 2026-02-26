package com.fusion.engine;

import android.content.Context;
import androidx.collection.C1401o;
import com.fusion.AbstractC8592e;
import com.fusion.C8555c;
import com.fusion.FusionContext;
import com.fusion.FusionException;
import com.fusion.InterfaceC8561d;
import com.fusion.InterfaceC8680f;
import com.fusion.engine.network.InterfaceC8648a;
import com.fusion.engine.network.NetworkMoleculeDownloader;
import com.fusion.identifiers.C8783b;
import com.fusion.parser.binary.C8864a;
import ea0.C14207g;
import ea0.C14208h;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.ByteStreamsKt;
import kotlin.p369io.CloseableKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p171dy.C14095a;
import p345jw.C17551a;
import p345jw.InterfaceC17553c;
import p345jw.InterfaceC17554d;
import py.C20302a;

/* loaded from: classes.dex */
public final class FusionEngine implements InterfaceC8561d, InterfaceC8639g, InterfaceC8680f {

    /* renamed from: k */
    public static final C8593a f26648k = new C8593a(null);

    /* renamed from: a */
    public final Context f26649a;

    /* renamed from: b */
    public final C14208h f26650b;

    /* renamed from: c */
    public final InterfaceC17554d f26651c;

    /* renamed from: d */
    public final InterfaceC8648a f26652d;

    /* renamed from: e */
    public final /* synthetic */ C8555c f26653e;

    /* renamed from: f */
    public final C8864a f26654f;

    /* renamed from: g */
    public final HashMap f26655g;

    /* renamed from: h */
    public final C8594b f26656h;

    /* renamed from: i */
    public final HashMap f26657i;

    /* renamed from: j */
    public final C14095a f26658j;

    /* renamed from: com.fusion.engine.FusionEngine$a */
    public static final class C8593a {
        public /* synthetic */ C8593a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C8593a() {
        }
    }

    /* renamed from: com.fusion.engine.FusionEngine$b */
    public static final class C8594b extends C1401o {
        public C8594b() {
            super(10485760);
        }

        @Override // androidx.collection.C1401o
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String key, C20302a value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return value.m64985a();
        }
    }

    static {
        List listSplit$default = StringsKt.split$default((CharSequence) C8783b.f27183a.m32990a(), new char[]{'.'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Long longOrNull = StringsKt.toLongOrNull((String) it.next());
            if (longOrNull != null) {
                arrayList.add(longOrNull);
            }
        }
        if (arrayList.size() != 3) {
            throw new IllegalArgumentException("Only [MAJOR.MINOR.PATCH] semantic version is supported");
        }
    }

    public FusionEngine(Context context, C14208h c14208h, InterfaceC17554d interfaceC17554d, InterfaceC8648a interfaceC8648a) {
        this.f26649a = context;
        this.f26650b = c14208h;
        this.f26651c = interfaceC17554d;
        this.f26652d = interfaceC8648a;
        this.f26653e = new C8555c(null, 1, null);
        this.f26654f = new C8864a(interfaceC17554d, c14208h);
        this.f26655g = new HashMap();
        this.f26656h = new C8594b();
        this.f26657i = new HashMap();
        this.f26658j = new C14095a();
        interfaceC17554d.mo57338e(this);
        C8636d.f26790a.m32738b(this);
    }

    /* renamed from: A */
    public final C20302a m32549A(String name, Function0 bytes) throws FusionException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        C20302a c20302aM32552D = m32552D(name);
        if (c20302aM32552D != null) {
            return c20302aM32552D;
        }
        try {
            return m32550B(name, (byte[]) bytes.invoke());
        } catch (FusionException e11) {
            AbstractC8592e.m32546b(e11, this.f26650b, name);
            C14208h c14208h = this.f26650b;
            String message = e11.getMessage();
            if (message == null) {
                message = "Exception during molecule processing";
            }
            c14208h.m50253f(message, "FusionEngine", e11, new Function1<C14207g, Unit>() { // from class: com.fusion.engine.FusionEngine$loadMoleculeFromBytes$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C14207g c14207g) {
                    invoke2(c14207g);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull C14207g acc) {
                    Intrinsics.checkNotNullParameter(acc, "acc");
                    AbstractC8592e.m32545a(e11, acc);
                }
            });
            throw e11;
        }
    }

    /* renamed from: B */
    public final C20302a m32550B(String str, byte[] bArr) {
        C20302a c20302aM33503b = this.f26654f.m33503b(bArr, str);
        m32555w(str, c20302aM33503b);
        return c20302aM33503b;
    }

    /* renamed from: C */
    public final Reference m32551C(String str) {
        Reference reference;
        synchronized (this) {
            this.f26656h.remove(str);
            reference = (Reference) this.f26655g.remove(str);
        }
        return reference;
    }

    /* renamed from: D */
    public final C20302a m32552D(String str) {
        synchronized (this) {
            try {
                Reference reference = (Reference) this.f26655g.get(str);
                C20302a c20302a = reference != null ? (C20302a) reference.get() : null;
                if (c20302a != null) {
                    this.f26656h.put(str, c20302a);
                    return c20302a;
                }
                Unit unit = Unit.INSTANCE;
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: E */
    public final Object m32553E(String str, Continuation continuation) {
        return null;
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: b */
    public Object mo32411b(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f26653e.mo32411b(key);
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: d */
    public void mo32413d(Object key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.f26653e.mo32413d(key, obj);
    }

    @Override // com.fusion.InterfaceC8561d
    /* renamed from: j */
    public FusionContext mo32461j(C20302a molecule) {
        Intrinsics.checkNotNullParameter(molecule, "molecule");
        return new FusionContext(this.f26650b, molecule);
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: k */
    public void mo32419k(Object key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.f26653e.mo32419k(key, obj);
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: o */
    public void mo32423o(Object key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.f26653e.mo32423o(key, obj);
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: r */
    public Object mo32426r(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f26653e.mo32426r(key);
    }

    /* renamed from: v */
    public final void m32554v(FusionView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f26651c.mo57337d(view);
    }

    /* renamed from: w */
    public final void m32555w(String str, C20302a c20302a) {
        synchronized (this) {
            this.f26656h.put(str, c20302a);
            this.f26655g.put(str, new WeakReference(c20302a));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e5, code lost:
    
        if (r11 == r1) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4 A[Catch: all -> 0x0041, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003c, B:59:0x00f1, B:60:0x00f4, B:63:0x0103, B:64:0x010d, B:23:0x005f, B:43:0x00bc, B:47:0x00c4, B:51:0x00ce), top: B:71:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f1 A[Catch: all -> 0x0041, TRY_ENTER, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003c, B:59:0x00f1, B:60:0x00f4, B:63:0x0103, B:64:0x010d, B:23:0x005f, B:43:0x00bc, B:47:0x00c4, B:51:0x00ce), top: B:71:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v8, types: [ea0.h] */
    /* JADX WARN: Type inference failed for: r11v11, types: [com.fusion.FusionException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v13, types: [com.fusion.FusionException] */
    /* JADX WARN: Type inference failed for: r11v8, types: [com.fusion.FusionException] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m32556x(java.lang.String r9, java.util.Map r10, kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fusion.engine.FusionEngine.m32556x(java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: y */
    public final C20302a m32557y(String name) throws FusionException, IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        C20302a c20302aM32552D = m32552D(name);
        if (c20302aM32552D != null) {
            return c20302aM32552D;
        }
        try {
            InputStream inputStreamOpen = this.f26649a.getAssets().open(name);
            try {
                Intrinsics.checkNotNull(inputStreamOpen);
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                CloseableKt.closeFinally(inputStreamOpen, null);
                return m32550B(name, bytes);
            } finally {
            }
        } catch (FusionException e11) {
            AbstractC8592e.m32546b(e11, this.f26650b, name);
            C14208h c14208h = this.f26650b;
            String message = e11.getMessage();
            if (message == null) {
                message = "Exception during molecule processing";
            }
            c14208h.m50253f(message, "FusionEngine", e11, new Function1<C14207g, Unit>() { // from class: com.fusion.engine.FusionEngine$loadMoleculeFromAssets$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C14207g c14207g) {
                    invoke2(c14207g);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull C14207g acc) {
                    Intrinsics.checkNotNullParameter(acc, "acc");
                    AbstractC8592e.m32545a(e11, acc);
                }
            });
            throw e11;
        }
    }

    @Override // com.fusion.engine.InterfaceC8639g
    /* renamed from: z */
    public boolean mo32558z(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        m32551C(name);
        return true;
    }

    public FusionEngine(Context context, C14208h logger, InterfaceC17553c... plugins) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C17551a c17551a = new C17551a((InterfaceC17553c[]) Arrays.copyOf(plugins, plugins.length));
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        this(applicationContext, logger, c17551a, new NetworkMoleculeDownloader(applicationContext2));
    }
}
