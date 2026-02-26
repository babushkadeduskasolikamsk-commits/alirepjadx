package com.aliexpress.aer.reviews.product.viewmodel.controller;

import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import com.aliexpress.aer.module.reviews.gallery.data.model.MediaItem;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.data.pojo.ImageParams;
import com.aliexpress.aer.reviews.product.data.pojo.Translations;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7359d;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7360e;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import com.aliexpress.aer.reviews.product.viewmodel.model.PrepareProblem;
import com.aliexpress.aer.reviews.product.viewmodel.model.Status;
import com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7385d;
import com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7386e;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;
import p193en.InterfaceC14274a;
import p193en.InterfaceC14275b;

/* loaded from: classes4.dex */
public final class MediaControllerImpl implements InterfaceC7375h {

    /* renamed from: a */
    public final InterfaceC18369w0 f22992a;

    /* renamed from: b */
    public final InterfaceC7385d f22993b;

    /* renamed from: c */
    public final InterfaceC7386e f22994c;

    /* renamed from: d */
    public final InterfaceC7359d f22995d;

    /* renamed from: e */
    public final InterfaceC7360e f22996e;

    /* renamed from: f */
    public final Function1 f22997f;

    /* renamed from: g */
    public final InterfaceC18492a f22998g;

    /* renamed from: h */
    public final Map f22999h;

    /* renamed from: i */
    public final InterfaceC18492a f23000i;

    /* renamed from: com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$a */
    public /* synthetic */ class C7367a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23001a;

        static {
            int[] iArr = new int[PrepareProblem.values().length];
            try {
                iArr[PrepareProblem.LOW_RESOLUTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrepareProblem.UNSUPPORTED_ASPECT_RATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrepareProblem.COUNT_LIMIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23001a = iArr;
        }
    }

    public MediaControllerImpl(InterfaceC18369w0 state, InterfaceC7385d analytics, InterfaceC7386e photoStateHandler, InterfaceC7359d mediaHandler, InterfaceC7360e mediaUploader, Function1 effectSender) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(photoStateHandler, "photoStateHandler");
        Intrinsics.checkNotNullParameter(mediaHandler, "mediaHandler");
        Intrinsics.checkNotNullParameter(mediaUploader, "mediaUploader");
        Intrinsics.checkNotNullParameter(effectSender, "effectSender");
        this.f22992a = state;
        this.f22993b = analytics;
        this.f22994c = photoStateHandler;
        this.f22995d = mediaHandler;
        this.f22996e = mediaUploader;
        this.f22997f = effectSender;
        this.f22998g = MutexKt.m59323b(false, 1, null);
        this.f22999h = new LinkedHashMap();
        this.f23000i = MutexKt.m59323b(false, 1, null);
    }

    /* renamed from: s */
    private final LinkedHashMap m27965s() {
        return ((ProductState) m27988t().getValue()).getPhotos();
    }

    /* renamed from: u */
    private final Translations m27966u() {
        ConfigResult configResultM27986q = m27986q();
        if (configResultM27986q != null) {
            return configResultM27986q.getStaticText();
        }
        return null;
    }

