package ru.aliexpress.buyer.core.app;

import android.app.Application;
import android.app.Instrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import sd0.C21518h;
import sd0.InstrumentationC21513c;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m57991d2 = {"Lru/aliexpress/buyer/core/app/CoreApplication;", "Landroid/app/Application;", "<init>", "()V", "", "onCreate", "activity_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nCoreApplication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreApplication.kt\nru/aliexpress/buyer/core/app/CoreApplication\n+ 2 InstrumentationHooker.kt\nru/aliexpress/buyer/core/instrumentation/InstrumentationHooker\n*L\n1#1,19:1\n47#2,4:20\n*S KotlinDebug\n*F\n+ 1 CoreApplication.kt\nru/aliexpress/buyer/core/app/CoreApplication\n*L\n11#1:20,4\n*E\n"})
/* loaded from: classes3.dex */
public class CoreApplication extends Application {
    @Override // android.app.Application
    public void onCreate() throws IllegalAccessException, IllegalArgumentException {
        C21518h c21518h = C21518h.f63774a;
        Instrumentation instrumentationM69051j = c21518h.m69051j();
        if (instrumentationM69051j != null) {
            c21518h.m69053m(new InstrumentationC21513c(instrumentationM69051j));
        }
        super.onCreate();
    }
}
