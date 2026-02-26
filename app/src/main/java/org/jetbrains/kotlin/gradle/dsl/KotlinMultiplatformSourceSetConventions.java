package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.NamedDomainObjectContainer;
import org.gradle.api.NamedDomainObjectProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl;
import org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler;
import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSet;
import org.jetbrains.kotlin.gradle.plugin.LanguageSettingsBuilder;
import org.jetbrains.kotlin.konan.target.KonanTargetKt;

@Metadata(m57990d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0003\b\u009a\u0001\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u009f\u0001\u001a\u00030 \u0001*\b\u0012\u0004\u0012\u00020\u00040\u00032\u001c\u0010¡\u0001\u001a\u0017\u0012\u0005\u0012\u00030£\u0001\u0012\u0005\u0012\u00030 \u00010¢\u0001¢\u0006\u0003\b¤\u0001H\u0016J2\u0010¥\u0001\u001a\u00030 \u0001*\b\u0012\u0004\u0012\u00020\u00040\u00032\u001b\u0010¦\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0005\u0012\u00030 \u00010¢\u0001¢\u0006\u0003\b¤\u0001H\u0096\u0002J2\u0010§\u0001\u001a\u00030 \u0001*\b\u0012\u0004\u0012\u00020\u00040\u00032\u001c\u0010¦\u0001\u001a\u0017\u0012\u0005\u0012\u00030¨\u0001\u0012\u0005\u0012\u00030 \u00010¢\u0001¢\u0006\u0003\b¤\u0001H\u0016R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\"\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\"\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\"\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R\"\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R\"\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R\"\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0007R\"\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0007R\"\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0007R\"\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0007R\"\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0007R\"\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0007R\"\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0007R\"\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0007R\"\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0007R\"\u00106\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0007R\"\u00108\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0007R\"\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u0007R\"\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0007R\"\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0007R*\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00058&X§\u0004¢\u0006\f\u0012\u0004\bA\u0010B\u001a\u0004\bC\u0010\u0007R*\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00058&X§\u0004¢\u0006\f\u0012\u0004\bE\u0010B\u001a\u0004\bF\u0010\u0007R\"\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0007R\"\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u0007R\"\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0007R\"\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u0007R\"\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0007R\"\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u0007R\"\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\u0007R\"\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010\u0007R\"\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010\u0007R\"\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010\u0007R\"\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010\u0007R\"\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010\u0007R\"\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b`\u0010\u0007R\"\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010\u0007R\"\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u0007R\"\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bf\u0010\u0007R\"\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010\u0007R\"\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bj\u0010\u0007R\"\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u0007R\"\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bn\u0010\u0007R\"\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bp\u0010\u0007R\"\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\br\u0010\u0007R\"\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\u0007R\"\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u0007R\"\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bx\u0010\u0007R\"\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\bz\u0010\u0007R*\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00058&X§\u0004¢\u0006\f\u0012\u0004\b|\u0010B\u001a\u0004\b}\u0010\u0007R+\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00058&X§\u0004¢\u0006\r\u0012\u0004\b\u007f\u0010B\u001a\u0005\b\u0080\u0001\u0010\u0007R-\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00058&X§\u0004¢\u0006\u000e\u0012\u0005\b\u0082\u0001\u0010B\u001a\u0005\b\u0083\u0001\u0010\u0007R-\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00058&X§\u0004¢\u0006\u000e\u0012\u0005\b\u0085\u0001\u0010B\u001a\u0005\b\u0086\u0001\u0010\u0007R$\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u0007R$\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0007R$\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u0007R$\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010\u0007R$\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010\u0007R$\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010\u0007R$\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u0007R$\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010\u0007R$\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010\u0007R$\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\u0007R$\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010\u0007R$\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0005X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010\u0007¨\u0006©\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinMultiplatformSourceSetConventions;", "", "androidInstrumentedTest", "Lorg/gradle/api/NamedDomainObjectProvider;", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinSourceSet;", "Lorg/gradle/api/NamedDomainObjectContainer;", "getAndroidInstrumentedTest", "(Lorg/gradle/api/NamedDomainObjectContainer;)Lorg/gradle/api/NamedDomainObjectProvider;", "androidMain", "getAndroidMain", "androidNativeArm32Main", "getAndroidNativeArm32Main", "androidNativeArm32Test", "getAndroidNativeArm32Test", "androidNativeArm64Main", "getAndroidNativeArm64Main", "androidNativeArm64Test", "getAndroidNativeArm64Test", "androidNativeMain", "getAndroidNativeMain", "androidNativeTest", "getAndroidNativeTest", "androidNativeX64Main", "getAndroidNativeX64Main", "androidNativeX64Test", "getAndroidNativeX64Test", "androidNativeX86Main", "getAndroidNativeX86Main", "androidNativeX86Test", "getAndroidNativeX86Test", "androidUnitTest", "getAndroidUnitTest", "appleMain", "getAppleMain", "appleTest", "getAppleTest", "commonMain", "getCommonMain", "commonTest", "getCommonTest", "iosArm64Main", "getIosArm64Main", "iosArm64Test", "getIosArm64Test", "iosMain", "getIosMain", "iosSimulatorArm64Main", "getIosSimulatorArm64Main", "iosSimulatorArm64Test", "getIosSimulatorArm64Test", "iosTest", "getIosTest", "iosX64Main", "getIosX64Main", "iosX64Test", "getIosX64Test", "jsMain", "getJsMain", "jsTest", "getJsTest", "jvmMain", "getJvmMain", "jvmTest", "getJvmTest", "linuxArm32HfpMain", "getLinuxArm32HfpMain$annotations", "(Lorg/gradle/api/NamedDomainObjectContainer;)V", "getLinuxArm32HfpMain", "linuxArm32HfpTest", "getLinuxArm32HfpTest$annotations", "getLinuxArm32HfpTest", "linuxArm64Main", "getLinuxArm64Main", "linuxArm64Test", "getLinuxArm64Test", "linuxMain", "getLinuxMain", "linuxTest", "getLinuxTest", "linuxX64Main", "getLinuxX64Main", "linuxX64Test", "getLinuxX64Test", "macosArm64Main", "getMacosArm64Main", "macosArm64Test", "getMacosArm64Test", "macosMain", "getMacosMain", "macosTest", "getMacosTest", "macosX64Main", "getMacosX64Main", "macosX64Test", "getMacosX64Test", "mingwMain", "getMingwMain", "mingwTest", "getMingwTest", "mingwX64Main", "getMingwX64Main", "mingwX64Test", "getMingwX64Test", "nativeMain", "getNativeMain", "nativeTest", "getNativeTest", "tvosArm64Main", "getTvosArm64Main", "tvosArm64Test", "getTvosArm64Test", "tvosMain", "getTvosMain", "tvosSimulatorArm64Main", "getTvosSimulatorArm64Main", "tvosSimulatorArm64Test", "getTvosSimulatorArm64Test", "tvosTest", "getTvosTest", "tvosX64Main", "getTvosX64Main", "tvosX64Test", "getTvosX64Test", "wasmJsMain", "getWasmJsMain$annotations", "getWasmJsMain", "wasmJsTest", "getWasmJsTest$annotations", "getWasmJsTest", "wasmWasiMain", "getWasmWasiMain$annotations", "getWasmWasiMain", "wasmWasiTest", "getWasmWasiTest$annotations", "getWasmWasiTest", "watchosArm32Main", "getWatchosArm32Main", "watchosArm32Test", "getWatchosArm32Test", "watchosArm64Main", "getWatchosArm64Main", "watchosArm64Test", "getWatchosArm64Test", "watchosDeviceArm64Main", "getWatchosDeviceArm64Main", "watchosDeviceArm64Test", "getWatchosDeviceArm64Test", "watchosMain", "getWatchosMain", "watchosSimulatorArm64Main", "getWatchosSimulatorArm64Main", "watchosSimulatorArm64Test", "getWatchosSimulatorArm64Test", "watchosTest", "getWatchosTest", "watchosX64Main", "getWatchosX64Main", "watchosX64Test", "getWatchosX64Test", "dependencies", "", "handler", "Lkotlin/Function1;", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinDependencyHandler;", "Lkotlin/ExtensionFunctionType;", "invoke", "configure", "languageSettings", "Lorg/jetbrains/kotlin/gradle/plugin/LanguageSettingsBuilder;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinMultiplatformSourceSetConventions {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        public static void dependencies(@NotNull KotlinMultiplatformSourceSetConventions kotlinMultiplatformSourceSetConventions, @NotNull NamedDomainObjectProvider<KotlinSourceSet> receiver, @NotNull Function1<? super KotlinDependencyHandler, Unit> handler) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(handler, "handler");
            ((KotlinSourceSet) receiver.get()).dependencies(handler);
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = KonanTargetKt.DEPRECATED_TARGET_MESSAGE)
        public static /* synthetic */ void getLinuxArm32HfpMain$annotations(NamedDomainObjectContainer namedDomainObjectContainer) {
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = KonanTargetKt.DEPRECATED_TARGET_MESSAGE)
        public static /* synthetic */ void getLinuxArm32HfpTest$annotations(NamedDomainObjectContainer namedDomainObjectContainer) {
        }

        @ExperimentalWasmDsl
        public static /* synthetic */ void getWasmJsMain$annotations(NamedDomainObjectContainer namedDomainObjectContainer) {
        }

        @ExperimentalWasmDsl
        public static /* synthetic */ void getWasmJsTest$annotations(NamedDomainObjectContainer namedDomainObjectContainer) {
        }

        @ExperimentalWasmDsl
        public static /* synthetic */ void getWasmWasiMain$annotations(NamedDomainObjectContainer namedDomainObjectContainer) {
        }

        @ExperimentalWasmDsl
        public static /* synthetic */ void getWasmWasiTest$annotations(NamedDomainObjectContainer namedDomainObjectContainer) {
        }

        public static void invoke(@NotNull KotlinMultiplatformSourceSetConventions kotlinMultiplatformSourceSetConventions, @NotNull NamedDomainObjectProvider<KotlinSourceSet> receiver, @NotNull Function1<? super KotlinSourceSet, Unit> configure) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(configure, "configure");
            configure.invoke(receiver.get());
        }

        public static void languageSettings(@NotNull KotlinMultiplatformSourceSetConventions kotlinMultiplatformSourceSetConventions, @NotNull NamedDomainObjectProvider<KotlinSourceSet> receiver, @NotNull final Function1<? super LanguageSettingsBuilder, Unit> configure) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(configure, "configure");
            kotlinMultiplatformSourceSetConventions.invoke(receiver, new Function1<KotlinSourceSet, Unit>() { // from class: org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformSourceSetConventions.languageSettings.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(KotlinSourceSet kotlinSourceSet) {
                    invoke2(kotlinSourceSet);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(KotlinSourceSet invoke) {
                    Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
                    invoke.languageSettings(configure);
                }
            });
        }
    }

    void dependencies(@NotNull NamedDomainObjectProvider<KotlinSourceSet> namedDomainObjectProvider, @NotNull Function1<? super KotlinDependencyHandler, Unit> function1);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidInstrumentedTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidNativeArm32Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidNativeArm32Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidNativeArm64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidNativeArm64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidNativeMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidNativeTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidNativeX64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidNativeX64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidNativeX86Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidNativeX86Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAndroidUnitTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAppleMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getAppleTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getCommonMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getCommonTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getIosArm64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getIosArm64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getIosMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getIosSimulatorArm64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getIosSimulatorArm64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getIosTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getIosX64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getIosX64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getJsMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getJsTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getJvmMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getJvmTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getLinuxArm32HfpMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getLinuxArm32HfpTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getLinuxArm64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getLinuxArm64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getLinuxMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getLinuxTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getLinuxX64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getLinuxX64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getMacosArm64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getMacosArm64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getMacosMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getMacosTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getMacosX64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getMacosX64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getMingwMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getMingwTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getMingwX64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getMingwX64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getNativeMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getNativeTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getTvosArm64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getTvosArm64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getTvosMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getTvosSimulatorArm64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getTvosSimulatorArm64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getTvosTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getTvosX64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getTvosX64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWasmJsMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWasmJsTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWasmWasiMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWasmWasiTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosArm32Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosArm32Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosArm64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosArm64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosDeviceArm64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosDeviceArm64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosMain(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosSimulatorArm64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosSimulatorArm64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosTest(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosX64Main(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    @NotNull
    NamedDomainObjectProvider<KotlinSourceSet> getWatchosX64Test(@NotNull NamedDomainObjectContainer<KotlinSourceSet> namedDomainObjectContainer);

    void invoke(@NotNull NamedDomainObjectProvider<KotlinSourceSet> namedDomainObjectProvider, @NotNull Function1<? super KotlinSourceSet, Unit> function1);

    void languageSettings(@NotNull NamedDomainObjectProvider<KotlinSourceSet> namedDomainObjectProvider, @NotNull Function1<? super LanguageSettingsBuilder, Unit> function1);
}
