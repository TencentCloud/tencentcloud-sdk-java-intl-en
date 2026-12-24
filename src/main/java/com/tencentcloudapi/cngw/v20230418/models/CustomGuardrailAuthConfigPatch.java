/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CustomGuardrailAuthConfigPatch extends AbstractModel {

    /**
    * <p>Valid authentication types are none, api_key, hmac, and oauth2. When modifying, existing credentials can continue to be used if omitted.</p>
    */
    @SerializedName("AuthType")
    @Expose
    private String AuthType;

    /**
    * <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. A valid HTTP Header name required when AuthType=api_key, for example, X-Audit-Key or Authorization. Protocol-reserved headers are not allowed. It must not be specified when AuthType=none.</p>
    */
    @SerializedName("HeaderName")
    @Expose
    private String HeaderName;

    /**
    * <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when AuthType=api_key. It is sent as the complete Header value as-is. For Bearer, the caller must include the prefix. When modifying, omit this field to continue using the saved key. HasApiKey cannot be used as a substitute for the actual key.</p>
    */
    @SerializedName("ApiKey")
    @Expose
    private String ApiKey;

    /**
    * <p>true indicates clearing the saved key. It cannot be passed together with ApiKey. If only ClearApiKey=true is passed, the authentication type is also switched to none and the authentication Header is cleared. You can also clear the existing key by setting AuthType=none.</p><p>Omit this field to retain the original value when modifying.</p>
    */
    @SerializedName("ClearApiKey")
    @Expose
    private Boolean ClearApiKey;

    /**
     * Get <p>Valid authentication types are none, api_key, hmac, and oauth2. When modifying, existing credentials can continue to be used if omitted.</p> 
     * @return AuthType <p>Valid authentication types are none, api_key, hmac, and oauth2. When modifying, existing credentials can continue to be used if omitted.</p>
     */
    public String getAuthType() {
        return this.AuthType;
    }

    /**
     * Set <p>Valid authentication types are none, api_key, hmac, and oauth2. When modifying, existing credentials can continue to be used if omitted.</p>
     * @param AuthType <p>Valid authentication types are none, api_key, hmac, and oauth2. When modifying, existing credentials can continue to be used if omitted.</p>
     */
    public void setAuthType(String AuthType) {
        this.AuthType = AuthType;
    }

    /**
     * Get <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. A valid HTTP Header name required when AuthType=api_key, for example, X-Audit-Key or Authorization. Protocol-reserved headers are not allowed. It must not be specified when AuthType=none.</p> 
     * @return HeaderName <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. A valid HTTP Header name required when AuthType=api_key, for example, X-Audit-Key or Authorization. Protocol-reserved headers are not allowed. It must not be specified when AuthType=none.</p>
     */
    public String getHeaderName() {
        return this.HeaderName;
    }

    /**
     * Set <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. A valid HTTP Header name required when AuthType=api_key, for example, X-Audit-Key or Authorization. Protocol-reserved headers are not allowed. It must not be specified when AuthType=none.</p>
     * @param HeaderName <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. A valid HTTP Header name required when AuthType=api_key, for example, X-Audit-Key or Authorization. Protocol-reserved headers are not allowed. It must not be specified when AuthType=none.</p>
     */
    public void setHeaderName(String HeaderName) {
        this.HeaderName = HeaderName;
    }

    /**
     * Get <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when AuthType=api_key. It is sent as the complete Header value as-is. For Bearer, the caller must include the prefix. When modifying, omit this field to continue using the saved key. HasApiKey cannot be used as a substitute for the actual key.</p> 
     * @return ApiKey <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when AuthType=api_key. It is sent as the complete Header value as-is. For Bearer, the caller must include the prefix. When modifying, omit this field to continue using the saved key. HasApiKey cannot be used as a substitute for the actual key.</p>
     */
    public String getApiKey() {
        return this.ApiKey;
    }

    /**
     * Set <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when AuthType=api_key. It is sent as the complete Header value as-is. For Bearer, the caller must include the prefix. When modifying, omit this field to continue using the saved key. HasApiKey cannot be used as a substitute for the actual key.</p>
     * @param ApiKey <p>Partial update: Omit this field to retain the original value. If explicitly specified, it must meet the enumeration and conditional required constraints. Required when AuthType=api_key. It is sent as the complete Header value as-is. For Bearer, the caller must include the prefix. When modifying, omit this field to continue using the saved key. HasApiKey cannot be used as a substitute for the actual key.</p>
     */
    public void setApiKey(String ApiKey) {
        this.ApiKey = ApiKey;
    }

    /**
     * Get <p>true indicates clearing the saved key. It cannot be passed together with ApiKey. If only ClearApiKey=true is passed, the authentication type is also switched to none and the authentication Header is cleared. You can also clear the existing key by setting AuthType=none.</p><p>Omit this field to retain the original value when modifying.</p> 
     * @return ClearApiKey <p>true indicates clearing the saved key. It cannot be passed together with ApiKey. If only ClearApiKey=true is passed, the authentication type is also switched to none and the authentication Header is cleared. You can also clear the existing key by setting AuthType=none.</p><p>Omit this field to retain the original value when modifying.</p>
     */
    public Boolean getClearApiKey() {
        return this.ClearApiKey;
    }

    /**
     * Set <p>true indicates clearing the saved key. It cannot be passed together with ApiKey. If only ClearApiKey=true is passed, the authentication type is also switched to none and the authentication Header is cleared. You can also clear the existing key by setting AuthType=none.</p><p>Omit this field to retain the original value when modifying.</p>
     * @param ClearApiKey <p>true indicates clearing the saved key. It cannot be passed together with ApiKey. If only ClearApiKey=true is passed, the authentication type is also switched to none and the authentication Header is cleared. You can also clear the existing key by setting AuthType=none.</p><p>Omit this field to retain the original value when modifying.</p>
     */
    public void setClearApiKey(Boolean ClearApiKey) {
        this.ClearApiKey = ClearApiKey;
    }

    public CustomGuardrailAuthConfigPatch() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailAuthConfigPatch(CustomGuardrailAuthConfigPatch source) {
        if (source.AuthType != null) {
            this.AuthType = new String(source.AuthType);
        }
        if (source.HeaderName != null) {
            this.HeaderName = new String(source.HeaderName);
        }
        if (source.ApiKey != null) {
            this.ApiKey = new String(source.ApiKey);
        }
        if (source.ClearApiKey != null) {
            this.ClearApiKey = new Boolean(source.ClearApiKey);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AuthType", this.AuthType);
        this.setParamSimple(map, prefix + "HeaderName", this.HeaderName);
        this.setParamSimple(map, prefix + "ApiKey", this.ApiKey);
        this.setParamSimple(map, prefix + "ClearApiKey", this.ClearApiKey);

    }
}

