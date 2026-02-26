package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.Qualified;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18453o1;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lcom/google/firebase/components/c;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
@Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
@SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseCommonKtxRegistrar\n+ 2 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt\n*L\n1#1,158:1\n152#2,6:159\n152#2,6:165\n152#2,6:171\n152#2,6:177\n*S KotlinDebug\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseCommonKtxRegistrar\n*L\n143#1:159,6\n144#1:165,6\n145#1:171,6\n146#1:177,6\n*E\n"})
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* renamed from: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$a */
    public static final class C12111a implements InterfaceC11937h {

        /* renamed from: a */
        public static final C12111a f36528a = new C12111a();

        @Override // com.google.firebase.components.InterfaceC11937h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC18385i0 mo15696a(InterfaceC11934e interfaceC11934e) {
            Object objMo42963e = interfaceC11934e.mo42963e(Qualified.m42953a(Background.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objMo42963e, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return AbstractC18453o1.m59190b((Executor) objMo42963e);
        }
    }

    /* renamed from: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$b */
    public static final class C12112b implements InterfaceC11937h {

        /* renamed from: a */
        public static final C12112b f36529a = new C12112b();

        @Override // com.google.firebase.components.InterfaceC11937h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC18385i0 mo15696a(InterfaceC11934e interfaceC11934e) {
            Object objMo42963e = interfaceC11934e.mo42963e(Qualified.m42953a(Lightweight.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objMo42963e, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return AbstractC18453o1.m59190b((Executor) objMo42963e);
        }
    }

    /* renamed from: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$c */
    public static final class C12113c implements InterfaceC11937h {

        /* renamed from: a */
        public static final C12113c f36530a = new C12113c();

        @Override // com.google.firebase.components.InterfaceC11937h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC18385i0 mo15696a(InterfaceC11934e interfaceC11934e) {
            Object objMo42963e = interfaceC11934e.mo42963e(Qualified.m42953a(Blocking.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objMo42963e, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return AbstractC18453o1.m59190b((Executor) objMo42963e);
        }
    }

    /* renamed from: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$d */
    public static final class C12114d implements InterfaceC11937h {

        /* renamed from: a */
        public static final C12114d f36531a = new C12114d();

        @Override // com.google.firebase.components.InterfaceC11937h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC18385i0 mo15696a(InterfaceC11934e interfaceC11934e) {
            Object objMo42963e = interfaceC11934e.mo42963e(Qualified.m42953a(UiThread.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objMo42963e, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return AbstractC18453o1.m59190b((Executor) objMo42963e);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<C11932c> getComponents() {
        C11932c c11932cM42989d = C11932c.m42970c(Qualified.m42953a(Background.class, AbstractC18385i0.class)).m42987b(C11947r.m43044k(Qualified.m42953a(Background.class, Executor.class))).m42991f(C12111a.f36528a).m42989d();
        Intrinsics.checkNotNullExpressionValue(c11932cM42989d, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C11932c c11932cM42989d2 = C11932c.m42970c(Qualified.m42953a(Lightweight.class, AbstractC18385i0.class)).m42987b(C11947r.m43044k(Qualified.m42953a(Lightweight.class, Executor.class))).m42991f(C12112b.f36529a).m42989d();
        Intrinsics.checkNotNullExpressionValue(c11932cM42989d2, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C11932c c11932cM42989d3 = C11932c.m42970c(Qualified.m42953a(Blocking.class, AbstractC18385i0.class)).m42987b(C11947r.m43044k(Qualified.m42953a(Blocking.class, Executor.class))).m42991f(C12113c.f36530a).m42989d();
        Intrinsics.checkNotNullExpressionValue(c11932cM42989d3, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C11932c c11932cM42989d4 = C11932c.m42970c(Qualified.m42953a(UiThread.class, AbstractC18385i0.class)).m42987b(C11947r.m43044k(Qualified.m42953a(UiThread.class, Executor.class))).m42991f(C12114d.f36531a).m42989d();
        Intrinsics.checkNotNullExpressionValue(c11932cM42989d4, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return CollectionsKt.listOf((Object[]) new C11932c[]{c11932cM42989d, c11932cM42989d2, c11932cM42989d3, c11932cM42989d4});
    }
}
