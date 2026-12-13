package com.example.xie.workbench;

import android.content.res.Configuration;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.focus.FocusRequester;
import androidx.compose.p000ui.focus.FocusRequesterModifierKt;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.LiveRegionMode;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.KeyboardType;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.text.style.TextOverflow;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.google.android.gms.actions.SearchIntents;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: FontSelectionSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a-\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0007¢\u0006\u0002\u0010\r\u001a\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010\u0013\u001aq\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003¢\u0006\u0002\u0010\"\u001ai\u0010#\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u001cH\u0003¢\u0006\u0002\u0010+\u001a#\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003¢\u0006\u0002\u0010.\u001a)\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u001c2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001fH\u0003¢\u0006\u0002\u00101\u001a1\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00192\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u001fH\u0003¢\u0006\u0002\u00107\u001a\r\u00108\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010\u0013\u001a\u001b\u00109\u001a\u00020\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003¢\u0006\u0002\u0010;\u001a?\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00192\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003¢\u0006\u0002\u0010A\" \u0010\u0000\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B²\u0006\u0010\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\u0019X\u008a\u008e\u0002"}, m444d2 = {"FontRowsSaver", "Landroidx/compose/runtime/saveable/Saver;", "", "Lcom/example/xie/workbench/FontSelectionRow;", "", "FontSelectionSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "onImportFont", "Lkotlin/Function0;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SelectedHeading", "count", "", "(ILandroidx/compose/runtime/Composer;I)V", "SelectedTableHeader", "(Landroidx/compose/runtime/Composer;I)V", "SelectedFontRow", "row", "errors", "Lcom/example/xie/workbench/FontRowErrors;", "stackedFields", "", "focusRequesters", "", "", "Landroidx/compose/ui/focus/FocusRequester;", "onPriority", "Lkotlin/Function1;", "onSize", "onRemove", "(Lcom/example/xie/workbench/FontSelectionRow;Lcom/example/xie/workbench/FontRowErrors;ZLjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FontNumberInput", "field", "value", "invalid", "modifier", "Landroidx/compose/ui/Modifier;", "onChange", AnnotatedPrivateKey.LABEL, "(Lcom/example/xie/workbench/FontSelectionRow;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "RemoveFontButton", "name", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FontSearch", SearchIntents.EXTRA_QUERY, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "AvailableFontRow", "font", "Lcom/example/xie/workbench/BundledFont;", "checked", "onChecked", "(Lcom/example/xie/workbench/BundledFont;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "EmptyFontSelection", "NoFontResults", "onClear", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FontSelectionFooter", "stacked", "onImport", "onCancel", "onConfirm", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "rows", "submitted", "discard"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontSelectionSheetKt {
    private static final Saver<List<FontSelectionRow>, Object> FontRowsSaver = ListSaverKt.listSaver(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return FontSelectionSheetKt.FontRowsSaver$lambda$1((SaverScope) obj, (List) obj2);
        }
    }, new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FontSelectionSheetKt.FontRowsSaver$lambda$3((List) obj);
        }
    });

    static final Unit AvailableFontRow$lambda$116(BundledFont bundledFont, boolean z, Function1 function1, int i, Composer composer, int i2) {
        AvailableFontRow(bundledFont, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EmptyFontSelection$lambda$117(int i, Composer composer, int i2) {
        EmptyFontSelection(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontNumberInput$lambda$106(FontSelectionRow fontSelectionRow, String str, String str2, boolean z, Modifier modifier, Map map, Function1 function1, String str3, int i, int i2, Composer composer, int i3) {
        FontNumberInput(fontSelectionRow, str, str2, z, modifier, map, function1, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FontSearch$lambda$113(String str, Function1 function1, int i, Composer composer, int i2) {
        FontSearch(str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontSelectionFooter$lambda$122(boolean z, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        FontSelectionFooter(z, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontSelectionSheet$lambda$91(WorkbenchState workbenchState, CreationMode creationMode, Function0 function0, int i, int i2, Composer composer, int i3) {
        FontSelectionSheet(workbenchState, creationMode, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit NoFontResults$lambda$119(Function0 function0, int i, Composer composer, int i2) {
        NoFontResults(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit RemoveFontButton$lambda$109(String str, Function0 function0, int i, Composer composer, int i2) {
        RemoveFontButton(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SelectedFontRow$lambda$100(FontSelectionRow fontSelectionRow, FontRowErrors fontRowErrors, boolean z, Map map, Function1 function1, Function1 function2, Function0 function0, int i, Composer composer, int i2) {
        SelectedFontRow(fontSelectionRow, fontRowErrors, z, map, function1, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SelectedHeading$lambda$93(int i, int i2, Composer composer, int i3) {
        SelectedHeading(i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit SelectedTableHeader$lambda$95(int i, Composer composer, int i2) {
        SelectedTableHeader(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final List FontRowsSaver$lambda$1(SaverScope listSaver, List rows) {
        Intrinsics.checkNotNullParameter(listSaver, "$this$listSaver");
        Intrinsics.checkNotNullParameter(rows, "rows");
        ArrayList arrayList = new ArrayList();
        Iterator it = rows.iterator();
        while (it.hasNext()) {
            FontSelectionRow fontSelectionRow = (FontSelectionRow) it.next();
            CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new String[]{fontSelectionRow.getName(), fontSelectionRow.getPriority(), fontSelectionRow.getSizePercent()}));
        }
        return arrayList;
    }

    static final List FontRowsSaver$lambda$3(List values) {
        Intrinsics.checkNotNullParameter(values, "values");
        List<List> listChunked = CollectionsKt.chunked(values, 3);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
        for (List list : listChunked) {
            arrayList.add(new FontSelectionRow((String) list.get(0), (String) list.get(1), (String) list.get(2)));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02bc A[LOOP:1: B:98:0x02b6->B:100:0x02bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x02eb A[LOOP:2: B:102:0x02e5->B:104:0x02eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x034f A[LOOP:3: B:106:0x0349->B:108:0x034f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x0395  */
    /* JADX WARN: Code duplicated, block: B:117:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:118:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:124:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:127:0x0415  */
    /* JADX WARN: Code duplicated, block: B:128:0x041a  */
    /* JADX WARN: Code duplicated, block: B:131:0x041f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0463  */
    /* JADX WARN: Code duplicated, block: B:138:0x0490  */
    /* JADX WARN: Code duplicated, block: B:140:0x04de  */
    /* JADX WARN: Code duplicated, block: B:143:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:145:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:148:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec A[LOOP:4: B:53:0x00e6->B:55:0x00ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0123  */
    /* JADX WARN: Code duplicated, block: B:64:0x014a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0175  */
    /* JADX WARN: Code duplicated, block: B:70:0x019c  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x023b  */
    /* JADX WARN: Code duplicated, block: B:93:0x026d  */
    /* JADX WARN: Code duplicated, block: B:96:0x028e A[LOOP:0: B:94:0x0288->B:96:0x028e, LOOP_END] */
    public static final void FontSelectionSheet(WorkbenchState workbenchState, final CreationMode mode, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Function0<Unit> function1;
        boolean z;
        Composer composer2;
        final Function0<Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function0<Unit> function3;
        boolean z2;
        ArrayList arrayListRememberedValue;
        ArrayList arrayList;
        Iterator<T> it;
        final List list;
        boolean zChangedInstance;
        Object objRememberedValue;
        final MutableState mutableStateRememberSaveable;
        Object objRememberedValue2;
        final MutableState mutableState;
        Object objRememberedValue3;
        final MutableState mutableState2;
        Object objRememberedValue4;
        final MutableState mutableState3;
        Map<String, FontRowErrors> mapEmptyMap;
        final String strSelectionError;
        boolean zChanged;
        Object objRememberedValue5;
        Object objRememberedValue6;
        boolean zChanged2;
        LinkedHashMap linkedHashMapRememberedValue;
        ArrayList arrayList2;
        Iterator<T> it2;
        ArrayList arrayList3;
        Iterator it3;
        ArrayList arrayList4;
        Iterator it4;
        LinkedHashMap linkedHashMap;
        boolean zChanged3;
        Object objRememberedValue7;
        Object objConsume;
        final boolean z3;
        Object objConsume2;
        final boolean z4;
        NoteDemoStep noteDemoStep;
        NoteDemoScene scene;
        boolean zChanged4;
        Object objRememberedValue8;
        Object objRememberedValue9;
        final WorkbenchState state = workbenchState;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(-468649390);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontSelectionSheet)N(state,mode,onImportFont)44@2030L2,45@2054L82,46@2204L27,46@2153L78,47@2272L22,47@2249L45,48@2333L25,48@2316L42,49@2395L25,49@2378L42,53@2663L68,54@2760L23,55@2811L23,56@2864L23,57@2904L24,58@2955L211,62@3185L63,68@3518L7,70@3675L7,71@3768L7,72@3877L7405,72@3810L7472:FontSelectionSheet.kt#o00eoc");
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599506932, "CC(remember):FontSelectionSheet.kt#9igjgp");
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function3 = (Function0) objRememberedValue9;
                } else {
                    function3 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-468649390, i3, -1, "com.example.xie.workbench.FontSelectionSheet (FontSelectionSheet.kt:44)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599507780, "CC(remember):FontSelectionSheet.kt#9igjgp");
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z2 || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                    List<FontChoice> fontChoices = ((EditorDraft) MapsKt.getValue(state.getDrafts(), mode)).getFontChoices();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fontChoices, 10));
                    it = fontChoices.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new FontSelectionRow((FontChoice) it.next()));
                    }
                    arrayListRememberedValue = arrayList;
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                }
                list = (List) arrayListRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Object[] objArr = {mode};
                Saver<List<FontSelectionRow>, Object> saver = FontRowsSaver;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599512525, "CC(remember):FontSelectionSheet.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(list);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(list, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableStateRememberSaveable = RememberSaveableKt.rememberSaveable(objArr, (Saver) saver, (Function0) objRememberedValue, composerStartRestartGroup, 0);
                Object[] objArr2 = {mode};
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599514696, "CC(remember):FontSelectionSheet.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
                Object[] objArr3 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599516651, "CC(remember):FontSelectionSheet.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
                Object[] objArr4 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599518635, "CC(remember):FontSelectionSheet.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                if (FontSelectionSheet$lambda$17(mutableState2)) {
                    mapEmptyMap = FontSelectionForm.INSTANCE.errors(FontSelectionSheet$lambda$9(mutableStateRememberSaveable));
                } else {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                if (FontSelectionSheet$lambda$17(mutableState2)) {
                    strSelectionError = FontSelectionForm.INSTANCE.selectionError(FontSelectionSheet$lambda$9(mutableStateRememberSaveable));
                } else {
                    strSelectionError = null;
                }
                int fontCatalogVersion = state.getFontCatalogVersion();
                String strFontSelectionSheet$lambda$13 = FontSelectionSheet$lambda$13(mutableState);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599527254, "CC(remember):FontSelectionSheet.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(strFontSelectionSheet$lambda$13) | composerStartRestartGroup.changed(fontCatalogVersion);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = BundledFontCatalog.INSTANCE.search(FontSelectionSheet$lambda$13(mutableState));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final List list2 = (List) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                final LazyListState lazyListStateRememberLazyListState2 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                final LazyListState lazyListStateRememberLazyListState3 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599536741, "CC(remember):FontSelectionSheet.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(fontCatalogVersion);
                linkedHashMapRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || linkedHashMapRememberedValue == Composer.INSTANCE.getEmpty()) {
                    List<BundledFont> fonts = BundledFontCatalog.INSTANCE.getFonts();
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(fonts, 10));
                    it2 = fonts.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((BundledFont) it2.next()).getName());
                    }
                    ArrayList arrayList5 = arrayList2;
                    List list3 = list;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((FontSelectionRow) it3.next()).getName());
                    }
                    List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList5, (Iterable) arrayList3));
                    arrayList4 = new ArrayList();
                    for (it4 = listDistinct.iterator(); it4.hasNext(); it4 = it4) {
                        String str = (String) it4.next();
                        CollectionsKt.addAll(arrayList4, CollectionsKt.listOf((Object[]) new String[]{str + "_priority", str + "_size"}));
                    }
                    ArrayList arrayList6 = arrayList4;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList6, 10)), 16));
                    for (Object obj : arrayList6) {
                        linkedHashMap.put(obj, new FocusRequester());
                    }
                    linkedHashMapRememberedValue = linkedHashMap;
                    composerStartRestartGroup.updateRememberedValue(linkedHashMapRememberedValue);
                }
                final Map map = (Map) linkedHashMapRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599543953, "CC(remember):FontSelectionSheet.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(mutableStateRememberSaveable) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(state);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontSelectionSheetKt.FontSelectionSheet$lambda$30$lambda$29(list, state, mutableStateRememberSaveable, mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                final Function0 function4 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (((Density) objConsume).getFontScale() > 1.3f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                objConsume2 = composerStartRestartGroup.consume(localConfiguration);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (C1364Dp.m8148compareTo0680j_4(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(((Configuration) objConsume2).screenHeightDp) * 0.95f), C1364Dp.m8149constructorimpl(510.0f)) >= 0 || z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localNoteDemo);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                noteDemoStep = (NoteDemoStep) objConsume3;
                if (noteDemoStep != null) {
                    scene = noteDemoStep.getScene();
                } else {
                    scene = null;
                }
                boolean z5 = scene == NoteDemoScene.FONTS;
                float fM8149constructorimpl = C1364Dp.m8149constructorimpl(680.0f);
                final Map<String, FontRowErrors> map2 = mapEmptyMap;
                final boolean z6 = z5;
                Function3 function5 = new Function3() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return FontSelectionSheetKt.FontSelectionSheet$lambda$82(z6, z4, lazyListStateRememberLazyListState2, mutableStateRememberSaveable, map2, map, mutableState, list2, state, mode, mutableState2, coroutineScope, lazyListStateRememberLazyListState, function4, lazyListStateRememberLazyListState3, strSelectionError, z3, function3, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                };
                state = state;
                Function0<Unit> function6 = function3;
                composer2 = composerStartRestartGroup;
                NoteDemoControlsKt.m8614WorkbenchModalSheetuFdPcIQ(function4, fM8149constructorimpl, ComposableLambdaKt.rememberComposableLambda(65046654, true, function5, composer2, 54), composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0);
                if (FontSelectionSheet$lambda$21(mutableState3)) {
                    composer2.startReplaceGroup(1414050757);
                    ComposerKt.sourceInformation(composer2, "171@11331L19,172@11405L87,173@11518L52,171@11300L299");
                    long jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
                    ComposerKt.sourceInformationMarkerStart(composer2, 599804581, "CC(remember):FontSelectionSheet.kt#9igjgp");
                    zChanged4 = composer2.changed(mutableState3);
                    objRememberedValue8 = composer2.rememberedValue();
                    if (zChanged4 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontSelectionSheetKt.FontSelectionSheet$lambda$84$lambda$83(mutableState3);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue8, ComposableLambdaKt.rememberComposableLambda(-1405181153, true, new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FontSelectionSheetKt.FontSelectionSheet$lambda$87(mutableState3, state, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(41399713, true, new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FontSelectionSheetKt.FontSelectionSheet$lambda$90(mutableState3, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$1487980579$app(), null, null, jM8567getSurface0d7_KjU, 0L, 0L, 0L, 0.0f, null, composer2, 100863024, 0, 16084);
                    composer2 = composer2;
                } else {
                    composer2.startReplaceGroup(1402830896);
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function6;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function2 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FontSelectionSheetKt.FontSelectionSheet$lambda$91(state, mode, function2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        function1 = function0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599506932, "CC(remember):FontSelectionSheet.kt#9igjgp");
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function3 = (Function0) objRememberedValue9;
            } else {
                function3 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-468649390, i3, -1, "com.example.xie.workbench.FontSelectionSheet (FontSelectionSheet.kt:44)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599507780, "CC(remember):FontSelectionSheet.kt#9igjgp");
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2) {
                List<FontChoice> fontChoices2 = ((EditorDraft) MapsKt.getValue(state.getDrafts(), mode)).getFontChoices();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fontChoices2, 10));
                it = fontChoices2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new FontSelectionRow((FontChoice) it.next()));
                }
                arrayListRememberedValue = arrayList;
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            } else {
                List<FontChoice> fontChoices3 = ((EditorDraft) MapsKt.getValue(state.getDrafts(), mode)).getFontChoices();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fontChoices3, 10));
                it = fontChoices3.iterator();
                while (it.hasNext()) {
                    arrayList.add(new FontSelectionRow((FontChoice) it.next()));
                }
                arrayListRememberedValue = arrayList;
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            }
            list = (List) arrayListRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Object[] objArr5 = {mode};
            Saver<List<FontSelectionRow>, Object> saver2 = FontRowsSaver;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599512525, "CC(remember):FontSelectionSheet.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(list);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(list, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(list, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableStateRememberSaveable = RememberSaveableKt.rememberSaveable(objArr5, (Saver) saver2, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            Object[] objArr6 = {mode};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599514696, "CC(remember):FontSelectionSheet.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr6, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            Object[] objArr7 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599516651, "CC(remember):FontSelectionSheet.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr7, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
            Object[] objArr8 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599518635, "CC(remember):FontSelectionSheet.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr8, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
            if (FontSelectionSheet$lambda$17(mutableState2)) {
                mapEmptyMap = FontSelectionForm.INSTANCE.errors(FontSelectionSheet$lambda$9(mutableStateRememberSaveable));
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            if (FontSelectionSheet$lambda$17(mutableState2)) {
                strSelectionError = FontSelectionForm.INSTANCE.selectionError(FontSelectionSheet$lambda$9(mutableStateRememberSaveable));
            } else {
                strSelectionError = null;
            }
            int fontCatalogVersion2 = state.getFontCatalogVersion();
            String strFontSelectionSheet$lambda$14 = FontSelectionSheet$lambda$13(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599527254, "CC(remember):FontSelectionSheet.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(strFontSelectionSheet$lambda$14) | composerStartRestartGroup.changed(fontCatalogVersion2);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue5 = BundledFontCatalog.INSTANCE.search(FontSelectionSheet$lambda$13(mutableState));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = BundledFontCatalog.INSTANCE.search(FontSelectionSheet$lambda$13(mutableState));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final List list4 = (List) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LazyListState lazyListStateRememberLazyListState4 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            final LazyListState lazyListStateRememberLazyListState5 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            final LazyListState lazyListStateRememberLazyListState6 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599536741, "CC(remember):FontSelectionSheet.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(fontCatalogVersion2);
            linkedHashMapRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                List<BundledFont> fonts2 = BundledFontCatalog.INSTANCE.getFonts();
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(fonts2, 10));
                it2 = fonts2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((BundledFont) it2.next()).getName());
                }
                ArrayList arrayList7 = arrayList2;
                List list5 = list;
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                it3 = list5.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((FontSelectionRow) it3.next()).getName());
                }
                List listDistinct2 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList7, (Iterable) arrayList3));
                arrayList4 = new ArrayList();
                while (it4.hasNext()) {
                    String str2 = (String) it4.next();
                    CollectionsKt.addAll(arrayList4, CollectionsKt.listOf((Object[]) new String[]{str2 + "_priority", str2 + "_size"}));
                }
                ArrayList arrayList8 = arrayList4;
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList8, 10)), 16));
                while (r5.hasNext()) {
                    linkedHashMap.put(obj, new FocusRequester());
                }
                linkedHashMapRememberedValue = linkedHashMap;
                composerStartRestartGroup.updateRememberedValue(linkedHashMapRememberedValue);
            } else {
                List<BundledFont> fonts3 = BundledFontCatalog.INSTANCE.getFonts();
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(fonts3, 10));
                it2 = fonts3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((BundledFont) it2.next()).getName());
                }
                ArrayList arrayList9 = arrayList2;
                List list6 = list;
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                it3 = list6.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((FontSelectionRow) it3.next()).getName());
                }
                List listDistinct3 = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList9, (Iterable) arrayList3));
                arrayList4 = new ArrayList();
                while (it4.hasNext()) {
                    String str3 = (String) it4.next();
                    CollectionsKt.addAll(arrayList4, CollectionsKt.listOf((Object[]) new String[]{str3 + "_priority", str3 + "_size"}));
                }
                ArrayList arrayList10 = arrayList4;
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList10, 10)), 16));
                while (r5.hasNext()) {
                    linkedHashMap.put(obj, new FocusRequester());
                }
                linkedHashMapRememberedValue = linkedHashMap;
                composerStartRestartGroup.updateRememberedValue(linkedHashMapRememberedValue);
            }
            final Map map3 = (Map) linkedHashMapRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 599543953, "CC(remember):FontSelectionSheet.kt#9igjgp");
            zChanged3 = composerStartRestartGroup.changed(mutableStateRememberSaveable) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(state);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontSelectionSheetKt.FontSelectionSheet$lambda$30$lambda$29(list, state, mutableStateRememberSaveable, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontSelectionSheetKt.FontSelectionSheet$lambda$30$lambda$29(list, state, mutableStateRememberSaveable, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final Function0 function7 = (Function0) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            objConsume = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (((Density) objConsume).getFontScale() > 1.3f) {
                z3 = true;
            } else {
                z3 = false;
            }
            ProvidableCompositionLocal<Configuration> localConfiguration2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            objConsume2 = composerStartRestartGroup.consume(localConfiguration2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (C1364Dp.m8148compareTo0680j_4(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(((Configuration) objConsume2).screenHeightDp) * 0.95f), C1364Dp.m8149constructorimpl(510.0f)) >= 0) {
                z4 = true;
            } else {
                z4 = true;
            }
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo2 = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localNoteDemo2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            noteDemoStep = (NoteDemoStep) objConsume4;
            if (noteDemoStep != null) {
                scene = noteDemoStep.getScene();
            } else {
                scene = null;
            }
            if (scene == NoteDemoScene.FONTS) {
            }
            float fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(680.0f);
            final Map map4 = mapEmptyMap;
            final boolean z7 = z5;
            Function3 function8 = new Function3() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return FontSelectionSheetKt.FontSelectionSheet$lambda$82(z7, z4, lazyListStateRememberLazyListState5, mutableStateRememberSaveable, map4, map3, mutableState, list4, state, mode, mutableState2, coroutineScope2, lazyListStateRememberLazyListState4, function7, lazyListStateRememberLazyListState6, strSelectionError, z3, function3, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            };
            state = state;
            Function0<Unit> function9 = function3;
            composer2 = composerStartRestartGroup;
            NoteDemoControlsKt.m8614WorkbenchModalSheetuFdPcIQ(function7, fM8149constructorimpl2, ComposableLambdaKt.rememberComposableLambda(65046654, true, function8, composer2, 54), composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0);
            if (FontSelectionSheet$lambda$21(mutableState3)) {
                composer2.startReplaceGroup(1414050757);
                ComposerKt.sourceInformation(composer2, "171@11331L19,172@11405L87,173@11518L52,171@11300L299");
                long jM8567getSurface0d7_KjU2 = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
                ComposerKt.sourceInformationMarkerStart(composer2, 599804581, "CC(remember):FontSelectionSheet.kt#9igjgp");
                zChanged4 = composer2.changed(mutableState3);
                objRememberedValue8 = composer2.rememberedValue();
                if (zChanged4) {
                    objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontSelectionSheetKt.FontSelectionSheet$lambda$84$lambda$83(mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontSelectionSheetKt.FontSelectionSheet$lambda$84$lambda$83(mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue8, ComposableLambdaKt.rememberComposableLambda(-1405181153, true, new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FontSelectionSheetKt.FontSelectionSheet$lambda$87(mutableState3, state, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(41399713, true, new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FontSelectionSheetKt.FontSelectionSheet$lambda$90(mutableState3, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$1487980579$app(), null, null, jM8567getSurface0d7_KjU2, 0L, 0L, 0L, 0.0f, null, composer2, 100863024, 0, 16084);
                composer2 = composer2;
            } else {
                composer2.startReplaceGroup(1402830896);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function9;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function2 = function1;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FontSelectionSheetKt.FontSelectionSheet$lambda$91(state, mode, function2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<FontSelectionRow> FontSelectionSheet$lambda$9(MutableState<List<FontSelectionRow>> mutableState) {
        return mutableState.getValue();
    }

    private static final String FontSelectionSheet$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FontSelectionSheet$lambda$17(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FontSelectionSheet$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean FontSelectionSheet$lambda$21(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FontSelectionSheet$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit FontSelectionSheet$lambda$30$lambda$29(List list, WorkbenchState workbenchState, MutableState mutableState, MutableState mutableState2) {
        if (Intrinsics.areEqual(FontSelectionSheet$lambda$9(mutableState), list)) {
            workbenchState.setSheet(null);
        } else {
            FontSelectionSheet$lambda$22(mutableState2, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FontSelectionSheet$edit(MutableState<List<FontSelectionRow>> mutableState, String str, Function1<? super FontSelectionRow, FontSelectionRow> function1) {
        List<FontSelectionRow> listFontSelectionSheet$lambda$9 = FontSelectionSheet$lambda$9(mutableState);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFontSelectionSheet$lambda$9, 10));
        for (FontSelectionRow fontSelectionRowInvoke : listFontSelectionSheet$lambda$9) {
            if (Intrinsics.areEqual(fontSelectionRowInvoke.getName(), str)) {
                fontSelectionRowInvoke = function1.invoke(fontSelectionRowInvoke);
            }
            arrayList.add(fontSelectionRowInvoke);
        }
        mutableState.setValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FontSelectionSheet$remove(MutableState<List<FontSelectionRow>> mutableState, String str) {
        mutableState.setValue(FontSelectionForm.INSTANCE.toggle(FontSelectionSheet$lambda$9(mutableState), str, false));
    }

    static final Unit FontSelectionSheet$lambda$82(boolean z, final boolean z2, final LazyListState lazyListState, final MutableState mutableState, final Map map, final Map map2, final MutableState mutableState2, final List list, final WorkbenchState workbenchState, final CreationMode creationMode, final MutableState mutableState3, final CoroutineScope coroutineScope, final LazyListState lazyListState2, final Function0 function0, final LazyListState lazyListState3, final String str, final boolean z3, final Function0 function1, ColumnScope WorkbenchModalSheet, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(WorkbenchModalSheet, "$this$WorkbenchModalSheet");
        ComposerKt.sourceInformation(composer, "C73@4023L7253,73@3887L7389:FontSelectionSheet.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(65046654, i, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous> (FontSelectionSheet.kt:73)");
            }
            BoxWithConstraintsKt.BoxWithConstraints(TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), z ? 1.0f : 0.95f)), "font_selection_sheet"), null, false, ComposableLambdaKt.rememberComposableLambda(-1803693484, true, new Function3() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontSelectionSheetKt.FontSelectionSheet$lambda$82$lambda$81(z2, lazyListState, mutableState, map, map2, mutableState2, list, workbenchState, creationMode, mutableState3, coroutineScope, lazyListState2, function0, lazyListState3, str, z3, function1, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontSelectionSheet$lambda$82$lambda$81(final boolean z, final LazyListState lazyListState, final MutableState mutableState, final Map map, final Map map2, final MutableState mutableState2, final List list, final WorkbenchState workbenchState, final CreationMode creationMode, final MutableState mutableState3, final CoroutineScope coroutineScope, final LazyListState lazyListState2, Function0 function0, final LazyListState lazyListState3, String str, boolean z2, Function0 function1, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        String str2;
        Object obj;
        boolean z3;
        final Map map3;
        Object obj2;
        MutableState mutableState4;
        Composer composer2;
        Object obj3;
        Object obj4;
        String str3;
        Object obj5;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C76@4167L7099:FontSelectionSheet.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1803693484, i2, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous>.<anonymous> (FontSelectionSheet.kt:74)");
            }
            boolean z4 = C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C1364Dp.m8149constructorimpl(350.0f)) < 0;
            final float fM8163unboximpl = ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() * 0.34f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(130.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(240.0f)))).m8163unboximpl();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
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
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 980435005, "C77@4216L325,143@9440L1164,161@10621L631:FontSelectionSheet.kt#o00eoc");
            Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(12.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM1449paddingVpY3zN4$default);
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
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1069586337, "C78@4343L81,79@4501L10,79@4445L78:FontSelectionSheet.kt#o00eoc");
            IconButtonKt.IconButton(function0, null, false, null, null, null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$961568972$app(), composer, 1572864, 62);
            LocalizedUiKt.m8673UiTextIbK3jfQ("选择字体", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 6, 0, 196604);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (z) {
                composer.startReplaceGroup(980622740);
                ComposerKt.sourceInformation(composer, "83@4842L1443,82@4593L1692");
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), "font_compact_content");
                PaddingValues paddingValuesM1441PaddingValuesYgX7TsA = PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(18.0f), C1364Dp.m8149constructorimpl(8.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer, -1630926611, "CC(remember):FontSelectionSheet.kt#9igjgp");
                boolean zChanged = composer.changed(mutableState) | composer.changedInstance(map) | composer.changedInstance(map2) | composer.changed(mutableState2) | composer.changedInstance(list);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj5 = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return FontSelectionSheetKt.m141x7d07bd71(list, mutableState, map, map2, mutableState2, (LazyListScope) obj6);
                        }
                    };
                    composer.updateRememberedValue(obj5);
                } else {
                    obj5 = objRememberedValue;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                str2 = "CC(remember):FontSelectionSheet.kt#9igjgp";
                obj = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                z3 = true;
                LazyDslKt.LazyColumn(modifierTestTag, lazyListState, paddingValuesM1441PaddingValuesYgX7TsA, false, horizontalOrVerticalM1317spacedBy0680j_4, null, null, false, null, (Function1) obj5, composer, 24960, Videoio.CAP_PROP_XI_CC_MATRIX_21);
                composer.endReplaceGroup();
                mutableState4 = mutableState;
                map3 = map2;
                obj2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer2 = composer;
            } else {
                str2 = "CC(remember):FontSelectionSheet.kt#9igjgp";
                obj = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                final boolean z5 = z4;
                z3 = true;
                composer.startReplaceGroup(982388872);
                ComposerKt.sourceInformation(composer, "103@6414L2965,103@6331L3048");
                Modifier modifierM1449paddingVpY3zN4$default2 = PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), C1364Dp.m8149constructorimpl(18.0f), 0.0f, 2, null);
                map3 = map2;
                obj2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                mutableState4 = mutableState;
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1759976132, true, new Function3() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj6, Object obj7, Object obj8) {
                        return FontSelectionSheetKt.FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72(list, mutableState2, mutableState, z5, fM8163unboximpl, lazyListState2, map, map3, lazyListState3, (BoxWithConstraintsScope) obj6, (Composer) obj7, ((Integer) obj8).intValue());
                    }
                }, composer, 54);
                composer2 = composer;
                BoxWithConstraintsKt.BoxWithConstraints(modifierM1449paddingVpY3zN4$default2, null, false, composableLambdaRememberComposableLambda, composer2, 3072, 6);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerStart(composer2, -1630779754, str2);
            boolean zChangedInstance = composer2.changedInstance(workbenchState) | composer2.changed(creationMode.ordinal()) | composer2.changed(mutableState4) | composer2.changed(mutableState3) | composer2.changedInstance(coroutineScope) | composer2.changed(z) | composer2.changed(lazyListState) | composer2.changed(lazyListState2) | composer2.changedInstance(map3);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                final MutableState mutableState5 = mutableState4;
                final Map map4 = map3;
                obj4 = null;
                obj3 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontSelectionSheetKt.m159x4089e2e3(workbenchState, creationMode, coroutineScope, mutableState5, mutableState3, z, lazyListState, lazyListState2, map4);
                    }
                };
                composer2.updateRememberedValue(obj3);
            } else {
                obj3 = objRememberedValue2;
                obj4 = null;
            }
            Function0 function2 = (Function0) obj3;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierM1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, z3, obj4), C1364Dp.m8149constructorimpl(18.0f), C1364Dp.m8149constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, obj);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM1448paddingVpY3zN4);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, obj2);
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 642747412, "C166@11190L22,164@11065L169:FontSelectionSheet.kt#o00eoc");
            if (str == null && map.isEmpty()) {
                composer2.startReplaceGroup(632047234);
                composer2.endReplaceGroup();
                str3 = str2;
            } else {
                composer2.startReplaceGroup(642790532);
                ComposerKt.sourceInformation(composer2, "163@10923L10,163@11005L38,162@10822L222");
                String str4 = str == null ? "请修改已选字体中标红的参数" : str;
                long jM8565getRed0d7_KjU = CloudColors.INSTANCE.m8565getRed0d7_KjU();
                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "font_error_summary");
                String str5 = str2;
                ComposerKt.sourceInformationMarkerStart(composer2, -394901146, str5);
                Object objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return FontSelectionSheetKt.m160x4a018022((SemanticsPropertyReceiver) obj6);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str3 = str5;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str4, SemanticsModifierKt.semantics$default(modifierTestTag2, false, (Function1) objRememberedValue3, z3, obj4), jM8565getRed0d7_KjU, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bodySmall, false, composer, KyberEngine.KyberPolyBytes, 0, 196600);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerStart(composer2, -394895242, str3);
            boolean zChangedInstance2 = composer2.changedInstance(workbenchState);
            Object objRememberedValue4 = composer2.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontSelectionSheetKt.m161x73cae5a6(workbenchState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            FontSelectionFooter(z2, function1, (Function0) objRememberedValue4, function2, composer2, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47 */
    static final Unit m141x7d07bd71(final List list, final MutableState mutableState, final Map map, final Map map2, final MutableState mutableState2, LazyListScope LazyColumn) {
        LazyListScope lazyListScope;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, "selected_heading", null, ComposableLambdaKt.composableLambdaInstance(1612943674, true, new Function3() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return FontSelectionSheetKt.m142x27a71cea(mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, null);
        if (FontSelectionSheet$lambda$9(mutableState).isEmpty()) {
            lazyListScope = LazyColumn;
            LazyListScope.item$default(lazyListScope, "empty_selection", null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.m8592getLambda$1481947499$app(), 2, null);
        } else {
            lazyListScope = LazyColumn;
        }
        final List<FontSelectionRow> listFontSelectionSheet$lambda$9 = FontSelectionSheet$lambda$9(mutableState);
        final Function1 function1 = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FontSelectionSheetKt.m143x27a71ceb((FontSelectionRow) obj);
            }
        };
        final C1884xa03363c7 c1884xa03363c7 = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(FontSelectionRow fontSelectionRow) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((FontSelectionRow) obj);
            }
        };
        LazyColumn.items(listFontSelectionSheet$lambda$9.size(), new Function1<Integer, Object>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(listFontSelectionSheet$lambda$9.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return c1884xa03363c7.invoke(listFontSelectionSheet$lambda$9.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final FontSelectionRow fontSelectionRow = (FontSelectionRow) listFontSelectionSheet$lambda$9.get(i);
                composer.startReplaceGroup(1153992747);
                ComposerKt.sourceInformation(composer, "CN(row)*87@5234L364,87@5135L463:FontSelectionSheet.kt#o00eoc");
                long jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
                RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(16.0f));
                BorderStroke borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                final Map map3 = map;
                final Map map4 = map2;
                final MutableState mutableState3 = mutableState;
                SurfaceKt.m3198SurfaceT9BRK9s(null, roundedCornerShapeM1755RoundedCornerShape0680j_4, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(694304430, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$2$1$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C89@5382L61,90@5481L64,90@5547L20,88@5268L300:FontSelectionSheet.kt#o00eoc");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(694304430, i4, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontSelectionSheet.kt:88)");
                        }
                        FontSelectionRow fontSelectionRow2 = fontSelectionRow;
                        FontRowErrors fontRowErrors = map3.get(fontSelectionRow2.getName());
                        Map<String, FocusRequester> map5 = map4;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1506631147, "CC(remember):FontSelectionSheet.kt#9igjgp");
                        boolean zChanged = composer2.changed(mutableState3) | composer2.changed(fontSelectionRow);
                        final FontSelectionRow fontSelectionRow3 = fontSelectionRow;
                        final MutableState<List<FontSelectionRow>> mutableState4 = mutableState3;
                        Object objRememberedValue = composer2.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (Function1) new Function1<String, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$2$1$3$1$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                                    invoke2(str);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(final String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    FontSelectionSheetKt.FontSelectionSheet$edit(mutableState4, fontSelectionRow3.getName(), new Function1<FontSelectionRow, FontSelectionRow>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$2$1$3$1$1$1.1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final FontSelectionRow invoke(FontSelectionRow current) {
                                            Intrinsics.checkNotNullParameter(current, "current");
                                            return FontSelectionRow.copy$default(current, null, it, null, 5, null);
                                        }
                                    });
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        Function1 function2 = (Function1) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1506634318, "CC(remember):FontSelectionSheet.kt#9igjgp");
                        boolean zChanged2 = composer2.changed(mutableState3) | composer2.changed(fontSelectionRow);
                        final FontSelectionRow fontSelectionRow4 = fontSelectionRow;
                        final MutableState<List<FontSelectionRow>> mutableState5 = mutableState3;
                        Object objRememberedValue2 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (Function1) new Function1<String, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$2$1$3$1$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                                    invoke2(str);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(final String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    FontSelectionSheetKt.FontSelectionSheet$edit(mutableState5, fontSelectionRow4.getName(), new Function1<FontSelectionRow, FontSelectionRow>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$2$1$3$1$2$1.1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final FontSelectionRow invoke(FontSelectionRow current) {
                                            Intrinsics.checkNotNullParameter(current, "current");
                                            return FontSelectionRow.copy$default(current, null, null, it, 3, null);
                                        }
                                    });
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        Function1 function3 = (Function1) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1506636386, "CC(remember):FontSelectionSheet.kt#9igjgp");
                        boolean zChanged3 = composer2.changed(mutableState3) | composer2.changed(fontSelectionRow);
                        final FontSelectionRow fontSelectionRow5 = fontSelectionRow;
                        final MutableState<List<FontSelectionRow>> mutableState6 = mutableState3;
                        Object objRememberedValue3 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$2$1$3$1$3$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    FontSelectionSheetKt.FontSelectionSheet$remove(mutableState6, fontSelectionRow5.getName());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        FontSelectionSheetKt.SelectedFontRow(fontSelectionRow2, fontRowErrors, true, map5, function2, function3, (Function0) objRememberedValue3, composer2, KyberEngine.KyberPolyBytes);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 14156160, 57);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(lazyListScope, "search", null, ComposableLambdaKt.composableLambdaInstance(2110053489, true, new Function3() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return FontSelectionSheetKt.m144x27a71cef(mutableState2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, null);
        LazyListScope.item$default(LazyColumn, "available_heading", null, ComposableLambdaKt.composableLambdaInstance(-1946047374, true, new Function3() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return FontSelectionSheetKt.m146x27a71cf0(list, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, null);
        if (list.isEmpty()) {
            LazyListScope.item$default(LazyColumn, "empty_results", null, ComposableLambdaKt.composableLambdaInstance(37005068, true, new Function3() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda49
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontSelectionSheetKt.m147x27a71d08(mutableState2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 2, null);
        }
        final Function1 function2 = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda50
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FontSelectionSheetKt.m149x27a71d09((BundledFont) obj);
            }
        };
        final C1888xa03363cb c1888xa03363cb = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$$inlined$items$default$5
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(BundledFont bundledFont) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((BundledFont) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$$inlined$items$default$6
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function2.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$$inlined$items$default$7
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return c1888xa03363cb.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$$inlined$items$default$8
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                boolean z = true;
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final BundledFont bundledFont = (BundledFont) list.get(i);
                composer.startReplaceGroup(-1087494999);
                ComposerKt.sourceInformation(composer, "CN(font)*97@6105L132,97@6047L190:FontSelectionSheet.kt#o00eoc");
                List listFontSelectionSheet$lambda$10 = FontSelectionSheetKt.FontSelectionSheet$lambda$9(mutableState);
                if (!(listFontSelectionSheet$lambda$10 instanceof Collection) || !listFontSelectionSheet$lambda$10.isEmpty()) {
                    Iterator it = listFontSelectionSheet$lambda$10.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (!Intrinsics.areEqual(((FontSelectionRow) it.next()).getName(), bundledFont.getName()));
                } else {
                    z = false;
                    break;
                }
                ComposerKt.sourceInformationMarkerStart(composer, 2043131296, "CC(remember):FontSelectionSheet.kt#9igjgp");
                boolean zChanged = composer.changed(mutableState) | composer.changed(bundledFont);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState3 = mutableState;
                    objRememberedValue = (Function1) new Function1<Boolean, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$2$1$8$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean z2) {
                            mutableState3.setValue(FontSelectionForm.INSTANCE.toggle(FontSelectionSheetKt.FontSelectionSheet$lambda$9(mutableState3), bundledFont.getName(), z2));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                FontSelectionSheetKt.AvailableFontRow(bundledFont, z, (Function1) objRememberedValue, composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$lambda$33 */
    static final Unit m142x27a71cea(MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C84@4901L26:FontSelectionSheet.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1612943674, i, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontSelectionSheet.kt:84)");
            }
            SelectedHeading(FontSelectionSheet$lambda$9(mutableState).size(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$lambda$34 */
    static final Object m143x27a71ceb(FontSelectionRow it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "selected_" + it.getName();
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$lambda$38 */
    static final Unit m144x27a71cef(final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C93@5690L14,93@5672L33:FontSelectionSheet.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2110053489, i, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontSelectionSheet.kt:93)");
            }
            String strFontSelectionSheet$lambda$13 = FontSelectionSheet$lambda$13(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 536839871, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontSelectionSheetKt.m145x509b8a8(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FontSearch(strFontSelectionSheet$lambda$13, (Function1) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$lambda$38$lambda$37$lambda$36 */
    static final Unit m145x509b8a8(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$lambda$39 */
    static final Unit m146x27a71cf0(List list, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C94@5766L47:FontSelectionSheet.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1946047374, i, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontSelectionSheet.kt:94)");
            }
            ComponentsKt.SectionTitle("字体列表", list.size() + " 款", composer, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$lambda$42 */
    static final Unit m147x27a71d08(final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C95@5913L14,95@5899L28:FontSelectionSheet.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(37005068, i, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontSelectionSheet.kt:95)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1202132506, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontSelectionSheetKt.m148xca4f2733(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoFontResults((Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$lambda$42$lambda$41$lambda$40 */
    static final Unit m148xca4f2733(MutableState mutableState) {
        mutableState.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$48$lambda$47$lambda$43 */
    static final Object m149x27a71d09(BundledFont it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "available_" + it.getName();
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$60$lambda$57 */
    static final Unit m150x51728e2d(final boolean z, float f, LazyListState lazyListState, final MutableState mutableState, final Map map, final Map map2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C113@7183L1015:FontSelectionSheet.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1750897269, i, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontSelectionSheet.kt:113)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1927310418, "C:FontSelectionSheet.kt#o00eoc");
            if (z) {
                composer.startReplaceGroup(-1934514323);
            } else {
                composer.startReplaceGroup(907659754);
                ComposerKt.sourceInformation(composer, "114@7252L21");
                SelectedTableHeader(composer, 0);
            }
            composer.endReplaceGroup();
            if (FontSelectionSheet$lambda$9(mutableState).isEmpty()) {
                composer.startReplaceGroup(907662377);
                ComposerKt.sourceInformation(composer, "115@7334L20");
                EmptyFontSelection(composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(907665229);
                ComposerKt.sourceInformation(composer, "116@7527L633,116@7400L760");
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, f, 1, null), "selected_font_rows");
                ComposerKt.sourceInformationMarkerStart(composer, 907669166, "CC(remember):FontSelectionSheet.kt#9igjgp");
                boolean zChanged = composer.changed(mutableState) | composer.changedInstance(map) | composer.changed(z) | composer.changedInstance(map2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontSelectionSheetKt.m151x1b0f0818(mutableState, map, z, map2, (LazyListScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(modifierTestTag, lazyListState, null, false, null, null, null, false, null, (Function1) objRememberedValue, composer, 0, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$60$lambda$57$lambda$56$lambda$55$lambda$54 */
    static final Unit m151x1b0f0818(final MutableState mutableState, final Map map, final boolean z, final Map map2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<FontSelectionRow> listFontSelectionSheet$lambda$9 = FontSelectionSheet$lambda$9(mutableState);
        final Function1 function1 = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda51
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FontSelectionSheetKt.m152x65ca82f6((FontSelectionRow) obj);
            }
        };
        final C1892x7cb93b40 c1892x7cb93b40 = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$60$lambda$57$lambda$56$lambda$55$lambda$54$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(FontSelectionRow fontSelectionRow) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((FontSelectionRow) obj);
            }
        };
        LazyColumn.items(listFontSelectionSheet$lambda$9.size(), new Function1<Integer, Object>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$60$lambda$57$lambda$56$lambda$55$lambda$54$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(listFontSelectionSheet$lambda$9.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$60$lambda$57$lambda$56$lambda$55$lambda$54$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return c1892x7cb93b40.invoke(listFontSelectionSheet$lambda$9.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$60$lambda$57$lambda$56$lambda$55$lambda$54$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final FontSelectionRow fontSelectionRow = (FontSelectionRow) listFontSelectionSheet$lambda$9.get(i);
                composer.startReplaceGroup(-746933358);
                ComposerKt.sourceInformation(composer, "CN(row)*119@7784L61,120@7899L64,120@7965L20,118@7661L325:FontSelectionSheet.kt#o00eoc");
                FontRowErrors fontRowErrors = (FontRowErrors) map.get(fontSelectionRow.getName());
                boolean z2 = z;
                Map map3 = map2;
                ComposerKt.sourceInformationMarkerStart(composer, 1638476947, "CC(remember):FontSelectionSheet.kt#9igjgp");
                boolean zChanged = composer.changed(mutableState) | composer.changed(fontSelectionRow);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState2 = mutableState;
                    objRememberedValue = (Function1) new Function1<String, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$3$1$1$1$1$1$1$2$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            invoke2(str);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(final String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            FontSelectionSheetKt.FontSelectionSheet$edit(mutableState2, fontSelectionRow.getName(), new Function1<FontSelectionRow, FontSelectionRow>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$3$1$1$1$1$1$1$2$1$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public final FontSelectionRow invoke(FontSelectionRow current) {
                                    Intrinsics.checkNotNullParameter(current, "current");
                                    return FontSelectionRow.copy$default(current, null, it, null, 5, null);
                                }
                            });
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function2 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 1638480630, "CC(remember):FontSelectionSheet.kt#9igjgp");
                boolean zChanged2 = composer.changed(mutableState) | composer.changed(fontSelectionRow);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState3 = mutableState;
                    objRememberedValue2 = (Function1) new Function1<String, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$3$1$1$1$1$1$1$2$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            invoke2(str);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(final String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            FontSelectionSheetKt.FontSelectionSheet$edit(mutableState3, fontSelectionRow.getName(), new Function1<FontSelectionRow, FontSelectionRow>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$3$1$1$1$1$1$1$2$2$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public final FontSelectionRow invoke(FontSelectionRow current) {
                                    Intrinsics.checkNotNullParameter(current, "current");
                                    return FontSelectionRow.copy$default(current, null, null, it, 3, null);
                                }
                            });
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function1 function3 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 1638482698, "CC(remember):FontSelectionSheet.kt#9igjgp");
                boolean zChanged3 = composer.changed(mutableState) | composer.changed(fontSelectionRow);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState4 = mutableState;
                    objRememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$3$1$1$1$1$1$1$2$3$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            FontSelectionSheetKt.FontSelectionSheet$remove(mutableState4, fontSelectionRow.getName());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                FontSelectionSheetKt.SelectedFontRow(fontSelectionRow, fontRowErrors, z2, map3, function2, function3, (Function0) objRememberedValue3, composer, 0);
                if (Intrinsics.areEqual(fontSelectionRow, CollectionsKt.last(FontSelectionSheetKt.FontSelectionSheet$lambda$9(mutableState)))) {
                    composer.startReplaceGroup(-754546804);
                } else {
                    composer.startReplaceGroup(1638485699);
                    ComposerKt.sourceInformation(composer, "121@8059L13");
                    ComponentsKt.FineDivider(composer, 0);
                }
                composer.endReplaceGroup();
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$60$lambda$57$lambda$56$lambda$55$lambda$54$lambda$49 */
    static final Object m152x65ca82f6(FontSelectionRow it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$60$lambda$59$lambda$58 */
    static final Unit m153x528a986b(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70 */
    static final Unit m154x95b4bd1(LazyListState lazyListState, final List list, final MutableState mutableState, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C130@8696L605,130@8602L699:FontSelectionSheet.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1039265557, i, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontSelectionSheet.kt:130)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "available_font_list");
            ComposerKt.sourceInformationMarkerStart(composer, -1993174990, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(list) | composer.changed(mutableState) | composer.changed(mutableState2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontSelectionSheetKt.m155xe0c1f888(list, mutableState, mutableState2, (LazyListScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(modifierTestTag, lazyListState, null, false, null, null, null, false, null, (Function1) objRememberedValue, composer, 6, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68 */
    static final Unit m155xe0c1f888(final List list, final MutableState mutableState, final MutableState mutableState2, LazyListScope LazyColumn) {
        LazyListScope lazyListScope;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (list.isEmpty()) {
            lazyListScope = LazyColumn;
            LazyListScope.item$default(lazyListScope, null, null, ComposableLambdaKt.composableLambdaInstance(-1378076699, true, new Function3() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontSelectionSheetKt.m156xc09fa79e(mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        } else {
            lazyListScope = LazyColumn;
        }
        final Function1 function1 = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FontSelectionSheetKt.m158xc09fa79f((BundledFont) obj);
            }
        };
        final C1896xafec6250 c1896xafec6250 = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(BundledFont bundledFont) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((BundledFont) obj);
            }
        };
        lazyListScope.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return c1896xafec6250.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                boolean z = true;
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final BundledFont bundledFont = (BundledFont) list.get(i);
                composer.startReplaceGroup(914665824);
                ComposerKt.sourceInformation(composer, "CN(font)*133@8985L156,133@8927L214:FontSelectionSheet.kt#o00eoc");
                List listFontSelectionSheet$lambda$9 = FontSelectionSheetKt.FontSelectionSheet$lambda$9(mutableState2);
                if (!(listFontSelectionSheet$lambda$9 instanceof Collection) || !listFontSelectionSheet$lambda$9.isEmpty()) {
                    Iterator it = listFontSelectionSheet$lambda$9.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (!Intrinsics.areEqual(((FontSelectionRow) it.next()).getName(), bundledFont.getName()));
                } else {
                    z = false;
                    break;
                }
                ComposerKt.sourceInformationMarkerStart(composer, 2107717041, "CC(remember):FontSelectionSheet.kt#9igjgp");
                boolean zChanged = composer.changed(mutableState2) | composer.changed(bundledFont);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState3 = mutableState2;
                    objRememberedValue = (Function1) new Function1<Boolean, Unit>() { // from class: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$3$1$2$1$1$3$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean z2) {
                            mutableState3.setValue(FontSelectionForm.INSTANCE.toggle(FontSelectionSheetKt.FontSelectionSheet$lambda$9(mutableState3), bundledFont.getName(), z2));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                FontSelectionSheetKt.AvailableFontRow(bundledFont, z, (Function1) objRememberedValue, composer, 0);
                if (Intrinsics.areEqual(bundledFont, CollectionsKt.last(list))) {
                    composer.startReplaceGroup(905799885);
                } else {
                    composer.startReplaceGroup(2107724290);
                    ComposerKt.sourceInformation(composer, "136@9216L13");
                    ComponentsKt.FineDivider(composer, 0);
                }
                composer.endReplaceGroup();
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$63 */
    static final Unit m156xc09fa79e(final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C131@8784L14,131@8770L28:FontSelectionSheet.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1378076699, i, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontSelectionSheet.kt:131)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1481780045, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontSelectionSheetKt.m157xb1868887(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoFontResults((Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$63$lambda$62$lambda$61 */
    static final Unit m157xb1868887(MutableState mutableState) {
        mutableState.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$64 */
    static final Object m158xc09fa79f(BundledFont it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$74$lambda$73 */
    static final Unit m159x4089e2e3(WorkbenchState workbenchState, CreationMode creationMode, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, boolean z, LazyListState lazyListState, LazyListState lazyListState2, Map map) {
        workbenchState.getSessionLog().record("操作", creationMode.getLabel() + "：确认字体选择，" + FontSelectionSheet$lambda$9(mutableState).size() + "种字体");
        FontSelectionSheet$lambda$18(mutableState2, true);
        List<FontChoice> listConfirmed = FontSelectionForm.INSTANCE.confirmed(FontSelectionSheet$lambda$9(mutableState));
        if (listConfirmed != null && workbenchState.applyFontSelection(creationMode, listConfirmed)) {
            workbenchState.finishEditorSheet$app(creationMode);
        } else {
            workbenchState.getSessionLog().record("字体校验", "选择未通过：" + FontSelectionForm.INSTANCE.selectionError(FontSelectionSheet$lambda$9(mutableState)) + "，" + FontSelectionForm.INSTANCE.errors(FontSelectionSheet$lambda$9(mutableState)));
            Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(FontSelectionForm.INSTANCE.errors(FontSelectionSheet$lambda$9(mutableState)).entrySet());
            if (entry != null) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FontSelectionSheetKt$FontSelectionSheet$2$1$1$confirm$1$1$1(z, lazyListState, lazyListState2, entry, map, mutableState, null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$79$lambda$76$lambda$75 */
    static final Unit m160x4a018022(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m7386setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m7360getPolite0phEisY());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77 */
    static final Unit m161x73cae5a6(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit FontSelectionSheet$lambda$84$lambda$83(MutableState mutableState) {
        FontSelectionSheet$lambda$22(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit FontSelectionSheet$lambda$87(final MutableState mutableState, final WorkbenchState workbenchState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C172@11418L39,172@11407L83:FontSelectionSheet.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1405181153, i, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous> (FontSelectionSheet.kt:172)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1759356634, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState) | composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontSelectionSheetKt.FontSelectionSheet$lambda$87$lambda$86$lambda$85(workbenchState, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$10877660$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontSelectionSheet$lambda$87$lambda$86$lambda$85(WorkbenchState workbenchState, MutableState mutableState) {
        FontSelectionSheet$lambda$22(mutableState, false);
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit FontSelectionSheet$lambda$90(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C173@11531L19,173@11520L48:FontSelectionSheet.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(41399713, i, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous> (FontSelectionSheet.kt:173)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1130418964, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontSelectionSheetKt.FontSelectionSheet$lambda$90$lambda$89$lambda$88(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$1457458526$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontSelectionSheet$lambda$90$lambda$89$lambda$88(MutableState mutableState) {
        FontSelectionSheet$lambda$22(mutableState, false);
        return Unit.INSTANCE;
    }

    private static final void SelectedHeading(final int i, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-485684862);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SelectedHeading)N(count)178@11711L22,178@11661L172:FontSelectionSheet.kt#o00eoc");
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-485684862, i3, -1, "com.example.xie.workbench.SelectedHeading (FontSelectionSheet.kt:177)");
            }
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "selected_fonts_heading"), "已选字体", composerStartRestartGroup, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(3.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNoteDemoTarget);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2025453141, "C179@11795L32:FontSelectionSheet.kt#o00eoc");
            ComponentsKt.SectionTitle("已选字体", i + " 款", composerStartRestartGroup, 6, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.SelectedHeading$lambda$93(i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void SelectedTableHeader(Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-740689960);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SelectedTableHeader)185@11889L596:FontSelectionSheet.kt#o00eoc");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-740689960, i, -1, "com.example.xie.workbench.SelectedTableHeader (FontSelectionSheet.kt:184)");
            }
            Modifier modifierM1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU(), null, 2, null), C1364Dp.m8149constructorimpl(12.0f), C1364Dp.m8149constructorimpl(10.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1448paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -510968735, "C186@12105L10,186@12049L100,187@12215L10,187@12158L101,188@12326L10,188@12268L102,189@12435L10,189@12379L100:FontSelectionSheet.kt#o00eoc");
            composer2 = composerStartRestartGroup;
            LocalizedUiKt.m8673UiTextIbK3jfQ("字体名称", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), false, composer2, 390, 0, 196600);
            LocalizedUiKt.m8673UiTextIbK3jfQ("优先级", SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(64.0f)), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), false, composer2, 438, 0, 196600);
            LocalizedUiKt.m8673UiTextIbK3jfQ("字体大小", SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(72.0f)), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), false, composer2, 438, 0, 196600);
            LocalizedUiKt.m8673UiTextIbK3jfQ("移除", SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f)), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), false, composer2, 438, 0, 196600);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.SelectedTableHeader$lambda$95(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelectedFontRow(final FontSelectionRow fontSelectionRow, final FontRowErrors fontRowErrors, final boolean z, final Map<String, FocusRequester> map, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function0<Unit> function0, Composer composer, final int i) {
        FontSelectionRow fontSelectionRow2;
        int i2;
        Map<String, FocusRequester> map2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(248748577);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SelectedFontRow)N(row,errors,stackedFields,focusRequesters,onPriority,onSize,onRemove)203@12761L1778:FontSelectionSheet.kt#o00eoc");
        if ((i & 6) == 0) {
            fontSelectionRow2 = fontSelectionRow;
            i2 = (composerStartRestartGroup.changed(fontSelectionRow2) ? 4 : 2) | i;
        } else {
            fontSelectionRow2 = fontSelectionRow;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(fontRowErrors) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            map2 = map;
            i2 |= composerStartRestartGroup.changedInstance(map2) ? 2048 : 1024;
        } else {
            map2 = map;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 1048576 : 524288;
        }
        if (!composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(248748577, i2, -1, "com.example.xie.workbench.SelectedFontRow (FontSelectionSheet.kt:202)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1447padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(12.0f)), "selected_font_" + fontSelectionRow2.getName());
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1680818332, "C:FontSelectionSheet.kt#o00eoc");
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1680808504);
                ComposerKt.sourceInformation(composerStartRestartGroup, "205@12938L285,209@13236L381");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerVertically, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -75207230, "C206@13118L10,206@13060L96,207@13173L36:FontSelectionSheet.kt#o00eoc");
                LocalizedUiKt.m8673UiTextIbK3jfQ(fontSelectionRow.getName(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composerStartRestartGroup, 0, 12582912, 65532);
                RemoveFontButton(fontSelectionRow.getName(), function0, composerStartRestartGroup, (i2 >> 15) & 112);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -684784374, "C210@13311L137,211@13465L138:FontSelectionSheet.kt#o00eoc");
                String priority = fontSelectionRow.getPriority();
                boolean z2 = (fontRowErrors != null ? fontRowErrors.getPriority() : null) != null;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
                int i3 = i2 << 6;
                int i4 = 12582960 | (i2 & 14) | (i3 & 458752);
                FontNumberInput(fontSelectionRow, "priority", priority, z2, modifierWeight$default, map2, function1, "优先级", composerStartRestartGroup, i4 | (i3 & 3670016), 0);
                FontNumberInput(fontSelectionRow, "size", fontSelectionRow.getSizePercent(), (fontRowErrors != null ? fontRowErrors.getSizePercent() : null) != null, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), map, function2, "字体大小 %", composerStartRestartGroup, i4 | ((i2 << 3) & 3670016), 0);
                composer2 = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1681509786);
                ComposerKt.sourceInformation(composerStartRestartGroup, "214@13647L613");
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_7 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_7, centerVertically2, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1838427325, "C215@13827L10,215@13769L144,216@13930L124,217@14071L122,218@14210L36:FontSelectionSheet.kt#o00eoc");
                LocalizedUiKt.m8673UiTextIbK3jfQ(fontSelectionRow.getName(), RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8085getEllipsisgIe3tQ8(), false, 2, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composerStartRestartGroup, 0, 12586032, 55292);
                int i5 = i2 << 6;
                int i6 = (i2 & 14) | 24624 | (i5 & 458752);
                FontNumberInput(fontSelectionRow, "priority", fontSelectionRow.getPriority(), (fontRowErrors != null ? fontRowErrors.getPriority() : null) != null, SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(64.0f)), map, function1, null, composerStartRestartGroup, i6 | (i5 & 3670016), 128);
                FontNumberInput(fontSelectionRow, "size", fontSelectionRow.getSizePercent(), (fontRowErrors != null ? fontRowErrors.getSizePercent() : null) != null, SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(72.0f)), map, function2, null, composerStartRestartGroup, i6 | ((i2 << 3) & 3670016), 128);
                composer2 = composerStartRestartGroup;
                RemoveFontButton(fontSelectionRow.getName(), function0, composer2, (i2 >> 15) & 112);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            }
            if ((fontRowErrors != null ? fontRowErrors.getPriority() : null) != null) {
                composer2.startReplaceGroup(1024094660);
                ComposerKt.sourceInformation(composer2, "221@14377L10,221@14309L89");
                Composer composer3 = composer2;
                LocalizedUiKt.m8673UiTextIbK3jfQ("优先级：" + fontRowErrors.getPriority(), null, CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer3, KyberEngine.KyberPolyBytes, 0, 196602);
                composer2 = composer3;
            } else {
                composer2.startReplaceGroup(1667965111);
            }
            composer2.endReplaceGroup();
            if ((fontRowErrors != null ? fontRowErrors.getSizePercent() : null) != null) {
                composer2.startReplaceGroup(1024098856);
                ComposerKt.sourceInformation(composer2, "222@14512L10,222@14440L93");
                Composer composer4 = composer2;
                LocalizedUiKt.m8673UiTextIbK3jfQ("字体大小：" + fontRowErrors.getSizePercent(), null, CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer4, KyberEngine.KyberPolyBytes, 0, 196602);
                composer2 = composer4;
            } else {
                composer2.startReplaceGroup(1667965111);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.SelectedFontRow$lambda$100(fontSelectionRow, fontRowErrors, z, map, function1, function2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void FontNumberInput(final FontSelectionRow fontSelectionRow, final String str, final String str2, final boolean z, final Modifier modifier, final Map<String, FocusRequester> map, final Function1<? super String, Unit> function1, String str3, Composer composer, final int i, final int i2) {
        int i3;
        String str4;
        Composer composer2;
        final String str5;
        Modifier.Companion companionNoteDemoTarget;
        boolean z2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-662879076);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontNumberInput)N(row,field,value,invalid,modifier,focusRequesters,onChange,label)232@15154L102,233@15311L10,235@15566L37,230@14896L24,230@14871L733:FontSelectionSheet.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(fontSelectionRow) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(map) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
        }
        int i4 = i2 & 128;
        if (i4 != 0) {
            i3 |= 12582912;
            str4 = str3;
        } else {
            str4 = str3;
            if ((i & 12582912) == 0) {
                i3 |= composerStartRestartGroup.changed(str4) ? 8388608 : 4194304;
            }
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
            final String str6 = i4 != 0 ? null : str4;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-662879076, i3, -1, "com.example.xie.workbench.FontNumberInput (FontSelectionSheet.kt:228)");
            }
            final String str7 = Intrinsics.areEqual(str, "priority") ? "优先级" : "字体大小百分比";
            Modifier modifierTestTag = TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(SizeKt.m1481heightInVpY3zN4$default(modifier, C1364Dp.m8149constructorimpl(52.0f), 0.0f, 2, null), (FocusRequester) MapsKt.getValue(map, fontSelectionRow.getName() + "_" + str)), "font_" + str + "_" + fontSelectionRow.getName());
            if (Intrinsics.areEqual(str, "size")) {
                composerStartRestartGroup.startReplaceGroup(-1371614478);
                ComposerKt.sourceInformation(composerStartRestartGroup, "231@15097L22");
                companionNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "字体大小", composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1371613596);
                composerStartRestartGroup.endReplaceGroup();
                companionNoteDemoTarget = Modifier.INSTANCE;
            }
            Modifier modifierThen = modifierTestTag.then(companionNoteDemoTarget);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1371612574, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean zChanged = ((i3 & 14) == 4) | composerStartRestartGroup.changed(str7);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontSelectionSheetKt.FontNumberInput$lambda$102$lambda$101(fontSelectionRow, str7, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposableLambda composableLambda = null;
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierThen, false, (Function1) objRememberedValue, 1, null);
            TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium();
            if (str6 != null) {
                composerStartRestartGroup.startReplaceGroup(-1371605141);
                ComposerKt.sourceInformation(composerStartRestartGroup, "234@15389L15");
                z2 = true;
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(294359565, true, new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontSelectionSheetKt.FontNumberInput$lambda$103(str6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
                composableLambda = composableLambdaRememberComposableLambda;
            } else {
                z2 = true;
                composerStartRestartGroup.startReplaceGroup(429935073);
                composerStartRestartGroup.endReplaceGroup();
            }
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7835getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            String str8 = str6;
            boolean z3 = z2;
            ComposableLambda composableLambda2 = composableLambda;
            TextFieldColors textFieldColorsM2977colors0hiis_0 = OutlinedTextFieldDefaults.INSTANCE.m2977colors0hiis_0(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, 0L, CloudColors.INSTANCE.m8558getLine0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 0, KyberEngine.KyberPolyBytes, 0, 0, 3072, 2147479551, 4095);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1371620908, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean z4 = (3670016 & i3) == 1048576 ? z3 : false;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontSelectionSheetKt.FontNumberInput$lambda$105$lambda$104(function1, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(str2, (Function1<? super String, Unit>) objRememberedValue2, modifierSemantics$default, false, false, bodyMedium, (Function2<? super Composer, ? super Integer, Unit>) composableLambda2, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, z, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1755RoundedCornerShape0680j_4, textFieldColorsM2977colors0hiis_0, composerStartRestartGroup, (i3 >> 6) & 14, (i3 & 7168) | 12779520, 0, 1925016);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str5 = str8;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            str5 = str4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.FontNumberInput$lambda$106(fontSelectionRow, str, str2, z, modifier, map, function1, str5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FontNumberInput$lambda$105$lambda$104(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(StringsKt.take(it, 8));
        return Unit.INSTANCE;
    }

    static final Unit FontNumberInput$lambda$102$lambda$101(FontSelectionRow fontSelectionRow, String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, fontSelectionRow.getName() + " " + UiRuntime.INSTANCE.text(str));
        return Unit.INSTANCE;
    }

    static final Unit FontNumberInput$lambda$103(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C234@15391L11:FontSelectionSheet.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(294359565, i, -1, "com.example.xie.workbench.FontNumberInput.<anonymous> (FontSelectionSheet.kt:234)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void RemoveFontButton(final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(810832564);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RemoveFontButton)N(name,onRemove)240@15803L92,240@15691L326:FontSelectionSheet.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(810832564, i2, -1, "com.example.xie.workbench.RemoveFontButton (FontSelectionSheet.kt:239)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "remove_font_" + str);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1821019760, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontSelectionSheetKt.RemoveFontButton$lambda$108$lambda$107(str, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.TextButton(function0, SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null), false, null, null, null, null, PaddingKt.m1440PaddingValues0680j_4(C1364Dp.m8149constructorimpl(0.0f)), null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$561099057$app(), composerStartRestartGroup, ((i2 >> 3) & 14) | 817889280, 380);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.RemoveFontButton$lambda$109(str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RemoveFontButton$lambda$108$lambda$107(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("移除字体 " + str));
        return Unit.INSTANCE;
    }

    private static final void FontSearch(final String str, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2133786467);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontSearch)N(query,onChange)249@16560L74,246@16105L530:FontSelectionSheet.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2133786467, i2, -1, "com.example.xie.workbench.FontSearch (FontSelectionSheet.kt:245)");
            }
            ComposableLambda composableLambda = null;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_selection_search");
            if (str.length() > 0) {
                composerStartRestartGroup.startReplaceGroup(1869405955);
                ComposerKt.sourceInformation(composerStartRestartGroup, "248@16373L96");
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1878347168, true, new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontSelectionSheetKt.FontSearch$lambda$112(function1, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
                composableLambda = composableLambdaRememberComposableLambda;
            } else {
                composerStartRestartGroup.startReplaceGroup(2117109082);
                composerStartRestartGroup.endReplaceGroup();
            }
            int i3 = i2;
            composer2 = composerStartRestartGroup;
            OutlinedTextFieldKt.OutlinedTextField(str, function1, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$1971100797$app(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontSelectionSheetKt.INSTANCE.m8591getLambda$1097620708$app(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$128625083$app(), (Function2<? super Composer, ? super Integer, Unit>) composableLambda, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(14.0f)), OutlinedTextFieldDefaults.INSTANCE.m2977colors0hiis_0(0L, 0L, 0L, 0L, 0L, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0L, 0L, 0L, null, 0L, CloudColors.INSTANCE.m8558getLine0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, ProfileVerifier.CompilationStatus.f218xf2722a21, KyberEngine.KyberPolyBytes, 0, 0, 3072, 2147479519, 4095), composer2, (i3 & 14) | 114819456 | (i3 & 112), 12582912, 0, 1965112);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda47
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.FontSearch$lambda$113(str, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FontSearch$lambda$112(final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C248@16386L16,248@16375L92:FontSelectionSheet.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1878347168, i, -1, "com.example.xie.workbench.FontSearch.<anonymous> (FontSelectionSheet.kt:248)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1205364560, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean zChanged = composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontSelectionSheetKt.FontSearch$lambda$112$lambda$111$lambda$110(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, null, null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$373816382$app(), composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontSearch$lambda$112$lambda$111$lambda$110(Function1 function1) {
        function1.invoke("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AvailableFontRow(final BundledFont bundledFont, boolean z, final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Modifier.Companion companionNoteDemoTarget;
        final boolean z2 = z;
        Composer composerStartRestartGroup = composer.startRestartGroup(-147784188);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AvailableFontRow)N(font,checked,onChecked)254@16753L902:FontSelectionSheet.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(bundledFont) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-147784188, i3, -1, "com.example.xie.workbench.AvailableFontRow (FontSelectionSheet.kt:253)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            CloudColors cloudColors = CloudColors.INSTANCE;
            Modifier modifierM1481heightInVpY3zN4$default = SizeKt.m1481heightInVpY3zN4$default(PaddingKt.m1448paddingVpY3zN4(TestTagKt.testTag(ToggleableKt.m1729toggleableoSLSa3U$default(BackgroundKt.m893backgroundbw27NRU$default(modifierFillMaxWidth$default, z2 ? cloudColors.m8551getBlueSoft0d7_KjU() : cloudColors.m8567getSurface0d7_KjU(), null, 2, null), z2, false, Role.m7361boximpl(Role.INSTANCE.m7370getCheckboxo7Vup1c()), null, function1, 10, null), "font_option_" + bundledFont.getName()), C1364Dp.m8149constructorimpl(12.0f), C1364Dp.m8149constructorimpl(10.0f)), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1481heightInVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2102594281, "C258@17143L124,260@17276L320,264@17605L44:FontSelectionSheet.kt#o00eoc");
            if (z) {
                composerStartRestartGroup.startReplaceGroup(206375254);
                ComposerKt.sourceInformation(composerStartRestartGroup, "259@17230L22");
                companionNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "字体勾选", composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(206376136);
                composerStartRestartGroup.endReplaceGroup();
                companionNoteDemoTarget = Modifier.INSTANCE;
            }
            z2 = z;
            composer2 = composerStartRestartGroup;
            CheckboxKt.Checkbox(z2, null, companionNoteDemoTarget, false, null, null, composer2, ((i3 >> 3) & 14) | 48, 56);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(3.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1118045441, "C261@17406L10,261@17368L122,262@17548L10,262@17503L83:FontSelectionSheet.kt#o00eoc");
            String name = bundledFont.getName();
            TextStyle titleSmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall();
            CloudColors cloudColors2 = CloudColors.INSTANCE;
            LocalizedUiKt.m8673UiTextIbK3jfQ(name, null, z2 ? cloudColors2.m8552getBlueStrong0d7_KjU() : cloudColors2.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, titleSmall, false, composer2, 0, 12582912, 65530);
            LocalizedUiKt.m8673UiTextIbK3jfQ(bundledFont.getDescription(), null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer2, KyberEngine.KyberPolyBytes, 0, 196602);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            FontGlyphPreviewKt.FontGlyphPreview(bundledFont, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(42.0f)), composer2, (i3 & 14) | 48, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.AvailableFontRow$lambda$116(bundledFont, z2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmptyFontSelection(Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1682238868);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EmptyFontSelection)270@17789L10,270@17710L118:FontSelectionSheet.kt#o00eoc");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1682238868, i, -1, "com.example.xie.workbench.EmptyFontSelection (FontSelectionSheet.kt:269)");
            }
            composer2 = composerStartRestartGroup;
            LocalizedUiKt.m8673UiTextIbK3jfQ("请在下方选择字体", PaddingKt.m1447padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(16.0f)), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium(), false, composer2, 438, 0, 196600);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.EmptyFontSelection$lambda$117(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void NoFontResults(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-659780310);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NoFontResults)N(onClear)275@17897L218:FontSelectionSheet.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-659780310, i2, -1, "com.example.xie.workbench.NoFontResults (FontSelectionSheet.kt:274)");
            }
            Modifier modifierM1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1447padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1938876198, "C276@18042L10,276@18004L60,277@18073L36:FontSelectionSheet.kt#o00eoc");
            composer2 = composerStartRestartGroup;
            LocalizedUiKt.m8673UiTextIbK3jfQ("没有匹配的字体", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composer2, 6, 0, 196606);
            ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$1410664669$app(), composerStartRestartGroup, (i2 & 14) | 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.NoFontResults$lambda$119(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void FontSelectionFooter(final boolean z, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, Composer composer, final int i) {
        int i2;
        Object obj;
        float f;
        String str;
        String str2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-853648144);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontSelectionFooter)N(stacked,onImport,onCancel,onConfirm)283@18254L831:FontSelectionSheet.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-853648144, i2, -1, "com.example.xie.workbench.FontSelectionFooter (FontSelectionSheet.kt:282)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1803159527, "C285@18446L633:FontSelectionSheet.kt#o00eoc");
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-218928467);
                ComposerKt.sourceInformation(composerStartRestartGroup, "284@18334L103");
                int i4 = ((i2 >> 3) & 14) | 805306416;
                f = 0.0f;
                i3 = 1;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                obj = null;
                ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "import_selection_font"), false, null, null, null, null, null, null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$1837939774$app(), composerStartRestartGroup, i4, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composerStartRestartGroup = composerStartRestartGroup;
            } else {
                obj = null;
                f = 0.0f;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                i3 = 1;
                composerStartRestartGroup.startReplaceGroup(1784960604);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i3, obj);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, str2);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, str);
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 911115706, "C289@18845L95,290@19027L20,290@18953L116:FontSelectionSheet.kt#o00eoc");
            if (z) {
                composerStartRestartGroup.startReplaceGroup(892658584);
            } else {
                composerStartRestartGroup.startReplaceGroup(-109156306);
                ComposerKt.sourceInformation(composerStartRestartGroup, "286@18604L228");
                Composer composer2 = composerStartRestartGroup;
                ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.2f, false, 2, null), C1364Dp.m8149constructorimpl(48.0f), f, 2, obj), "import_selection_font"), false, null, null, null, null, PaddingKt.m1440PaddingValues0680j_4(C1364Dp.m8149constructorimpl(f)), null, ComposableSingletons$FontSelectionSheetKt.INSTANCE.getLambda$401565602$app(), composer2, ((i2 >> 3) & 14) | 817889280, 380);
                composerStartRestartGroup = composer2;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComponentsKt.SecondaryButton("取消", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "cancel_font_selection"), false, false, function1, composerStartRestartGroup, ((i2 << 6) & 57344) | 6, 12);
            ComponentsKt.PrimaryButton("确定", NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "confirm_font_selection"), "确定", composerStartRestartGroup, 48), false, null, function2, composerStartRestartGroup, ((i2 << 3) & 57344) | 6, 12);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FontSelectionSheetKt.FontSelectionFooter$lambda$122(z, function0, function1, function2, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit FontSelectionSheet$lambda$82$lambda$81$lambda$80$lambda$72(final List list, final MutableState mutableState, final MutableState mutableState2, final boolean z, final float f, final LazyListState lazyListState, final Map map, final Map map2, final LazyListState lazyListState2, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C106@6583L2774:FontSelectionSheet.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1759976132, i2, -1, "com.example.xie.workbench.FontSelectionSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontSelectionSheet.kt:104)");
            }
            float fM8149constructorimpl = C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() - ((C1364Dp) ComparisonsKt.minOf(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(112.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() / 3.0f)))).m8163unboximpl());
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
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
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 751006077, "C108@6791L21,107@6695L1633,128@8357L47,129@8568L763,129@8433L898:FontSelectionSheet.kt#o00eoc");
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, fM8149constructorimpl, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 954642907, "C111@6962L26,112@7145L1087,112@7021L1211,126@8283L14,126@8265L33:FontSelectionSheet.kt#o00eoc");
            SelectedHeading(FontSelectionSheet$lambda$9(mutableState2).size(), composer, 0);
            SurfaceKt.m3198SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(16.0f)), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(-1750897269, true, new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.m150x51728e2d(z, f, lazyListState, mutableState2, map, map2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 14156166, 56);
            String strFontSelectionSheet$lambda$13 = FontSelectionSheet$lambda$13(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -384806114, "CC(remember):FontSelectionSheet.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontSelectionSheetKt.m153x528a986b(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FontSearch(strFontSelectionSheet$lambda$13, (Function1) objRememberedValue, composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SectionTitle("字体列表", list.size() + " 款", composer, 6, 0);
            SurfaceKt.m3198SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(16.0f)), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1039265557, true, new Function2() { // from class: com.example.xie.workbench.FontSelectionSheetKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontSelectionSheetKt.m154x95b4bd1(lazyListState2, list, mutableState, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 14156160, 56);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
