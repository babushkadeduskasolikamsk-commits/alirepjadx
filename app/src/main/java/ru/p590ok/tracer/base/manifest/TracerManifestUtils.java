package ru.p590ok.tracer.base.manifest;

import android.support.v4.media.AbstractC0272a;
import hi0.InterfaceC15148c;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public abstract class TracerManifestUtils {

    /* renamed from: a */
    public static volatile List f63177a;

    /* renamed from: a */
    public static final InterfaceC15148c m68434a(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List listM68435b = m68435b();
        if (listM68435b.size() <= 1) {
            if (listM68435b.size() != 1) {
                return null;
            }
            AbstractC0272a.m854a(listM68435b.get(0));
            throw null;
        }
        throw new IllegalStateException(("More then one manifest found: " + CollectionsKt.joinToString$default(listM68435b, null, null, null, 0, null, new Function1<InterfaceC15148c, CharSequence>() { // from class: ru.ok.tracer.base.manifest.TracerManifestUtils$findTracerManifest$1$1
            @NotNull
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final CharSequence invoke2(@NotNull InterfaceC15148c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String name = it.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "it.javaClass.name");
                return name;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(InterfaceC15148c interfaceC15148c) {
                AbstractC0272a.m854a(interfaceC15148c);
                return invoke2((InterfaceC15148c) null);
            }
        }, 31, null)).toString());
    }

    /* renamed from: b */
    public static final List m68435b() {
        List list = f63177a;
        if (list != null) {
            return list;
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        Iterator it = ServiceLoader.load(InterfaceC15148c.class, InterfaceC15148c.class.getClassLoader()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "load(S::class.java, S::c…a.classLoader).iterator()");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "i.next()");
            listCreateListBuilder.add(next);
        }
        f63177a = listCreateListBuilder;
        return CollectionsKt.build(listCreateListBuilder);
    }
}
