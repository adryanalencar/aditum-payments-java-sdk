/*    */ package br.com.aditum.data.v2.enums;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import android.os.Parcelable;
/*    */ import kotlin.Metadata;
/*    */ import kotlin.jvm.JvmField;
/*    */ import kotlin.jvm.JvmStatic;
/*    */ import kotlin.jvm.internal.DefaultConstructorMarker;
/*    */ import kotlin.jvm.internal.Intrinsics;
/*    */ import kotlin.jvm.internal.SourceDebugExtension;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\020\n\002\030\002\n\000\n\002\020\b\n\002\b\006\n\002\020\002\n\000\n\002\030\002\n\002\b\013\b\001\030\000 \0272\b\022\004\022\0020\0000\0012\0020\002:\001\027B\017\b\002\022\006\020\003\032\0020\004¢\006\002\020\005J\b\020\b\032\0020\004H\026J\006\020\t\032\0020\004J\030\020\n\032\0020\0132\006\020\f\032\0020\r2\006\020\016\032\0020\004H\026R\021\020\003\032\0020\004¢\006\b\n\000\032\004\b\006\020\007j\002\b\017j\002\b\020j\002\b\021j\002\b\022j\002\b\023j\002\b\024j\002\b\025j\002\b\026¨\006\030"}, d2 = {"Lbr/com/aditum/data/v2/enums/ChargeStatus;", "", "Landroid/os/Parcelable;", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "describeContents", "toInt", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Undefined", "Authorized", "PreAuthorized", "Canceled", "Partial", "NotAuthorized", "Pending", "PendingCancel", "Companion", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ public enum ChargeStatus
/*    */   implements Parcelable
/*    */ {
/* 17 */   Undefined(0),
/*    */ 
/*    */ 
/*    */   
/* 21 */   Authorized(1),
/*    */ 
/*    */ 
/*    */   
/* 25 */   PreAuthorized(2),
/*    */ 
/*    */ 
/*    */   
/* 29 */   Canceled(4),
/*    */ 
/*    */ 
/*    */   
/* 33 */   Partial(5),
/*    */ 
/*    */ 
/*    */   
/* 37 */   NotAuthorized(6),
/*    */ 
/*    */ 
/*    */   
/* 41 */   Pending(7),
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 46 */   PendingCancel(8); @NotNull public static final Companion Companion; private final int value; @JvmField @NotNull public static final Parcelable.Creator<ChargeStatus> CREATOR; ChargeStatus(int value) { this.value = value; } public final int getValue() { return this.value; } public void writeToParcel(@NotNull Parcel dest, int flags) { Intrinsics.checkNotNullParameter(dest, "dest"); dest.writeInt(ordinal()); } public int describeContents() { return 0; } public final int toInt() { return this.value; } static { Companion = new Companion(null);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 74 */     CREATOR = new ChargeStatus$Companion$CREATOR$1(); } @JvmStatic @NotNull public static final ChargeStatus fromInt(int value) { return Companion.fromInt(value); } @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\002\b\002\n\002\030\002\n\002\030\002\n\002\b\002\n\002\020\b\n\000\b\003\030\0002\0020\001B\007\b\002¢\006\002\020\002J\020\020\006\032\0020\0052\006\020\007\032\0020\bH\007R\026\020\003\032\b\022\004\022\0020\0050\0048\006X\004¢\006\002\n\000¨\006\t"}, d2 = {"Lbr/com/aditum/data/v2/enums/ChargeStatus$Companion;", "", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lbr/com/aditum/data/v2/enums/ChargeStatus;", "fromInt", "value", "", "AditumSdkIntegration-2.3.7-App2App.763915_release"}) @SourceDebugExtension({"SMAP\nChargeStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChargeStatus.kt\nbr/com/aditum/data/v2/enums/ChargeStatus$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,85:1\n1282#2,2:86\n*S KotlinDebug\n*F\n+ 1 ChargeStatus.kt\nbr/com/aditum/data/v2/enums/ChargeStatus$Companion\n*L\n70#1:86,2\n*E\n"}) public static final class Companion {
/*    */     private Companion() {} @JvmStatic @NotNull public final ChargeStatus fromInt(int value) { // Byte code:
/*    */       //   0: invokestatic values : ()[Lbr/com/aditum/data/v2/enums/ChargeStatus;
/*    */       //   3: astore_2
/*    */       //   4: iconst_0
/*    */       //   5: istore_3
/*    */       //   6: iconst_0
/*    */       //   7: istore #4
/*    */       //   9: aload_2
/*    */       //   10: arraylength
/*    */       //   11: istore #5
/*    */       //   13: iload #4
/*    */       //   15: iload #5
/*    */       //   17: if_icmpge -> 61
/*    */       //   20: aload_2
/*    */       //   21: iload #4
/*    */       //   23: aaload
/*    */       //   24: astore #6
/*    */       //   26: aload #6
/*    */       //   28: astore #7
/*    */       //   30: iconst_0
/*    */       //   31: istore #8
/*    */       //   33: aload #7
/*    */       //   35: invokevirtual getValue : ()I
/*    */       //   38: iload_1
/*    */       //   39: if_icmpne -> 46
/*    */       //   42: iconst_1
/*    */       //   43: goto -> 47
/*    */       //   46: iconst_0
/*    */       //   47: ifeq -> 55
/*    */       //   50: aload #6
/*    */       //   52: goto -> 62
/*    */       //   55: iinc #4, 1
/*    */       //   58: goto -> 13
/*    */       //   61: aconst_null
/*    */       //   62: dup
/*    */       //   63: ifnonnull -> 70
/*    */       //   66: pop
/*    */       //   67: getstatic br/com/aditum/data/v2/enums/ChargeStatus.Undefined : Lbr/com/aditum/data/v2/enums/ChargeStatus;
/*    */       //   70: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #70	-> 0
/*    */       //   #86	-> 6
/*    */       //   #70	-> 33
/*    */       //   #86	-> 47
/*    */       //   #87	-> 61
/*    */       //   #70	-> 62
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   33	14	8	$i$a$-firstOrNull-ChargeStatus$Companion$fromInt$1	I
/*    */       //   30	17	7	it	Lbr/com/aditum/data/v2/enums/ChargeStatus;
/*    */       //   26	29	6	element$iv	Ljava/lang/Object;
/*    */       //   6	56	3	$i$f$firstOrNull	I
/*    */       //   4	58	2	$this$firstOrNull$iv	[Ljava/lang/Object;
/*    */       //   0	71	0	this	Lbr/com/aditum/data/v2/enums/ChargeStatus$Companion;
/*    */       //   0	71	1	value	I } } @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000%\n\000\n\002\030\002\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\021\n\000\n\002\020\b\n\002\b\002*\001\000\b\n\030\0002\b\022\004\022\0020\0020\001J\020\020\003\032\0020\0022\006\020\004\032\0020\005H\026J\035\020\006\032\n\022\006\022\004\030\0010\0020\0072\006\020\b\032\0020\tH\026¢\006\002\020\n¨\006\013"}, d2 = {"br/com/aditum/data/v2/enums/ChargeStatus$Companion$CREATOR$1", "Landroid/os/Parcelable$Creator;", "Lbr/com/aditum/data/v2/enums/ChargeStatus;", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lbr/com/aditum/data/v2/enums/ChargeStatus;", "AditumSdkIntegration-2.3.7-App2App.763915_release"}) public static final class ChargeStatus$Companion$CREATOR$1 implements Parcelable.Creator<ChargeStatus> {
/* 76 */     @NotNull public ChargeStatus createFromParcel(@NotNull Parcel parcel) { Intrinsics.checkNotNullParameter(parcel, "parcel"); return ChargeStatus.values()[parcel.readInt()]; }
/*    */     
/*    */     @NotNull
/*    */     public ChargeStatus[] newArray(int size) {
/* 80 */       return new ChargeStatus[size];
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/enums/ChargeStatus.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */