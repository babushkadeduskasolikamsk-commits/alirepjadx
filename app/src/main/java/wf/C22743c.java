package wf;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.view.result.C0469f;
import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p350k0.C17621d;
import s30.C21415i;

/* renamed from: wf.c */
/* loaded from: classes4.dex */
public final class C22743c extends AbstractC22741a {

    /* renamed from: c */
    public final C17621d f67595c;

    public C22743c(int i11) {
        this.f67595c = new C17621d(i11);
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, C0469f input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return this.f67595c.mo1228a(context, input);
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public MediaResult mo1229c(int i11, Intent intent) {
        List<Uri> listMo1229c = this.f67595c.mo1229c(i11, intent);
        ArrayList arrayList = new ArrayList();
        for (Uri uri : listMo1229c) {
            try {
                File fileMo74065d = m72370e().mo74065d(uri, false);
                String strMo74066e = m72370e().mo74066e(uri);
                Intrinsics.checkNotNull(strMo74066e);
                arrayList.add(new MediaFile(fileMo74065d, strMo74066e));
            } catch (Exception e11) {
                C21415i.m68740b().m68743e(e11);
            }
        }
        return !arrayList.isEmpty() ? new MediaResult.Success(arrayList, MediaSource.GALLERY) : new MediaResult.Failed(MediaSource.GALLERY);
    }
}
