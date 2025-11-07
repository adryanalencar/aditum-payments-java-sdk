/*    */ package br.com.aditum.data.v2.model.transactions;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import android.os.Parcelable;
/*    */ import br.com.aditum.data.v2.enums.SendReceiptType;
/*    */ import kotlin.Metadata;
/*    */ import kotlin.jvm.internal.Intrinsics;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000:\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\f\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B\035\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005¢\006\002\020\007J\t\020\r\032\0020\003HÆ\003J\t\020\016\032\0020\005HÆ\003J\t\020\017\032\0020\005HÆ\003J'\020\020\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\005HÆ\001J\t\020\021\032\0020\022HÖ\001J\023\020\023\032\0020\0242\b\020\025\032\004\030\0010\026HÖ\003J\t\020\027\032\0020\022HÖ\001J\t\020\030\032\0020\005HÖ\001J\031\020\031\032\0020\0322\006\020\033\032\0020\0342\006\020\035\032\0020\022HÖ\001R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\n\020\013R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\f\020\013¨\006\036"}, d2 = {"Lbr/com/aditum/data/v2/model/transactions/SendReceiptRequest;", "Landroid/os/Parcelable;", "method", "Lbr/com/aditum/data/v2/enums/SendReceiptType;", "sendTo", "", "transactionId", "(Lbr/com/aditum/data/v2/enums/SendReceiptType;Ljava/lang/String;Ljava/lang/String;)V", "getMethod", "()Lbr/com/aditum/data/v2/enums/SendReceiptType;", "getSendTo", "()Ljava/lang/String;", "getTransactionId", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class SendReceiptRequest implements Parcelable {
/*    */   @NotNull
/*    */   private final SendReceiptType method;
/*    */   @NotNull
/*    */   private final String sendTo;
/*    */   @NotNull
/*    */   private final String transactionId;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<SendReceiptRequest> CREATOR = new Creator();
/*    */   
/* 23 */   public SendReceiptRequest(@NotNull SendReceiptType method, @NotNull String sendTo, @NotNull String transactionId) { this.method = method;
/* 24 */     this.sendTo = sendTo;
/* 25 */     this.transactionId = transactionId; } @NotNull public final String getTransactionId() { return this.transactionId; }
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   public final SendReceiptType getMethod() {
/*    */     return this.method;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final String getSendTo() {
/*    */     return this.sendTo;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final SendReceiptType component1() {
/*    */     return this.method;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final String component2() {
/*    */     return this.sendTo;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final String component3() {
/*    */     return this.transactionId;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final SendReceiptRequest copy(@NotNull SendReceiptType method, @NotNull String sendTo, @NotNull String transactionId) {
/*    */     Intrinsics.checkNotNullParameter(method, "method");
/*    */     Intrinsics.checkNotNullParameter(sendTo, "sendTo");
/*    */     Intrinsics.checkNotNullParameter(transactionId, "transactionId");
/*    */     return new SendReceiptRequest(method, sendTo, transactionId);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "SendReceiptRequest(method=" + this.method + ", sendTo=" + this.sendTo + ", transactionId=" + this.transactionId + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = this.method.hashCode();
/*    */     result = result * 31 + this.sendTo.hashCode();
/*    */     return result * 31 + this.transactionId.hashCode();
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof SendReceiptRequest))
/*    */       return false; 
/*    */     SendReceiptRequest sendReceiptRequest = (SendReceiptRequest)other;
/*    */     return (this.method != sendReceiptRequest.method) ? false : (!Intrinsics.areEqual(this.sendTo, sendReceiptRequest.sendTo) ? false : (!!Intrinsics.areEqual(this.transactionId, sendReceiptRequest.transactionId)));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     this.method.writeToParcel(out, flags);
/*    */     out.writeString(this.sendTo);
/*    */     out.writeString(this.transactionId);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<SendReceiptRequest> {
/*    */     @NotNull
/*    */     public final SendReceiptRequest[] newArray(int size) {
/*    */       return new SendReceiptRequest[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final SendReceiptRequest createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new SendReceiptRequest((SendReceiptType)SendReceiptType.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/transactions/SendReceiptRequest.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */