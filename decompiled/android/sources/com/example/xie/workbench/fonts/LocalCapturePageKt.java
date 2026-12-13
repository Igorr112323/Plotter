package com.example.xie.workbench.fonts;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.viewinterop.AndroidView_androidKt;
import androidx.compose.p000ui.window.AndroidDialog_androidKt;
import androidx.compose.p000ui.window.DialogProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiLanguage;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.Videoio;

/* compiled from: LocalCapturePage.kt */
@Metadata(m443d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0000¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\tX\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u008a\u008e\u0002"}, m444d2 = {"LocalCapturePage", "", ImagesContract.URL, "", "onClose", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "capturePageRetryUrl", "attempt", "", "capturePageLanguageUrl", "language", "Lcom/example/xie/workbench/localization/UiLanguage;", "capturePageLanguageScript", "app", "currentLanguage", NotificationCompat.CATEGORY_PROGRESS, "error", "browser", "Landroid/webkit/WebView;"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LocalCapturePageKt {
    static final Unit LocalCapturePage$lambda$33(String str, Function0 function0, int i, Composer composer, int i2) {
        LocalCapturePage(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void LocalCapturePage(String url, final Function0<Unit> onClose, Composer composer, final int i) {
        int i2;
        final String str;
        Composer composer2;
        final Function0<Unit> function0;
        MutableState mutableState;
        String str2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer startRestartGroup = composer.startRestartGroup(737696529);
        ComposerKt.sourceInformation(startRestartGroup, "C(LocalCapturePage)N(url,onClose)27@1158L7,28@1193L30,29@1245L60,30@1325L14,31@1375L22,31@1359L38,32@1418L30,33@1466L39,34@1525L40,35@1581L29,36@1648L85,36@1615L118,39@1777L415,39@1738L454,46@2317L3475,46@2197L3595:LocalCapturePage.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(url) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onClose) ? 32 : 16;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            str = url;
            composer2 = startRestartGroup;
            function0 = onClose;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(737696529, i3, -1, "com.example.xie.workbench.fonts.LocalCapturePage (LocalCapturePage.kt:26)");
            }
            ProvidableCompositionLocal<UiLanguage> localUiLanguage = LocalizedUiKt.getLocalUiLanguage();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localUiLanguage);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            UiLanguage uiLanguage = (UiLanguage) consume;
            final State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState(uiLanguage, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 256767981, "CC(remember):LocalCapturePage.kt#9igjgp");
            int i4 = i3 & 14;
            UiLanguage uiLanguage2 = uiLanguage;
            boolean changed = (i4 == 4) | startRestartGroup.changed(uiLanguage2.ordinal());
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = capturePageLanguageUrl(url, uiLanguage);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final String str3 = (String) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String uiText = LocalizedUiKt.uiText("连接中…", startRestartGroup, 6);
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 256772103, "CC(remember):LocalCapturePage.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableIntState mutableIntStateOf;
                        mutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                        return mutableIntStateOf;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue2, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 256773487, "CC(remember):LocalCapturePage.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotIntStateKt.mutableIntStateOf(0);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableIntState mutableIntState2 = (MutableIntState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 256775032, "CC(remember):LocalCapturePage.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 256776921, "CC(remember):LocalCapturePage.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            MutableState mutableState3 = (MutableState) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 256778702, "CC(remember):LocalCapturePage.kt#9igjgp");
            boolean z = i4 == 4;
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (z || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = Uri.parse(url);
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            final Uri uri = (Uri) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            WebView LocalCapturePage$lambda$13 = LocalCapturePage$lambda$13(mutableState3);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 256780902, "CC(remember):LocalCapturePage.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(uiLanguage2.ordinal());
            LocalCapturePageKt$LocalCapturePage$1$1 rememberedValue7 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new LocalCapturePageKt$LocalCapturePage$1$1(uiLanguage, mutableState3, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(LocalCapturePage$lambda$13, uiLanguage, (Function2) rememberedValue7, startRestartGroup, 0);
            Integer valueOf = Integer.valueOf(LocalCapturePage$lambda$4(mutableIntState));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 256785360, "CC(remember):LocalCapturePage.kt#9igjgp");
            boolean changed3 = startRestartGroup.changed(uiText);
            LocalCapturePageKt$LocalCapturePage$2$1 rememberedValue8 = startRestartGroup.rememberedValue();
            if (changed3 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState3;
                str2 = uiText;
                rememberedValue8 = new LocalCapturePageKt$LocalCapturePage$2$1(mutableState, str2, mutableIntState2, mutableState2, null);
                startRestartGroup.updateRememberedValue(rememberedValue8);
            } else {
                mutableState = mutableState3;
                str2 = uiText;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(url, valueOf, str2, (Function2) rememberedValue8, startRestartGroup, i4);
            str = url;
            composer2 = startRestartGroup;
            final MutableState mutableState4 = mutableState;
            function0 = onClose;
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, false, 1, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-404554520, true, new Function2() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocalCapturePageKt.LocalCapturePage$lambda$32(State.this, uri, str3, mutableIntState, onClose, mutableState2, mutableIntState2, mutableState4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer2, ((i3 >> 3) & 14) | Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocalCapturePageKt.LocalCapturePage$lambda$33(str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int LocalCapturePage$lambda$4(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int LocalCapturePage$lambda$7(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final String LocalCapturePage$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView LocalCapturePage$lambda$13(MutableState<WebView> mutableState) {
        return mutableState.getValue();
    }

    static final Unit LocalCapturePage$lambda$32(final State state, final Uri uri, final String str, final MutableIntState mutableIntState, final Function0 function0, final MutableState mutableState, final MutableIntState mutableIntState2, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C47@2441L3345,47@2327L3459:LocalCapturePage.kt#z4vgs6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-404554520, i, -1, "com.example.xie.workbench.fonts.LocalCapturePage.<anonymous> (LocalCapturePage.kt:47)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.systemBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null))), "local_ai_capture_page"), null, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1634794557, true, new Function2() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocalCapturePageKt.LocalCapturePage$lambda$32$lambda$31(State.this, uri, str, mutableIntState, function0, mutableState, mutableIntState2, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583296, Imgproc.COLOR_YUV2BGRA_YVYU);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LocalCapturePage$lambda$32$lambda$31(final State state, final Uri uri, final String str, final MutableIntState mutableIntState, Function0 function0, final MutableState mutableState, final MutableIntState mutableIntState2, final MutableState mutableState2, Composer composer, int i) {
        Object obj;
        String str2;
        String str3;
        ComposerKt.sourceInformation(composer, "C48@2455L3321:LocalCapturePage.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1634794557, i, -1, "com.example.xie.workbench.fonts.LocalCapturePage.<anonymous>.<anonymous> (LocalCapturePage.kt:48)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -635334524, "C49@2480L531,56@3404L2292,85@5707L54,56@3304L2458:LocalCapturePage.kt#z4vgs6");
            Modifier m1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(12.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1449paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 359262035, "C50@2654L10,50@2602L74,51@2708L93,51@2697L181,52@2899L94:LocalCapturePage.kt#z4vgs6");
            LocalizedUiKt.m8673UiTextIbK3jfQ("扫码录入", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 6, 0, 196604);
            ComposerKt.sourceInformationMarkerStart(composer, -1928070458, "CC(remember):LocalCapturePage.kt#9igjgp");
            boolean changed = composer.changed(mutableIntState) | composer.changed(str);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = null;
                Function0 function02 = new Function0() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LocalCapturePageKt.m284xd7c69d27(str, mutableState, mutableIntState2, mutableIntState, mutableState2);
                    }
                };
                composer.updateRememberedValue(function02);
                rememberedValue = function02;
            } else {
                obj = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, obj), "reload_local_ai_capture"), false, null, null, null, null, null, null, ComposableSingletons$LocalCapturePageKt.INSTANCE.m8657getLambda$2085381748$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            Composer composer2 = composer;
            ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, obj), "close_local_ai_capture"), false, null, null, null, null, null, null, ComposableSingletons$LocalCapturePageKt.INSTANCE.m8656getLambda$175564043$app(), composer2, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (LocalCapturePage$lambda$7(mutableIntState2) >= 100 || LocalCapturePage$lambda$10(mutableState) != null) {
                str2 = "CC(remember):LocalCapturePage.kt#9igjgp";
                composer2.startReplaceGroup(-637897419);
            } else {
                composer2.startReplaceGroup(1226446591);
                ComposerKt.sourceInformation(composer2, "54@3090L15,54@3057L82");
                str2 = "CC(remember):LocalCapturePage.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer2, 1226447580, str2);
                Object rememberedValue2 = composer2.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(LocalCapturePageKt.m285x748a9f00(MutableIntState.this));
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ProgressIndicatorKt.m3004LinearProgressIndicatorGJbTh5U((Function0) rememberedValue2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), 0L, 0L, 0, 0.0f, null, composer, 54, 124);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            String LocalCapturePage$lambda$10 = LocalCapturePage$lambda$10(mutableState);
            if (LocalCapturePage$lambda$10 == null) {
                composer2.startReplaceGroup(-634754888);
                composer2.endReplaceGroup();
                str3 = str2;
            } else {
                composer2.startReplaceGroup(-634754887);
                ComposerKt.sourceInformation(composer2, "*55@3265L10,55@3167L119");
                str3 = str2;
                LocalizedUiKt.m8673UiTextIbK3jfQ(LocalCapturePage$lambda$10, TestTagKt.testTag(PaddingKt.m1447padding3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(12.0f)), "local_ai_capture_error"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Modifier testTag = TestTagKt.testTag(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), "local_ai_capture_webview");
            String str4 = str3;
            ComposerKt.sourceInformationMarkerStart(composer2, 1226459905, str4);
            boolean changed2 = composer2.changed(state) | composer2.changedInstance(uri) | composer2.changed(str);
            Object rememberedValue3 = composer2.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LocalCapturePageKt.m286x5d021cca(str, mutableIntState2, state, uri, mutableState, mutableState2, (Context) obj2);
                    }
                };
                composer2.updateRememberedValue(function1);
                rememberedValue3 = function1;
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerStart(composer2, 1226531363, str4);
            Object rememberedValue4 = composer2.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LocalCapturePageKt.m287x86cb824e(MutableState.this, (WebView) obj2);
                    }
                };
                composer2.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            AndroidView_androidKt.AndroidView(function12, testTag, null, (Function1) rememberedValue4, null, composer2, 3072, 20);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: LocalCapturePage$lambda$32$lambda$31$lambda$30$lambda$20$lambda$19$lambda$18 */
    static final Unit m284xd7c69d27(String str, MutableState mutableState, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableState mutableState2) {
        mutableState.setValue(null);
        mutableIntState.setIntValue(0);
        mutableIntState2.setIntValue(LocalCapturePage$lambda$4(mutableIntState2) + 1);
        WebView LocalCapturePage$lambda$13 = LocalCapturePage$lambda$13(mutableState2);
        if (LocalCapturePage$lambda$13 != null) {
            LocalCapturePage$lambda$13.loadUrl(capturePageRetryUrl(str, LocalCapturePage$lambda$4(mutableIntState2)));
        }
        return Unit.INSTANCE;
    }

    /* renamed from: LocalCapturePage$lambda$32$lambda$31$lambda$30$lambda$22$lambda$21 */
    static final float m285x748a9f00(MutableIntState mutableIntState) {
        return LocalCapturePage$lambda$7(mutableIntState) / 100.0f;
    }

    /* renamed from: LocalCapturePage$lambda$32$lambda$31$lambda$30$lambda$27$lambda$26 */
    static final WebView m286x5d021cca(String str, final MutableIntState mutableIntState, final State state, final Uri uri, final MutableState mutableState, MutableState mutableState2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InputStream open = context.getAssets().open("capture-page-compat.js");
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            final String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            WebView webView = new WebView(context);
            webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setUseWideViewPort(true);
            webView.getSettings().setLoadWithOverviewMode(true);
            webView.getSettings().setAllowFileAccess(false);
            webView.getSettings().setAllowContentAccess(false);
            webView.getSettings().setMixedContentMode(1);
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, false);
            webView.setWebChromeClient(new WebChromeClient() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$LocalCapturePage$3$1$1$4$1$1$1
                @Override // android.webkit.WebChromeClient
                public void onProgressChanged(WebView view, int value) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    MutableIntState.this.setIntValue(value);
                }
            });
            webView.setWebViewClient(new WebViewClient() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$LocalCapturePage$3$1$1$4$1$1$2
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String loadedUrl) {
                    UiLanguage LocalCapturePage$lambda$0;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(loadedUrl, "loadedUrl");
                    super.onPageFinished(view, loadedUrl);
                    view.evaluateJavascript(readText, null);
                    LocalCapturePage$lambda$0 = LocalCapturePageKt.LocalCapturePage$lambda$0(state);
                    view.evaluateJavascript(LocalCapturePageKt.capturePageLanguageScript(LocalCapturePage$lambda$0), null);
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(request, "request");
                    Uri url = request.getUrl();
                    return (Intrinsics.areEqual(url.getScheme(), uri.getScheme()) && Intrinsics.areEqual(url.getHost(), uri.getHost()) && url.getPort() == uri.getPort()) ? false : true;
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError failure) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(failure, "failure");
                    if (request.isForMainFrame()) {
                        mutableState.setValue("录入页连接失败，请重试");
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse response) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (request.isForMainFrame()) {
                        mutableState.setValue("录入页连接失败，请重试");
                    }
                }
            });
            mutableState2.setValue(webView);
            webView.loadUrl(str);
            return webView;
        } finally {
        }
    }

    /* renamed from: LocalCapturePage$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28 */
    static final Unit m287x86cb824e(MutableState mutableState, WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        mutableState.setValue(null);
        view.stopLoading();
        view.destroy();
        return Unit.INSTANCE;
    }

    public static final String capturePageRetryUrl(String url, int i) {
        Intrinsics.checkNotNullParameter(url, "url");
        String uri = Uri.parse(url).buildUpon().appendQueryParameter("_appRetry", String.valueOf(i)).build().toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        return uri;
    }

    public static final String capturePageLanguageUrl(String url, UiLanguage language) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(language, "language");
        Uri parse = Uri.parse(url);
        String encodedQuery = parse.getEncodedQuery();
        if (encodedQuery == null) {
            encodedQuery = "";
        }
        List split$default = StringsKt.split$default((CharSequence) encodedQuery, new char[]{Typography.amp}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            String str = (String) obj;
            if (str.length() > 0 && !Intrinsics.areEqual(Uri.decode(StringsKt.substringBefore$default(str, '=', (String) null, 2, (Object) null)), "uiLanguage")) {
                arrayList.add(obj);
            }
        }
        String uri = parse.buildUpon().encodedQuery(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection<? extends String>) arrayList, "uiLanguage=" + Uri.encode(language.getCode())), "&", null, null, 0, null, null, 62, null)).build().toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        return uri;
    }

    public static final String capturePageLanguageScript(UiLanguage language) {
        Intrinsics.checkNotNullParameter(language, "language");
        return "window.dispatchEvent(new StorageEvent('storage',{key:'btwriter.web-writer.language.v1',newValue:'" + language.name() + "'}));";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UiLanguage LocalCapturePage$lambda$0(State<? extends UiLanguage> state) {
        return state.getValue();
    }
}
