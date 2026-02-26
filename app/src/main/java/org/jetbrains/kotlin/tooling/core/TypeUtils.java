package org.jetbrains.kotlin.tooling.core;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¨\u0006\u0004"}, m57991d2 = {"renderReifiedTypeSignatureString", "", "type", "Lkotlin/reflect/KType;", "kotlin-tooling-core"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@JvmName(name = "TypeUtils")
@SourceDebugExtension({"SMAP\ntypeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeUtils.kt\norg/jetbrains/kotlin/tooling/core/TypeUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n1878#2,3:57\n*S KotlinDebug\n*F\n+ 1 typeUtils.kt\norg/jetbrains/kotlin/tooling/core/TypeUtils\n*L\n33#1:57,3\n*E\n"})
/* loaded from: classes6.dex */
public final class TypeUtils {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.f53227IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @PublishedApi
    @UnsafeApi(message = "Use 'ReifiedTypeSignature' instead")
    @NotNull
    public static final String renderReifiedTypeSignatureString(@NotNull KType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        KClassifier classifier = type.getClassifier();
        if (classifier == null) {
            throw new IllegalArgumentException("Expected denotable type, found " + type);
        }
        KClass kClass = classifier instanceof KClass ? (KClass) classifier : null;
        if (kClass == null) {
            throw new IllegalArgumentException("Expected class type, found " + type);
        }
        String qualifiedName = kClass.getQualifiedName();
        if (qualifiedName == null) {
            throw new IllegalArgumentException("Expected non-anonymous, non-local type, found " + type);
        }
        if (type.getArguments().isEmpty() && !type.isMarkedNullable()) {
            return qualifiedName;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(qualifiedName);
        if (!type.getArguments().isEmpty()) {
            sb2.append("<");
            int i11 = 0;
            for (Object obj : type.getArguments()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                KTypeProjection kTypeProjection = (KTypeProjection) obj;
                if (kTypeProjection.getType() == null || kTypeProjection.getVariance() == null) {
                    sb2.append("*");
                } else {
                    KVariance variance = kTypeProjection.getVariance();
                    int i13 = variance == null ? -1 : WhenMappings.$EnumSwitchMapping$0[variance.ordinal()];
                    if (i13 == 1) {
                        sb2.append("in ");
                    } else if (i13 == 2) {
                        sb2.append("out ");
                    }
                    KType type2 = kTypeProjection.getType();
                    if (type2 != null) {
                        sb2.append(renderReifiedTypeSignatureString(type2));
                        if (i11 != CollectionsKt.getLastIndex(type.getArguments())) {
                            sb2.append(AVFSCacheConstants.COMMA_SEP);
                        }
                    }
                }
                i11 = i12;
            }
            sb2.append(">");
        }
        if (type.isMarkedNullable()) {
            sb2.append(WVUtils.URL_DATA_CHAR);
        }
        return sb2.toString();
    }
}
