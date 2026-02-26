package p646uf;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import com.aliexpress.aer.core.localization.AerResourcesWrapper;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uf.b */
/* loaded from: classes.dex */
public final class C22216b extends ContextWrapper {

    /* renamed from: a */
    public final Lazy f65914a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22216b(final Context base) {
        super(base);
        Intrinsics.checkNotNullParameter(base, "base");
        this.f65914a = LazyKt.lazy(new Function0() { // from class: uf.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22216b.m70858b(base, this);
            }
        });
    }

    /* renamed from: b */
    public static final AerResourcesWrapper m70858b(Context context, C22216b c22216b) {
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        Resources resourcesM70859c = c22216b.m70859c(context, new Locale("ru"));
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        return new AerResourcesWrapper(resources, resourcesM70859c, c22216b.m70859c(context, ENGLISH));
    }

    /* renamed from: c */
    public final Resources m70859c(Context context, Locale locale) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        if (Build.VERSION.SDK_INT >= 24) {
            configuration.setLocale(locale);
        } else {
            configuration.locale = locale;
        }
        Resources resources = super.createConfigurationContext(configuration).getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context createConfigurationContext(Configuration overrideConfiguration) {
        Intrinsics.checkNotNullParameter(overrideConfiguration, "overrideConfiguration");
        Context contextCreateConfigurationContext = super.createConfigurationContext(overrideConfiguration);
        Intrinsics.checkNotNullExpressionValue(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return new C22216b(contextCreateConfigurationContext);
    }

    /* renamed from: d */
    public final AerResourcesWrapper m70860d() {
        return (AerResourcesWrapper) this.f65914a.getValue();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m70860d();
    }
}
