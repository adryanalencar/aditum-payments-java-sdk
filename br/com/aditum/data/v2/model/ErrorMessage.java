/*    */ package br.com.aditum.data.v2.model;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\030\002\n\000\n\002\020\b\n\000\n\002\020\016\n\002\b\024\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B)\022\n\b\002\020\002\032\004\030\0010\003\022\n\b\002\020\004\032\004\030\0010\005\022\n\b\002\020\006\032\004\030\0010\005¢\006\002\020\007J\020\020\023\032\004\030\0010\003HÆ\003¢\006\002\020\tJ\013\020\024\032\004\030\0010\005HÆ\003J\013\020\025\032\004\030\0010\005HÆ\003J2\020\026\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\n\b\002\020\004\032\004\030\0010\0052\n\b\002\020\006\032\004\030\0010\005HÆ\001¢\006\002\020\027J\t\020\030\032\0020\003HÖ\001J\023\020\031\032\0020\0322\b\020\033\032\004\030\0010\034HÖ\003J\t\020\035\032\0020\003HÖ\001J\t\020\036\032\0020\005HÖ\001J\031\020\037\032\0020 2\006\020!\032\0020\"2\006\020#\032\0020\003HÖ\001R\036\020\002\032\004\030\0010\003X\016¢\006\020\n\002\020\f\032\004\b\b\020\t\"\004\b\n\020\013R\034\020\006\032\004\030\0010\005X\016¢\006\016\n\000\032\004\b\r\020\016\"\004\b\017\020\020R\034\020\004\032\004\030\0010\005X\016¢\006\016\n\000\032\004\b\021\020\016\"\004\b\022\020\020¨\006$"}, d2 = {"Lbr/com/aditum/data/v2/model/ErrorMessage;", "Landroid/os/Parcelable;", "code", "", "message", "", "description", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/Integer;", "setCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getMessage", "setMessage", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lbr/com/aditum/data/v2/model/ErrorMessage;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class ErrorMessage implements Parcelable {
/*    */   @Nullable
/*    */   private Integer code;
/*    */   @Nullable
/*    */   private String message;
/*    */   @Nullable
/*    */   private String description;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<ErrorMessage> CREATOR = new Creator();
/*    */   
/* 19 */   public ErrorMessage(@Nullable Integer code, @Nullable String message, @Nullable String description) { this.code = code;
/* 20 */     this.message = message;
/* 21 */     this.description = description; } @Nullable public final Integer getCode() { return this.code; } public final void setCode(@Nullable Integer <set-?>) { this.code = <set-?>; } @Nullable public final String getDescription() { return this.description; } @Nullable public final String getMessage() { return this.message; } public final void setMessage(@Nullable String <set-?>) { this.message = <set-?>; } public final void setDescription(@Nullable String <set-?>) { this.description = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final Integer component1() {
/*    */     return this.code;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component2() {
/*    */     return this.message;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component3() {
/*    */     return this.description;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final ErrorMessage copy(@Nullable Integer code, @Nullable String message, @Nullable String description) {
/*    */     return new ErrorMessage(code, message, description);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "ErrorMessage(code=" + this.code + ", message=" + this.message + ", description=" + this.description + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.code == null) ? 0 : this.code.hashCode();
/*    */     result = result * 31 + ((this.message == null) ? 0 : this.message.hashCode());
/*    */     return result * 31 + ((this.description == null) ? 0 : this.description.hashCode());
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof ErrorMessage))
/*    */       return false; 
/*    */     ErrorMessage errorMessage = (ErrorMessage)other;
/*    */     return !Intrinsics.areEqual(this.code, errorMessage.code) ? false : (!Intrinsics.areEqual(this.message, errorMessage.message) ? false : (!!Intrinsics.areEqual(this.description, errorMessage.description)));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     Integer integer = this.code;
/*    */     if (integer == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       out.writeInt(integer.intValue());
/*    */     } 
/*    */     out.writeString(this.message);
/*    */     out.writeString(this.description);
/*    */   }
/*    */   
/*    */   public ErrorMessage() {
/*    */     this(null, null, null, 7, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<ErrorMessage> {
/*    */     @NotNull
/*    */     public final ErrorMessage[] newArray(int size) {
/*    */       return new ErrorMessage[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final ErrorMessage createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new ErrorMessage((parcel.readInt() == 0) ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString());
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/ErrorMessage.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */