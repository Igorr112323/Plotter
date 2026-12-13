package com.example.xie.workbench.fonts;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.print.PrintAttributes;
import android.print.PrintManager;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.p000ui.graphics.AndroidPath_androidKt;
import androidx.compose.p000ui.graphics.Path;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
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
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.fonts.ComponentComposer;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiCatalog;
import com.example.xie.workbench.localization.UiLanguage;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.ByteStreamsKt;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.videoio.Videoio;

/* compiled from: PhotoPanels.kt */
@Metadata(m443d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0007\u001a\u001d\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\t\u001a\u001d\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\t\u001a3\u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\rH\u0001¢\u0006\u0002\u0010\u0013\u001a$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0019H\u0000\u001a\u001d\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\t\u001a'\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010\u001e\u001a\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002\u001a%\u0010#\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010&¨\u0006'²\u0006\n\u0010$\u001a\u00020%X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010*X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020%X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020%X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020.X\u008a\u0084\u0002²\u0006\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\rX\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010*X\u008a\u0084\u0002"}, m444d2 = {"PhotoImportPanel", "", OperatorName.SET_LINE_WIDTH, "Lcom/example/xie/workbench/fonts/FontWorkspace;", "enabled", "", "template", "(Lcom/example/xie/workbench/fonts/FontWorkspace;ZZLandroidx/compose/runtime/Composer;I)V", "ArticlePhotoPreview", "(Lcom/example/xie/workbench/fonts/FontWorkspace;ZLandroidx/compose/runtime/Composer;I)V", "PhotoReviewPanel", "InkPreview", "strokes", "", "Lcom/example/xie/workbench/writing/PenStroke;", "modifier", "Landroidx/compose/ui/Modifier;", "live", "Lcom/example/xie/workbench/writing/PenPoint;", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "componentUiLabel", "", "item", "Lcom/example/xie/workbench/fonts/ComponentComposer$Item;", "translate", "Lkotlin/Function1;", "ComponentPanel", "QrPreview", "content", AnnotatedPrivateKey.LABEL, "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "templateFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "PaperTemplatePanel", "page", "", "(Lcom/example/xie/workbench/fonts/FontWorkspace;IZLandroidx/compose/runtime/Composer;I)V", "app", "replaceText", "preview", "Landroid/graphics/Bitmap;", "index", "strokeIndex", "current", "Lcom/example/xie/workbench/fonts/PhotoSample;", "group", "selection"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class PhotoPanelsKt {
    static final Unit ArticlePhotoPreview$lambda$34(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        ArticlePhotoPreview(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ArticlePhotoPreview$lambda$48(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        ArticlePhotoPreview(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ComponentPanel$lambda$132(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        ComponentPanel(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit InkPreview$lambda$105(List list, Modifier modifier, List list2, int i, int i2, Composer composer, int i3) {
        InkPreview(list, modifier, list2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PaperTemplatePanel$lambda$153(FontWorkspace fontWorkspace, int i, boolean z, int i2, Composer composer, int i3) {
        PaperTemplatePanel(fontWorkspace, i, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$33(FontWorkspace fontWorkspace, boolean z, boolean z2, int i, Composer composer, int i2) {
        PhotoImportPanel(fontWorkspace, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$99(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        PhotoReviewPanel(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit QrPreview$lambda$137(String str, String str2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        QrPreview(str, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PhotoImportPanel(final FontWorkspace w, boolean z, final boolean z2, Composer composer, final int i) {
        int i2;
        final FontWorkspace fontWorkspace;
        final boolean z3;
        Composer composer2;
        MutableIntState mutableIntState;
        String str;
        String str2;
        String str3;
        ManagedActivityResultLauncher managedActivityResultLauncher;
        String str4;
        int i3;
        int i4;
        boolean z4;
        PhotoSample photoSample;
        int i5;
        boolean z5;
        Intrinsics.checkNotNullParameter(w, "w");
        Composer startRestartGroup = composer.startRestartGroup(1719810222);
        ComposerKt.sourceInformation(startRestartGroup, "C(PhotoImportPanel)N(w,enabled,template)35@1445L22,35@1429L38,36@1491L31,37@1620L139,37@1538L221:PhotoPanels.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(w) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changed(z2) ? 256 : 128;
        }
        int i6 = i2;
        if (startRestartGroup.shouldExecute((i6 & 147) != 146, i6 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1719810222, i6, -1, "com.example.xie.workbench.fonts.PhotoImportPanel (PhotoPanels.kt:34)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -824781564, "CC(remember):PhotoPanels.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableIntState mutableIntStateOf;
                        mutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                        return mutableIntStateOf;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MutableIntState mutableIntState2 = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -824780083, "CC(remember):PhotoPanels.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ActivityResultContracts.OpenMultipleDocuments openMultipleDocuments = new ActivityResultContracts.OpenMultipleDocuments();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -824775847, "CC(remember):PhotoPanels.kt#9igjgp");
            boolean changedInstance = ((i6 & 896) == 256) | startRestartGroup.changedInstance(w);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PhotoPanelsKt.PhotoImportPanel$lambda$8$lambda$7(z2, w, (List) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(openMultipleDocuments, (Function1) rememberedValue3, startRestartGroup, 0);
            if (z2) {
                mutableIntState = mutableIntState2;
                str = "CC(remember):PhotoPanels.kt#9igjgp";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer2 = startRestartGroup;
                str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                managedActivityResultLauncher = rememberLauncherForActivityResult;
                str4 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                i3 = i6;
                i4 = 200140180;
                composer2.startReplaceGroup(200140180);
            } else {
                startRestartGroup.startReplaceGroup(201940846);
                ComposerKt.sourceInformation(startRestartGroup, "43@1787L560,52@2648L30,53@2725L26,53@2687L183,54@2926L10,54@2879L82");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m4636constructorimpl = Updater.m4636constructorimpl(startRestartGroup);
                Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1828388597, "C44@1970L35,44@1878L127,45@2180L157,45@2018L319:PhotoPanels.kt#z4vgs6");
                Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "choose_article_photos");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1465042896, "CC(remember):PhotoPanels.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(rememberLauncherForActivityResult);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhotoPanelsKt.PhotoImportPanel$lambda$13$lambda$10$lambda$9(ManagedActivityResultLauncher.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                int i7 = (i6 << 6) & 7168;
                str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                ComponentsKt.SecondaryButton("选择照片", testTag, false, z, (Function0) rememberedValue4, startRestartGroup, i7 | 6, 4);
                String str5 = w.getPhotoWorking() ? "取消识别" : "识别内容";
                Modifier testTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "recognize_article");
                if (w.getPhotoWorking() || (z && !w.getArticlePhotos$app().isEmpty())) {
                    i5 = i7;
                    z5 = true;
                } else {
                    i5 = i7;
                    z5 = false;
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1465049738, "CC(remember):PhotoPanels.kt#9igjgp");
                boolean changedInstance3 = startRestartGroup.changedInstance(w);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (changedInstance3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhotoPanelsKt.PhotoImportPanel$lambda$13$lambda$12$lambda$11(FontWorkspace.this, mutableState);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                mutableIntState = mutableIntState2;
                str4 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                i3 = i6;
                ComponentsKt.SecondaryButton(str5, testTag2, false, z5, (Function0) rememberedValue5, startRestartGroup, 0, 4);
                Composer composer3 = startRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (PhotoImportPanel$lambda$5(mutableState)) {
                    composer3.startReplaceGroup(-824751686);
                    ComposerKt.sourceInformation(composer3, "49@2400L19,50@2499L66,51@2593L45,49@2371L268");
                    ComposerKt.sourceInformationMarkerStart(composer3, -824751007, "CC(remember):PhotoPanels.kt#9igjgp");
                    Object rememberedValue6 = composer3.rememberedValue();
                    if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PhotoPanelsKt.PhotoImportPanel$lambda$15$lambda$14(MutableState.this);
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) rememberedValue6, ComposableLambdaKt.rememberComposableLambda(1651278556, true, new Function2() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPanelsKt.PhotoImportPanel$lambda$18(FontWorkspace.this, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(728111130, true, new Function2() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPanelsKt.PhotoImportPanel$lambda$21(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer3, 54), null, ComposableSingletons$PhotoPanelsKt.INSTANCE.m8659getLambda$195056296$app(), ComposableSingletons$PhotoPanelsKt.INSTANCE.getLambda$1490843639$app(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer3, 1772598, 0, 16276);
                    composer3 = composer3;
                } else {
                    composer3.startReplaceGroup(200140180);
                }
                composer3.endReplaceGroup();
                ArticlePhotoPreview(w, z, composer3, i3 & 126);
                String articleTranscript = w.getArticleTranscript();
                ComposerKt.sourceInformationMarkerStart(composer3, -824740600, "CC(remember):PhotoPanels.kt#9igjgp");
                boolean changedInstance4 = composer3.changedInstance(w);
                PhotoPanelsKt$PhotoImportPanel$5$1 rememberedValue7 = composer3.rememberedValue();
                if (changedInstance4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new PhotoPanelsKt$PhotoImportPanel$5$1(w);
                    composer3.updateRememberedValue(rememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Composer composer4 = composer3;
                managedActivityResultLauncher = rememberLauncherForActivityResult;
                i4 = 200140180;
                str = "CC(remember):PhotoPanels.kt#9igjgp";
                OutlinedTextFieldKt.OutlinedTextField(articleTranscript, (Function1<? super String, Unit>) ((KFunction) rememberedValue7), TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(120.0f), 0.0f, 2, null), "photo_transcript"), z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$PhotoPanelsKt.INSTANCE.getLambda$70667107$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer4, i5 | 1573248, 0, 0, 8388528);
                LocalizedUiKt.m8673UiTextIbK3jfQ("核对内容后生成，文章照片仅用于匹配字库", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer4, 390, 0, 196602);
                composer2 = composer4;
            }
            composer2.endReplaceGroup();
            if (z2) {
                composer2.startReplaceGroup(203125728);
                ComposerKt.sourceInformation(composer2, "57@3066L27,57@2995L98,58@3102L326,62@3437L34,63@3566L35,63@3480L121");
                String str6 = "第" + (PhotoImportPanel$lambda$2(mutableIntState) + 1) + "页";
                IntRange intRange = new IntRange(1, 5);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                Iterator<Integer> it = intRange.iterator();
                while (it.hasNext()) {
                    arrayList.add("第" + ((IntIterator) it).nextInt() + "页");
                }
                ArrayList arrayList2 = arrayList;
                String str7 = str;
                ComposerKt.sourceInformationMarkerStart(composer2, -824729687, str7);
                final MutableIntState mutableIntState3 = mutableIntState;
                boolean changed = composer2.changed(mutableIntState3);
                Object rememberedValue8 = composer2.rememberedValue();
                if (changed || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new Function1() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PhotoPanelsKt.PhotoImportPanel$lambda$25$lambda$24(MutableIntState.this, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                z4 = true;
                ComponentsKt.m8573ValuePickernXUVpJQ("模板页码", str6, arrayList2, null, z, null, false, false, null, 0, null, false, (Function1) rememberedValue8, composer2, ((i3 << 9) & 57344) | 6, 0, 4072);
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str4);
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str3);
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str2);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -793076834, "C59@3293L8,59@3193L108,60@3410L8,60@3314L104:PhotoPanels.kt#z4vgs6");
                Modifier testTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "previous_template_page");
                boolean z6 = z && PhotoImportPanel$lambda$2(mutableIntState3) > 0;
                ComposerKt.sourceInformationMarkerStart(composer2, 805703852, str7);
                boolean changed2 = composer2.changed(mutableIntState3);
                Object rememberedValue9 = composer2.rememberedValue();
                if (changed2 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue9 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhotoPanelsKt.PhotoImportPanel$lambda$30$lambda$27$lambda$26(MutableIntState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("上一页", testTag3, false, z6, (Function0) rememberedValue9, composer2, 6, 4);
                Modifier testTag4 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "next_template_page");
                boolean z7 = z && PhotoImportPanel$lambda$2(mutableIntState3) < 4;
                ComposerKt.sourceInformationMarkerStart(composer2, 805707596, str7);
                boolean changed3 = composer2.changed(mutableIntState3);
                Object rememberedValue10 = composer2.rememberedValue();
                if (changed3 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue10 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhotoPanelsKt.PhotoImportPanel$lambda$30$lambda$29$lambda$28(MutableIntState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("下一页", testTag4, false, z7, (Function0) rememberedValue10, composer2, 6, 4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                PaperTemplatePanel(w, PhotoImportPanel$lambda$2(mutableIntState3), z, composer2, (i3 & 14) | ((i3 << 3) & 896));
                Modifier testTag5 = TestTagKt.testTag(Modifier.INSTANCE, "upload_template_photos");
                ComposerKt.sourceInformationMarkerStart(composer2, -824713679, str7);
                final ManagedActivityResultLauncher managedActivityResultLauncher2 = managedActivityResultLauncher;
                boolean changedInstance5 = composer2.changedInstance(managedActivityResultLauncher2);
                Object rememberedValue11 = composer2.rememberedValue();
                if (changedInstance5 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue11 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda49
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhotoPanelsKt.PhotoImportPanel$lambda$32$lambda$31(ManagedActivityResultLauncher.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("上传5张书写图片", testTag5, false, z, (Function0) rememberedValue11, composer2, ((i3 << 6) & 7168) | 54, 4);
                z3 = z;
                if (w.getTemplatePending()) {
                    composer2.startReplaceGroup(203746348);
                    ComposerKt.sourceInformation(composer2, "64@3700L10,64@3631L104");
                    Composer composer5 = composer2;
                    LocalizedUiKt.m8673UiTextIbK3jfQ("已处理 " + w.getTemplateProgress() + " / 5 页 · 全部成功后保存", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer5, KyberEngine.KyberPolyBytes, 0, 196602);
                    composer2 = composer5;
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(200140180);
                    composer2.endReplaceGroup();
                }
            } else {
                z3 = z;
                int i8 = i4;
                z4 = true;
                composer2.startReplaceGroup(i8);
            }
            composer2.endReplaceGroup();
            if (z2 || (photoSample = (PhotoSample) CollectionsKt.firstOrNull((List) w.getPhotoSamples$app())) == null || photoSample.getMatchingOnly() != z4) {
                fontWorkspace = w;
                composer2.startReplaceGroup(200140180);
            } else {
                composer2.startReplaceGroup(-824705911);
                ComposerKt.sourceInformation(composer2, "66@3809L27");
                fontWorkspace = w;
                PhotoReviewPanel(fontWorkspace, z3, composer2, i3 & 126);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            fontWorkspace = w;
            z3 = z;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPanelsKt.PhotoImportPanel$lambda$33(FontWorkspace.this, z3, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int PhotoImportPanel$lambda$2(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final boolean PhotoImportPanel$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void PhotoImportPanel$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit PhotoImportPanel$lambda$8$lambda$7(boolean z, FontWorkspace fontWorkspace, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (!uris.isEmpty()) {
            if (z) {
                fontWorkspace.uploadTemplatePhotos(uris);
            } else {
                fontWorkspace.selectArticlePhotos$app(uris);
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$13$lambda$10$lambda$9(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(new String[]{"image/*"});
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$13$lambda$12$lambda$11(FontWorkspace fontWorkspace, MutableState mutableState) {
        if (fontWorkspace.getPhotoWorking()) {
            fontWorkspace.cancelPhotoOperation();
        } else if (StringsKt.isBlank(fontWorkspace.getArticleTranscript())) {
            fontWorkspace.recognizeArticle();
        } else {
            PhotoImportPanel$lambda$6(mutableState, true);
        }
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$15$lambda$14(MutableState mutableState) {
        PhotoImportPanel$lambda$6(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$18(final FontWorkspace fontWorkspace, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C50@2511L40,50@2500L64:PhotoPanels.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1651278556, i, -1, "com.example.xie.workbench.fonts.PhotoImportPanel.<anonymous> (PhotoPanels.kt:50)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 2035760516, "CC(remember):PhotoPanels.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(fontWorkspace);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.PhotoImportPanel$lambda$18$lambda$17$lambda$16(FontWorkspace.this, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PhotoPanelsKt.INSTANCE.getLambda$34389887$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$18$lambda$17$lambda$16(FontWorkspace fontWorkspace, MutableState mutableState) {
        PhotoImportPanel$lambda$6(mutableState, false);
        fontWorkspace.recognizeArticle();
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$21(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C51@2605L19,51@2594L43:PhotoPanels.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(728111130, i, -1, "com.example.xie.workbench.fonts.PhotoImportPanel.<anonymous> (PhotoPanels.kt:51)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -364872915, "CC(remember):PhotoPanels.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.PhotoImportPanel$lambda$21$lambda$20$lambda$19(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PhotoPanelsKt.INSTANCE.m8662getLambda$888777539$app(), composer, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$21$lambda$20$lambda$19(MutableState mutableState) {
        PhotoImportPanel$lambda$6(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$25$lambda$24(MutableIntState mutableIntState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableIntState.setIntValue(CharsKt.digitToInt(it.charAt(1)) - 1);
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$30$lambda$27$lambda$26(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(PhotoImportPanel$lambda$2(mutableIntState) - 1);
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$30$lambda$29$lambda$28(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(PhotoImportPanel$lambda$2(mutableIntState) + 1);
        return Unit.INSTANCE;
    }

    static final Unit PhotoImportPanel$lambda$32$lambda$31(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(new String[]{"image/*"});
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void ArticlePhotoPreview(final FontWorkspace fontWorkspace, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composer3;
        Object obj;
        String str;
        int i3;
        String str2;
        boolean z2;
        Composer startRestartGroup = composer.startRestartGroup(739714631);
        ComposerKt.sourceInformation(startRestartGroup, "C(ArticlePhotoPreview)N(w,enabled)70@3948L7,71@4075L394,71@4041L428,82@4645L174,83@4824L374,87@5203L367:PhotoPanels.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(fontWorkspace) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(739714631, i2, -1, "com.example.xie.workbench.fonts.ArticlePhotoPreview (PhotoPanels.kt:69)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            PhotoSource photoSource = (PhotoSource) CollectionsKt.getOrNull(fontWorkspace.getArticlePhotos$app(), fontWorkspace.getArticlePhotoIndex());
            if (photoSource == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return PhotoPanelsKt.ArticlePhotoPreview$lambda$34(FontWorkspace.this, z, i, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2098802831, "CC(remember):PhotoPanels.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(context) | startRestartGroup.changedInstance(photoSource) | startRestartGroup.changedInstance(fontWorkspace);
            PhotoPanelsKt$ArticlePhotoPreview$preview$2$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PhotoPanelsKt$ArticlePhotoPreview$preview$2$1(fontWorkspace, context, photoSource, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            State produceState = SnapshotStateKt.produceState((Object) null, photoSource, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 6);
            Bitmap ArticlePhotoPreview$lambda$36 = ArticlePhotoPreview$lambda$36(produceState);
            if (ArticlePhotoPreview$lambda$36 == null) {
                startRestartGroup.startReplaceGroup(-637980931);
                startRestartGroup.endReplaceGroup();
                str = "CC(remember):PhotoPanels.kt#9igjgp";
                i3 = 1;
                obj = null;
                composer3 = startRestartGroup;
            } else {
                startRestartGroup.startReplaceGroup(-637980930);
                ComposerKt.sourceInformation(startRestartGroup, "*81@4551L15,81@4487L152");
                composer3 = startRestartGroup;
                obj = null;
                str = "CC(remember):PhotoPanels.kt#9igjgp";
                i3 = 1;
                ImageKt.m950Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(ArticlePhotoPreview$lambda$36), LocalizedUiKt.uiText("源照片预览", startRestartGroup, 6), TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(200.0f)), "article_photo_preview"), null, null, 0.0f, null, 0, composer3, KyberEngine.KyberPolyBytes, Imgcodecs.IMWRITE_PNG_ALL_FILTERS);
                Unit unit = Unit.INSTANCE;
                composer3.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Composer composer4 = composer3;
            LocalizedUiKt.m8673UiTextIbK3jfQ((fontWorkspace.getArticlePhotoIndex() + i3) + " / " + fontWorkspace.getArticlePhotos$app().size(), TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, obj), "article_photo_position"), 0L, 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8027getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, false, composer4, 48, 0, 261628);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, obj);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer4, 6);
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer4, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor);
            } else {
                composer4.useNode();
            }
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer4);
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, -608856185, "C84@4992L43,84@4911L124,85@5149L43,85@5044L148:PhotoPanels.kt#z4vgs6");
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            if (!z || fontWorkspace.getArticlePhotoIndex() <= 0) {
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                z2 = 0;
            } else {
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                z2 = i3;
            }
            String str3 = str;
            ComposerKt.sourceInformationMarkerStart(composer4, -1959300818, str3);
            boolean changedInstance2 = composer4.changedInstance(fontWorkspace);
            Object rememberedValue2 = composer4.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.ArticlePhotoPreview$lambda$42$lambda$39$lambda$38(FontWorkspace.this);
                    }
                };
                composer4.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            String str4 = str2;
            ComponentsKt.SecondaryButton("上一张", weight$default, false, z2, (Function0) rememberedValue2, composer4, 6, 4);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z3 = (!z || fontWorkspace.getArticlePhotoIndex() >= CollectionsKt.getLastIndex(fontWorkspace.getArticlePhotos$app())) ? 0 : i3;
            ComposerKt.sourceInformationMarkerStart(composer4, -1959295794, str3);
            boolean changedInstance3 = composer4.changedInstance(fontWorkspace);
            Object rememberedValue3 = composer4.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.ArticlePhotoPreview$lambda$42$lambda$41$lambda$40(FontWorkspace.this);
                    }
                };
                composer4.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComponentsKt.SecondaryButton("下一张", weight$default2, false, z3, (Function0) rememberedValue3, composer4, 6, 4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer4, 6);
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str4);
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer4, fillMaxWidth$default2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor2);
            } else {
                composer4.useNode();
            }
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer4);
            Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, -1922589467, "C88@5301L26,88@5290L131,89@5441L27,89@5430L134:PhotoPanels.kt#z4vgs6");
            ComposerKt.sourceInformationMarkerStart(composer4, 1184907078, str3);
            boolean changedInstance4 = composer4.changedInstance(fontWorkspace);
            Object rememberedValue4 = composer4.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.ArticlePhotoPreview$lambda$47$lambda$44$lambda$43(FontWorkspace.this);
                    }
                };
                composer4.updateRememberedValue(rememberedValue4);
            }
            Function0 function0 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ButtonKt.TextButton(function0, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "rotate_photo_90"), (!z || ArticlePhotoPreview$lambda$36(produceState) == null) ? 0 : i3, null, null, null, null, null, null, ComposableSingletons$PhotoPanelsKt.INSTANCE.getLambda$1117079663$app(), composer4, 805306368, 504);
            ComposerKt.sourceInformationMarkerStart(composer4, 1184911559, str3);
            boolean changedInstance5 = composer4.changedInstance(fontWorkspace);
            Object rememberedValue5 = composer4.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.ArticlePhotoPreview$lambda$47$lambda$46$lambda$45(FontWorkspace.this);
                    }
                };
                composer4.updateRememberedValue(rememberedValue5);
            }
            Function0 function02 = (Function0) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ButtonKt.TextButton(function02, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "rotate_photo_180"), (!z || ArticlePhotoPreview$lambda$36(produceState) == null) ? 0 : i3, null, null, null, null, null, null, ComposableSingletons$PhotoPanelsKt.INSTANCE.m8660getLambda$315991592$app(), composer4, 805306368, 504);
            composer2 = composer4;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup2 = composer2.endRestartGroup();
        if (endRestartGroup2 != null) {
            endRestartGroup2.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PhotoPanelsKt.ArticlePhotoPreview$lambda$48(FontWorkspace.this, z, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit ArticlePhotoPreview$lambda$42$lambda$39$lambda$38(FontWorkspace fontWorkspace) {
        fontWorkspace.showArticlePhoto(fontWorkspace.getArticlePhotoIndex() - 1);
        return Unit.INSTANCE;
    }

    static final Unit ArticlePhotoPreview$lambda$42$lambda$41$lambda$40(FontWorkspace fontWorkspace) {
        fontWorkspace.showArticlePhoto(fontWorkspace.getArticlePhotoIndex() + 1);
        return Unit.INSTANCE;
    }

    static final Unit ArticlePhotoPreview$lambda$47$lambda$44$lambda$43(FontWorkspace fontWorkspace) {
        fontWorkspace.rotateArticlePhoto(90);
        return Unit.INSTANCE;
    }

    static final Unit ArticlePhotoPreview$lambda$47$lambda$46$lambda$45(FontWorkspace fontWorkspace) {
        fontWorkspace.rotateArticlePhoto(180);
        return Unit.INSTANCE;
    }

    private static final void PhotoReviewPanel(final FontWorkspace fontWorkspace, final boolean z, Composer composer, final int i) {
        int i2;
        final FontWorkspace fontWorkspace2;
        Composer composer2;
        int i3;
        char c;
        Object mutableStateOf$default;
        Object obj;
        String str;
        String str2;
        String str3;
        String str4;
        final MutableIntState mutableIntState;
        PhotoSample photoSample;
        boolean z2;
        PhotoSample photoSample2;
        int i4;
        MutableIntState mutableIntState2;
        final boolean z3 = z;
        Composer startRestartGroup = composer.startRestartGroup(-1817717955);
        ComposerKt.sourceInformation(startRestartGroup, "C(PhotoReviewPanel)N(w,enabled)94@5683L22,94@5667L38,94@5748L22,94@5725L45,96@6032L10,96@5922L133,97@6134L14,97@6060L128,98@6206L77,99@6312L170,99@6288L272,100@6668L10,100@6565L124,101@6709L28,102@6754L60,103@6894L7,104@6971L660,104@6927L704,118@8472L70,118@8461L112,119@8700L47,119@8578L169,120@8752L227,123@9112L18,123@8984L146,124@9146L19,124@9182L47,124@9135L94:PhotoPanels.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(fontWorkspace) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z3) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1817717955, i2, -1, "com.example.xie.workbench.fonts.PhotoReviewPanel (PhotoPanels.kt:93)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1224738227, "CC(remember):PhotoPanels.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableIntState mutableIntStateOf;
                        mutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                        return mutableIntStateOf;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableIntState mutableIntState3 = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
            Object[] objArr2 = {Integer.valueOf(PhotoReviewPanel$lambda$51(mutableIntState3))};
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1224740307, "CC(remember):PhotoPanels.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda35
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
            final MutableIntState mutableIntState4 = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue2, startRestartGroup, 48);
            mutableIntState3.setIntValue(RangesKt.coerceIn(PhotoReviewPanel$lambda$51(mutableIntState3), (ClosedRange<Integer>) CollectionsKt.getIndices(fontWorkspace.getPhotoSamples$app())));
            final PhotoSample photoSample3 = fontWorkspace.getPhotoSamples$app().get(PhotoReviewPanel$lambda$51(mutableIntState3));
            final int coerceIn = RangesKt.coerceIn(PhotoReviewPanel$lambda$55(mutableIntState4), 0, Math.max(0, CollectionsKt.getLastIndex(photoSample3.getStrokes())));
            int PhotoReviewPanel$lambda$51 = PhotoReviewPanel$lambda$51(mutableIntState3) + 1;
            int size = fontWorkspace.getPhotoSamples$app().size();
            List<PhotoSample> photoSamples$app = fontWorkspace.getPhotoSamples$app();
            if ((photoSamples$app instanceof Collection) && photoSamples$app.isEmpty()) {
                i3 = 0;
            } else {
                Iterator<T> it = photoSamples$app.iterator();
                i3 = 0;
                while (it.hasNext()) {
                    if (((PhotoSample) it.next()).getSelected() && (i3 = i3 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int i5 = i2;
            LocalizedUiKt.m8673UiTextIbK3jfQ("复核 " + PhotoReviewPanel$lambda$51 + " / " + size + " · 已选 " + i3 + " 字", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getTitleMedium(), false, startRestartGroup, 0, 0, 196606);
            ImageKt.m950Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(photoSample3.getImage()), LocalizedUiKt.uiText("原始笔迹", startRestartGroup, 6), SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(160.0f)), null, null, 0.0f, null, 0, startRestartGroup, KyberEngine.KyberPolyBytes, Imgcodecs.IMWRITE_PNG_ALL_FILTERS);
            int PhotoReviewPanel$lambda$512 = PhotoReviewPanel$lambda$51(mutableIntState3);
            char character = photoSample3.getCharacter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1224755018, "CC(remember):PhotoPanels.kt#9igjgp");
            boolean changed = startRestartGroup.changed(PhotoReviewPanel$lambda$512) | startRestartGroup.changed(character);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                c = 2;
                mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(photoSample3.getCharacter()), null, 2, null);
                startRestartGroup.updateRememberedValue(mutableStateOf$default);
            } else {
                mutableStateOf$default = rememberedValue3;
                c = 2;
            }
            final MutableState mutableState = (MutableState) mutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String PhotoReviewPanel$lambda$59 = PhotoReviewPanel$lambda$59(mutableState);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1224758503, "CC(remember):PhotoPanels.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(mutableState) | startRestartGroup.changedInstance(fontWorkspace) | startRestartGroup.changed(mutableIntState3) | startRestartGroup.changedInstance(photoSample3);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PhotoPanelsKt.PhotoReviewPanel$lambda$64$lambda$63(MutableState.this, fontWorkspace, photoSample3, mutableIntState3, (String) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(PhotoReviewPanel$lambda$59, (Function1<? super String, Unit>) rememberedValue4, fillMaxWidth$default, z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$PhotoPanelsKt.INSTANCE.getLambda$781146071$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, startRestartGroup, ((i5 << 6) & 7168) | 1573248, 12582912, 0, 8257456);
            LocalizedUiKt.m8673UiTextIbK3jfQ(photoSample3.getStrokes().size() + " 笔 · 清晰度 " + ((int) (photoSample3.getConfidence() * 100.0f)) + "% · 请检查起收笔", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodySmall(), false, startRestartGroup, 0, 0, 196606);
            Composer composer3 = startRestartGroup;
            final State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState(photoSample3, composer3, 0);
            int PhotoReviewPanel$lambda$513 = PhotoReviewPanel$lambda$51(mutableIntState3);
            ComposerKt.sourceInformationMarkerStart(composer3, 1224772537, "CC(remember):PhotoPanels.kt#9igjgp");
            boolean changed3 = composer3.changed(PhotoReviewPanel$lambda$513);
            Object rememberedValue5 = composer3.rememberedValue();
            if (changed3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                obj = null;
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composer3.updateRememberedValue(rememberedValue5);
            } else {
                obj = null;
            }
            final MutableState mutableState2 = (MutableState) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer3.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            final float m8149constructorimpl = C0747Dp.m8149constructorimpl(Math.min(360, ((Configuration) consume).screenHeightDp / 2));
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), null, false, ComposableLambdaKt.rememberComposableLambda(-2130602989, true, new Function3() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return PhotoPanelsKt.PhotoReviewPanel$lambda$70(PhotoSample.this, m8149constructorimpl, z, mutableState2, fontWorkspace, mutableIntState3, rememberUpdatedState, (BoxWithConstraintsScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer3, 54), composer3, 3078, 6);
            if (photoSample3.getStrokes().isEmpty()) {
                fontWorkspace2 = fontWorkspace;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str4 = "CC(remember):PhotoPanels.kt#9igjgp";
                mutableIntState = mutableIntState3;
                photoSample = photoSample3;
                composer3.startReplaceGroup(-693459835);
            } else {
                composer3.startReplaceGroup(-685828720);
                ComposerKt.sourceInformation(composer3, "111@7762L62,111@7677L147,112@7833L617");
                String str5 = "第" + (coerceIn + 1) + "笔";
                IntRange indices = CollectionsKt.getIndices(photoSample3.getStrokes());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
                Iterator<Integer> it2 = indices.iterator();
                while (it2.hasNext()) {
                    arrayList.add("第" + (((IntIterator) it2).nextInt() + 1) + "笔");
                }
                ArrayList arrayList2 = arrayList;
                ComposerKt.sourceInformationMarkerStart(composer3, 1224804795, "CC(remember):PhotoPanels.kt#9igjgp");
                boolean changed4 = composer3.changed(mutableIntState4);
                Object rememberedValue6 = composer3.rememberedValue();
                if (changed4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function1() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PhotoPanelsKt.PhotoReviewPanel$lambda$73$lambda$72(MutableIntState.this, (String) obj2);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComponentsKt.m8573ValuePickernXUVpJQ("笔画", str5, arrayList2, null, z, null, false, false, null, 0, null, false, (Function1) rememberedValue6, composer3, ((i5 << 9) & 57344) | 6, 0, 4072);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(6.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer3, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor);
                } else {
                    composer3.useNode();
                }
                Composer m4636constructorimpl = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 730555115, "C113@7911L138,113@7900L180,114@8104L149,114@8093L195,115@8312L99,115@8301L139:PhotoPanels.kt#z4vgs6");
                ComposerKt.sourceInformationMarkerStart(composer3, -2054643738, "CC(remember):PhotoPanels.kt#9igjgp");
                boolean changedInstance = composer3.changedInstance(fontWorkspace) | composer3.changed(mutableIntState3) | composer3.changedInstance(photoSample3) | composer3.changed(coerceIn);
                Object rememberedValue7 = composer3.rememberedValue();
                if (changedInstance || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhotoPanelsKt.PhotoReviewPanel$lambda$83$lambda$76$lambda$75(FontWorkspace.this, photoSample3, mutableIntState3, coerceIn);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                int i6 = ((i5 << 3) & 896) | 805306368;
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str4 = "CC(remember):PhotoPanels.kt#9igjgp";
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ButtonKt.TextButton((Function0) rememberedValue7, null, z, null, null, null, null, null, null, ComposableSingletons$PhotoPanelsKt.INSTANCE.getLambda$104216633$app(), composer3, i6, 506);
                ComposerKt.sourceInformationMarkerStart(composer3, -2054637551, str4);
                boolean changedInstance2 = composer3.changedInstance(fontWorkspace) | composer3.changed(mutableIntState3) | composer3.changedInstance(photoSample3) | composer3.changed(coerceIn) | composer3.changed(mutableIntState4);
                Object rememberedValue8 = composer3.rememberedValue();
                if (changedInstance2 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhotoPanelsKt.PhotoReviewPanel$lambda$83$lambda$79$lambda$78(FontWorkspace.this, photoSample3, coerceIn, mutableIntState3, mutableIntState4);
                        }
                    };
                    fontWorkspace2 = fontWorkspace;
                    photoSample2 = photoSample3;
                    i4 = coerceIn;
                    mutableIntState2 = mutableIntState3;
                    composer3.updateRememberedValue(obj2);
                    rememberedValue8 = obj2;
                } else {
                    photoSample2 = photoSample3;
                    i4 = coerceIn;
                    mutableIntState2 = mutableIntState3;
                    fontWorkspace2 = fontWorkspace;
                }
                Function0 function0 = (Function0) rememberedValue8;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                final int i7 = i4;
                final PhotoSample photoSample4 = photoSample2;
                final MutableIntState mutableIntState5 = mutableIntState2;
                ButtonKt.TextButton(function0, null, z && i4 > 0, null, null, null, null, null, null, ComposableSingletons$PhotoPanelsKt.INSTANCE.getLambda$1716559984$app(), composer3, 805306368, 506);
                composer3 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer3, -2054630945, str4);
                boolean changedInstance3 = composer3.changedInstance(fontWorkspace2) | composer3.changed(mutableIntState5) | composer3.changedInstance(photoSample4) | composer3.changed(i7);
                Object rememberedValue9 = composer3.rememberedValue();
                if (changedInstance3 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue9 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhotoPanelsKt.PhotoReviewPanel$lambda$83$lambda$82$lambda$81(FontWorkspace.this, photoSample4, mutableIntState5, i7);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                photoSample = photoSample4;
                mutableIntState = mutableIntState5;
                ButtonKt.TextButton((Function0) rememberedValue9, null, z, null, null, null, null, null, null, ComposableSingletons$PhotoPanelsKt.INSTANCE.m8658getLambda$1876472719$app(), composer3, i6, 506);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer3, 1224827523, str4);
            final PhotoSample photoSample5 = photoSample;
            boolean changedInstance4 = composer3.changedInstance(fontWorkspace2) | composer3.changed(mutableIntState) | composer3.changedInstance(photoSample5);
            Object rememberedValue10 = composer3.rememberedValue();
            if (changedInstance4 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.PhotoReviewPanel$lambda$85$lambda$84(FontWorkspace.this, photoSample5, mutableIntState);
                    }
                };
                composer3.updateRememberedValue(rememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            int i8 = ((i5 << 3) & 896) | 805306368;
            ButtonKt.TextButton((Function0) rememberedValue10, null, z, null, null, null, null, null, null, ComposableSingletons$PhotoPanelsKt.INSTANCE.m8661getLambda$507008198$app(), composer3, i8, 506);
            String str6 = "已复核 " + photoSample5.getCharacter();
            boolean selected = photoSample5.getSelected();
            boolean z4 = z && !photoSample5.getStrokes().isEmpty();
            ComposerKt.sourceInformationMarkerStart(composer3, 1224834796, str4);
            boolean changedInstance5 = composer3.changedInstance(fontWorkspace2) | composer3.changed(mutableIntState) | composer3.changedInstance(photoSample5);
            Object rememberedValue11 = composer3.rememberedValue();
            if (changedInstance5 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function1() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return PhotoPanelsKt.PhotoReviewPanel$lambda$87$lambda$86(FontWorkspace.this, photoSample5, mutableIntState, ((Boolean) obj3).booleanValue());
                    }
                };
                composer3.updateRememberedValue(rememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Composer composer4 = composer3;
            ComponentsKt.ToggleSetting(str6, null, selected, z4, true, false, (Function1) rememberedValue11, composer4, 24576, 34);
            Composer composer5 = composer4;
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer5, 844473419, str3);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer5, 6);
            ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str2);
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer5.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer5, companion2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer5, -553112988, str);
            if (!(composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer5.startReusableNode();
            if (composer5.getInserting()) {
                composer5.createNode(constructor2);
            } else {
                composer5.useNode();
            }
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer5);
            Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer5, 250776996, "C121@8873L9,121@8815L67,121@8964L9,121@8883L90:PhotoPanels.kt#z4vgs6");
            Modifier weight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z5 = PhotoReviewPanel$lambda$51(mutableIntState) > 0;
            ComposerKt.sourceInformationMarkerStart(composer5, -1515929366, str4);
            boolean changed5 = composer5.changed(mutableIntState);
            Object rememberedValue12 = composer5.rememberedValue();
            if (changed5 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.PhotoReviewPanel$lambda$92$lambda$89$lambda$88(MutableIntState.this);
                    }
                };
                composer5.updateRememberedValue(rememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComponentsKt.SecondaryButton("上一字", weight$default, false, z5, (Function0) rememberedValue12, composer5, 6, 4);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z6 = PhotoReviewPanel$lambda$51(mutableIntState) < CollectionsKt.getLastIndex(fontWorkspace2.getPhotoSamples$app());
            ComposerKt.sourceInformationMarkerStart(composer5, -1515926454, str4);
            boolean changed6 = composer5.changed(mutableIntState);
            Object rememberedValue13 = composer5.rememberedValue();
            if (changed6 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.PhotoReviewPanel$lambda$92$lambda$91$lambda$90(MutableIntState.this);
                    }
                };
                composer5.updateRememberedValue(rememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComponentsKt.SecondaryButton("下一字", weight$default2, false, z6, (Function0) rememberedValue13, composer5, 6, 4);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "accept_photo_samples");
            if (z) {
                List<PhotoSample> photoSamples$app2 = fontWorkspace2.getPhotoSamples$app();
                if (!(photoSamples$app2 instanceof Collection) || !photoSamples$app2.isEmpty()) {
                    Iterator<T> it3 = photoSamples$app2.iterator();
                    while (it3.hasNext()) {
                        if (((PhotoSample) it3.next()).getSelected()) {
                            z2 = true;
                            break;
                        }
                    }
                }
            }
            z2 = false;
            ComposerKt.sourceInformationMarkerStart(composer5, 1224847951, str4);
            boolean changedInstance6 = composer5.changedInstance(fontWorkspace2);
            Object rememberedValue14 = composer5.rememberedValue();
            if (changedInstance6 || rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                rememberedValue14 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.PhotoReviewPanel$lambda$95$lambda$94(FontWorkspace.this);
                    }
                };
                composer5.updateRememberedValue(rememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComponentsKt.PrimaryButton("导入所选样本", testTag, z2, null, (Function0) rememberedValue14, composer5, 54, 8);
            ComposerKt.sourceInformationMarkerStart(composer5, 1224849040, str4);
            boolean changedInstance7 = composer5.changedInstance(fontWorkspace2);
            Object rememberedValue15 = composer5.rememberedValue();
            if (changedInstance7 || rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                rememberedValue15 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.PhotoReviewPanel$lambda$97$lambda$96(FontWorkspace.this);
                    }
                };
                composer5.updateRememberedValue(rememberedValue15);
            }
            ComposerKt.sourceInformationMarkerEnd(composer5);
            z3 = z;
            ButtonKt.TextButton((Function0) rememberedValue15, null, z3, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-741137295, true, new Function3() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return PhotoPanelsKt.PhotoReviewPanel$lambda$98(FontWorkspace.this, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer5, 54), composer5, i8, 506);
            composer2 = composer5;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer5;
            }
        } else {
            fontWorkspace2 = fontWorkspace;
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return PhotoPanelsKt.PhotoReviewPanel$lambda$99(FontWorkspace.this, z3, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PhotoReviewPanel$lambda$51(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final int PhotoReviewPanel$lambda$55(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final String PhotoReviewPanel$lambda$59(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit PhotoReviewPanel$lambda$64$lambda$63(MutableState mutableState, FontWorkspace fontWorkspace, PhotoSample photoSample, MutableIntState mutableIntState, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        mutableState.setValue(StringsKt.take(value, 1));
        Character singleOrNull = StringsKt.singleOrNull(value);
        if (singleOrNull != null) {
            char charValue = singleOrNull.charValue();
            if (CharsKt.isSurrogate(charValue) || Character.isISOControl(charValue) || CharsKt.isWhitespace(charValue)) {
                singleOrNull = null;
            }
            if (singleOrNull != null) {
                fontWorkspace.updatePhoto$app(PhotoReviewPanel$lambda$51(mutableIntState), PhotoSample.copy$default(photoSample, singleOrNull.charValue(), null, 0.0f, null, false, false, (char) 0, 126, null));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<PenPoint> PhotoReviewPanel$lambda$67(MutableState<List<PenPoint>> mutableState) {
        return mutableState.getValue();
    }

    static final Unit PhotoReviewPanel$lambda$70(PhotoSample photoSample, float f, boolean z, MutableState mutableState, FontWorkspace fontWorkspace, MutableIntState mutableIntState, State state, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C105@7149L470,105@6977L648:PhotoPanels.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2130602989, i2, -1, "com.example.xie.workbench.fonts.PhotoReviewPanel.<anonymous> (PhotoPanels.kt:105)");
            }
            List<PenStroke> strokes = photoSample.getStrokes();
            Modifier testTag = TestTagKt.testTag(BoxWithConstraints.align(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, ((C0747Dp) ComparisonsKt.minOf(C0747Dp.m8147boximpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()), C0747Dp.m8147boximpl(f))).m8163unboximpl()), Alignment.INSTANCE.getCenter()), "photo_review_canvas");
            Integer valueOf = Integer.valueOf(PhotoReviewPanel$lambda$51(mutableIntState));
            Boolean valueOf2 = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart(composer, 1189933929, "CC(remember):PhotoPanels.kt#9igjgp");
            boolean changed = composer.changed(z) | composer.changed(mutableState) | composer.changedInstance(fontWorkspace) | composer.changed(mutableIntState) | composer.changed(state);
            PhotoPanelsKt$PhotoReviewPanel$3$1$1 rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PhotoPanelsKt$PhotoReviewPanel$3$1$1(z, mutableState, fontWorkspace, mutableIntState, state);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InkPreview(strokes, SuspendingPointerInputFilterKt.pointerInput(testTag, valueOf, valueOf2, (PointerInputEventHandler) rememberedValue), PhotoReviewPanel$lambda$67(mutableState), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$73$lambda$72(MutableIntState mutableIntState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableIntState.setIntValue(Integer.parseInt(StringsKt.removeSuffix(StringsKt.removePrefix(it, (CharSequence) "第"), (CharSequence) "笔")) - 1);
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$83$lambda$76$lambda$75(FontWorkspace fontWorkspace, PhotoSample photoSample, MutableIntState mutableIntState, int i) {
        int PhotoReviewPanel$lambda$51 = PhotoReviewPanel$lambda$51(mutableIntState);
        List mutableList = CollectionsKt.toMutableList((Collection) photoSample.getStrokes());
        mutableList.set(i, new PenStroke(CollectionsKt.reversed(((PenStroke) mutableList.get(i)).getPoints()), null, null, 0, 14, null));
        Unit unit = Unit.INSTANCE;
        fontWorkspace.updatePhoto$app(PhotoReviewPanel$lambda$51, PhotoSample.copy$default(photoSample, (char) 0, mutableList, 0.0f, null, false, false, (char) 0, 93, null));
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$83$lambda$79$lambda$78(FontWorkspace fontWorkspace, PhotoSample photoSample, int i, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
        int PhotoReviewPanel$lambda$51 = PhotoReviewPanel$lambda$51(mutableIntState);
        List mutableList = CollectionsKt.toMutableList((Collection) photoSample.getStrokes());
        PenStroke penStroke = (PenStroke) mutableList.remove(i);
        int i2 = i - 1;
        mutableList.add(i2, penStroke);
        Unit unit = Unit.INSTANCE;
        fontWorkspace.updatePhoto$app(PhotoReviewPanel$lambda$51, PhotoSample.copy$default(photoSample, (char) 0, mutableList, 0.0f, null, false, false, (char) 0, 93, null));
        mutableIntState2.setIntValue(i2);
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$83$lambda$82$lambda$81(FontWorkspace fontWorkspace, PhotoSample photoSample, MutableIntState mutableIntState, int i) {
        int PhotoReviewPanel$lambda$51 = PhotoReviewPanel$lambda$51(mutableIntState);
        List<PenStroke> strokes = photoSample.getStrokes();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : strokes) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (i2 != i) {
                arrayList.add(obj);
            }
            i2 = i3;
        }
        fontWorkspace.updatePhoto$app(PhotoReviewPanel$lambda$51, PhotoSample.copy$default(photoSample, (char) 0, arrayList, 0.0f, null, false, false, (char) 0, 93, null));
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$85$lambda$84(FontWorkspace fontWorkspace, PhotoSample photoSample, MutableIntState mutableIntState) {
        fontWorkspace.updatePhoto$app(PhotoReviewPanel$lambda$51(mutableIntState), PhotoSample.copy$default(photoSample, (char) 0, CollectionsKt.emptyList(), 0.0f, null, false, false, (char) 0, 93, null));
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$87$lambda$86(FontWorkspace fontWorkspace, PhotoSample photoSample, MutableIntState mutableIntState, boolean z) {
        fontWorkspace.updatePhoto$app(PhotoReviewPanel$lambda$51(mutableIntState), PhotoSample.copy$default(photoSample, (char) 0, null, 0.0f, null, false, z, (char) 0, 95, null));
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$92$lambda$89$lambda$88(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(PhotoReviewPanel$lambda$51(mutableIntState) - 1);
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$92$lambda$91$lambda$90(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(PhotoReviewPanel$lambda$51(mutableIntState) + 1);
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$95$lambda$94(FontWorkspace fontWorkspace) {
        fontWorkspace.acceptPhotos();
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$97$lambda$96(FontWorkspace fontWorkspace) {
        fontWorkspace.discardPhotos();
        return Unit.INSTANCE;
    }

    static final Unit PhotoReviewPanel$lambda$98(FontWorkspace fontWorkspace, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C124@9183L45:PhotoPanels.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-741137295, i, -1, "com.example.xie.workbench.fonts.PhotoReviewPanel.<anonymous> (PhotoPanels.kt:124)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(fontWorkspace.getPhotoSamplesSaved() ? "关闭复核" : "放弃采样", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void InkPreview(final java.util.List<com.example.xie.workbench.writing.PenStroke> r18, final androidx.compose.p000ui.Modifier r19, java.util.List<com.example.xie.workbench.writing.PenPoint> r20, androidx.compose.runtime.Composer r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.PhotoPanelsKt.InkPreview(java.util.List, androidx.compose.ui.Modifier, java.util.List, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit InkPreview$lambda$104$lambda$103(List list, List list2, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        List list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((PenStroke) it.next()).getPoints());
        }
        for (List list4 : CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt.listOf(list2))) {
            Path Path = AndroidPath_androidKt.Path();
            int i = 0;
            for (Object obj : list4) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PenPoint penPoint = (PenPoint) obj;
                if (i == 0) {
                    Path.moveTo(penPoint.getX() * Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), penPoint.getY() * Float.intBitsToFloat((int) (BodyPartID.bodyIdMax & Canvas.mo5940getSizeNHjbRc())));
                } else {
                    Path.lineTo(penPoint.getX() * Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), penPoint.getY() * Float.intBitsToFloat((int) (BodyPartID.bodyIdMax & Canvas.mo5940getSizeNHjbRc())));
                }
                i = i2;
            }
            DrawScope.m5930drawPathLG529CI$default(Canvas, Path, CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
        }
        return Unit.INSTANCE;
    }

    public static final String componentUiLabel(ComponentComposer.Item item, Function1<? super String, String> translate) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(translate, "translate");
        List split$default = StringsKt.split$default((CharSequence) item.getLabel(), new String[]{" · "}, false, 2, 2, (Object) null);
        if (split$default.size() != 2) {
            return translate.invoke(item.getLabel());
        }
        return ((Object) translate.invoke(split$default.get(0))) + " · " + split$default.get(1);
    }

    public static final void ComponentPanel(final FontWorkspace w, boolean z, Composer composer, final int i) {
        final FontWorkspace fontWorkspace;
        Composer composer2;
        Composer composer3;
        int i2;
        Object obj;
        String str;
        UiLanguage uiLanguage;
        final boolean z2 = z;
        Intrinsics.checkNotNullParameter(w, "w");
        Composer startRestartGroup = composer.startRestartGroup(-1944086640);
        ComposerKt.sourceInformation(startRestartGroup, "C(ComponentPanel)N(w,enabled)140@10033L20,140@10017L36,140@10087L20,140@10071L36,141@10180L7,142@10274L7:PhotoPanels.kt#z4vgs6");
        int i3 = (i & 6) == 0 ? i | (startRestartGroup.changedInstance(w) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z2) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1944086640, i3, -1, "com.example.xie.workbench.fonts.ComponentPanel (PhotoPanels.kt:139)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 43516196, "CC(remember):PhotoPanels.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 43517924, "CC(remember):PhotoPanels.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue2, startRestartGroup, 48);
            ProvidableCompositionLocal<UiLanguage> localUiLanguage = LocalizedUiKt.getLocalUiLanguage();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localUiLanguage);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final UiLanguage uiLanguage2 = (UiLanguage) consume;
            UiRuntime uiRuntime = UiRuntime.INSTANCE;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final UiCatalog catalog = uiRuntime.catalog((Context) consume2);
            if (w.getComponentMode()) {
                startRestartGroup.startReplaceGroup(1349456631);
                ComposerKt.sourceInformation(startRestartGroup, "147@10586L10,147@10505L104,148@10684L89,148@10839L10,148@10618L258,149@10994L10,149@10885L130,151@11217L10,151@11161L66,154@11618L53,154@11526L145,156@11877L10,156@11734L180,157@11923L87,158@12099L56,158@12019L136");
                List<ComponentComposer.Item> componentItems$app = w.getComponentItems$app();
                if ((componentItems$app instanceof Collection) && componentItems$app.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator<T> it = componentItems$app.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (((ComponentComposer.Item) it.next()).getRequired() && (i2 = i2 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                int i4 = i3;
                LocalizedUiKt.m8673UiTextIbK3jfQ("必录字根 " + (i2 - w.getMissingComponents().size()) + " / " + i2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getTitleMedium(), false, startRestartGroup, 0, 0, 196606);
                List<ComponentComposer.Item> componentItems$app2 = w.getComponentItems$app();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : componentItems$app2) {
                    String group = ((ComponentComposer.Item) obj2).getGroup();
                    Object obj3 = linkedHashMap.get(group);
                    if (obj3 == null) {
                        obj3 = (List) new ArrayList();
                        linkedHashMap.put(group, obj3);
                    }
                    ((List) obj3).add(obj2);
                }
                Set entrySet = linkedHashMap.entrySet();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 43537097, "CC(remember):PhotoPanels.kt#9igjgp");
                UiLanguage uiLanguage3 = uiLanguage2;
                boolean changedInstance = startRestartGroup.changedInstance(catalog) | startRestartGroup.changed(uiLanguage3.ordinal()) | startRestartGroup.changedInstance(w);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return PhotoPanelsKt.ComponentPanel$lambda$118$lambda$117(UiCatalog.this, uiLanguage2, w, (Map.Entry) obj4);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LocalizedUiKt.m8673UiTextIbK3jfQ(CollectionsKt.joinToString$default(entrySet, r15, null, null, 0, null, (Function1) rememberedValue3, 30, null), TestTagKt.testTag(Modifier.INSTANCE, "component_group_progress"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodySmall(), false, startRestartGroup, 48, 12582912, 65532);
                GlyphProject project = w.project(false);
                String name = project != null ? project.getName() : null;
                if (name == null) {
                    name = "";
                }
                GlyphProject project2 = w.project(false);
                String author = project2 != null ? project2.getAuthor() : null;
                LocalizedUiKt.m8673UiTextIbK3jfQ("字体：" + name + " · 作者：" + (author != null ? author : ""), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodySmall(), false, startRestartGroup, 0, 0, 196606);
                List listOf = CollectionsKt.listOf("全部字根");
                List<ComponentComposer.Item> componentItems$app3 = w.getComponentItems$app();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(componentItems$app3, 10));
                Iterator<T> it2 = componentItems$app3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((ComponentComposer.Item) it2.next()).getGroup());
                }
                List plus = CollectionsKt.plus((Collection) listOf, (Iterable) CollectionsKt.distinct(arrayList));
                String ComponentPanel$lambda$108 = ComponentPanel$lambda$108(mutableState);
                if (!plus.contains(ComponentPanel$lambda$108)) {
                    ComponentPanel$lambda$108 = null;
                }
                if (ComponentPanel$lambda$108 == null) {
                    ComponentPanel$lambda$108 = (String) CollectionsKt.first(plus);
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 43554074, "CC(remember):PhotoPanels.kt#9igjgp");
                boolean changed = startRestartGroup.changed(mutableState);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return PhotoPanelsKt.ComponentPanel$lambda$122$lambda$121(MutableState.this, (String) obj4);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                int i5 = (i4 << 9) & 57344;
                String str2 = ComponentPanel$lambda$108;
                ComponentsKt.m8573ValuePickernXUVpJQ("字根分类", str2, plus, null, z, null, false, false, null, 0, null, false, (Function1) rememberedValue4, startRestartGroup, i5 | 6, 0, 4072);
                List<ComponentComposer.Item> componentItems$app4 = w.getComponentItems$app();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : componentItems$app4) {
                    ComponentComposer.Item item = (ComponentComposer.Item) obj4;
                    if (Intrinsics.areEqual(str2, "全部字根") || Intrinsics.areEqual(item.getGroup(), str2)) {
                        arrayList2.add(obj4);
                    }
                }
                final ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = arrayList3;
                Iterator it3 = arrayList4.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        obj = it3.next();
                        if (Intrinsics.areEqual(((ComponentComposer.Item) obj).getId(), ComponentPanel$lambda$112(mutableState2))) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                ComponentComposer.Item item2 = (ComponentComposer.Item) obj;
                if (item2 == null) {
                    item2 = (ComponentComposer.Item) CollectionsKt.first((List) arrayList3);
                }
                ComponentComposer.Item item3 = item2;
                String ComponentPanel$caption = ComponentPanel$caption(w, catalog, uiLanguage2, item3);
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(ComponentPanel$caption(w, catalog, uiLanguage2, (ComponentComposer.Item) it4.next()));
                }
                ArrayList arrayList6 = arrayList5;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 43566949, "CC(remember):PhotoPanels.kt#9igjgp");
                boolean changed2 = startRestartGroup.changed(mutableState2) | startRestartGroup.changedInstance(arrayList3) | startRestartGroup.changedInstance(catalog) | startRestartGroup.changed(uiLanguage3.ordinal()) | startRestartGroup.changedInstance(w);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    str = "CC(remember):PhotoPanels.kt#9igjgp";
                    Object obj5 = new Function1() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return PhotoPanelsKt.ComponentPanel$lambda$128$lambda$127(arrayList3, w, catalog, uiLanguage2, mutableState2, (String) obj6);
                        }
                    };
                    uiLanguage = uiLanguage2;
                    startRestartGroup.updateRememberedValue(obj5);
                    rememberedValue5 = obj5;
                } else {
                    uiLanguage = uiLanguage2;
                    str = "CC(remember):PhotoPanels.kt#9igjgp";
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                UiLanguage uiLanguage4 = uiLanguage;
                String str3 = str;
                ComponentsKt.m8573ValuePickernXUVpJQ("字根", ComponentPanel$caption, arrayList6, null, z, null, false, false, null, 0, null, false, (Function1) rememberedValue5, startRestartGroup, i5 | 12582918, 0, 3944);
                List<PenStroke> list = w.getComponentSamples().get(item3.getId());
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                String ComponentPanel$tr = ComponentPanel$tr(catalog, uiLanguage4, item3.getGroup());
                String display = item3.getDisplay();
                if (StringsKt.isBlank(display)) {
                    display = ComponentPanel$itemLabel(catalog, uiLanguage4, item3);
                }
                LocalizedUiKt.m8673UiTextIbK3jfQ(ComponentPanel$tr + " · " + ((Object) display) + " · " + ComponentPanel$tr(catalog, uiLanguage4, list.isEmpty() ? "未录入" : "已录入 " + list.size() + " 笔"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodySmall(), false, startRestartGroup, 0, 12582912, 65534);
                InkPreview(list, TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(180.0f)), "component_ink_preview"), null, startRestartGroup, 48, 4);
                Composer composer4 = startRestartGroup;
                Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "retry_component_sync");
                ComposerKt.sourceInformationMarkerStart(composer4, 43582344, str3);
                fontWorkspace = w;
                boolean changedInstance2 = composer4.changedInstance(fontWorkspace);
                Object rememberedValue6 = composer4.rememberedValue();
                if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhotoPanelsKt.ComponentPanel$lambda$131$lambda$130(FontWorkspace.this);
                        }
                    };
                    composer4.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                z2 = z;
                ComponentsKt.SecondaryButton("重试同步", testTag, false, z2, (Function0) rememberedValue6, composer4, ((i4 << 6) & 7168) | 54, 4);
                composer3 = composer4;
            } else {
                fontWorkspace = w;
                startRestartGroup.startReplaceGroup(1339047730);
                composer3 = startRestartGroup;
            }
            composer3.endReplaceGroup();
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            fontWorkspace = w;
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    return PhotoPanelsKt.ComponentPanel$lambda$132(FontWorkspace.this, z2, i, (Composer) obj6, ((Integer) obj7).intValue());
                }
            });
        }
    }

    private static final String ComponentPanel$lambda$108(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String ComponentPanel$lambda$112(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ComponentPanel$tr(UiCatalog uiCatalog, UiLanguage uiLanguage, String str) {
        return uiCatalog.translate(str, uiLanguage);
    }

    private static final String ComponentPanel$itemLabel(UiCatalog uiCatalog, UiLanguage uiLanguage, ComponentComposer.Item item) {
        return componentUiLabel(item, new PhotoPanelsKt$ComponentPanel$itemLabel$1(uiCatalog, uiLanguage));
    }

    static final CharSequence ComponentPanel$lambda$118$lambda$117(UiCatalog uiCatalog, UiLanguage uiLanguage, FontWorkspace fontWorkspace, Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        String str = (String) entry.getKey();
        List list = (List) entry.getValue();
        String ComponentPanel$tr = ComponentPanel$tr(uiCatalog, uiLanguage, str);
        List list2 = list;
        int i = 0;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (fontWorkspace.getComponentSamples().containsKey(((ComponentComposer.Item) it.next()).getId()) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return ComponentPanel$tr + " " + i + " / " + list.size();
    }

    static final Unit ComponentPanel$lambda$122$lambda$121(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    private static final String ComponentPanel$caption(FontWorkspace fontWorkspace, UiCatalog uiCatalog, UiLanguage uiLanguage, ComponentComposer.Item item) {
        return ComponentPanel$itemLabel(uiCatalog, uiLanguage, item) + " · " + ComponentPanel$tr(uiCatalog, uiLanguage, fontWorkspace.getComponentSamples().containsKey(item.getId()) ? "已录入" : item.getRequired() ? "必录" : "可选");
    }

    static final Unit ComponentPanel$lambda$128$lambda$127(List list, FontWorkspace fontWorkspace, UiCatalog uiCatalog, UiLanguage uiLanguage, MutableState mutableState, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ComponentComposer.Item item = (ComponentComposer.Item) it.next();
            if (Intrinsics.areEqual(ComponentPanel$caption(fontWorkspace, uiCatalog, uiLanguage, item), label)) {
                mutableState.setValue(item.getId());
                return Unit.INSTANCE;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    static final Unit ComponentPanel$lambda$131$lambda$130(FontWorkspace fontWorkspace) {
        if (fontWorkspace.getCapturing()) {
            fontWorkspace.retryCapture();
        } else {
            fontWorkspace.openComponents();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void QrPreview(final java.lang.String r22, final java.lang.String r23, androidx.compose.p000ui.Modifier r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.PhotoPanelsKt.QrPreview(java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File templateFile(Context context) {
        File file = new File(context.getCacheDir(), "paper-capture-template.pdf");
        if (file.exists()) {
            return file;
        }
        FileOutputStream open = context.getAssets().open("fonts/paper-capture-template.pdf");
        try {
            InputStream inputStream = open;
            open = new FileOutputStream(file);
            try {
                Intrinsics.checkNotNull(inputStream);
                ByteStreamsKt.copyTo$default(inputStream, open, 0, 2, null);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(open, null);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(open, null);
                return file;
            } finally {
            }
        } finally {
        }
    }

    private static final void PaperTemplatePanel(final FontWorkspace fontWorkspace, final int i, boolean z, Composer composer, final int i2) {
        int i3;
        String str;
        int i4;
        Composer composer2;
        final boolean z2 = z;
        Composer startRestartGroup = composer.startRestartGroup(1797382006);
        ComposerKt.sourceInformation(startRestartGroup, "C(PaperTemplatePanel)N(w,page,enabled)171@13030L7,171@13048L24,172@13182L283,172@13090L375,173@13517L658,173@13485L690,183@14364L687:PhotoPanels.kt#z4vgs6");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(fontWorkspace) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1797382006, i3, -1, "com.example.xie.workbench.fonts.PaperTemplatePanel (PhotoPanels.kt:170)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ActivityResultContracts.CreateDocument createDocument = new ActivityResultContracts.CreateDocument("application/pdf");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 707263633, "CC(remember):PhotoPanels.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(coroutineScope) | startRestartGroup.changedInstance(context) | startRestartGroup.changedInstance(fontWorkspace);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PhotoPanelsKt.PaperTemplatePanel$lambda$142$lambda$141(CoroutineScope.this, context, fontWorkspace, (Uri) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(createDocument, (Function1) rememberedValue2, startRestartGroup, 0);
            Integer valueOf = Integer.valueOf(i);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 707274728, "CC(remember):PhotoPanels.kt#9igjgp");
            int i5 = i3 & 112;
            boolean changedInstance2 = (i5 == 32) | startRestartGroup.changedInstance(context) | startRestartGroup.changedInstance(fontWorkspace);
            PhotoPanelsKt$PaperTemplatePanel$preview$2$1 rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new PhotoPanelsKt$PaperTemplatePanel$preview$2$1(fontWorkspace, context, i, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Bitmap PaperTemplatePanel$lambda$144 = PaperTemplatePanel$lambda$144(SnapshotStateKt.produceState((Object) null, valueOf, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, i5 | 6));
            if (PaperTemplatePanel$lambda$144 == null) {
                startRestartGroup.startReplaceGroup(451331585);
                startRestartGroup.endReplaceGroup();
                composer2 = startRestartGroup;
                i4 = 0;
                str = "CC(remember):PhotoPanels.kt#9igjgp";
            } else {
                startRestartGroup.startReplaceGroup(451331586);
                ComposerKt.sourceInformation(startRestartGroup, "*182@14257L27,182@14193L165");
                str = "CC(remember):PhotoPanels.kt#9igjgp";
                i4 = 0;
                ImageKt.m950Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(PaperTemplatePanel$lambda$144), LocalizedUiKt.uiText("第" + (i + 1) + "页原版纸笔模板", startRestartGroup, 0), TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(240.0f)), "paper_template_preview"), null, null, 0.0f, null, 0, startRestartGroup, KyberEngine.KyberPolyBytes, Imgcodecs.IMWRITE_PNG_ALL_FILTERS);
                composer2 = startRestartGroup;
                composer2.endReplaceGroup();
            }
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i4));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            final RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1934400895, "C184@14489L31,184@14427L93,185@14588L457,185@14529L516:PhotoPanels.kt#z4vgs6");
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, -768882567, str);
            boolean changedInstance3 = composer2.changedInstance(rememberLauncherForActivityResult);
            Object rememberedValue4 = composer2.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.PaperTemplatePanel$lambda$152$lambda$147$lambda$146(ManagedActivityResultLauncher.this);
                    }
                };
                composer2.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            int i6 = ((i3 << 3) & 7168) | 6;
            startRestartGroup = composer2;
            ComponentsKt.SecondaryButton("下载5页PDF", weight$default, false, z2, (Function0) rememberedValue4, startRestartGroup, i6, 4);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -768878973, str);
            boolean changedInstance4 = startRestartGroup.changedInstance(context) | startRestartGroup.changedInstance(fontWorkspace);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhotoPanelsKt.PaperTemplatePanel$lambda$152$lambda$151$lambda$150(RowScope.this, context, fontWorkspace);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            Function0 function0 = (Function0) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            z2 = z;
            ComponentsKt.SecondaryButton("打印模板", weight$default2, false, z2, function0, startRestartGroup, i6, 4);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPanelsKt.PaperTemplatePanel$lambda$153(FontWorkspace.this, i, z2, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PaperTemplatePanel$lambda$142$lambda$141(CoroutineScope coroutineScope, Context context, FontWorkspace fontWorkspace, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PhotoPanelsKt$PaperTemplatePanel$download$1$1$1(context, uri, fontWorkspace, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit PaperTemplatePanel$lambda$152$lambda$147$lambda$146(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch("纸笔采集模板.pdf");
        return Unit.INSTANCE;
    }

    static final Unit PaperTemplatePanel$lambda$152$lambda$151$lambda$150(RowScope rowScope, Context context, FontWorkspace fontWorkspace) {
        Object m8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = context.getSystemService(PDWindowsLaunchParams.OPERATION_PRINT);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.print.PrintManager");
            m8696constructorimpl = Result.m8696constructorimpl(((PrintManager) systemService).print("纸笔采集模板", new PaperTemplatePrintAdapter(context, templateFile(context)), new PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4.asLandscape()).setMinMargins(PrintAttributes.Margins.NO_MARGINS).setDuplexMode(1).build()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(m8696constructorimpl);
        if (m8699exceptionOrNullimpl != null) {
            fontWorkspace.fail("无法打开打印：" + m8699exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    private static final Bitmap ArticlePhotoPreview$lambda$36(State<Bitmap> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoSample PhotoReviewPanel$lambda$65(State<PhotoSample> state) {
        return state.getValue();
    }

    private static final Bitmap PaperTemplatePanel$lambda$144(State<Bitmap> state) {
        return state.getValue();
    }
}
