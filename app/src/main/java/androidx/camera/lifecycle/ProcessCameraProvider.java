package androidx.camera.lifecycle;

import android.content.Context;
import androidx.camera.core.C0963b1;
import androidx.camera.core.C0973d2;
import androidx.camera.core.C1187u;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraX;
import androidx.camera.core.InterfaceC1147l;
import androidx.camera.core.InterfaceC1159p;
import androidx.camera.core.InterfaceC1174q;
import androidx.camera.core.UseCase;
import androidx.camera.core.ViewPort;
import androidx.camera.core.concurrent.CameraCoordinator;
import androidx.camera.core.impl.AbstractC1008a1;
import androidx.camera.core.impl.AbstractC1122w;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1118v;
import androidx.camera.core.impl.InterfaceC1130y;
import androidx.camera.core.impl.RestrictedCameraInfo;
import androidx.camera.core.impl.utils.AbstractC1098e;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import androidx.tracing.AbstractC2819a;
import androidx.view.InterfaceC2178v;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p254h1.AbstractC15002n;
import p254h1.C14992d;
import p254h1.InterfaceC14989a;
import p254h1.InterfaceC14991c;
import p632u0.InterfaceC21967a;

/* loaded from: classes3.dex */
public final class ProcessCameraProvider implements InterfaceC1174q {

    /* renamed from: i */
    public static final Companion f4177i = new Companion(null);

    /* renamed from: j */
    public static final ProcessCameraProvider f4178j = new ProcessCameraProvider();

    /* renamed from: a */
    public final Object f4179a = new Object();

    /* renamed from: b */
    public C1187u.b f4180b;

    /* renamed from: c */
    public InterfaceFutureC11769o f4181c;

    /* renamed from: d */
    public InterfaceFutureC11769o f4182d;

    /* renamed from: e */
    public final LifecycleCameraRepository f4183e;

    /* renamed from: f */
    public CameraX f4184f;

    /* renamed from: g */
    public Context f4185g;

