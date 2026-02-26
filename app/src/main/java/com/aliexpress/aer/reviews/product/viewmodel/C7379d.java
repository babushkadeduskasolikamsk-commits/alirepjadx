package com.aliexpress.aer.reviews.product.viewmodel;

import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import com.aliexpress.aer.reviews.product.data.pojo.AnalyticsEventDto;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigTrackInfo;
import com.aliexpress.aer.reviews.product.data.pojo.Product;
import com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7384c;
import com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7385d;
import com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7387f;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import p222fn.AbstractC14512a;
import pe.C20168e;
import pe.C20171h;

/* renamed from: com.aliexpress.aer.reviews.product.viewmodel.d */
/* loaded from: classes4.dex */
public final class C7379d extends C4777h implements InterfaceC7384c, InterfaceC7385d, InterfaceC7387f {

    /* renamed from: l */
    public ConfigTrackInfo f23022l;

    /* renamed from: m */
    public final Map f23023m;

    /* renamed from: n */
    public Product f23024n;

    /* renamed from: o */
    public Long f23025o;

    /* renamed from: p */
    public boolean f23026p;

    /* renamed from: com.aliexpress.aer.reviews.product.viewmodel.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23027a;

        static {
            int[] iArr = new int[MediaSource.values().length];
            try {
                iArr[MediaSource.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaSource.GALLERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaSource.FILE_EXPLORER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23027a = iArr;
        }
    }

    public /* synthetic */ C7379d(ConfigTrackInfo configTrackInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : configTrackInfo);
    }

    /* renamed from: b0 */
    public static final Unit m28039b0(C7379d c7379d) {
        AnalyticsEventDto snippetExposure;
        ConfigTrackInfo configTrackInfo = c7379d.f23022l;
        if (configTrackInfo != null && (snippetExposure = configTrackInfo.getSnippetExposure()) != null) {
            AbstractC14512a.m51070e(snippetExposure);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: g0 */
    public static final Unit m28040g0(C7379d c7379d) {
        AnalyticsEventDto publishButtonClick;
        ConfigTrackInfo configTrackInfo = c7379d.f23022l;
        if (configTrackInfo != null && (publishButtonClick = configTrackInfo.getPublishButtonClick()) != null) {
            AbstractC14512a.m51068c(publishButtonClick);
        }
        c7379d.m28062h0();
        return Unit.INSTANCE;
    }

    /* renamed from: l0 */
    public static final Unit m28041l0(C7379d c7379d) {
        AnalyticsEventDto textInputClick;
        ConfigTrackInfo configTrackInfo = c7379d.f23022l;
        if (configTrackInfo != null && (textInputClick = configTrackInfo.getTextInputClick()) != null) {
            AbstractC14512a.m51068c(textInputClick);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: R */
    public final String m28042R(MediaSource mediaSource) {
        int i11 = a.f23027a[mediaSource.ordinal()];
        if (i11 == 1) {
            return "photo_from_camera";
        }
        if (i11 == 2) {
            return "photo_from_gallery";
        }
        if (i11 == 3) {
            return "photo_from_file_explorer";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: S */
    public final Map m28043S(Map map) {
        Long l11;
        if (this.f23026p && (l11 = this.f23025o) != null) {
            map.put("id", l11);
        }
        return map;
    }

    /* renamed from: T */
    public final void m28044T(boolean z11) {
        this.f23026p = z11;
    }

    /* renamed from: U */
    public final void m28045U(Product product) {
        this.f23024n = product;
    }

    /* renamed from: V */
    public final void m28046V(Long l11) {
        this.f23025o = l11;
    }

    /* renamed from: W */
    public final void m28047W(ConfigTrackInfo configTrackInfo) {
        this.f23022l = configTrackInfo;
    }

    /* renamed from: X */
    public final void m28048X(String str, String str2) {
        Product product = this.f23024n;
        if (product != null) {
            Map mapM28043S = m28043S(MapsKt.mutableMapOf(TuplesKt.m57998to("type", "photo"), TuplesKt.m57998to("itemId", product.getId()), TuplesKt.m57998to("orderId", product.getOrderLineId()), TuplesKt.m57998to("reviewType", this.f23026p ? "additional_review" : "main_review"), TuplesKt.m57998to("pageArea", str2), TuplesKt.m57998to("spm", this.f23026p ? "more_review_form.add_foto" : "review_form.add_foto")));
            if (mapM28043S != null) {
                AbstractC4737k.m19789b(new C20168e(str, (C20171h) null, (Map) null, mapM28043S, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
            }
        }
    }

    /* renamed from: Y */
    public final void m28049Y() {
        AnalyticsEventDto closeReviewSheetExposureCloseButtonClick;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo == null || (closeReviewSheetExposureCloseButtonClick = configTrackInfo.getCloseReviewSheetExposureCloseButtonClick()) == null) {
            return;
        }
        AbstractC14512a.m51068c(closeReviewSheetExposureCloseButtonClick);
    }

    /* renamed from: Z */
    public final void m28050Z() {
        AnalyticsEventDto closeReviewSheetExposureContinueButtonClick;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo == null || (closeReviewSheetExposureContinueButtonClick = configTrackInfo.getCloseReviewSheetExposureContinueButtonClick()) == null) {
            return;
        }
        AbstractC14512a.m51068c(closeReviewSheetExposureContinueButtonClick);
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7385d
    /* renamed from: a */
    public void mo28051a() {
        AnalyticsEventDto openGalleryButtonClick;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (openGalleryButtonClick = configTrackInfo.getOpenGalleryButtonClick()) != null) {
            AbstractC14512a.m51068c(openGalleryButtonClick);
        }
        m28048X("photo_from_gallery", "photo_from_gallery");
    }

    /* renamed from: a0 */
    public final void m28052a0() {
        AbstractC14512a.m51067b(this.f23023m, "tracked_snippet_exposure", new Function0() { // from class: com.aliexpress.aer.reviews.product.viewmodel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7379d.m28039b0(this.f22989a);
            }
        });
        m28054c0();
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7385d
    /* renamed from: b */
    public void mo28053b() {
        AnalyticsEventDto makePhotoButtonClick;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (makePhotoButtonClick = configTrackInfo.getMakePhotoButtonClick()) != null) {
            AbstractC14512a.m51068c(makePhotoButtonClick);
        }
        m28048X("make_a_photo", "make_a_photo");
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4901n
    /* renamed from: c */
    public void mo20377c(MediaSource source, Exception exc) {
        AnalyticsEventDto uploadedImagesExposure;
        Intrinsics.checkNotNullParameter(source, "source");
        String strM28042R = m28042R(source);
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (uploadedImagesExposure = configTrackInfo.getUploadedImagesExposure()) != null) {
            AbstractC14512a.m51071f(uploadedImagesExposure, TuplesKt.m57998to("images_status", String.valueOf(exc != null ? exc.getMessage() : null)), TuplesKt.m57998to("images_source", strM28042R));
        }
        m28058e0(String.valueOf(exc != null ? exc.getMessage() : null), strM28042R);
    }

    /* renamed from: c0 */
    public final void m28054c0() {
        Product product = this.f23024n;
        if (product != null) {
            AbstractC4737k.m19789b(new C20168e("view_main_form", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "review"), TuplesKt.m57998to("itemId", product.getId()), TuplesKt.m57998to("orderId", product.getOrderLineId()), TuplesKt.m57998to("reviewType", this.f23026p ? "additional_review" : "main_review"), TuplesKt.m57998to("pageArea", "review_form"), TuplesKt.m57998to("spm", this.f23026p ? "more_review_form.0" : "review_form.0")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
        }
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7385d
    /* renamed from: d */
    public void mo28055d() {
        AnalyticsEventDto toastPhotosLimitExposure;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (toastPhotosLimitExposure = configTrackInfo.getToastPhotosLimitExposure()) != null) {
            AbstractC14512a.m51070e(toastPhotosLimitExposure);
        }
        m28070m0("error_on_number_of_attachments");
    }

    /* renamed from: d0 */
    public final void m28056d0(MediaSource mediaSource, int i11) {
        String str;
        Product product = this.f23024n;
        if (product != null) {
            Map mapM28043S = m28043S(MapsKt.mutableMapOf(TuplesKt.m57998to("type", "photo"), TuplesKt.m57998to("quantity", Integer.valueOf(i11)), TuplesKt.m57998to("itemId", product.getId()), TuplesKt.m57998to("orderId", product.getOrderLineId()), TuplesKt.m57998to("reviewType", this.f23026p ? "additional_review" : "main_review"), TuplesKt.m57998to("pageArea", this.f23026p ? "more_review_form" : "review_form"), TuplesKt.m57998to("spm", this.f23026p ? "more_review_form.add_foto" : "review_form.add_foto")));
            if (mapM28043S != null) {
                int i12 = a.f23027a[mediaSource.ordinal()];
                if (i12 == 1) {
                    str = "added_photo_from_camera";
                } else {
                    if (i12 != 2 && i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "added_photo_from_gallery";
                }
                AbstractC4737k.m19789b(new C20168e(str, (C20171h) null, (Map) null, mapM28043S, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
            }
        }
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7385d
    /* renamed from: e */
    public void mo28057e(boolean z11) {
        AnalyticsEventDto badPhotoSheetReasonBadFormatExposure;
        AnalyticsEventDto badPhotoSheetReasonManyPhotosAndBadFormatExposure;
        if (z11) {
            ConfigTrackInfo configTrackInfo = this.f23022l;
            if (configTrackInfo != null && (badPhotoSheetReasonManyPhotosAndBadFormatExposure = configTrackInfo.getBadPhotoSheetReasonManyPhotosAndBadFormatExposure()) != null) {
                AbstractC14512a.m51070e(badPhotoSheetReasonManyPhotosAndBadFormatExposure);
            }
            m28059f0("error_on_number_of_attachments");
            return;
        }
        ConfigTrackInfo configTrackInfo2 = this.f23022l;
        if (configTrackInfo2 != null && (badPhotoSheetReasonBadFormatExposure = configTrackInfo2.getBadPhotoSheetReasonBadFormatExposure()) != null) {
            AbstractC14512a.m51070e(badPhotoSheetReasonBadFormatExposure);
        }
        m28059f0("error_on_attachment_format");
    }

    /* renamed from: e0 */
    public final void m28058e0(String str, String str2) {
        Product product = this.f23024n;
        if (product != null) {
            Map mapM28043S = m28043S(MapsKt.mutableMapOf(TuplesKt.m57998to("type", "photo"), TuplesKt.m57998to("itemId", product.getId()), TuplesKt.m57998to("orderId", product.getOrderLineId()), TuplesKt.m57998to("status", str), TuplesKt.m57998to("sourceType", str2), TuplesKt.m57998to("reviewType", this.f23026p ? "additional_review" : "main_review"), TuplesKt.m57998to("pageArea", this.f23026p ? "more_review_form" : "review_form"), TuplesKt.m57998to("spm", this.f23026p ? "more_review_form.uploaded_images" : "review_form.uploaded_images")));
            if (mapM28043S != null) {
                AbstractC4737k.m19789b(new C20168e("photo_status", (C20171h) null, (Map) null, mapM28043S, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
            }
        }
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4901n
    /* renamed from: f */
    public void mo20378f(MediaSource source) {
        AnalyticsEventDto deleteImagesClick;
        Intrinsics.checkNotNullParameter(source, "source");
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo == null || (deleteImagesClick = configTrackInfo.getDeleteImagesClick()) == null) {
            return;
        }
        AbstractC14512a.m51069d(deleteImagesClick, TuplesKt.m57998to("images_source", m28042R(source)));
    }

    /* renamed from: f0 */
    public final void m28059f0(String str) {
        AbstractC4737k.m19789b(new C20168e("view_warning", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "error"), TuplesKt.m57998to("errorText", str), TuplesKt.m57998to("reviewType", this.f23026p ? "additional_review" : "main_review"), TuplesKt.m57998to("pageArea", str), TuplesKt.m57998to("spm", this.f23026p ? "more_review_form.warning" : "review_form.warning")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7387f
    /* renamed from: g */
    public void mo28060g(Long l11, String comment, String status, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(status, "status");
        Product product = this.f23024n;
        if (product != null) {
            AbstractC4737k.m19789b(new C20168e("publish_status", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "review"), TuplesKt.m57998to("id", l11), TuplesKt.m57998to("itemId", product.getId()), TuplesKt.m57998to("orderId", product.getOrderLineId()), TuplesKt.m57998to("reviewId", l11), TuplesKt.m57998to("quantity", Integer.valueOf(i11)), TuplesKt.m57998to("imagesCountGallery", Integer.valueOf(i12)), TuplesKt.m57998to("imagesCountCamera", Integer.valueOf(i13)), TuplesKt.m57998to("status", status), TuplesKt.m57998to("value", comment), TuplesKt.m57998to("reviewType", this.f23026p ? "additional_review" : "main_review"), TuplesKt.m57998to("pageArea", "success_submit"), TuplesKt.m57998to("spm", this.f23026p ? "more_review_form.0" : "review_form.0")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
        }
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7384c
    /* renamed from: h */
    public void mo28061h() {
        AbstractC14512a.m51067b(this.f23023m, "tracked_text_area_click", new Function0() { // from class: com.aliexpress.aer.reviews.product.viewmodel.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7379d.m28041l0(this.f22991a);
            }
        });
    }

    /* renamed from: h0 */
    public final void m28062h0() {
        Product product = this.f23024n;
        if (product != null) {
            Map mapM28043S = m28043S(MapsKt.mutableMapOf(TuplesKt.m57998to("type", "review"), TuplesKt.m57998to("itemId", product.getId()), TuplesKt.m57998to("orderId", product.getOrderLineId()), TuplesKt.m57998to("reviewType", this.f23026p ? "additional_review" : "main_review"), TuplesKt.m57998to("pageArea", "submit"), TuplesKt.m57998to("spm", this.f23026p ? "more_review_form.0" : "review_form.0")));
            if (mapM28043S != null) {
                AbstractC4737k.m19789b(new C20168e("publish_click", (C20171h) null, (Map) null, mapM28043S, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
            }
        }
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7387f
    /* renamed from: i */
    public void mo28063i() {
        AbstractC14512a.m51067b(this.f23023m, "tracked_add_publish", new Function0() { // from class: com.aliexpress.aer.reviews.product.viewmodel.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7379d.m28040g0(this.f22990a);
            }
        });
    }

    /* renamed from: i0 */
    public final void m28064i0() {
        Product product = this.f23024n;
        if (product != null) {
            Map mapM28043S = m28043S(MapsKt.mutableMapOf(TuplesKt.m57998to("type", "review"), TuplesKt.m57998to("itemId", product.getId()), TuplesKt.m57998to("sku", product.getSku()), TuplesKt.m57998to("orderId", product.getOrderLineId()), TuplesKt.m57998to("reviewType", this.f23026p ? "additional_review" : "main_review"), TuplesKt.m57998to("pageArea", "stars"), TuplesKt.m57998to("spm", this.f23026p ? "more_review_form.0" : "review_form.0")));
            if (mapM28043S != null) {
                AbstractC4737k.m19789b(new C20168e("rating_click", (C20171h) null, (Map) null, mapM28043S, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
            }
        }
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7384c
    /* renamed from: j */
    public void mo28065j(float f11) {
        AnalyticsEventDto starClick;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (starClick = configTrackInfo.getStarClick()) != null) {
            AbstractC14512a.m51069d(starClick, TuplesKt.m57998to("rating", Integer.valueOf((int) f11)));
        }
        m28064i0();
    }

    /* renamed from: j0 */
    public final void m28066j0(String buttonTitle) {
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        AbstractC4737k.m19789b(new C20168e("warning_click", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "error"), TuplesKt.m57998to("button", buttonTitle), TuplesKt.m57998to("pageArea", "pictures_not_upload"), TuplesKt.m57998to("spm", this.f23026p ? "more_review_form.warning" : "review_form.warning")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7384c
    /* renamed from: k */
    public void mo28067k() {
        AnalyticsEventDto closeReviewSheetExposure;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (closeReviewSheetExposure = configTrackInfo.getCloseReviewSheetExposure()) != null) {
            AbstractC14512a.m51070e(closeReviewSheetExposure);
        }
        m28059f0("close_feedback");
    }

    /* renamed from: k0 */
    public void m28068k0(long j11, String str, Integer num, Integer num2, Integer num3) {
        AnalyticsEventDto publishExposure;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (publishExposure = configTrackInfo.getPublishExposure()) != null) {
            AbstractC14512a.m51071f(publishExposure, TuplesKt.m57998to("review_id", Long.valueOf(j11)), TuplesKt.m57998to("text", str == null ? "" : str), TuplesKt.m57998to("images_count", Integer.valueOf(num != null ? num.intValue() : 0)), TuplesKt.m57998to("images_count_gallery", Integer.valueOf(num2 != null ? num2.intValue() : 0)), TuplesKt.m57998to("images_count_camera", Integer.valueOf(num3 != null ? num3.intValue() : 0)));
        }
        mo28060g(Long.valueOf(j11), str != null ? str : "", "success", num != null ? num.intValue() : 0, num2 != null ? num2.intValue() : 0, num3 != null ? num3.intValue() : 0);
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4901n
    /* renamed from: l */
    public void mo20379l(MediaSource source) {
        AnalyticsEventDto uploadedImagesExposure;
        Intrinsics.checkNotNullParameter(source, "source");
        String strM28042R = m28042R(source);
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (uploadedImagesExposure = configTrackInfo.getUploadedImagesExposure()) != null) {
            AbstractC14512a.m51071f(uploadedImagesExposure, TuplesKt.m57998to("images_status", "success"), TuplesKt.m57998to("images_source", strM28042R));
        }
        m28058e0("success", strM28042R);
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7384c
    /* renamed from: m */
    public void mo28069m(boolean z11) {
        AnalyticsEventDto anonymousCheckboxClick;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo == null || (anonymousCheckboxClick = configTrackInfo.getAnonymousCheckboxClick()) == null) {
            return;
        }
        AbstractC14512a.m51069d(anonymousCheckboxClick, TuplesKt.m57998to(AgooConstants.MESSAGE_FLAG, Boolean.valueOf(z11)));
    }

    /* renamed from: m0 */
    public final void m28070m0(String str) {
        AbstractC4737k.m19789b(new C20168e("view_error", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "error"), TuplesKt.m57998to("errorText", str), TuplesKt.m57998to("reviewType", this.f23026p ? "additional_review" : "main_review"), TuplesKt.m57998to("pageArea", "error"), TuplesKt.m57998to("spm", this.f23026p ? "more_review_form.0" : "review_form.0")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7387f
    /* renamed from: n */
    public void mo28071n() {
        AnalyticsEventDto someImagesNotUploadedSheetExposure;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (someImagesNotUploadedSheetExposure = configTrackInfo.getSomeImagesNotUploadedSheetExposure()) != null) {
            AbstractC14512a.m51070e(someImagesNotUploadedSheetExposure);
        }
        m28059f0("pictures_not_upload");
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7385d
    /* renamed from: o */
    public void mo28072o() {
        AnalyticsEventDto toastPartiallyFailedImageUploadExposure;
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (toastPartiallyFailedImageUploadExposure = configTrackInfo.getToastPartiallyFailedImageUploadExposure()) != null) {
            AbstractC14512a.m51070e(toastPartiallyFailedImageUploadExposure);
        }
        m28070m0("not_all_photos_were_uploaded");
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4901n
    /* renamed from: p */
    public void mo20380p(MediaSource source, int i11) {
        AnalyticsEventDto addedImagesExposure;
        Intrinsics.checkNotNullParameter(source, "source");
        ConfigTrackInfo configTrackInfo = this.f23022l;
        if (configTrackInfo != null && (addedImagesExposure = configTrackInfo.getAddedImagesExposure()) != null) {
            AbstractC14512a.m51071f(addedImagesExposure, TuplesKt.m57998to("images_count", Integer.valueOf(i11)), TuplesKt.m57998to("images_source", m28042R(source)));
        }
        m28056d0(source, i11);
    }

    public C7379d(ConfigTrackInfo configTrackInfo) {
        super("My_Reviews");
        this.f23022l = configTrackInfo;
        this.f23023m = new LinkedHashMap();
    }
}
