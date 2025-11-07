/*     */ package br.com.aditum.data.v2;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ import br.com.aditum.data.v2.enums.AbecsCommands;
/*     */ import br.com.aditum.data.v2.enums.TransactionStatus;
/*     */ import br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback;
/*     */ import br.com.aditum.data.v2.model.callbacks.GetClearDataRequest;
/*     */ import br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback;
/*     */ import br.com.aditum.data.v2.model.callbacks.GetMenuSelectionRequest;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface IPaymentCallback
/*     */   extends IInterface
/*     */ {
/*     */   void notification(String paramString, TransactionStatus paramTransactionStatus, AbecsCommands paramAbecsCommands) throws RemoteException;
/*     */   
/*     */   void pinNotification(String paramString, int paramInt) throws RemoteException;
/*     */   
/*     */   void startGetClearData(GetClearDataRequest paramGetClearDataRequest, GetClearDataFinishedCallback paramGetClearDataFinishedCallback) throws RemoteException;
/*     */   
/*     */   void startGetMenuSelection(GetMenuSelectionRequest paramGetMenuSelectionRequest, GetMenuSelectionFinishedCallback paramGetMenuSelectionFinishedCallback) throws RemoteException;
/*     */   
/*     */   void qrCodeGenerated(String paramString, int paramInt) throws RemoteException;
/*     */   
/*     */   public static class Default
/*     */     implements IPaymentCallback
/*     */   {
/*     */     public void notification(String message, TransactionStatus transactionStatus, AbecsCommands command) throws RemoteException {}
/*     */     
/*     */     public void pinNotification(String message, int length) throws RemoteException {}
/*     */     
/*     */     public void startGetClearData(GetClearDataRequest clearDataRequest, GetClearDataFinishedCallback callback) throws RemoteException {}
/*     */     
/*     */     public void startGetMenuSelection(GetMenuSelectionRequest clearDataRequest, GetMenuSelectionFinishedCallback callback) throws RemoteException {}
/*     */     
/*     */     public void qrCodeGenerated(String qrCode, int expirationTime) throws RemoteException {}
/*     */     
/*     */     public IBinder asBinder() {
/*  75 */       return null;
/*     */     } }
/*     */   public static abstract class Stub extends Binder implements IPaymentCallback { private static final String DESCRIPTOR = "br.com.aditum.data.v2.IPaymentCallback";
/*     */     static final int TRANSACTION_notification = 1;
/*     */     static final int TRANSACTION_pinNotification = 2;
/*     */     static final int TRANSACTION_startGetClearData = 3;
/*     */     static final int TRANSACTION_startGetMenuSelection = 4;
/*     */     static final int TRANSACTION_qrCodeGenerated = 5;
/*     */     
/*     */     public Stub() {
/*  85 */       attachInterface(this, "br.com.aditum.data.v2.IPaymentCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static IPaymentCallback asInterface(IBinder obj) {
/*  93 */       if (obj == null) {
/*  94 */         return null;
/*     */       }
/*  96 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.data.v2.IPaymentCallback");
/*  97 */       if (iin != null && iin instanceof IPaymentCallback) {
/*  98 */         return (IPaymentCallback)iin;
/*     */       }
/* 100 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/* 104 */       return (IBinder)this; } public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException { String str1; GetClearDataRequest getClearDataRequest; GetMenuSelectionRequest getMenuSelectionRequest; String _arg0; TransactionStatus transactionStatus; int i; GetClearDataFinishedCallback getClearDataFinishedCallback;
/*     */       GetMenuSelectionFinishedCallback getMenuSelectionFinishedCallback;
/*     */       int _arg1;
/*     */       AbecsCommands _arg2;
/* 108 */       String descriptor = "br.com.aditum.data.v2.IPaymentCallback";
/* 109 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/* 113 */           reply.writeString(descriptor);
/* 114 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/* 118 */           data.enforceInterface(descriptor);
/*     */           
/* 120 */           str1 = data.readString();
/*     */           
/* 122 */           if (0 != data.readInt()) {
/* 123 */             transactionStatus = (TransactionStatus)TransactionStatus.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/* 126 */             transactionStatus = null;
/*     */           } 
/*     */           
/* 129 */           if (0 != data.readInt()) {
/* 130 */             _arg2 = (AbecsCommands)AbecsCommands.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/* 133 */             _arg2 = null;
/*     */           } 
/* 135 */           notification(str1, transactionStatus, _arg2);
/* 136 */           reply.writeNoException();
/* 137 */           return true;
/*     */ 
/*     */         
/*     */         case 2:
/* 141 */           data.enforceInterface(descriptor);
/*     */           
/* 143 */           str1 = data.readString();
/*     */           
/* 145 */           i = data.readInt();
/* 146 */           pinNotification(str1, i);
/* 147 */           reply.writeNoException();
/* 148 */           return true;
/*     */ 
/*     */         
/*     */         case 3:
/* 152 */           data.enforceInterface(descriptor);
/*     */           
/* 154 */           if (0 != data.readInt()) {
/* 155 */             getClearDataRequest = (GetClearDataRequest)GetClearDataRequest.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/* 158 */             getClearDataRequest = null;
/*     */           } 
/*     */           
/* 161 */           getClearDataFinishedCallback = GetClearDataFinishedCallback.Stub.asInterface(data.readStrongBinder());
/* 162 */           startGetClearData(getClearDataRequest, getClearDataFinishedCallback);
/* 163 */           reply.writeNoException();
/* 164 */           return true;
/*     */ 
/*     */         
/*     */         case 4:
/* 168 */           data.enforceInterface(descriptor);
/*     */           
/* 170 */           if (0 != data.readInt()) {
/* 171 */             getMenuSelectionRequest = (GetMenuSelectionRequest)GetMenuSelectionRequest.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/* 174 */             getMenuSelectionRequest = null;
/*     */           } 
/*     */           
/* 177 */           getMenuSelectionFinishedCallback = GetMenuSelectionFinishedCallback.Stub.asInterface(data.readStrongBinder());
/* 178 */           startGetMenuSelection(getMenuSelectionRequest, getMenuSelectionFinishedCallback);
/* 179 */           reply.writeNoException();
/* 180 */           return true;
/*     */ 
/*     */         
/*     */         case 5:
/* 184 */           data.enforceInterface(descriptor);
/*     */           
/* 186 */           _arg0 = data.readString();
/*     */           
/* 188 */           _arg1 = data.readInt();
/* 189 */           qrCodeGenerated(_arg0, _arg1);
/* 190 */           reply.writeNoException();
/* 191 */           return true;
/*     */       } 
/*     */ 
/*     */       
/* 195 */       return super.onTransact(code, data, reply, flags); }
/*     */ 
/*     */     
/*     */     private static class Proxy
/*     */       implements IPaymentCallback {
/*     */       private IBinder mRemote;
/*     */       public static IPaymentCallback sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/* 204 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/* 208 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/* 212 */         return "br.com.aditum.data.v2.IPaymentCallback";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void notification(String message, TransactionStatus transactionStatus, AbecsCommands command) throws RemoteException {
/* 225 */         Parcel _data = Parcel.obtain();
/* 226 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 228 */           _data.writeInterfaceToken("br.com.aditum.data.v2.IPaymentCallback");
/* 229 */           _data.writeString(message);
/* 230 */           if (transactionStatus != null) {
/* 231 */             _data.writeInt(1);
/* 232 */             transactionStatus.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 235 */             _data.writeInt(0);
/*     */           } 
/* 237 */           if (command != null) {
/* 238 */             _data.writeInt(1);
/* 239 */             command.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 242 */             _data.writeInt(0);
/*     */           } 
/* 244 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 245 */           if (!_status && IPaymentCallback.Stub.getDefaultImpl() != null) {
/* 246 */             IPaymentCallback.Stub.getDefaultImpl().notification(message, transactionStatus, command);
/*     */             return;
/*     */           } 
/* 249 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 252 */           _reply.recycle();
/* 253 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void pinNotification(String message, int length) throws RemoteException {
/* 269 */         Parcel _data = Parcel.obtain();
/* 270 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 272 */           _data.writeInterfaceToken("br.com.aditum.data.v2.IPaymentCallback");
/* 273 */           _data.writeString(message);
/* 274 */           _data.writeInt(length);
/* 275 */           boolean _status = this.mRemote.transact(2, _data, _reply, 0);
/* 276 */           if (!_status && IPaymentCallback.Stub.getDefaultImpl() != null) {
/* 277 */             IPaymentCallback.Stub.getDefaultImpl().pinNotification(message, length);
/*     */             return;
/*     */           } 
/* 280 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 283 */           _reply.recycle();
/* 284 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void startGetClearData(GetClearDataRequest clearDataRequest, GetClearDataFinishedCallback callback) throws RemoteException {
/* 296 */         Parcel _data = Parcel.obtain();
/* 297 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 299 */           _data.writeInterfaceToken("br.com.aditum.data.v2.IPaymentCallback");
/* 300 */           if (clearDataRequest != null) {
/* 301 */             _data.writeInt(1);
/* 302 */             clearDataRequest.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 305 */             _data.writeInt(0);
/*     */           } 
/* 307 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 308 */           boolean _status = this.mRemote.transact(3, _data, _reply, 0);
/* 309 */           if (!_status && IPaymentCallback.Stub.getDefaultImpl() != null) {
/* 310 */             IPaymentCallback.Stub.getDefaultImpl().startGetClearData(clearDataRequest, callback);
/*     */             return;
/*     */           } 
/* 313 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 316 */           _reply.recycle();
/* 317 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void startGetMenuSelection(GetMenuSelectionRequest clearDataRequest, GetMenuSelectionFinishedCallback callback) throws RemoteException {
/* 330 */         Parcel _data = Parcel.obtain();
/* 331 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 333 */           _data.writeInterfaceToken("br.com.aditum.data.v2.IPaymentCallback");
/* 334 */           if (clearDataRequest != null) {
/* 335 */             _data.writeInt(1);
/* 336 */             clearDataRequest.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 339 */             _data.writeInt(0);
/*     */           } 
/* 341 */           _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/* 342 */           boolean _status = this.mRemote.transact(4, _data, _reply, 0);
/* 343 */           if (!_status && IPaymentCallback.Stub.getDefaultImpl() != null) {
/* 344 */             IPaymentCallback.Stub.getDefaultImpl().startGetMenuSelection(clearDataRequest, callback);
/*     */             return;
/*     */           } 
/* 347 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 350 */           _reply.recycle();
/* 351 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void qrCodeGenerated(String qrCode, int expirationTime) throws RemoteException {
/* 364 */         Parcel _data = Parcel.obtain();
/* 365 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 367 */           _data.writeInterfaceToken("br.com.aditum.data.v2.IPaymentCallback");
/* 368 */           _data.writeString(qrCode);
/* 369 */           _data.writeInt(expirationTime);
/* 370 */           boolean _status = this.mRemote.transact(5, _data, _reply, 0);
/* 371 */           if (!_status && IPaymentCallback.Stub.getDefaultImpl() != null) {
/* 372 */             IPaymentCallback.Stub.getDefaultImpl().qrCodeGenerated(qrCode, expirationTime);
/*     */             return;
/*     */           } 
/* 375 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 378 */           _reply.recycle();
/* 379 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(IPaymentCallback impl) {
/* 393 */       if (Proxy.sDefaultImpl != null) {
/* 394 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 396 */       if (impl != null) {
/* 397 */         Proxy.sDefaultImpl = impl;
/* 398 */         return true;
/*     */       } 
/* 400 */       return false;
/*     */     }
/*     */     public static IPaymentCallback getDefaultImpl() {
/* 403 */       return Proxy.sDefaultImpl;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class Proxy implements IPaymentCallback {
/*     */     private IBinder mRemote;
/*     */     public static IPaymentCallback sDefaultImpl;
/*     */     
/*     */     Proxy(IBinder remote) {
/*     */       this.mRemote = remote;
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*     */       return this.mRemote;
/*     */     }
/*     */     
/*     */     public String getInterfaceDescriptor() {
/*     */       return "br.com.aditum.data.v2.IPaymentCallback";
/*     */     }
/*     */     
/*     */     public void notification(String message, TransactionStatus transactionStatus, AbecsCommands command) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.IPaymentCallback");
/*     */         _data.writeString(message);
/*     */         if (transactionStatus != null) {
/*     */           _data.writeInt(1);
/*     */           transactionStatus.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         if (command != null) {
/*     */           _data.writeInt(1);
/*     */           command.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && IPaymentCallback.Stub.getDefaultImpl() != null) {
/*     */           IPaymentCallback.Stub.getDefaultImpl().notification(message, transactionStatus, command);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void pinNotification(String message, int length) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.IPaymentCallback");
/*     */         _data.writeString(message);
/*     */         _data.writeInt(length);
/*     */         boolean _status = this.mRemote.transact(2, _data, _reply, 0);
/*     */         if (!_status && IPaymentCallback.Stub.getDefaultImpl() != null) {
/*     */           IPaymentCallback.Stub.getDefaultImpl().pinNotification(message, length);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void startGetClearData(GetClearDataRequest clearDataRequest, GetClearDataFinishedCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.IPaymentCallback");
/*     */         if (clearDataRequest != null) {
/*     */           _data.writeInt(1);
/*     */           clearDataRequest.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(3, _data, _reply, 0);
/*     */         if (!_status && IPaymentCallback.Stub.getDefaultImpl() != null) {
/*     */           IPaymentCallback.Stub.getDefaultImpl().startGetClearData(clearDataRequest, callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void startGetMenuSelection(GetMenuSelectionRequest clearDataRequest, GetMenuSelectionFinishedCallback callback) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.IPaymentCallback");
/*     */         if (clearDataRequest != null) {
/*     */           _data.writeInt(1);
/*     */           clearDataRequest.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         _data.writeStrongBinder((callback != null) ? callback.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(4, _data, _reply, 0);
/*     */         if (!_status && IPaymentCallback.Stub.getDefaultImpl() != null) {
/*     */           IPaymentCallback.Stub.getDefaultImpl().startGetMenuSelection(clearDataRequest, callback);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void qrCodeGenerated(String qrCode, int expirationTime) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.IPaymentCallback");
/*     */         _data.writeString(qrCode);
/*     */         _data.writeInt(expirationTime);
/*     */         boolean _status = this.mRemote.transact(5, _data, _reply, 0);
/*     */         if (!_status && IPaymentCallback.Stub.getDefaultImpl() != null) {
/*     */           IPaymentCallback.Stub.getDefaultImpl().qrCodeGenerated(qrCode, expirationTime);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/IPaymentCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */