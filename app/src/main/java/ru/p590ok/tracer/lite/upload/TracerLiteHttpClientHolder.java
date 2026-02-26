package ru.p590ok.tracer.lite.upload;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.p590ok.tracer.lite.TracerLite;
import th0.AbstractC21873l;
import th0.InterfaceC21863b;

/* loaded from: classes6.dex */
public final class TracerLiteHttpClientHolder {

    /* renamed from: e */
    public static final C21300a f63232e = new C21300a(null);

    /* renamed from: a */
    public final Context f63233a;

    /* renamed from: b */
    public final String f63234b;

    /* renamed from: c */
    public final int f63235c;

    /* renamed from: d */
    public final Lazy f63236d;

    /* renamed from: ru.ok.tracer.lite.upload.TracerLiteHttpClientHolder$a */
    public static final class C21300a {
        public /* synthetic */ C21300a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final TracerLiteHttpClientHolder m68497a(TracerLite tracer) {
            Intrinsics.checkNotNullParameter(tracer, "tracer");
            return tracer.m68440e();
        }

        public C21300a() {
        }
    }

    public TracerLiteHttpClientHolder(Context context, String libraryPackageName, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        this.f63233a = context;
        this.f63234b = libraryPackageName;
        this.f63235c = i11;
        this.f63236d = LazyKt.lazy(new Function0<InterfaceC21863b>() { // from class: ru.ok.tracer.lite.upload.TracerLiteHttpClientHolder$httpClient$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC21863b invoke() {
                return AbstractC21873l.m69902a(this.this$0.f63233a, this.this$0.f63234b, this.this$0.f63235c);
            }
        });
    }

    /* renamed from: d */
    public final InterfaceC21863b m68496d() {
        return (InterfaceC21863b) this.f63236d.getValue();
    }
}
