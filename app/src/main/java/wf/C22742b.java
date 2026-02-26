package wf;

import android.content.Context;
import android.content.Intent;
import com.aliexpress.aer.core.mediapicker.model.GalleryInput;
import com.aliexpress.aer.core.mediapicker.model.MediaInputType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: wf.b */
/* loaded from: classes4.dex */
public final class C22742b extends AbstractC22741a {

    /* renamed from: c */
    public boolean f67594c;

    /* renamed from: f */
    public final void m72371f(Intent intent, GalleryInput galleryInput) {
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", galleryInput.getMultiSelect());
        List<MediaInputType> mediaInputTypes = galleryInput.getMediaInputTypes();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(mediaInputTypes, 10));
        Iterator<T> it = mediaInputTypes.iterator();
        while (it.hasNext()) {
            arrayList.add(((MediaInputType) it.next()).getType());
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        if (mutableList.isEmpty()) {
            mutableList.add(MediaInputType.UNSPECIFIED.getType());
        }
        intent.setType(CollectionsKt.joinToString$default(mutableList, " ", null, null, 0, null, null, 62, null));
        if (mutableList.size() > 1) {
            intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) mutableList.toArray(new String[0]));
        }
    }

    /* renamed from: g */
    public final Intent m72372g(GalleryInput galleryInput) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        this.f67594c = galleryInput.getShouldUseRealFileNameForPdf();
        m72371f(intent, galleryInput);
        return intent;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, GalleryInput input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return m72372g(input);
    }

    /* renamed from: i */
    public final boolean m72374i(Context context, GalleryInput galleryInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(galleryInput, "galleryInput");
        return mo1228a(context, galleryInput).resolveActivity(m72369d().getPackageManager()) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    @Override // p350k0.AbstractC17618a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.aliexpress.aer.core.mediapicker.model.MediaResult mo1229c(int r9, android.content.Intent r10) {
        /*
            r8 = this;
            r0 = -1
            if (r9 == r0) goto Lb
            com.aliexpress.aer.core.mediapicker.model.MediaResult$Failed r9 = new com.aliexpress.aer.core.mediapicker.model.MediaResult$Failed
            com.aliexpress.aer.core.mediapicker.model.MediaSource r10 = com.aliexpress.aer.core.mediapicker.model.MediaSource.GALLERY
            r9.<init>(r10)
            return r9
        Lb:
            r9 = 0
            if (r10 == 0) goto L13
            android.content.ClipData r0 = r10.getClipData()
            goto L14
        L13:
            r0 = r9
        L14:
            if (r0 == 0) goto L80
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = r0.getItemCount()
            r3 = 0
            r4 = 0
        L21:
            if (r4 >= r2) goto L72
            android.content.ClipData$Item r5 = r0.getItemAt(r4)
            android.net.Uri r5 = r5.getUri()
            boolean r6 = r8.f67594c     // Catch: java.lang.Exception -> L44
            if (r6 == 0) goto L46
            zf.a r6 = r8.m72370e()     // Catch: java.lang.Exception -> L44
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Exception -> L44
            java.lang.String r6 = r6.mo74064c(r5)     // Catch: java.lang.Exception -> L44
            java.lang.String r7 = "pdf"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)     // Catch: java.lang.Exception -> L44
            if (r6 == 0) goto L46
            r6 = 1
            goto L47
        L44:
            r5 = move-exception
            goto L66
        L46:
            r6 = 0
        L47:
            zf.a r7 = r8.m72370e()     // Catch: java.lang.Exception -> L44
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Exception -> L44
            java.io.File r6 = r7.mo74065d(r5, r6)     // Catch: java.lang.Exception -> L44
            zf.a r7 = r8.m72370e()     // Catch: java.lang.Exception -> L44
            java.lang.String r5 = r7.mo74066e(r5)     // Catch: java.lang.Exception -> L44
            com.aliexpress.aer.core.mediapicker.model.MediaFile r7 = new com.aliexpress.aer.core.mediapicker.model.MediaFile     // Catch: java.lang.Exception -> L44
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Exception -> L44
            r7.<init>(r6, r5)     // Catch: java.lang.Exception -> L44
            r1.add(r7)     // Catch: java.lang.Exception -> L44
            goto L6f
        L66:
            s30.i r6 = s30.C21415i.m68740b()
            r6.m68743e(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L6f:
            int r4 = r4 + 1
            goto L21
        L72:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L80
            com.aliexpress.aer.core.mediapicker.model.MediaResult$Success r9 = new com.aliexpress.aer.core.mediapicker.model.MediaResult$Success
            com.aliexpress.aer.core.mediapicker.model.MediaSource r10 = com.aliexpress.aer.core.mediapicker.model.MediaSource.GALLERY
            r9.<init>(r1, r10)
            return r9
        L80:
            if (r10 == 0) goto L87
            android.net.Uri r10 = r10.getData()
            goto L88
        L87:
            r10 = r9
        L88:
            if (r10 == 0) goto L8e
            java.lang.String r9 = r10.toString()
        L8e:
            if (r9 == 0) goto Lc8
            boolean r9 = kotlin.text.StringsKt.isBlank(r9)
            if (r9 == 0) goto L97
            goto Lc8
        L97:
            zf.a r9 = r8.m72370e()     // Catch: java.lang.Exception -> Lc0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: java.lang.Exception -> Lc0
            boolean r0 = r8.f67594c     // Catch: java.lang.Exception -> Lc0
            java.io.File r9 = r9.mo74065d(r10, r0)     // Catch: java.lang.Exception -> Lc0
            zf.a r0 = r8.m72370e()     // Catch: java.lang.Exception -> Lc0
            java.lang.String r10 = r0.mo74066e(r10)     // Catch: java.lang.Exception -> Lc0
            com.aliexpress.aer.core.mediapicker.model.MediaFile r0 = new com.aliexpress.aer.core.mediapicker.model.MediaFile     // Catch: java.lang.Exception -> Lc0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: java.lang.Exception -> Lc0
            r0.<init>(r9, r10)     // Catch: java.lang.Exception -> Lc0
            java.util.List r9 = kotlin.collections.CollectionsKt.listOf(r0)     // Catch: java.lang.Exception -> Lc0
            com.aliexpress.aer.core.mediapicker.model.MediaResult$Success r10 = new com.aliexpress.aer.core.mediapicker.model.MediaResult$Success     // Catch: java.lang.Exception -> Lc0
            com.aliexpress.aer.core.mediapicker.model.MediaSource r0 = com.aliexpress.aer.core.mediapicker.model.MediaSource.GALLERY     // Catch: java.lang.Exception -> Lc0
            r10.<init>(r9, r0)     // Catch: java.lang.Exception -> Lc0
            return r10
        Lc0:
            r9 = move-exception
            s30.i r10 = s30.C21415i.m68740b()
            r10.m68743e(r9)
        Lc8:
            com.aliexpress.aer.core.mediapicker.model.MediaResult$Failed r9 = new com.aliexpress.aer.core.mediapicker.model.MediaResult$Failed
            com.aliexpress.aer.core.mediapicker.model.MediaSource r10 = com.aliexpress.aer.core.mediapicker.model.MediaSource.GALLERY
            r9.<init>(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: wf.C22742b.mo1229c(int, android.content.Intent):com.aliexpress.aer.core.mediapicker.model.MediaResult");
    }
}
