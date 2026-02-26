package com.aliexpress.module.imagesearch.irp;

import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p271hi.AbstractC15138b;
import s30.C21415i;

/* loaded from: classes4.dex */
public final class IrpFirebaseCrashlytics {

    /* renamed from: a */
    public static final IrpFirebaseCrashlytics f24622a = new IrpFirebaseCrashlytics();

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/module/imagesearch/irp/IrpFirebaseCrashlytics$ImageUrlIsNull;", "Ljava/lang/Exception;", "Lkotlin/Exception;", ShareConstants.SHARE_TITLE, "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "module-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ImageUrlIsNull extends Exception {

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageUrlIsNull(@NotNull String title) {
            super(title);
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        public static /* synthetic */ ImageUrlIsNull copy$default(ImageUrlIsNull imageUrlIsNull, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = imageUrlIsNull.title;
            }
            return imageUrlIsNull.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final ImageUrlIsNull copy(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new ImageUrlIsNull(title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImageUrlIsNull) && Intrinsics.areEqual(this.title, ((ImageUrlIsNull) other).title);
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "ImageUrlIsNull(title=" + this.title + ")";
        }
    }

    /* renamed from: a */
    public static final void m30060a(C21415i c21415i, Bundle bundle, Uri uri) {
        Intrinsics.checkNotNullParameter(c21415i, "<this>");
        c21415i.m68743e(new ImageUrlIsNull("search_by_photo_image_url_null - Bundle: " + (bundle != null ? AbstractC15138b.m52869a(bundle) : null) + "; Data: " + uri));
    }

    /* renamed from: b */
    public static final void m30061b(C21415i c21415i, Map params, Uri uri) {
        Intrinsics.checkNotNullParameter(c21415i, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Set<Map.Entry> setEntrySet = params.entrySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(entry.getKey() + "=" + entry.getValue());
        }
        c21415i.m68743e(new ImageUrlIsNull("search_by_photo_image_url_null - Bundle: " + CollectionsKt.joinToString$default(arrayList, AVFSCacheConstants.COMMA_SEP, null, null, 0, null, null, 62, null) + "; Data: " + uri));
    }
}
