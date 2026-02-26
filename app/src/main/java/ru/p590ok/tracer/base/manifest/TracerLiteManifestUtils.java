package ru.p590ok.tracer.base.manifest;

import hi0.InterfaceC15147b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public abstract class TracerLiteManifestUtils {

    /* renamed from: a */
    public static volatile Set f63176a;

    /* renamed from: a */
    public static final Set m68432a() {
        Set set = f63176a;
        if (set != null) {
            return set;
        }
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        Iterator it = ServiceLoader.load(InterfaceC15147b.class, InterfaceC15147b.class.getClassLoader()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "load(S::class.java, S::c…a.classLoader).iterator()");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "i.next()");
            setCreateSetBuilder.add(next);
        }
        f63176a = setCreateSetBuilder;
        return SetsKt.build(setCreateSetBuilder);
    }

    /* renamed from: b */
    public static final InterfaceC15147b m68433b(String libraryPackageName) {
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        Set setM68432a = m68432a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM68432a) {
            if (Intrinsics.areEqual(((InterfaceC15147b) obj).mo52841c(), libraryPackageName)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            throw new IllegalStateException(("More then one manifest found for " + libraryPackageName + ": " + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1<InterfaceC15147b, CharSequence>() { // from class: ru.ok.tracer.base.manifest.TracerLiteManifestUtils$requireTracerLiteManifest$1$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull InterfaceC15147b it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    String name = it.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "it.javaClass.name");
                    return name;
                }
            }, 31, null)).toString());
        }
        if (arrayList.size() == 1) {
            return (InterfaceC15147b) arrayList.get(0);
        }
        try {
            String str = libraryPackageName + ".TracerLibraryManifest";
            Object objNewInstance = Class.forName(str).newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type ru.ok.tracer.manifest.TracerLiteManifest");
            InterfaceC15147b interfaceC15147b = (InterfaceC15147b) objNewInstance;
            if (Intrinsics.areEqual(interfaceC15147b.mo52841c(), libraryPackageName)) {
                return interfaceC15147b;
            }
            throw new IllegalStateException(("Unexpected " + str + ".namespace()").toString());
        } catch (Throwable th2) {
            NoSuchElementException noSuchElementException = new NoSuchElementException("No manifest found for " + libraryPackageName);
            noSuchElementException.initCause(th2);
            throw noSuchElementException;
        }
    }
}
