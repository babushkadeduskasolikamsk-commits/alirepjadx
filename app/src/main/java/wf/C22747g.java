package wf;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.view.result.C0469f;
import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import java.io.File;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p350k0.C17622e;
import s30.C21415i;

/* renamed from: wf.g */
/* loaded from: classes4.dex */
public final class C22747g extends AbstractC22741a {

    /* renamed from: c */
    public final C17622e f67601c = new C17622e();

    @Override // p350k0.AbstractC17618a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, C0469f input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return this.f67601c.mo1228a(context, input);
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public MediaResult mo1229c(int i11, Intent intent) {
        Uri uriMo1229c = this.f67601c.mo1229c(i11, intent);
        if (uriMo1229c == null) {
            return new MediaResult.Failed(MediaSource.GALLERY);
        }
        try {
            File fileMo74065d = m72370e().mo74065d(uriMo1229c, false);
            String strMo74066e = m72370e().mo74066e(uriMo1229c);
            Intrinsics.checkNotNull(strMo74066e);
            return new MediaResult.Success(CollectionsKt.listOf(new MediaFile(fileMo74065d, strMo74066e)), MediaSource.GALLERY);
        } catch (Exception e11) {
            C21415i.m68740b().m68743e(e11);
            return new MediaResult.Failed(MediaSource.GALLERY);
        }
    }
}
