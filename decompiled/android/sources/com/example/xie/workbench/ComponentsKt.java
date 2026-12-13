package com.example.xie.workbench;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.GenericShape;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.RotateKt;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.Path;
import androidx.compose.p000ui.layout.LayoutCoordinates;
import androidx.compose.p000ui.layout.LayoutCoordinatesKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.LayoutDirection;
import androidx.compose.p000ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.tom_roush.fontbox.afm.AFMParser;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* compiled from: Components.kt */
@Metadata(m443d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a7\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\u00020\u00042\u0006\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aU\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aA\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\"\u001aA\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040*H\u0007¢\u0006\u0002\u0010+\u001aA\u0010,\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010-\u001a\u00020&2\b\b\u0002\u0010%\u001a\u00020&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040*H\u0007¢\u0006\u0002\u0010.\u001a)\u0010/\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u00100\u001a\u00020&H\u0007¢\u0006\u0002\u00101\u001a+\u00102\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u00103\u001a\u00020\bH\u0007¢\u0006\u0004\b4\u00105\u001a\u0017\u00108\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\u00109\u001a\u0015\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020<H\u0007¢\u0006\u0002\u0010=\u001aS\u0010>\u001a\u00020\u00042\u0006\u0010\u0000\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\n2\b\b\u0002\u0010?\u001a\u00020\n2\b\b\u0002\u0010@\u001a\u00020\n2\b\b\u0002\u0010A\u001a\u00020&2\b\b\u0002\u0010B\u001a\u00020&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040*H\u0007¢\u0006\u0002\u0010C\u001aY\u0010D\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\n2\b\b\u0002\u0010?\u001a\u00020\n2\u0006\u0010E\u001a\u00020&2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010A\u001a\u00020&2\b\b\u0002\u0010F\u001a\u00020&2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00040\u0016H\u0007¢\u0006\u0002\u0010H\u001aK\u0010I\u001a\u00020\u00042\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\n0K2\u0006\u0010L\u001a\u00020\n2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010N\u001a\u00020&H\u0007¢\u0006\u0002\u0010O\u001aA\u0010P\u001a\u00020\u00042\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\n0K2\u0006\u0010L\u001a\u00020Q2\b\b\u0002\u0010%\u001a\u00020&2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020\u00040\u0016H\u0007¢\u0006\u0002\u0010R\u001a£\u0001\u0010S\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\n0K2\b\b\u0002\u0010U\u001a\u00020\n2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010V\u001a\u00020&2\b\b\u0002\u0010W\u001a\u00020&2\u000e\b\u0002\u0010X\u001a\b\u0012\u0004\u0012\u00020\n0Y2\b\b\u0002\u0010Z\u001a\u00020[2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010]\u001a\u00020&2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0016H\u0007¢\u0006\u0004\b^\u0010_\u001a[\u0010`\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010U\u001a\u00020\n2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010%\u001a\u00020&H\u0007¢\u0006\u0002\u0010b\u001a'\u0010c\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010d\u001a;\u0010e\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00040*H\u0007¢\u0006\u0002\u0010h\u001a\r\u0010i\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010j\"\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006k²\u0006\n\u0010l\u001a\u00020&X\u008a\u008e\u0002²\u0006\n\u0010m\u001a\u00020QX\u008a\u008e\u0002"}, m444d2 = {"glyph", "Lcom/example/xie/workbench/Glyph;", "Lcom/example/xie/workbench/CreationMode;", "Symbol", "", "modifier", "Landroidx/compose/ui/Modifier;", "tint", "Landroidx/compose/ui/graphics/Color;", "description", "", "Symbol-cf5BqRc", "(Lcom/example/xie/workbench/Glyph;Landroidx/compose/ui/Modifier;JLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "IconTile", "color", "IconTile-FNF3uiM", "(Lcom/example/xie/workbench/Glyph;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "CloudCard", "spacing", "Landroidx/compose/ui/unit/Dp;", "padding", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "CloudCard-3Q90X8A", "(Landroidx/compose/ui/Modifier;JFFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ScrollPage", "ScrollPage-uFdPcIQ", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SectionTitle", MessageBundle.TITLE_ENTRY, "trailing", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "PrimaryButton", TextBundle.TEXT_ENTRY, "enabled", "", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SecondaryButton", "danger", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", AFMParser.NOTICE, "warning", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Badge", "background", "Badge-RIQooxk", "(Ljava/lang/String;JJLandroidx/compose/runtime/Composer;II)V", "SvipBookmark", "Landroidx/compose/foundation/shape/GenericShape;", "SvipMark", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "StatusBadge", NotificationCompat.CATEGORY_STATUS, "Lcom/example/xie/workbench/TaskStatus;", "(Lcom/example/xie/workbench/TaskStatus;Landroidx/compose/runtime/Composer;I)V", "SettingLink", "subtitle", "value", "compact", "svip", "(Lcom/example/xie/workbench/Glyph;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ToggleSetting", "checked", "translateTitle", "onChange", "(Ljava/lang/String;Ljava/lang/String;ZZZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ChoiceChips", "options", "", "selected", "onSelect", "centered", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "SegmentBar", "", "(Ljava/util/List;IZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ValuePicker", AnnotatedPrivateKey.LABEL, "unit", "inlineLabel", "translateValues", "translatedOptions", "", "valueTextAlign", "Landroidx/compose/ui/text/style/TextAlign;", "pickerWidth", "openDownward", "ValuePicker-nXUVpJQ", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;ZZLjava/util/Set;ILandroidx/compose/ui/unit/Dp;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "NumberField", "error", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "Metric", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "EmptyState", "action", "onAction", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FineDivider", "(Landroidx/compose/runtime/Composer;I)V", "app", "expanded", "anchorBottom"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class ComponentsKt {
    private static final GenericShape SvipBookmark = new GenericShape(new Function3() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComponentsKt.SvipBookmark$lambda$18((Path) obj, (Size) obj2, (LayoutDirection) obj3);
        }
    });

    /* compiled from: Components.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CreationMode.values().length];
            try {
                iArr[CreationMode.NOTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreationMode.LESSON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CreationMode.TABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CreationMode.GRID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CreationMode.FONDANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TaskStatus.values().length];
            try {
                iArr2[TaskStatus.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TaskStatus.INTERRUPTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TaskStatus.DRAFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static final Unit Badge_RIQooxk$lambda$17(String str, long j, long j2, int i, int i2, Composer composer, int i3) {
        m8568BadgeRIQooxk(str, j, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ChoiceChips$lambda$35(List list, String str, Function1 function1, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        ChoiceChips(list, str, function1, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit CloudCard_3Q90X8A$lambda$5(Modifier modifier, long j, float f, float f2, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8569CloudCard3Q90X8A(modifier, j, f, f2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit EmptyState$lambda$77(String str, String str2, String str3, Function0 function0, int i, int i2, Composer composer, int i3) {
        EmptyState(str, str2, str3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FineDivider$lambda$78(int i, Composer composer, int i2) {
        FineDivider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit IconTile_FNF3uiM$lambda$3(Glyph glyph, Modifier modifier, long j, int i, int i2, Composer composer, int i3) {
        m8570IconTileFNF3uiM(glyph, modifier, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Metric$lambda$73(String str, String str2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Metric(str, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Notice$lambda$16(String str, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        Notice(str, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit NumberField$lambda$71(String str, String str2, Function1 function1, Modifier modifier, String str3, String str4, boolean z, int i, int i2, Composer composer, int i3) {
        NumberField(str, str2, function1, modifier, str3, str4, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PrimaryButton$lambda$12(String str, Modifier modifier, boolean z, PaddingValues paddingValues, Function0 function0, int i, int i2, Composer composer, int i3) {
        PrimaryButton(str, modifier, z, paddingValues, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ScrollPage_uFdPcIQ$lambda$6(Modifier modifier, float f, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8571ScrollPageuFdPcIQ(modifier, f, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SecondaryButton$lambda$14(String str, Modifier modifier, boolean z, boolean z2, Function0 function0, int i, int i2, Composer composer, int i3) {
        SecondaryButton(str, modifier, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SectionTitle$lambda$10(String str, String str2, int i, int i2, Composer composer, int i3) {
        SectionTitle(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SegmentBar$lambda$41(List list, int i, boolean z, Function1 function1, int i2, int i3, Composer composer, int i4) {
        SegmentBar(list, i, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit SettingLink$lambda$26(Glyph glyph, String str, String str2, String str3, boolean z, boolean z2, Function0 function0, int i, int i2, Composer composer, int i3) {
        SettingLink(glyph, str, str2, str3, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit StatusBadge$lambda$22(TaskStatus taskStatus, int i, Composer composer, int i2) {
        StatusBadge(taskStatus, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SvipMark$lambda$21(Modifier modifier, int i, int i2, Composer composer, int i3) {
        SvipMark(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Symbol_cf5BqRc$lambda$1(Glyph glyph, Modifier modifier, long j, String str, int i, int i2, Composer composer, int i3) {
        m8572Symbolcf5BqRc(glyph, modifier, j, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ToggleSetting$lambda$29(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, Function1 function1, int i, int i2, Composer composer, int i3) {
        ToggleSetting(str, str2, z, z2, z3, z4, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ValuePicker_nXUVpJQ$lambda$67(String str, String str2, List list, String str3, boolean z, Modifier modifier, boolean z2, boolean z3, Set set, int i, C0747Dp c0747Dp, boolean z4, Function1 function1, int i2, int i3, int i4, Composer composer, int i5) {
        m8573ValuePickernXUVpJQ(str, str2, list, str3, z, modifier, z2, z3, set, i, c0747Dp, z4, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    public static final Glyph glyph(CreationMode creationMode) {
        Intrinsics.checkNotNullParameter(creationMode, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[creationMode.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return Glyph.NOTE;
        }
        if (i == 4) {
            return Glyph.GRID;
        }
        if (i == 5) {
            return Glyph.CAKE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0051  */
    /* renamed from: Symbol-cf5BqRc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8572Symbolcf5BqRc(final com.example.xie.workbench.Glyph r15, androidx.compose.p000ui.Modifier r16, long r17, java.lang.String r19, androidx.compose.runtime.Composer r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.m8572Symbolcf5BqRc(com.example.xie.workbench.Glyph, androidx.compose.ui.Modifier, long, java.lang.String, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0053  */
    /* renamed from: IconTile-FNF3uiM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8570IconTileFNF3uiM(final com.example.xie.workbench.Glyph r19, androidx.compose.p000ui.Modifier r20, long r21, androidx.compose.runtime.Composer r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.m8570IconTileFNF3uiM(com.example.xie.workbench.Glyph, androidx.compose.ui.Modifier, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0058  */
    /* renamed from: CloudCard-3Q90X8A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8569CloudCard3Q90X8A(androidx.compose.p000ui.Modifier r21, long r22, float r24, float r25, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.Composer r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.m8569CloudCard3Q90X8A(androidx.compose.ui.Modifier, long, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit CloudCard_3Q90X8A$lambda$4(float f, float f2, Function3 function3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C107@4730L105:Components.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2012925870, i, -1, "com.example.xie.workbench.CloudCard.<anonymous> (Components.kt:107)");
            }
            Modifier m1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(Modifier.INSTANCE, f);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(f2);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1447padding3ABfNKs);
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
            function3.invoke(ColumnScopeInstance.INSTANCE, composer, 6);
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

    /* JADX WARN: Removed duplicated region for block: B:10:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006c  */
    /* renamed from: ScrollPage-uFdPcIQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8571ScrollPageuFdPcIQ(androidx.compose.p000ui.Modifier r21, float r22, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.Composer r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.m8571ScrollPageuFdPcIQ(androidx.compose.ui.Modifier, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SectionTitle(final java.lang.String r28, java.lang.String r29, androidx.compose.runtime.Composer r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.SectionTitle(java.lang.String, java.lang.String, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit SectionTitle$lambda$9$lambda$8$lambda$7(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.heading(semantics);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PrimaryButton(final java.lang.String r17, androidx.compose.p000ui.Modifier r18, boolean r19, androidx.compose.foundation.layout.PaddingValues r20, final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.Composer r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.PrimaryButton(java.lang.String, androidx.compose.ui.Modifier, boolean, androidx.compose.foundation.layout.PaddingValues, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit PrimaryButton$lambda$11(String str, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C130@6071L10,130@6038L55:Components.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1780183325, i, -1, "com.example.xie.workbench.PrimaryButton.<anonymous> (Components.kt:130)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelLarge(), false, composer, 0, 0, 196606);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SecondaryButton(final java.lang.String r29, androidx.compose.p000ui.Modifier r30, boolean r31, boolean r32, final kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.Composer r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.SecondaryButton(java.lang.String, androidx.compose.ui.Modifier, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit SecondaryButton$lambda$13(String str, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C140@6718L10,140@6685L56:Components.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-565460186, i, -1, "com.example.xie.workbench.SecondaryButton.<anonymous> (Components.kt:140)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), false, composer, 0, 0, 196606);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Notice(final java.lang.String r28, androidx.compose.p000ui.Modifier r29, boolean r30, androidx.compose.runtime.Composer r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.Notice(java.lang.String, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004b  */
    /* renamed from: Badge-RIQooxk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8568BadgeRIQooxk(final java.lang.String r28, long r29, long r31, androidx.compose.runtime.Composer r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.m8568BadgeRIQooxk(java.lang.String, long, long, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit SvipBookmark$lambda$18(Path GenericShape, Size size, LayoutDirection layoutDirection) {
        Intrinsics.checkNotNullParameter(GenericShape, "$this$GenericShape");
        Intrinsics.checkNotNullParameter(layoutDirection, "<unused var>");
        GenericShape.moveTo(0.0f, 0.0f);
        GenericShape.lineTo(Float.intBitsToFloat((int) (size.m5195unboximpl() >> 32)), 0.0f);
        GenericShape.lineTo(Float.intBitsToFloat((int) (size.m5195unboximpl() >> 32)), Float.intBitsToFloat((int) (size.m5195unboximpl() & BodyPartID.bodyIdMax)));
        GenericShape.lineTo(Float.intBitsToFloat((int) (size.m5195unboximpl() >> 32)) * 0.25f, Float.intBitsToFloat((int) (size.m5195unboximpl() & BodyPartID.bodyIdMax)));
        GenericShape.lineTo(0.0f, Float.intBitsToFloat((int) (size.m5195unboximpl() & BodyPartID.bodyIdMax)) * 0.63f);
        GenericShape.close();
        return Unit.INSTANCE;
    }

    public static final void SvipMark(Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        Composer startRestartGroup = composer.startRestartGroup(-165630072);
        ComposerKt.sourceInformation(startRestartGroup, "C(SvipMark)N(modifier)170@7943L7,181@8373L10,171@7955L472:Components.kt#o00eoc");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-165630072, i3, -1, "com.example.xie.workbench.SvipMark (Components.kt:169)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Density density = (Density) consume;
            Modifier m1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(BackgroundKt.m892backgroundbw27NRU(companion, ColorKt.Color(4294765767L), SvipBookmark), C0747Dp.m8149constructorimpl(6.0f), 0.0f, C0747Dp.m8149constructorimpl(4.0f), C0747Dp.m8149constructorimpl(1.0f), 2, null);
            long Color = ColorKt.Color(4284366352L);
            long j = density.mo1036toSp0xMU5do(C0747Dp.m8149constructorimpl(10.0f));
            long j2 = density.mo1036toSp0xMU5do(C0747Dp.m8149constructorimpl(13.0f));
            composer2 = startRestartGroup;
            modifier3 = companion;
            LocalizedUiKt.m8673UiTextIbK3jfQ("svip", m1451paddingqDBjuR0$default, Color, j, null, FontWeight.INSTANCE.getBold(), null, TextUnitKt.getSp(0), null, null, j2, 0, false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getLabelSmall(), false, composer2, 12779910, 12586368, 52048);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.SvipMark$lambda$21(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void StatusBadge(final TaskStatus status, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(status, "status");
        Composer startRestartGroup = composer.startRestartGroup(-384681078);
        ComposerKt.sourceInformation(startRestartGroup, "C(StatusBadge)N(status)190@8804L38:Components.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(status.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-384681078, i2, -1, "com.example.xie.workbench.StatusBadge (Components.kt:187)");
            }
            int i3 = WhenMappings.$EnumSwitchMapping$1[status.ordinal()];
            long m8552getBlueStrong0d7_KjU = i3 != 1 ? i3 != 2 ? i3 != 3 ? CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU() : CloudColors.INSTANCE.m8559getMuted0d7_KjU() : CloudColors.INSTANCE.m8565getRed0d7_KjU() : CloudColors.INSTANCE.m8555getGreenInk0d7_KjU();
            int i4 = WhenMappings.$EnumSwitchMapping$1[status.ordinal()];
            m8568BadgeRIQooxk(status.getLabel(), m8552getBlueStrong0d7_KjU, i4 != 1 ? i4 != 2 ? i4 != 3 ? CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU() : CloudColors.INSTANCE.m8549getBackground0d7_KjU() : CloudColors.INSTANCE.m8566getRedSoft0d7_KjU() : CloudColors.INSTANCE.m8556getGreenSoft0d7_KjU(), startRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.StatusBadge$lambda$22(TaskStatus.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SettingLink(final com.example.xie.workbench.Glyph r41, final java.lang.String r42, java.lang.String r43, java.lang.String r44, boolean r45, boolean r46, final kotlin.jvm.functions.Function0<kotlin.Unit> r47, androidx.compose.runtime.Composer r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.SettingLink(com.example.xie.workbench.Glyph, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ToggleSetting(final java.lang.String r33, java.lang.String r34, final boolean r35, boolean r36, boolean r37, boolean r38, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r39, androidx.compose.runtime.Composer r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 987
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.ToggleSetting(java.lang.String, java.lang.String, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ChoiceChips(final java.util.List<java.lang.String> r48, final java.lang.String r49, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r50, androidx.compose.p000ui.Modifier r51, boolean r52, androidx.compose.runtime.Composer r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.ChoiceChips(java.util.List, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit ChoiceChips$lambda$34$lambda$33$lambda$31$lambda$30(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    static final Unit ChoiceChips$lambda$34$lambda$33$lambda$32(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C226@11402L12:Components.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(261744208, i, -1, "com.example.xie.workbench.ChoiceChips.<anonymous>.<anonymous>.<anonymous> (Components.kt:226)");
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0077  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SegmentBar(final java.util.List<java.lang.String> r47, final int r48, boolean r49, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r50, androidx.compose.runtime.Composer r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.SegmentBar(java.util.List, int, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit SegmentBar$lambda$40$lambda$39$lambda$37$lambda$36(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: ValuePicker-nXUVpJQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8573ValuePickernXUVpJQ(final java.lang.String r47, final java.lang.String r48, final java.util.List<java.lang.String> r49, java.lang.String r50, boolean r51, androidx.compose.p000ui.Modifier r52, boolean r53, boolean r54, java.util.Set<java.lang.String> r55, int r56, androidx.compose.p000ui.unit.C0747Dp r57, boolean r58, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r59, androidx.compose.runtime.Composer r60, final int r61, final int r62, final int r63) {
        /*
            Method dump skipped, instructions count: 1679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.m8573ValuePickernXUVpJQ(java.lang.String, java.lang.String, java.util.List, java.lang.String, boolean, androidx.compose.ui.Modifier, boolean, boolean, java.util.Set, int, androidx.compose.ui.unit.Dp, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int, int):void");
    }

    private static final boolean ValuePicker_nXUVpJQ$lambda$43(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ValuePicker_nXUVpJQ$lambda$44(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int ValuePicker_nXUVpJQ$lambda$46(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    static final Unit ValuePicker_nXUVpJQ$lambda$52(List list, final Function1 function1, final int i, final boolean z, final Set set, final MutableState mutableState, ColumnScope columnScope, Composer composer, int i2) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        ComposerKt.sourceInformation(composer2, "C*252@13165L166,252@13343L38,252@13141L241:Components.kt#o00eoc");
        if (composer2.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(933989198, i2, -1, "com.example.xie.workbench.ValuePicker.<anonymous> (Components.kt:252)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final String str = (String) it.next();
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1240011214, true, new Function2() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ComponentsKt.ValuePicker_nXUVpJQ$lambda$52$lambda$51$lambda$48(str, i, z, set, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, 597515012, "CC(remember):Components.kt#9igjgp");
                boolean changed = composer2.changed(function1) | composer2.changed(str);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ComponentsKt.ValuePicker_nXUVpJQ$lambda$52$lambda$51$lambda$50$lambda$49(Function1.this, str, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                AndroidMenu_androidKt.DropdownMenuItem(rememberComposableLambda, (Function0) rememberedValue, null, null, null, false, null, null, null, composer2, 6, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composer2 = composer;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ValuePicker_nXUVpJQ$lambda$52$lambda$51$lambda$48(String str, int i, boolean z, Set set, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C252@13167L162:Components.kt#o00eoc");
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1240011214, i2, -1, "com.example.xie.workbench.ValuePicker.<anonymous>.<anonymous>.<anonymous> (Components.kt:252)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, TextAlign.m8023equalsimpl0(i, TextAlign.INSTANCE.m8028getEnde0LSkKk()) ? SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null) : Modifier.INSTANCE, 0L, 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(i), 0L, 0, false, 0, 0, null, null, z || set.contains(str), composer, 0, 0, 130556);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ValuePicker_nXUVpJQ$lambda$52$lambda$51$lambda$50$lambda$49(Function1 function1, String str, MutableState mutableState) {
        function1.invoke(str);
        ValuePicker_nXUVpJQ$lambda$44(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit ValuePicker_nXUVpJQ$lambda$63(boolean z, final MutableIntState mutableIntState, Modifier modifier, boolean z2, boolean z3, Function3 function3, final MutableState mutableState, final boolean z4, final Set set, final String str, final String str2, final int i, Composer composer, int i2) {
        Modifier.Companion companion;
        ComposerKt.sourceInformation(composer, "C255@13442L1111:Components.kt#o00eoc");
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(110256958, i2, -1, "com.example.xie.workbench.ValuePicker.<anonymous> (Components.kt:255)");
            }
            if (z) {
                composer.startReplaceGroup(-1417244440);
                ComposerKt.sourceInformation(composer, "255@13491L54");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1417243820, "CC(remember):Components.kt#9igjgp");
                Object rememberedValue = composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ComponentsKt.ValuePicker_nXUVpJQ$lambda$63$lambda$54$lambda$53(MutableIntState.this, (LayoutCoordinates) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                companion = OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (Function1) rememberedValue);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1417241978);
                composer.endReplaceGroup();
                companion = Modifier.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m4644setimpl(m4636constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 618465826, "C257@13816L42,256@13589L19,257@13860L503,256@13574L789:Components.kt#o00eoc");
            Modifier m1481heightInVpY3zN4$default = SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), C0747Dp.m8149constructorimpl(z2 ? 56.0f : 48.0f), 0.0f, 2, null);
            RoundedCornerShape m1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            BorderStroke m919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C0747Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
            ButtonColors m2402outlinedButtonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(0L, CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 48, 13);
            ComposerKt.sourceInformationMarkerStart(composer, -1504070613, "CC(remember):Components.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComponentsKt.ValuePicker_nXUVpJQ$lambda$63$lambda$62$lambda$56$lambda$55(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) rememberedValue2, m1481heightInVpY3zN4$default, z3, m1755RoundedCornerShape0680j_4, m2402outlinedButtonColorsro_MJ88, null, m919BorderStrokecXLIe8U, null, null, ComposableLambdaKt.rememberComposableLambda(-1452811450, true, new Function3() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ComponentsKt.ValuePicker_nXUVpJQ$lambda$63$lambda$62$lambda$57(z4, set, str, str2, i, mutableState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 806879238, 416);
            if (z) {
                composer.startReplaceGroup(-1504044873);
                ComposerKt.sourceInformation(composer, "262@14419L16,262@14392L63");
                boolean ValuePicker_nXUVpJQ$lambda$43 = ValuePicker_nXUVpJQ$lambda$43(mutableState);
                ComposerKt.sourceInformationMarkerStart(composer, -1504044056, "CC(remember):Components.kt#9igjgp");
                Object rememberedValue3 = composer.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ComponentsKt.ValuePicker_nXUVpJQ$lambda$63$lambda$62$lambda$59$lambda$58(MutableState.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                DownwardValueMenuKt.DownwardValueMenu(ValuePicker_nXUVpJQ$lambda$43, (Function0) rememberedValue3, ValuePicker_nXUVpJQ$lambda$46(mutableIntState), function3, composer, 3120);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1504042274);
                ComposerKt.sourceInformation(composer, "263@14512L16,263@14473L70");
                boolean ValuePicker_nXUVpJQ$lambda$432 = ValuePicker_nXUVpJQ$lambda$43(mutableState);
                ComposerKt.sourceInformationMarkerStart(composer, -1504041080, "CC(remember):Components.kt#9igjgp");
                Object rememberedValue4 = composer.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ComponentsKt.ValuePicker_nXUVpJQ$lambda$63$lambda$62$lambda$61$lambda$60(MutableState.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(ValuePicker_nXUVpJQ$lambda$432, (Function0) rememberedValue4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, function3, composer, 48, 48, 2044);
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
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ValuePicker_nXUVpJQ$lambda$63$lambda$54$lambda$53(MutableIntState mutableIntState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableIntState.setIntValue(MathKt.roundToInt(LayoutCoordinatesKt.boundsInWindow$default(it, false, 1, null).getBottom()));
        return Unit.INSTANCE;
    }

    static final Unit ValuePicker_nXUVpJQ$lambda$63$lambda$62$lambda$56$lambda$55(MutableState mutableState) {
        ValuePicker_nXUVpJQ$lambda$44(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit ValuePicker_nXUVpJQ$lambda$63$lambda$62$lambda$57(boolean z, Set set, String str, String str2, int i, MutableState mutableState, RowScope OutlinedButton, Composer composer, int i2) {
        int i3;
        String uiText;
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C259@14177L10,259@14021L219,260@14257L92:Components.kt#o00eoc");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(OutlinedButton) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1452811450, i3, -1, "com.example.xie.workbench.ValuePicker.<anonymous>.<anonymous>.<anonymous> (Components.kt:258)");
            }
            if (z || set.contains(str)) {
                composer.startReplaceGroup(-287428365);
                ComposerKt.sourceInformation(composer, "258@13981L13");
                uiText = LocalizedUiKt.uiText(str, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-287427797);
                composer.endReplaceGroup();
                uiText = str;
            }
            if (StringsKt.isBlank(str2)) {
                composer.startReplaceGroup(-287426350);
            } else {
                composer.startReplaceGroup(-287425716);
                ComposerKt.sourceInformation(composer, "259@14118L12");
                uiText = uiText + " " + LocalizedUiKt.uiText(str2, composer, 0);
            }
            composer.endReplaceGroup();
            LocalizedUiKt.m8673UiTextIbK3jfQ(uiText, RowScope.weight$default(OutlinedButton, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(i), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, 0, 12582912, 65020);
            m8572Symbolcf5BqRc(Glyph.CHEVRON_DOWN, RotateKt.rotate(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(16.0f)), ValuePicker_nXUVpJQ$lambda$43(mutableState) ? 180.0f : 0.0f), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), null, composer, 390, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ValuePicker_nXUVpJQ$lambda$63$lambda$62$lambda$59$lambda$58(MutableState mutableState) {
        ValuePicker_nXUVpJQ$lambda$44(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit ValuePicker_nXUVpJQ$lambda$63$lambda$62$lambda$61$lambda$60(MutableState mutableState) {
        ValuePicker_nXUVpJQ$lambda$44(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void NumberField(final java.lang.String r32, final java.lang.String r33, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r34, androidx.compose.p000ui.Modifier r35, java.lang.String r36, java.lang.String r37, boolean r38, androidx.compose.runtime.Composer r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.NumberField(java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit NumberField$lambda$68(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C284@15631L10:Components.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1212664288, i, -1, "com.example.xie.workbench.NumberField.<anonymous> (Components.kt:284)");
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

    static final Unit NumberField$lambda$70(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C284@15581L11:Components.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-238632961, i, -1, "com.example.xie.workbench.NumberField.<anonymous> (Components.kt:284)");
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

    static final Unit NumberField$lambda$69(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C285@15728L11:Components.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(934510163, i, -1, "com.example.xie.workbench.NumberField.<anonymous> (Components.kt:285)");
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Metric(final java.lang.String r28, final java.lang.String r29, androidx.compose.p000ui.Modifier r30, androidx.compose.runtime.Composer r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.Metric(java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EmptyState(final java.lang.String r32, java.lang.String r33, java.lang.String r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.runtime.Composer r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ComponentsKt.EmptyState(java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void FineDivider(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(512734757);
        ComposerKt.sourceInformation(startRestartGroup, "C(FineDivider)309@16972L33:Components.kt#o00eoc");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(512734757, i, -1, "com.example.xie.workbench.FineDivider (Components.kt:309)");
            }
            DividerKt.m2668HorizontalDivider9IZ8Weo(null, 0.0f, CloudColors.INSTANCE.m8558getLine0d7_KjU(), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.ComponentsKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.FineDivider$lambda$78(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