    /* renamed from: x */
    public static final CharSequence m27967x(Translations translations, PrepareProblem problem) {
        Intrinsics.checkNotNullParameter(problem, "problem");
        int i11 = C7367a.f23001a[problem.ordinal()];
        if (i11 == 1) {
            return translations.getBadPhotoSheetReasonSmallPhotoInPixels();
        }
        if (i11 == 2) {
            return translations.getBadPhotoSheetReasonBadPhotoAspectRatio();
        }
        if (i11 == 3) {
            return translations.getBadPhotoSheetReasonManyPhotos();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: A */
    public final Photo m27968A(MediaFile mediaFile, MediaSource mediaSource) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new Photo(string, new Status.Loading(0, 1, null), mediaFile, mediaSource);
    }

    /* renamed from: B */
    public final void m27969B() {
        if (m27985p() <= 0) {
            m27971D();
        } else {
            this.f22993b.mo28053b();
            this.f22997f.invoke(InterfaceC14274a.b.f42131a);
        }
    }

    /* renamed from: C */
    public final void m27970C() {
        if (m27985p() <= 0) {
            m27971D();
        } else {
            this.f22993b.mo28051a();
            this.f22997f.invoke(InterfaceC14274a.d.f42136a);
        }
    }

    /* renamed from: D */
    public final void m27971D() {
        this.f22993b.mo28055d();
        Function1 function1 = this.f22997f;
        Translations translationsM27966u = m27966u();
        function1.invoke(new InterfaceC14274a.h(translationsM27966u != null ? translationsM27966u.getToastPhotosLimit() : null));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2 A[LOOP:0: B:37:0x00af->B:42:0x00e2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27972E(java.lang.String r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl.m27972E(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        if (r8.mo27888b(r7, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27973F(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$retryUploadMedia$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$retryUploadMedia$1 r0 = (com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$retryUploadMedia$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$retryUploadMedia$1 r0 = new com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$retryUploadMedia$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L73
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.sync.a r7 = (kotlinx.coroutines.sync.InterfaceC18492a) r7
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            r7 = r2
            goto L55
        L43:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.a r8 = r6.f22998g
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r2 = r8.mo12825g(r5, r0)
            if (r2 != r1) goto L55
            goto L72
        L55:
            java.util.LinkedHashMap r2 = r6.m27965s()     // Catch: java.lang.Throwable -> L76
            java.lang.Object r7 = r2.get(r7)     // Catch: java.lang.Throwable -> L76
            com.aliexpress.aer.reviews.product.viewmodel.model.Photo r7 = (com.aliexpress.aer.reviews.product.viewmodel.model.Photo) r7     // Catch: java.lang.Throwable -> L76
            r8.mo12826h(r5)
            if (r7 == 0) goto L73
            com.aliexpress.aer.reviews.product.usecase.e r8 = r6.f22996e
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = r8.mo27888b(r7, r0)
            if (r7 != r1) goto L73
        L72:
            return r1
        L73:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L76:
            r7 = move-exception
            r8.mo12826h(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl.m27973F(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27974G(kotlin.Pair r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$saveJob$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$saveJob$1 r0 = (com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$saveJob$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$saveJob$1 r0 = new com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$saveJob$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.sync.a r6 = (kotlinx.coroutines.sync.InterfaceC18492a) r6
            java.lang.Object r0 = r0.L$0
            kotlin.Pair r0 = (kotlin.Pair) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r0
            goto L4e
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.a r7 = r5.f23000i
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r0 = r7.mo12825g(r4, r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            java.lang.Object r0 = r6.component1()     // Catch: java.lang.Throwable -> L67
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L67
            java.lang.Object r6 = r6.component2()     // Catch: java.lang.Throwable -> L67
            kotlinx.coroutines.s0 r6 = (kotlinx.coroutines.InterfaceC18468s0) r6     // Catch: java.lang.Throwable -> L67
            java.util.Map r1 = r5.f22999h     // Catch: java.lang.Throwable -> L67
            r1.put(r0, r6)     // Catch: java.lang.Throwable -> L67
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L67
            r7.mo12826h(r4)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L67:
            r6 = move-exception
            r7.mo12826h(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl.m27974G(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: H */
    public final void m27975H(Photo photo) {
        Status status = photo.getStatus();
        if (status instanceof Status.Completed) {
            this.f22993b.mo20379l(photo.getMediaSource());
        } else if (status instanceof Status.Error) {
            this.f22993b.mo20377c(photo.getMediaSource(), ((Status.Error) photo.getStatus()).getE());
        }
    }

    /* renamed from: I */
    public final void m27976I(String str) {
        Photo photo;
        String fullScreenPhotosTitle;
        LinkedHashMap linkedHashMapM27965s = m27965s();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapM27965s.entrySet()) {
            if (((Photo) entry.getValue()).getStatus() instanceof Status.Completed) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        int size = linkedHashMap.size();
        if (size <= 0 || (photo = (Photo) linkedHashMap.get(str)) == null) {
            return;
        }
        int iIndexOf = CollectionsKt.indexOf(linkedHashMap.values(), photo);
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Status status = ((Photo) ((Map.Entry) it.next()).getValue()).getStatus();
            Status.Completed completed = status instanceof Status.Completed ? (Status.Completed) status : null;
            String url = completed != null ? completed.getUrl() : null;
            MediaItem mediaItem = url != null ? new MediaItem(url, "image", url, (String) null, (Double) null, 24, (DefaultConstructorMarker) null) : null;
            if (mediaItem != null) {
                arrayList.add(mediaItem);
            }
        }
        Translations translationsM27966u = m27966u();
        if (translationsM27966u == null || (fullScreenPhotosTitle = translationsM27966u.getFullScreenPhotosTitle()) == null) {
            return;
        }
        this.f22997f.invoke(new InterfaceC14274a.g.b(fullScreenPhotosTitle, arrayList, iIndexOf, size));
    }

    /* renamed from: J */
    public final Object m27977J(Continuation continuation) {
        Object value;
        List listMo28078d = this.f22994c.mo28078d();
        if (listMo28078d != null) {
            Object objM27991y = m27991y(listMo28078d, continuation);
            return objM27991y == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM27991y : Unit.INSTANCE;
        }
        InterfaceC18369w0 interfaceC18369w0M27988t = m27988t();
        do {
            value = interfaceC18369w0M27988t.getValue();
        } while (!interfaceC18369w0M27988t.mo58754e(value, ProductState.copy$default((ProductState) value, null, null, null, null, false, false, true, null, null, null, null, 1983, null)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27978K(com.aliexpress.aer.reviews.product.viewmodel.model.Photo r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl.m27978K(com.aliexpress.aer.reviews.product.viewmodel.model.Photo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27979L(kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl.m27979L(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27980M(java.util.List r5, com.aliexpress.aer.core.mediapicker.model.MediaSource r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$uploadPhotos$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$uploadPhotos$1 r0 = (com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$uploadPhotos$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$uploadPhotos$1 r0 = new com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$uploadPhotos$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.throwOnFailure(r7)
            return r5
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r7 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r2)
            r7.<init>(r2)
            java.util.Iterator r5 = r5.iterator()
        L49:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L5d
            java.lang.Object r2 = r5.next()
            com.aliexpress.aer.core.mediapicker.model.MediaFile r2 = (com.aliexpress.aer.core.mediapicker.model.MediaFile) r2
            com.aliexpress.aer.reviews.product.viewmodel.model.Photo r2 = r4.m27968A(r2, r6)
            r7.add(r2)
            goto L49
        L5d:
            com.aliexpress.aer.reviews.product.usecase.e r5 = r4.f22996e
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r5 = r5.mo27887a(r7, r0)
            if (r5 != r1) goto L6a
            return r1
        L6a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl.m27980M(java.util.List, com.aliexpress.aer.core.mediapicker.model.MediaSource, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27981N(kotlin.coroutines.Continuation r22) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            boolean r2 = r0 instanceof com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$uploadStartStateUpdate$1
            if (r2 == 0) goto L17
            r2 = r0
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$uploadStartStateUpdate$1 r2 = (com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$uploadStartStateUpdate$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$uploadStartStateUpdate$1 r2 = new com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$uploadStartStateUpdate$1
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L3a
            if (r4 != r5) goto L32
            java.lang.Object r2 = r2.L$0
            kotlinx.coroutines.sync.a r2 = (kotlinx.coroutines.sync.InterfaceC18492a) r2
            kotlin.ResultKt.throwOnFailure(r0)
            goto L4b
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L3a:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlinx.coroutines.sync.a r0 = r1.f23000i
            r2.L$0 = r0
            r2.label = r5
            java.lang.Object r2 = r0.mo12825g(r6, r2)
            if (r2 != r3) goto L4a
            return r3
        L4a:
            r2 = r0
        L4b:
            java.util.Map r0 = r1.f22999h     // Catch: java.lang.Throwable -> L61
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L61
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L61
            boolean r3 = r0 instanceof java.util.Collection     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto L63
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Throwable -> L61
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto L63
            goto L7a
        L61:
            r0 = move-exception
            goto La7
        L63:
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L61
        L67:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto L7a
            java.lang.Object r3 = r0.next()     // Catch: java.lang.Throwable -> L61
            kotlinx.coroutines.s0 r3 = (kotlinx.coroutines.InterfaceC18468s0) r3     // Catch: java.lang.Throwable -> L61
            boolean r3 = r3.mo58265h()     // Catch: java.lang.Throwable -> L61
            if (r3 != 0) goto L67
            goto La1
        L7a:
            kotlinx.coroutines.flow.w0 r0 = r1.m27988t()     // Catch: java.lang.Throwable -> L61
        L7e:
            java.lang.Object r3 = r0.getValue()     // Catch: java.lang.Throwable -> L61
            r7 = r3
            com.aliexpress.aer.reviews.product.viewmodel.data.ProductState r7 = (com.aliexpress.aer.reviews.product.viewmodel.data.ProductState) r7     // Catch: java.lang.Throwable -> L61
            r19 = 1983(0x7bf, float:2.779E-42)
            r20 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            com.aliexpress.aer.reviews.product.viewmodel.data.ProductState r4 = com.aliexpress.aer.reviews.product.viewmodel.data.ProductState.copy$default(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)     // Catch: java.lang.Throwable -> L61
            boolean r3 = r0.mo58754e(r3, r4)     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto L7e
        La1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L61
            r2.mo12826h(r6)
            return r0
        La7:
            r2.mo12826h(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl.m27981N(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        if (r1.mo27874a(r2, r3, r4, r5, r6) == r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27984o(p193en.InterfaceC14275b.c.C23714c r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$addMedia$1
            if (r0 == 0) goto L14
            r0 = r9
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$addMedia$1 r0 = (com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$addMedia$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$addMedia$1 r0 = new com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$addMedia$1
            r0.<init>(r7, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3e
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            kotlin.ResultKt.throwOnFailure(r9)
            goto L81
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.Object r8 = r6.L$0
            en.b$c$c r8 = (p193en.InterfaceC14275b.c.C23714c) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5f
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.aer.reviews.product.viewmodel.repository.d r9 = r7.f22993b
            com.aliexpress.aer.core.mediapicker.model.MediaSource r1 = r8.m50403b()
            java.util.List r4 = r8.m50402a()
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r9.mo20380p(r1, r4)
            r6.L$0 = r8
            r6.label = r3
            java.lang.Object r9 = r7.m27981N(r6)
            if (r9 != r0) goto L5f
            goto L80
        L5f:
            com.aliexpress.aer.reviews.product.data.pojo.ImageParams r4 = r7.m27987r()
            if (r4 == 0) goto L81
            com.aliexpress.aer.reviews.product.usecase.d r1 = r7.f22995d
            r9 = 2
            java.util.List r2 = r8.m50402a()
            com.aliexpress.aer.core.mediapicker.model.MediaSource r3 = r8.m50403b()
            com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$addMedia$2$1 r5 = new com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl$addMedia$2$1
            r5.<init>(r7)
            r8 = 0
            r6.L$0 = r8
            r6.label = r9
            java.lang.Object r8 = r1.mo27874a(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L81
        L80:
            return r0
        L81:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl.m27984o(en.b$c$c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: p */
    public final int m27985p() {
        ImageParams imageParamsM27987r = m27987r();
        if (imageParamsM27987r != null) {
            return imageParamsM27987r.getImagesCountLimit() - m27965s().size();
        }
        return 0;
    }

    /* renamed from: q */
    public final ConfigResult m27986q() {
        return ((ProductState) m27988t().getValue()).getConfig();
    }

    /* renamed from: r */
    public final ImageParams m27987r() {
        ConfigResult configResultM27986q = m27986q();
        if (configResultM27986q != null) {
            return configResultM27986q.getImageParams();
        }
        return null;
    }

    /* renamed from: t */
    public InterfaceC18369w0 m27988t() {
        return this.f22992a;
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7370c
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public Object mo27983c(InterfaceC7356a.g gVar, Continuation continuation) {
        if (gVar instanceof InterfaceC7356a.g.a) {
            m27990w(((InterfaceC7356a.g.a) gVar).m27906a());
        } else {
            if (gVar instanceof InterfaceC7356a.g.e) {
                InterfaceC7356a.g.e eVar = (InterfaceC7356a.g.e) gVar;
                Object objM27980M = m27980M(eVar.m27908a(), eVar.m27909b(), continuation);
                return objM27980M == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM27980M : Unit.INSTANCE;
            }
            if (gVar instanceof InterfaceC7356a.g.h) {
                Object objM27974G = m27974G(((InterfaceC7356a.g.h) gVar).m27910a(), continuation);
                return objM27974G == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM27974G : Unit.INSTANCE;
            }
            if (gVar instanceof InterfaceC7356a.g.d) {
                Object objM27978K = m27978K(((InterfaceC7356a.g.d) gVar).m27907a(), continuation);
                return objM27978K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM27978K : Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(gVar, InterfaceC7356a.g.f.f22963a)) {
                Object objM27977J = m27977J(continuation);
                return objM27977J == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM27977J : Unit.INSTANCE;
            }
            if (!Intrinsics.areEqual(gVar, InterfaceC7356a.g.b.f22958a)) {
                if (!Intrinsics.areEqual(gVar, InterfaceC7356a.g.c.f22959a) && !Intrinsics.areEqual(gVar, InterfaceC7356a.g.C23666g.f22964a)) {
                    throw new NoWhenBranchMatchedException();
                }
                Object objM27979L = m27979L(continuation);
                return objM27979L == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM27979L : Unit.INSTANCE;
            }
            m27971D();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: w */
    public final void m27990w(List list) {
        final Translations translationsM27966u;
        List list2 = list;
        if (list2.isEmpty() || (translationsM27966u = m27966u()) == null) {
            return;
        }
        Set set = CollectionsKt.toSet(list);
        String strJoinToString$default = CollectionsKt.joinToString$default(set, AVFSCacheConstants.COMMA_SEP, null, null, 0, null, new Function1() { // from class: com.aliexpress.aer.reviews.product.viewmodel.controller.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaControllerImpl.m27967x(translationsM27966u, (PrepareProblem) obj);
            }
        }, 30, null);
        boolean zContains = set.contains(PrepareProblem.COUNT_LIMIT);
        this.f22993b.mo28057e(zContains);
        this.f22997f.invoke(new InterfaceC14274a.f(list2.size() + " " + translationsM27966u.getBadPhotoSheetTitle(), translationsM27966u.getBadPhotoSheetSubtitle() + " " + strJoinToString$default, translationsM27966u.getOkButton(), zContains));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27991y(java.util.List r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl.m27991y(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7370c
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public Object mo27982b(InterfaceC14275b.c cVar, Continuation continuation) {
        if (cVar instanceof InterfaceC14275b.c.C23714c) {
            Object objM27984o = m27984o((InterfaceC14275b.c.C23714c) cVar, continuation);
            return objM27984o == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM27984o : Unit.INSTANCE;
        }
        if (cVar instanceof InterfaceC14275b.c.e) {
            Object objM27972E = m27972E(((InterfaceC14275b.c.e) cVar).m50405a(), continuation);
            return objM27972E == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM27972E : Unit.INSTANCE;
        }
        if (cVar instanceof InterfaceC14275b.c.f) {
            Object objM27973F = m27973F(((InterfaceC14275b.c.f) cVar).m50406a(), continuation);
            return objM27973F == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM27973F : Unit.INSTANCE;
        }
        if (cVar instanceof InterfaceC14275b.c.d) {
            m27976I(((InterfaceC14275b.c.d) cVar).m50404a());
        } else if (Intrinsics.areEqual(cVar, InterfaceC14275b.c.a.f42170a)) {
            m27969B();
        } else {
            if (!Intrinsics.areEqual(cVar, InterfaceC14275b.c.b.f42171a)) {
                throw new NoWhenBranchMatchedException();
            }
            m27970C();
        }
        return Unit.INSTANCE;
    }
}