    /* renamed from: h */
    public final Map f4186h;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static final ProcessCameraProvider m4812c(Function1 tmp0, Object obj) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            return (ProcessCameraProvider) tmp0.invoke(obj);
        }

        /* renamed from: b */
        public final InterfaceFutureC11769o m4813b(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC1614i.m7168g(context);
            InterfaceFutureC11769o interfaceFutureC11769oM4806t = ProcessCameraProvider.f4178j.m4806t(context);
            final Function1<CameraX, ProcessCameraProvider> function1 = new Function1<CameraX, ProcessCameraProvider>() { // from class: androidx.camera.lifecycle.ProcessCameraProvider$Companion$getInstance$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final ProcessCameraProvider invoke(CameraX cameraX) {
                    ProcessCameraProvider processCameraProvider = ProcessCameraProvider.f4178j;
                    Intrinsics.checkNotNullExpressionValue(cameraX, "cameraX");
                    processCameraProvider.m4809y(cameraX);
                    ProcessCameraProvider processCameraProvider2 = ProcessCameraProvider.f4178j;
                    Context contextM4323a = AbstractC1098e.m4323a(context);
                    Intrinsics.checkNotNullExpressionValue(contextM4323a, "getApplicationContext(context)");
                    processCameraProvider2.m4810z(contextM4323a);
                    return ProcessCameraProvider.f4178j;
                }
            };
            InterfaceFutureC11769o interfaceFutureC11769oM52428x = AbstractC15002n.m52428x(interfaceFutureC11769oM4806t, new InterfaceC21967a() { // from class: androidx.camera.lifecycle.d
                @Override // p632u0.InterfaceC21967a
                public final Object apply(Object obj) {
                    return ProcessCameraProvider.Companion.m4812c(function1, obj);
                }
            }, AbstractC1101a.m4330a());
            Intrinsics.checkNotNullExpressionValue(interfaceFutureC11769oM52428x, "context: Context): Liste…tExecutor()\n            )");
            return interfaceFutureC11769oM52428x;
        }

        public Companion() {
        }
    }

    /* renamed from: androidx.camera.lifecycle.ProcessCameraProvider$a */
    public static final class C1223a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f4187a;

        /* renamed from: b */
        public final /* synthetic */ CameraX f4188b;

        public C1223a(CallbackToFutureAdapter.C1421a c1421a, CameraX cameraX) {
            this.f4187a = c1421a;
            this.f4188b = cameraX;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r22) {
            this.f4187a.m5632c(this.f4188b);
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable t11) {
            Intrinsics.checkNotNullParameter(t11, "t");
            this.f4187a.m5635f(t11);
        }
    }

    public ProcessCameraProvider() {
        InterfaceFutureC11769o interfaceFutureC11769oM52420p = AbstractC15002n.m52420p(null);
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC11769oM52420p, "immediateFuture<Void>(null)");
        this.f4182d = interfaceFutureC11769oM52420p;
        this.f4183e = new LifecycleCameraRepository();
        this.f4186h = new HashMap();
    }

    /* renamed from: s */
    public static final InterfaceFutureC11769o m4796s(Context context) {
        return f4177i.m4813b(context);
    }

    /* renamed from: u */
    public static final Object m4797u(ProcessCameraProvider this$0, final CameraX cameraX, CallbackToFutureAdapter.C1421a completer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(cameraX, "$cameraX");
        Intrinsics.checkNotNullParameter(completer, "completer");
        synchronized (this$0.f4179a) {
            C14992d c14992dM52400a = C14992d.m52400a(this$0.f4182d);
            final Function1<Void, InterfaceFutureC11769o> function1 = new Function1<Void, InterfaceFutureC11769o>() { // from class: androidx.camera.lifecycle.ProcessCameraProvider$getOrCreateCameraXInstance$1$1$1$future$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final InterfaceFutureC11769o invoke(@Nullable Void r12) {
                    return cameraX.m3514i();
                }
            };
            C14992d c14992dM52404f = c14992dM52400a.m52404f(new InterfaceC14989a() { // from class: androidx.camera.lifecycle.c
                @Override // p254h1.InterfaceC14989a
                public final InterfaceFutureC11769o apply(Object obj) {
                    return ProcessCameraProvider.m4798v(function1, obj);
                }
            }, AbstractC1101a.m4330a());
            Intrinsics.checkNotNullExpressionValue(c14992dM52404f, "cameraX = CameraX(contex…                        )");
            AbstractC15002n.m52414j(c14992dM52404f, new C1223a(completer, cameraX), AbstractC1101a.m4330a());
            Unit unit = Unit.INSTANCE;
        }
        return "ProcessCameraProvider-initializeCameraX";
    }

    /* renamed from: v */
    public static final InterfaceFutureC11769o m4798v(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (InterfaceFutureC11769o) tmp0.invoke(obj);
    }

    /* renamed from: A */
    public void m4799A(UseCase... useCases) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        AbstractC2819a.m13256c("CX:unbind");
        try {
            AbstractC1116o.m4401a();
            if (m4805r() == 2) {
                throw new UnsupportedOperationException("Unbind usecase is not supported in concurrent camera mode, call unbindAll() first.");
            }
            this.f4183e.m4775k(CollectionsKt.listOf(Arrays.copyOf(useCases, useCases.length)));
            Unit unit = Unit.INSTANCE;
        } finally {
            AbstractC2819a.m13259f();
        }
    }

    /* renamed from: B */
    public void m4800B() {
        AbstractC2819a.m13256c("CX:unbindAll");
        try {
            AbstractC1116o.m4401a();
            m4808x(0);
            this.f4183e.m4776l();
            Unit unit = Unit.INSTANCE;
        } finally {
            AbstractC2819a.m13259f();
        }
    }

    /* renamed from: n */
    public final InterfaceC1147l m4801n(InterfaceC2178v lifecycleOwner, CameraSelector cameraSelector, C0973d2 useCaseGroup) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        Intrinsics.checkNotNullParameter(useCaseGroup, "useCaseGroup");
        AbstractC2819a.m13256c("CX:bindToLifecycle-UseCaseGroup");
        try {
            if (m4805r() == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first.");
            }
            m4808x(1);
            C0963b1 DEFAULT = C0963b1.f3446f;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            ViewPort viewPortM3837c = useCaseGroup.m3837c();
            List listM3835a = useCaseGroup.m3835a();
            Intrinsics.checkNotNullExpressionValue(listM3835a, "useCaseGroup.effects");
            List listM3836b = useCaseGroup.m3836b();
            Intrinsics.checkNotNullExpressionValue(listM3836b, "useCaseGroup.useCases");
            UseCase[] useCaseArr = (UseCase[]) listM3836b.toArray(new UseCase[0]);
            InterfaceC1147l interfaceC1147lM4802o = m4802o(lifecycleOwner, cameraSelector, null, DEFAULT, DEFAULT, viewPortM3837c, listM3835a, (UseCase[]) Arrays.copyOf(useCaseArr, useCaseArr.length));
            AbstractC2819a.m13259f();
            return interfaceC1147lM4802o;
        } catch (Throwable th2) {
            AbstractC2819a.m13259f();
            throw th2;
        }
    }

    /* renamed from: o */
    public final InterfaceC1147l m4802o(InterfaceC2178v lifecycleOwner, CameraSelector primaryCameraSelector, CameraSelector cameraSelector, C0963b1 primaryLayoutSettings, C0963b1 secondaryLayoutSettings, ViewPort viewPort, List effects, UseCase... useCases) {
        CameraInternal cameraInternalM3492e;
        RestrictedCameraInfo restrictedCameraInfo;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(primaryCameraSelector, "primaryCameraSelector");
        Intrinsics.checkNotNullParameter(primaryLayoutSettings, "primaryLayoutSettings");
        Intrinsics.checkNotNullParameter(secondaryLayoutSettings, "secondaryLayoutSettings");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        AbstractC2819a.m13256c("CX:bindToLifecycle-internal");
        try {
            AbstractC1116o.m4401a();
            CameraX cameraX = this.f4184f;
            Intrinsics.checkNotNull(cameraX);
            CameraInternal cameraInternalM3492e2 = primaryCameraSelector.m3492e(cameraX.m3512f().m4083a());
            Intrinsics.checkNotNullExpressionValue(cameraInternalM3492e2, "primaryCameraSelector.se…cameraRepository.cameras)");
            cameraInternalM3492e2.mo2644p(true);
            CameraInfo cameraInfoM4804q = m4804q(primaryCameraSelector);
            Intrinsics.checkNotNull(cameraInfoM4804q, "null cannot be cast to non-null type androidx.camera.core.impl.RestrictedCameraInfo");
            RestrictedCameraInfo restrictedCameraInfo2 = (RestrictedCameraInfo) cameraInfoM4804q;
            if (cameraSelector != null) {
                CameraX cameraX2 = this.f4184f;
                Intrinsics.checkNotNull(cameraX2);
                cameraInternalM3492e = cameraSelector.m3492e(cameraX2.m3512f().m4083a());
                cameraInternalM3492e.mo2644p(false);
                CameraInfo cameraInfoM4804q2 = m4804q(cameraSelector);
                Intrinsics.checkNotNull(cameraInfoM4804q2, "null cannot be cast to non-null type androidx.camera.core.impl.RestrictedCameraInfo");
                restrictedCameraInfo = (RestrictedCameraInfo) cameraInfoM4804q2;
            } else {
                cameraInternalM3492e = null;
                restrictedCameraInfo = null;
            }
            LifecycleCamera lifecycleCameraM4767c = this.f4183e.m4767c(lifecycleOwner, CameraUseCaseAdapter.m4498B(restrictedCameraInfo2, restrictedCameraInfo));
            Collection collectionM4769e = this.f4183e.m4769e();
            for (UseCase useCase : ArraysKt.filterNotNull(useCases)) {
                for (Object lifecycleCameras : collectionM4769e) {
                    Intrinsics.checkNotNullExpressionValue(lifecycleCameras, "lifecycleCameras");
                    LifecycleCamera lifecycleCamera = (LifecycleCamera) lifecycleCameras;
                    if (lifecycleCamera.m4760u(useCase) && !Intrinsics.areEqual(lifecycleCamera, lifecycleCameraM4767c)) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str = String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{useCase}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                        throw new IllegalStateException(str);
                    }
                }
            }
            if (lifecycleCameraM4767c == null) {
                LifecycleCameraRepository lifecycleCameraRepository = this.f4183e;
                CameraX cameraX3 = this.f4184f;
                Intrinsics.checkNotNull(cameraX3);
                CameraCoordinator cameraCoordinatorMo3408d = cameraX3.m3511e().mo3408d();
                CameraX cameraX4 = this.f4184f;
                Intrinsics.checkNotNull(cameraX4);
                InterfaceC1130y interfaceC1130yM3510d = cameraX4.m3510d();
                CameraX cameraX5 = this.f4184f;
                Intrinsics.checkNotNull(cameraX5);
                lifecycleCameraM4767c = lifecycleCameraRepository.m4766b(lifecycleOwner, new CameraUseCaseAdapter(cameraInternalM3492e2, cameraInternalM3492e, restrictedCameraInfo2, restrictedCameraInfo, primaryLayoutSettings, secondaryLayoutSettings, cameraCoordinatorMo3408d, interfaceC1130yM3510d, cameraX5.m3513h()));
            }
            LifecycleCamera lifecycleCamera2 = lifecycleCameraM4767c;
            if (useCases.length == 0) {
                Intrinsics.checkNotNull(lifecycleCamera2);
            } else {
                LifecycleCameraRepository lifecycleCameraRepository2 = this.f4183e;
                Intrinsics.checkNotNull(lifecycleCamera2);
                List listListOf = CollectionsKt.listOf(Arrays.copyOf(useCases, useCases.length));
                CameraX cameraX6 = this.f4184f;
                Intrinsics.checkNotNull(cameraX6);
                lifecycleCameraRepository2.m4765a(lifecycleCamera2, viewPort, effects, listListOf, cameraX6.m3511e().mo3408d());
            }
            AbstractC2819a.m13259f();
            return lifecycleCamera2;
        } catch (Throwable th2) {
            AbstractC2819a.m13259f();
            throw th2;
        }
    }

    /* renamed from: p */
    public final CameraConfig m4803p(CameraSelector cameraSelector, CameraInfo cameraInfo) {
        Iterator it = cameraSelector.m3490c().iterator();
        CameraConfig cameraConfig = null;
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "cameraSelector.cameraFilterSet");
            InterfaceC1159p interfaceC1159p = (InterfaceC1159p) next;
            if (!Intrinsics.areEqual(interfaceC1159p.getIdentifier(), InterfaceC1159p.f4026a)) {
                InterfaceC1118v interfaceC1118vM4047a = AbstractC1008a1.m4047a(interfaceC1159p.getIdentifier());
                Context context = this.f4185g;
                Intrinsics.checkNotNull(context);
                CameraConfig cameraConfigMo4271a = interfaceC1118vM4047a.mo4271a(cameraInfo, context);
                if (cameraConfigMo4271a == null) {
                    continue;
                } else {
                    if (cameraConfig != null) {
                        throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                    }
                    cameraConfig = cameraConfigMo4271a;
                }
            }
        }
        return cameraConfig == null ? AbstractC1122w.m4431a() : cameraConfig;
    }

    /* renamed from: q */
    public CameraInfo m4804q(CameraSelector cameraSelector) {
        Object restrictedCameraInfo;
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        AbstractC2819a.m13256c("CX:getCameraInfo");
        try {
            CameraX cameraX = this.f4184f;
            Intrinsics.checkNotNull(cameraX);
            InterfaceC1012b0 interfaceC1012b0Mo2634k = cameraSelector.m3492e(cameraX.m3512f().m4083a()).mo2634k();
            Intrinsics.checkNotNullExpressionValue(interfaceC1012b0Mo2634k, "cameraSelector.select(mC…meras).cameraInfoInternal");
            CameraConfig cameraConfigM4803p = m4803p(cameraSelector, interfaceC1012b0Mo2634k);
            CameraUseCaseAdapter.AbstractC1138a abstractC1138aM4543a = CameraUseCaseAdapter.AbstractC1138a.m4543a(interfaceC1012b0Mo2634k.mo3248c(), cameraConfigM4803p.mo3892M());
            Intrinsics.checkNotNullExpressionValue(abstractC1138aM4543a, "create(\n                …ilityId\n                )");
            synchronized (this.f4179a) {
                try {
                    restrictedCameraInfo = this.f4186h.get(abstractC1138aM4543a);
                    if (restrictedCameraInfo == null) {
                        restrictedCameraInfo = new RestrictedCameraInfo(interfaceC1012b0Mo2634k, cameraConfigM4803p);
                        this.f4186h.put(abstractC1138aM4543a, restrictedCameraInfo);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return (RestrictedCameraInfo) restrictedCameraInfo;
        } finally {
            AbstractC2819a.m13259f();
        }
    }

    /* renamed from: r */
    public final int m4805r() {
        CameraX cameraX = this.f4184f;
        if (cameraX == null) {
            return 0;
        }
        Intrinsics.checkNotNull(cameraX);
        return cameraX.m3511e().mo3408d().mo3820b();
    }

    /* renamed from: t */
    public final InterfaceFutureC11769o m4806t(Context context) {
        synchronized (this.f4179a) {
            InterfaceFutureC11769o interfaceFutureC11769o = this.f4181c;
            if (interfaceFutureC11769o != null) {
                Intrinsics.checkNotNull(interfaceFutureC11769o, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>");
                return interfaceFutureC11769o;
            }
            final CameraX cameraX = new CameraX(context, this.f4180b);
            InterfaceFutureC11769o interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.lifecycle.b
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return ProcessCameraProvider.m4797u(this.f4191a, cameraX, c1421a);
                }
            });
            this.f4181c = interfaceFutureC11769oM5629a;
            Intrinsics.checkNotNull(interfaceFutureC11769oM5629a, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>");
            return interfaceFutureC11769oM5629a;
        }
    }

    /* renamed from: w */
    public boolean m4807w(CameraSelector cameraSelector) {
        boolean z11;
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        AbstractC2819a.m13256c("CX:hasCamera");
        try {
            CameraX cameraX = this.f4184f;
            Intrinsics.checkNotNull(cameraX);
            cameraSelector.m3492e(cameraX.m3512f().m4083a());
            z11 = true;
        } catch (IllegalArgumentException unused) {
            z11 = false;
        } catch (Throwable th2) {
            AbstractC2819a.m13259f();
            throw th2;
        }
        AbstractC2819a.m13259f();
        return z11;
    }

    /* renamed from: x */
    public final void m4808x(int i11) {
        CameraX cameraX = this.f4184f;
        if (cameraX == null) {
            return;
        }
        Intrinsics.checkNotNull(cameraX);
        cameraX.m3511e().mo3408d().mo3822d(i11);
    }

    /* renamed from: y */
    public final void m4809y(CameraX cameraX) {
        this.f4184f = cameraX;
    }

    /* renamed from: z */
    public final void m4810z(Context context) {
        this.f4185g = context;
    }
}
