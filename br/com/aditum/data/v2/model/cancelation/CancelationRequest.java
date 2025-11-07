/*    */ package br.com.aditum.data.v2.model.cancelation;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import android.os.Parcelable;
/*    */ import kotlin.Metadata;
/*    */ import kotlin.jvm.internal.DefaultConstructorMarker;
/*    */ import kotlin.jvm.internal.Intrinsics;
/*    */ import kotlinx.parcelize.Parcelize;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000>\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\013\n\002\b\002\n\002\020\t\n\002\b\f\n\002\020\b\n\002\b\002\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B+\022\006\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\b\b\002\020\006\032\0020\005\022\b\b\002\020\007\032\0020\b¢\006\002\020\tJ\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\005HÆ\003J\t\020\021\032\0020\005HÆ\003J\t\020\022\032\0020\bHÆ\003J1\020\023\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0052\b\b\002\020\007\032\0020\bHÆ\001J\t\020\024\032\0020\025HÖ\001J\023\020\026\032\0020\0052\b\020\027\032\004\030\0010\030HÖ\003J\t\020\031\032\0020\025HÖ\001J\t\020\032\032\0020\003HÖ\001J\031\020\033\032\0020\0342\006\020\035\032\0020\0362\006\020\037\032\0020\025HÖ\001R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\n\020\013R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\006\020\fR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\004\020\fR\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\r\020\016¨\006 "}, d2 = {"Lbr/com/aditum/data/v2/model/cancelation/CancelationRequest;", "Landroid/os/Parcelable;", "nsu", "", "isReversal", "", "isPartial", "entryAmount", "", "(Ljava/lang/String;ZZJ)V", "getEntryAmount", "()J", "()Z", "getNsu", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class CancelationRequest
/*    */   implements Parcelable
/*    */ {
/*    */   @NotNull
/*    */   private final String nsu;
/*    */   private final boolean isReversal;
/*    */   private final boolean isPartial;
/*    */   private final long entryAmount;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<CancelationRequest> CREATOR = new Creator();
/*    */   
/*    */   public CancelationRequest(@NotNull String nsu, boolean isReversal, boolean isPartial, long entryAmount) {
/* 30 */     this.nsu = nsu;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 37 */     this.isReversal = isReversal;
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
/* 48 */     this.isPartial = isPartial;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 58 */     this.entryAmount = entryAmount; } public final long getEntryAmount() { return this.entryAmount; }
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   public final String getNsu() {
/*    */     return this.nsu;
/*    */   }
/*    */   
/*    */   public final boolean isReversal() {
/*    */     return this.isReversal;
/*    */   }
/*    */   
/*    */   public final boolean isPartial() {
/*    */     return this.isPartial;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final String component1() {
/*    */     return this.nsu;
/*    */   }
/*    */   
/*    */   public final boolean component2() {
/*    */     return this.isReversal;
/*    */   }
/*    */   
/*    */   public final boolean component3() {
/*    */     return this.isPartial;
/*    */   }
/*    */   
/*    */   public final long component4() {
/*    */     return this.entryAmount;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final CancelationRequest copy(@NotNull String nsu, boolean isReversal, boolean isPartial, long entryAmount) {
/*    */     Intrinsics.checkNotNullParameter(nsu, "nsu");
/*    */     return new CancelationRequest(nsu, isReversal, isPartial, entryAmount);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "CancelationRequest(nsu=" + this.nsu + ", isReversal=" + this.isReversal + ", isPartial=" + this.isPartial + ", entryAmount=" + this.entryAmount + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = this.nsu.hashCode();
/*    */     if (this.isReversal);
/*    */     result = result * 31 + 1;
/*    */     if (this.isPartial);
/*    */     result = result * 31 + 1;
/*    */     return result * 31 + Long.hashCode(this.entryAmount);
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof CancelationRequest))
/*    */       return false; 
/*    */     CancelationRequest cancelationRequest = (CancelationRequest)other;
/*    */     return !Intrinsics.areEqual(this.nsu, cancelationRequest.nsu) ? false : ((this.isReversal != cancelationRequest.isReversal) ? false : ((this.isPartial != cancelationRequest.isPartial) ? false : (!(this.entryAmount != cancelationRequest.entryAmount))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeString(this.nsu);
/*    */     out.writeInt(this.isReversal ? 1 : 0);
/*    */     out.writeInt(this.isPartial ? 1 : 0);
/*    */     out.writeLong(this.entryAmount);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<CancelationRequest> {
/*    */     @NotNull
/*    */     public final CancelationRequest[] newArray(int size) {
/*    */       return new CancelationRequest[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final CancelationRequest createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new CancelationRequest(parcel.readString(), (parcel.readInt() != 0), (parcel.readInt() != 0), parcel.readLong());
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/cancelation/CancelationRequest.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */