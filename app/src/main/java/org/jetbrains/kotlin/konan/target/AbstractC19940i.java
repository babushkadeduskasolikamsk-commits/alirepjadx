package org.jetbrains.kotlin.konan.target;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: org.jetbrains.kotlin.konan.target.i */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19940i {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: a */
    public static String m64181a(Xcode xcode, String platformName) {
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        String lowerCase = platformName.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -2093168064:
                if (lowerCase.equals("appletvos")) {
                    return xcode.getAppletvosSdk();
                }
                break;
            case -1081748635:
                if (lowerCase.equals("macosx")) {
                    return xcode.getMacosxSdk();
                }
                break;
            case -865216769:
                if (lowerCase.equals("iphonesimulator")) {
                    return xcode.getIphonesimulatorSdk();
                }
                break;
            case -586471384:
                if (lowerCase.equals("appletvsimulator")) {
                    return xcode.getAppletvsimulatorSdk();
                }
                break;
            case 913012757:
                if (lowerCase.equals("watchsimulator")) {
                    return xcode.getWatchsimulatorSdk();
                }
                break;
            case 1125964531:
                if (lowerCase.equals("watchos")) {
                    return xcode.getWatchosSdk();
                }
                break;
            case 2010976073:
                if (lowerCase.equals("iphoneos")) {
                    return xcode.getIphoneosSdk();
                }
                break;
        }
        throw new IllegalStateException(("Unknown Apple platform: " + platformName).toString());
    }
}
