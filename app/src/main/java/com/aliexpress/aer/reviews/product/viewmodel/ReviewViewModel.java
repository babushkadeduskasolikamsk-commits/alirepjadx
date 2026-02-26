package com.aliexpress.aer.reviews.product.viewmodel;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import com.aliexpress.aer.core.mixer.experimental.view.modules.AbstractC5087c;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.aer.reviews.fileUpload.common.MediaUploadRepositoryImpl;
import com.aliexpress.aer.reviews.product.data.DetailizationRepositoryImpl;
import com.aliexpress.aer.reviews.product.data.InterfaceC7269a;
import com.aliexpress.aer.reviews.product.data.InterfaceC7272d;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.data.pojo.ImageParams;
import com.aliexpress.aer.reviews.product.data.pojo.Product;
import com.aliexpress.aer.reviews.product.data.pojo.Translations;
import com.aliexpress.aer.reviews.product.usecase.ConfigUseCaseImpl;
import com.aliexpress.aer.reviews.product.usecase.DetailizationUseCaseImpl;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl;
import com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl;
import com.aliexpress.aer.reviews.product.usecase.PublishUseCaseImpl;
import com.aliexpress.aer.reviews.product.viewmodel.controller.C7369b;
import com.aliexpress.aer.reviews.product.viewmodel.controller.C7372e;
import com.aliexpress.aer.reviews.product.viewmodel.controller.C7374g;
import com.aliexpress.aer.reviews.product.viewmodel.controller.C7378k;
import com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7368a;
import com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7371d;
import com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7373f;
import com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7375h;
import com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7377j;
import com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import com.aliexpress.aer.reviews.product.viewmodel.repository.C7388g;
import com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7389h;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.p125uc.webview.export.extension.UCCore;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.channels.AbstractC18212i;
import kotlinx.coroutines.channels.InterfaceC18210g;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p193en.InterfaceC14274a;
import p193en.InterfaceC14275b;

