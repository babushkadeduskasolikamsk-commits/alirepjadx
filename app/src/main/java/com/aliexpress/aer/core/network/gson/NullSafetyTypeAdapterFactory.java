package com.aliexpress.aer.core.network.gson;

import com.google.gson.Gson;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\"\n\b\u0000\u0010\u0005*\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/gson/NullSafetyTypeAdapterFactory;", "Lcom/google/gson/p;", "<init>", "()V", "", "T", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/reflect/TypeToken;", "type", "Lcom/google/gson/TypeAdapter;", "c", "(Lcom/google/gson/Gson;Lcom/google/gson/reflect/TypeToken;)Lcom/google/gson/TypeAdapter;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNullSafetyTypeAdapterFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NullSafetyTypeAdapterFactory.kt\ncom/aliexpress/aer/core/network/gson/NullSafetyTypeAdapterFactory\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,45:1\n19652#2,2:46\n*S KotlinDebug\n*F\n+ 1 NullSafetyTypeAdapterFactory.kt\ncom/aliexpress/aer/core/network/gson/NullSafetyTypeAdapterFactory\n*L\n18#1:46,2\n*E\n"})
/* loaded from: classes.dex */
public final class NullSafetyTypeAdapterFactory implements InterfaceC12450p {

    /* renamed from: a */
    public static final NullSafetyTypeAdapterFactory f18037a = new NullSafetyTypeAdapterFactory();

    private NullSafetyTypeAdapterFactory() {
    }

    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(Gson gson, final TypeToken type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        final TypeAdapter typeAdapterM44589r = gson.m44589r(this, type);
        Annotation[] declaredAnnotations = type.m44863d().getDeclaredAnnotations();
        Intrinsics.checkNotNullExpressionValue(declaredAnnotations, "getDeclaredAnnotations(...)");
        for (Annotation annotation : declaredAnnotations) {
            if (Intrinsics.areEqual(JvmClassMappingKt.getAnnotationClass(annotation).getQualifiedName(), "kotlin.Metadata")) {
                return new TypeAdapter() { // from class: com.aliexpress.aer.core.network.gson.NullSafetyTypeAdapterFactory$create$2
                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: c */
                    public Object mo21166c(JsonReader input) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        Object objMo21166c = typeAdapterM44589r.mo21166c(input);
                        if (objMo21166c == null) {
                            return objMo21166c;
                        }
                        KClass kClassCreateKotlinClass = Reflection.createKotlinClass(type.m44863d());
                        Intrinsics.checkNotNullExpressionValue(kClassCreateKotlinClass, "createKotlinClass(...)");
                        for (KProperty1 kProperty1 : KClasses.getMemberProperties(kClassCreateKotlinClass)) {
                            if (!kProperty1.getReturnType().isMarkedNullable() && kProperty1.get(objMo21166c) == null) {
                                return null;
                            }
                        }
                        return objMo21166c;
                    }

                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: e */
                    public void mo21167e(JsonWriter out, Object value) {
                        Intrinsics.checkNotNullParameter(out, "out");
                        typeAdapterM44589r.mo21167e(out, value);
                    }
                };
            }
        }
        return null;
    }
}
