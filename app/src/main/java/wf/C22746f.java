package wf;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.core.mediapicker.model.MediaInputType;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p350k0.C17620c;
import s30.C21415i;

/* renamed from: wf.f */
/* loaded from: classes4.dex */
public final class C22746f extends AbstractC22741a {

    /* renamed from: c */
    public final C17620c f67600c = new C17620c();

    @Override // p350k0.AbstractC17618a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, List input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        List list = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((MediaInputType) it.next()).getType());
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        if (mutableList.isEmpty()) {
            mutableList.add(MediaInputType.UNSPECIFIED.getType());
        }
        return this.f67600c.mo1228a(context, (String[]) mutableList.toArray(new String[0]));
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public MediaResult mo1229c(int i11, Intent intent) {
        Uri uriMo1229c = this.f67600c.mo1229c(i11, intent);
        if (uriMo1229c == null) {
            return new MediaResult.Failed(MediaSource.FILE_EXPLORER);
        }
        try {
            File fileMo74065d = m72370e().mo74065d(uriMo1229c, false);
            String strMo74066e = m72370e().mo74066e(uriMo1229c);
            Intrinsics.checkNotNull(strMo74066e);
            return new MediaResult.Success(CollectionsKt.listOf(new MediaFile(fileMo74065d, strMo74066e)), MediaSource.FILE_EXPLORER);
        } catch (Exception e11) {
            C21415i.m68740b().m68743e(e11);
            return new MediaResult.Failed(MediaSource.FILE_EXPLORER);
        }
    }
}