/* loaded from: classes4.dex */
public final class ReviewViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final long f22969d;

    /* renamed from: e */
    public final C7379d f22970e;

    /* renamed from: f */
    public final ClientCompat f22971f;

    /* renamed from: g */
    public final boolean f22972g;

    /* renamed from: h */
    public final InterfaceC7389h f22973h;

    /* renamed from: i */
    public final AbstractC18385i0 f22974i;

    /* renamed from: j */
    public final AbstractC18385i0 f22975j;

    /* renamed from: k */
    public final InterfaceC18367v0 f22976k;

    /* renamed from: l */
    public final InterfaceC18210g f22977l;

    /* renamed from: m */
    public final InterfaceC18367v0 f22978m;

    /* renamed from: n */
    public final InterfaceC18369w0 f22979n;

    /* renamed from: o */
    public final InterfaceC18294d f22980o;

    /* renamed from: p */
    public final InterfaceC18294d f22981p;

    /* renamed from: q */
    public final InterfaceC7368a f22982q;

    /* renamed from: r */
    public InterfaceC7371d f22983r;

    /* renamed from: s */
    public InterfaceC7377j f22984s;

    /* renamed from: t */
    public InterfaceC7373f f22985t;

    /* renamed from: u */
    public InterfaceC7375h f22986u;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$1", m58029f = "ReviewViewModel.kt", m58030i = {}, m58031l = {103}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$1 */
    public static final class C73621 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        /* renamed from: com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$1$a */
        public /* synthetic */ class a implements InterfaceC18297e, FunctionAdapter {

            /* renamed from: a */
            public final /* synthetic */ ReviewViewModel f22987a;

            public a(ReviewViewModel reviewViewModel) {
                this.f22987a = reviewViewModel;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC7356a interfaceC7356a, Continuation continuation) {
                Object objInvokeSuspend$handleBizEvent = C73621.invokeSuspend$handleBizEvent(this.f22987a, interfaceC7356a, continuation);
                return objInvokeSuspend$handleBizEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$handleBizEvent : Unit.INSTANCE;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC18297e) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.f22987a, ReviewViewModel.class, "handleBizEvent", "handleBizEvent(Lcom/aliexpress/aer/reviews/product/usecase/BizEvent;)Lkotlinx/coroutines/Job;", 12);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        public C73621(Continuation<? super C73621> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$handleBizEvent(ReviewViewModel reviewViewModel, InterfaceC7356a interfaceC7356a, Continuation continuation) {
            reviewViewModel.m27943r0(interfaceC7356a);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReviewViewModel.this.new C73621(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18367v0 interfaceC18367v0 = ReviewViewModel.this.f22976k;
                a aVar = new a(ReviewViewModel.this);
                this.label = 1;
                if (interfaceC18367v0.mo7947a(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C73621) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ ReviewViewModel(Float f11, long j11, C7379d c7379d, ClientCompat clientCompat, boolean z11, InterfaceC7389h interfaceC7389h, AbstractC18385i0 abstractC18385i0, AbstractC18385i0 abstractC18385i02, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11, j11, c7379d, clientCompat, z11, interfaceC7389h, (i11 & 64) != 0 ? C18527z0.m59437b() : abstractC18385i0, (i11 & 128) != 0 ? C18527z0.m59436a() : abstractC18385i02);
    }

    /* renamed from: A0 */
    public final void m27931A0(String str, Map map) {
        EventCenter.m30729a().m30733e(EventBean.build(AbstractC5087c.m20915b(str), map));
    }

    /* renamed from: B0 */
    public final void m27932B0(InterfaceC7356a.h hVar) {
        boolean z11;
        Product product;
        String id2;
        ConfigResult config;
        Product product2;
        String sku;
        if (Intrinsics.areEqual(hVar, InterfaceC7356a.h.a.f22966a)) {
            z11 = false;
        } else {
            if (!(hVar instanceof InterfaceC7356a.h.b)) {
                throw new NoWhenBranchMatchedException();
            }
            z11 = true;
        }
        ConfigResult config2 = ((ProductState) this.f22979n.getValue()).getConfig();
        if (config2 == null || (product = config2.getProduct()) == null || (id2 = product.getId()) == null || (config = ((ProductState) this.f22979n.getValue()).getConfig()) == null || (product2 = config.getProduct()) == null || (sku = product2.getSku()) == null) {
            return;
        }
        m27931A0("create_review_broadcast", MapsKt.mapOf(TuplesKt.m57998to("isSuccess", Boolean.valueOf(z11)), TuplesKt.m57998to("isAdditional", Boolean.valueOf(this.f22972g)), TuplesKt.m57998to("productId", id2), TuplesKt.m57998to("orderLineId", Long.valueOf(this.f22969d)), TuplesKt.m57998to("skuId", sku)));
    }

    /* renamed from: C0 */
    public final void m27933C0(InterfaceC14275b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ReviewViewModel$sendUserEvent$1(this, event, null), 3, null);
    }

    /* renamed from: E0 */
    public final void m27934E0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ReviewViewModel$start$1(this, null), 3, null);
    }

    /* renamed from: F0 */
    public final void m27935F0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ReviewViewModel$subscribeForUserEvents$1(this, null), 3, null);
    }

    /* renamed from: k0 */
    public final C7369b m27936k0(long j11, Float f11) {
        return new C7369b(this.f22979n, f11, this.f22972g, new ConfigUseCaseImpl(new ReviewViewModel$createConfigViewModel$1(this), InterfaceC7269a.f22752a.m27624a(this.f22971f, this.f22972g), this.f22973h), this.f22973h, j11, new ReviewViewModel$createConfigViewModel$2(this));
    }

    /* renamed from: l0 */
    public final InterfaceC7373f m27937l0() {
        return new C7374g(this.f22979n, new DetailizationUseCaseImpl(new ReviewViewModel$createDetailizationViewModel$1(this), new DetailizationRepositoryImpl(this.f22971f)), new ReviewViewModel$createDetailizationViewModel$2(this));
    }

    /* renamed from: m0 */
    public final InterfaceC7375h m27938m0(ImageParams imageParams) throws IOException {
        C7379d c7379d = this.f22970e;
        InterfaceC18369w0 interfaceC18369w0 = this.f22979n;
        InterfaceC7389h interfaceC7389h = this.f22973h;
        ReviewViewModel$createMediaViewModel$1 reviewViewModel$createMediaViewModel$1 = new ReviewViewModel$createMediaViewModel$1(this);
        MediaHandlerUseCaseImpl mediaHandlerUseCaseImpl = new MediaHandlerUseCaseImpl(new ReviewViewModel$createMediaViewModel$2(this), this.f22975j, this.f22974i, new C7388g(imageParams));
        InterfaceC18448n0 interfaceC18448n0M10401a = AbstractC2167p0.m10401a(this);
        AbstractC18385i0 abstractC18385i0 = this.f22974i;
        return new MediaControllerImpl(interfaceC18369w0, c7379d, interfaceC7389h, mediaHandlerUseCaseImpl, new MediaUploadUseCaseImpl(new ReviewViewModel$createMediaViewModel$3(this), interfaceC18448n0M10401a, new MediaUploadRepositoryImpl(this.f22971f), abstractC18385i0), reviewViewModel$createMediaViewModel$1);
    }

    /* renamed from: n0 */
    public final InterfaceC7377j m27939n0() {
        return new C7378k(this.f22979n, this.f22970e, new PublishUseCaseImpl(new ReviewViewModel$createPublishViewModel$1(this), InterfaceC7272d.f22756a.m27627a(this.f22971f, this.f22972g)), new ReviewViewModel$createPublishViewModel$2(this), new ReviewViewModel$createPublishViewModel$3(this));
    }

    /* renamed from: o0 */
    public final InterfaceC7371d m27940o0() {
        return new C7372e(this.f22979n, this.f22970e, new ReviewViewModel$createReviewViewModel$1(this));
    }

    /* renamed from: p0 */
    public final InterfaceC18294d m27941p0() {
        return this.f22980o;
    }

    /* renamed from: q0 */
    public final InterfaceC18294d m27942q0() {
        return this.f22981p;
    }

    /* renamed from: r0 */
    public final InterfaceC18512v1 m27943r0(InterfaceC7356a interfaceC7356a) {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), this.f22974i, null, new ReviewViewModel$handleBizEvent$1(interfaceC7356a, this, null), 2, null);
    }

    /* renamed from: s0 */
    public final InterfaceC18512v1 m27944s0(InterfaceC14275b interfaceC14275b) {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), this.f22974i, null, new ReviewViewModel$handleUserEvent$1(interfaceC14275b, this, null), 2, null);
    }

    /* renamed from: t0 */
    public final void m27945t0(InterfaceC7356a.b bVar) {
        Object value;
        ProductState productState;
        ConfigResult configResultM27900a;
        ProductState.Rating ratingM27901b;
        Boolean anonymousByDefault;
        m27946u0(bVar.m27900a());
        m27935F0();
        InterfaceC18369w0 interfaceC18369w0 = this.f22979n;
        do {
            value = interfaceC18369w0.getValue();
            productState = (ProductState) value;
            configResultM27900a = bVar.m27900a();
            ratingM27901b = bVar.m27901b();
            anonymousByDefault = bVar.m27900a().getAnonymousByDefault();
        } while (!interfaceC18369w0.mo58754e(value, ProductState.copy$default(productState, ratingM27901b, productState.getPage().copy(false, null), configResultM27900a, null, anonymousByDefault != null ? anonymousByDefault.booleanValue() : false, false, false, null, null, null, bVar.m27902c(), 1000, null)));
    }

    /* renamed from: u0 */
    public final void m27946u0(ConfigResult configResult) {
        C7379d c7379d = this.f22970e;
        c7379d.m28047W(configResult.getTrackInfo());
        c7379d.m28045U(configResult.getProduct());
        String reviewId = configResult.getReviewId();
        c7379d.m28046V(reviewId != null ? StringsKt.toLongOrNull(reviewId) : null);
        c7379d.m28044T(this.f22972g);
        this.f22983r = m27940o0();
        this.f22986u = m27938m0(configResult.getImageParams());
        this.f22984s = m27939n0();
        this.f22985t = m27937l0();
    }

    /* renamed from: v0 */
    public final void m27947v0() {
        int i11;
        Translations staticText;
        String successToast;
        Long sentReviewId = ((ProductState) this.f22979n.getValue()).getSentReviewId();
        if (sentReviewId != null) {
            ProductState productState = (ProductState) this.f22979n.getValue();
            ConfigResult config = productState.getConfig();
            if (config != null && (staticText = config.getStaticText()) != null && (successToast = staticText.getSuccessToast()) != null) {
                m27951z0(new InterfaceC14274a.k(successToast));
            }
            m27931A0("UpdateRateMoreProducts", MapsKt.mapOf(TuplesKt.m57998to("orderLineId", Long.valueOf(this.f22969d))));
            C7379d c7379d = this.f22970e;
            long jLongValue = sentReviewId.longValue();
            String text = productState.getComment().getText();
            Integer numValueOf = Integer.valueOf(productState.getPhotos().size());
            LinkedHashMap<String, Photo> photos = productState.getPhotos();
            int i12 = 0;
            if (photos.isEmpty()) {
                i11 = 0;
            } else {
                Iterator<Map.Entry<String, Photo>> it = photos.entrySet().iterator();
                i11 = 0;
                while (it.hasNext()) {
                    if (it.next().getValue().getMediaSource() == MediaSource.GALLERY) {
                        i11++;
                    }
                }
            }
            Integer numValueOf2 = Integer.valueOf(i11);
            LinkedHashMap<String, Photo> photos2 = productState.getPhotos();
            if (!photos2.isEmpty()) {
                Iterator<Map.Entry<String, Photo>> it2 = photos2.entrySet().iterator();
                while (it2.hasNext()) {
                    if (it2.next().getValue().getMediaSource() == MediaSource.CAMERA) {
                        i12++;
                    }
                }
            }
            c7379d.m28068k0(jLongValue, text, numValueOf, numValueOf2, Integer.valueOf(i12));
            if (C5291c.m21531n().m21498c()) {
                ProductState.Rating rating = productState.getRating();
                if ((rating != null ? Float.valueOf(rating.getValue()) : null) != null) {
                    m27949x0(new InterfaceC7356a.d.b(productState.getRating().getValue()));
                    return;
                }
            }
            m27949x0(InterfaceC7356a.d.a.f22952a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27948w0(com.aliexpress.aer.reviews.product.data.pojo.ConfigResult r21, kotlin.coroutines.Continuation r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            boolean r2 = r1 instanceof com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$restoreState$1
            if (r2 == 0) goto L17
            r2 = r1
            com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$restoreState$1 r2 = (com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$restoreState$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$restoreState$1 r2 = new com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$restoreState$1
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r1)
            goto L8a
        L2d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L35:
            kotlin.ResultKt.throwOnFailure(r1)
            r20.m27946u0(r21)
            r0.m27935F0()
            com.aliexpress.aer.reviews.product.viewmodel.repository.h r1 = r0.f22973h
            com.aliexpress.aer.reviews.product.viewmodel.data.ProductState r6 = r1.mo28074b()
            if (r6 == 0) goto L67
            kotlinx.coroutines.flow.w0 r1 = r0.f22979n
            r18 = 2043(0x7fb, float:2.863E-42)
            r19 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r9 = r21
            com.aliexpress.aer.reviews.product.viewmodel.data.ProductState r4 = com.aliexpress.aer.reviews.product.viewmodel.data.ProductState.copy$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r2.label = r5
            java.lang.Object r1 = r1.emit(r4, r2)
            if (r1 != r3) goto L8a
            return r3
        L67:
            kotlinx.coroutines.flow.w0 r1 = r0.f22979n
        L69:
            java.lang.Object r2 = r1.getValue()
            r4 = r2
            com.aliexpress.aer.reviews.product.viewmodel.data.ProductState r4 = (com.aliexpress.aer.reviews.product.viewmodel.data.ProductState) r4
            r16 = 2043(0x7fb, float:2.863E-42)
            r17 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r7 = r21
            com.aliexpress.aer.reviews.product.viewmodel.data.ProductState r3 = com.aliexpress.aer.reviews.product.viewmodel.data.ProductState.copy$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            boolean r2 = r1.mo58754e(r2, r3)
            if (r2 == 0) goto L69
        L8a:
            com.aliexpress.aer.reviews.product.usecase.a$g$f r1 = com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a.g.f.f22963a
            r0.m27949x0(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel.m27948w0(com.aliexpress.aer.reviews.product.data.pojo.ConfigResult, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: x0 */
    public final void m27949x0(InterfaceC7356a interfaceC7356a) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ReviewViewModel$sendBizEvent$1(this, interfaceC7356a, null), 3, null);
    }

    /* renamed from: y0 */
    public final void m27950y0(long j11) {
        m27949x0(new InterfaceC7356a.e.b(j11));
    }

    /* renamed from: z0 */
    public final void m27951z0(InterfaceC14274a interfaceC14274a) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ReviewViewModel$sendEffect$1(this, interfaceC14274a, null), 3, null);
    }

    public ReviewViewModel(Float f11, long j11, C7379d analytics, ClientCompat client, boolean z11, InterfaceC7389h stateHandler, AbstractC18385i0 ioDispatcher, AbstractC18385i0 cpuDispatcher) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(stateHandler, "stateHandler");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(cpuDispatcher, "cpuDispatcher");
        this.f22969d = j11;
        this.f22970e = analytics;
        this.f22971f = client;
        this.f22972g = z11;
        this.f22973h = stateHandler;
        this.f22974i = ioDispatcher;
        this.f22975j = cpuDispatcher;
        this.f22976k = AbstractC18290b1.m58764b(0, 0, null, 7, null);
        this.f22977l = AbstractC18212i.m58545b(-2, null, null, 6, null);
        InterfaceC18367v0 interfaceC18367v0M58764b = AbstractC18290b1.m58764b(0, 0, null, 7, null);
        this.f22978m = interfaceC18367v0M58764b;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new ProductState(null, null, null, null, false, false, false, null, null, null, null, UCCore.SPEEDUP_DEXOPT_POLICY_ALL, null));
        this.f22979n = interfaceC18369w0M58842a;
        this.f22980o = interfaceC18367v0M58764b;
        this.f22981p = AbstractC18300f.m58789M(AbstractC18300f.m58798V(AbstractC18300f.m58811e(interfaceC18369w0M58842a), new ReviewViewModel$state$1(this, null)), ioDispatcher);
        this.f22982q = m27936k0(j11, f11);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new C73621(null), 3, null);
    }
}
