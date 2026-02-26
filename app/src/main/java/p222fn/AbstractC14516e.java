package p222fn;

import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.reviews.fileUpload.common.C7250a;
import com.aliexpress.aer.reviews.product.data.pojo.Translations;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import com.aliexpress.aer.reviews.product.viewmodel.model.PhotoState;
import com.aliexpress.aer.reviews.product.viewmodel.model.Status;
import java.io.File;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fn.e */
/* loaded from: classes4.dex */
public abstract class AbstractC14516e {
    /* renamed from: a */
    public static final String m51076a(Translations translations, int i11) {
        Intrinsics.checkNotNullParameter(translations, "<this>");
        return (String) CollectionsKt.listOf((Object[]) new String[]{translations.getOneStarDescription(), translations.getTwoStarsDescription(), translations.getThreeStarsDescription(), translations.getFourStarsDescription(), translations.getFiveStarsDescription()}).get(i11);
    }

    /* renamed from: b */
    public static final C7250a m51077b(Photo photo) {
        Intrinsics.checkNotNullParameter(photo, "<this>");
        return new C7250a(photo.getId(), photo.getMediaFile());
    }

    /* renamed from: c */
    public static final MediaFile m51078c(PhotoState photoState) {
        Intrinsics.checkNotNullParameter(photoState, "<this>");
        return new MediaFile(new File(photoState.getLocalFile()), photoState.getMimeType());
    }

    /* renamed from: d */
    public static final Photo m51079d(PhotoState photoState) {
        Status completed;
        Intrinsics.checkNotNullParameter(photoState, "<this>");
        if (photoState.isNotUploaded()) {
            completed = new Status.Loading(0);
        } else {
            String uploadedFilename = photoState.getUploadedFilename();
            Intrinsics.checkNotNull(uploadedFilename);
            String uploadedUrl = photoState.getUploadedUrl();
            Intrinsics.checkNotNull(uploadedUrl);
            completed = new Status.Completed(uploadedFilename, uploadedUrl);
        }
        return new Photo(null, completed, m51078c(photoState), photoState.getMediaSource(), 1, null);
    }

    /* renamed from: e */
    public static final PhotoState m51080e(Photo photo) {
        Intrinsics.checkNotNullParameter(photo, "<this>");
        Status status = photo.getStatus();
        Status.Completed completed = status instanceof Status.Completed ? (Status.Completed) status : null;
        String filename = completed != null ? completed.getFilename() : null;
        Status status2 = photo.getStatus();
        Status.Completed completed2 = status2 instanceof Status.Completed ? (Status.Completed) status2 : null;
        String url = completed2 != null ? completed2.getUrl() : null;
        String absolutePath = photo.getMediaFile().getFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return new PhotoState(filename, url, absolutePath, photo.getMediaFile().getMimeType(), photo.getMediaSource());
    }
}
