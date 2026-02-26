package com.aliexpress.module.suggestion.aer;

import android.content.Context;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import androidx.view.C2141c0;
import androidx.view.LiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;

/* loaded from: classes4.dex */
public final class FeedbackViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final InterfaceC8095a f24898d;

    /* renamed from: e */
    public C2141c0 f24899e;

    /* renamed from: f */
    public C2141c0 f24900f;

    public FeedbackViewModel(InterfaceC8095a repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.f24898d = repository;
        this.f24899e = new C2141c0();
        this.f24900f = new C2141c0();
    }

    /* renamed from: U */
    public final void m30381U(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new FeedbackViewModel$addAttachment$1(this, filePath, null), 3, null);
    }

    /* renamed from: V */
    public final void m30382V(Context context, String str, String suggestionType, String str2, List list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(suggestionType, "suggestionType");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new FeedbackViewModel$addFeedback$1(this, context, str, suggestionType, str2, list, null), 3, null);
    }

    /* renamed from: W */
    public final LiveData m30383W() {
        return this.f24899e;
    }

    /* renamed from: X */
    public final LiveData m30384X() {
        return this.f24900f;
    }
}
