package p350k0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.provider.MediaStore;
import androidx.view.result.C0469f;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;
import p350k0.C17622e;

/* renamed from: k0.d */
/* loaded from: classes3.dex */
public class C17621d extends AbstractC17618a {

    /* renamed from: b */
    public static final a f50812b = new a(null);

    /* renamed from: a */
    public final int f50813a;

    /* renamed from: k0.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m57488a() {
            if (C17622e.f50814a.m57497f()) {
                return MediaStore.getPickImagesMaxLimit();
            }
            return Integer.MAX_VALUE;
        }

        public a() {
        }
    }

    public /* synthetic */ C17621d(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? f50812b.m57488a() : i11);
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, C0469f input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        C17622e.a aVar = C17622e.f50814a;
        if (aVar.m57497f()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(aVar.m57494c(input.m1257a()));
            if (this.f50813a > MediaStore.getPickImagesMaxLimit()) {
                throw new IllegalArgumentException("Max items must be less or equals MediaStore.getPickImagesMaxLimit()");
            }
            intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", this.f50813a);
            return intent;
        }
        if (aVar.m57496e(context)) {
            ResolveInfo resolveInfoM57493b = aVar.m57493b(context);
            if (resolveInfoM57493b == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo = resolveInfoM57493b.activityInfo;
            Intent intent2 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
            intent2.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
            intent2.setType(aVar.m57494c(input.m1257a()));
            intent2.putExtra("com.google.android.gms.provider.extra.PICK_IMAGES_MAX", this.f50813a);
            return intent2;
        }
        if (!aVar.m57495d(context)) {
            Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent3.setType(aVar.m57494c(input.m1257a()));
            intent3.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            if (intent3.getType() == null) {
                intent3.setType("*/*");
                intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent3;
        }
        ResolveInfo resolveInfoM57492a = aVar.m57492a(context);
        if (resolveInfoM57492a == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ActivityInfo activityInfo2 = resolveInfoM57492a.activityInfo;
        Intent intent4 = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
        intent4.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
        intent4.putExtra("com.google.android.gms.provider.extra.PICK_IMAGES_MAX", this.f50813a);
        return intent4;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AbstractC17618a.a mo57479b(Context context, C0469f input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return null;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final List mo1229c(int i11, Intent intent) {
        List listM57481a;
        if (i11 != -1) {
            intent = null;
        }
        return (intent == null || (listM57481a = AbstractC17619b.f50811a.m57481a(intent)) == null) ? CollectionsKt.emptyList() : listM57481a;
    }

    public C17621d(int i11) {
        this.f50813a = i11;
        if (i11 <= 1) {
            throw new IllegalArgumentException("Max items must be higher than 1");
        }
    }
}
