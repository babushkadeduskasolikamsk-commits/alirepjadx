package com.aliexpress.aer.reviews.product.viewmodel.model;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status;", "", "<init>", "()V", "Loading", "Completed", "Error", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status$Completed;", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status$Error;", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status$Loading;", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class Status {

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status$Completed;", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status;", "filename", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFilename", "()Ljava/lang/String;", "getUrl", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Completed extends Status {

        @NotNull
        private final String filename;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Completed(@NotNull String filename, @NotNull String url) {
            super(null);
            Intrinsics.checkNotNullParameter(filename, "filename");
            Intrinsics.checkNotNullParameter(url, "url");
            this.filename = filename;
            this.url = url;
        }

        @NotNull
        public final String getFilename() {
            return this.filename;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status$Error;", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getE", "()Ljava/lang/Exception;", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Error extends Status {

        @Nullable
        private final Exception e;

        public Error() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Nullable
        public final Exception getE() {
            return this.e;
        }

        public Error(@Nullable Exception exc) {
            super(null);
            this.e = exc;
        }

        public /* synthetic */ Error(Exception exc, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : exc);
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status$Loading;", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status;", UCCore.EVENT_PROGRESS, "", "<init>", "(I)V", "getProgress", "()I", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Loading extends Status {
        private final int progress;

        public Loading() {
            this(0, 1, null);
        }

        public final int getProgress() {
            return this.progress;
        }

        public Loading(int i11) {
            super(null);
            this.progress = i11;
        }

        public /* synthetic */ Loading(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0 : i11);
        }
    }

    public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Status() {
    }
}
