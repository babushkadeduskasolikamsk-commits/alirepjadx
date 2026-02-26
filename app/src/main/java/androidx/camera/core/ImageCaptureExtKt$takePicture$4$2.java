package androidx.camera.core;

import android.support.v4.media.AbstractC0272a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m57991d2 = {"<anonymous>", "", "it", "", "invoke"}, m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
final class ImageCaptureExtKt$takePicture$4$2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Ref.ObjectRef<Object> $delegatingCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCaptureExtKt$takePicture$4$2(Ref.ObjectRef<Object> objectRef) {
        super(1);
        this.$delegatingCallback = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        invoke2(th2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable Throwable th2) {
        Object obj = this.$delegatingCallback.element;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegatingCallback");
        } else {
            AbstractC0272a.m854a(obj);
        }
        throw null;
    }
}
