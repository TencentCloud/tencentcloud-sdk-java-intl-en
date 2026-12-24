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

public class CustomGuardrailAuthConfig extends AbstractModel {

    /**
    * <p>Valid authentication types are none, api_key, hmac, and oauth2. When modifying, existing credentials can continue to be used if omitted.</p>
    */
    @SerializedName("AuthType")
    @Expose
    private String AuthType;

    /**
    * <p>Authentication Header name for the api_key mode, for example, X-Audit-Key or Authorization. It must be a valid Header name. Reserved names such as Content-Type, Accept, or names with the x-cngw-audit- prefix cannot be used. Headers that affect HTTP protocol semantics, such as Host and Content-Length, are not recommended.</p>
    */
    @SerializedName("HeaderName")
    @Expose
    private String HeaderName;

    /**
    * <p>Read-only: Whether the review engine authentication key has been saved. The key itself is not returned. This field does not need to be passed back when modifying.</p>
    */
    @SerializedName("HasApiKey")
    @Expose
    private Boolean HasApiKey;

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
     * Get <p>Authentication Header name for the api_key mode, for example, X-Audit-Key or Authorization. It must be a valid Header name. Reserved names such as Content-Type, Accept, or names with the x-cngw-audit- prefix cannot be used. Headers that affect HTTP protocol semantics, such as Host and Content-Length, are not recommended.</p> 
     * @return HeaderName <p>Authentication Header name for the api_key mode, for example, X-Audit-Key or Authorization. It must be a valid Header name. Reserved names such as Content-Type, Accept, or names with the x-cngw-audit- prefix cannot be used. Headers that affect HTTP protocol semantics, such as Host and Content-Length, are not recommended.</p>
     */
    public String getHeaderName() {
        return this.HeaderName;
    }

    /**
     * Set <p>Authentication Header name for the api_key mode, for example, X-Audit-Key or Authorization. It must be a valid Header name. Reserved names such as Content-Type, Accept, or names with the x-cngw-audit- prefix cannot be used. Headers that affect HTTP protocol semantics, such as Host and Content-Length, are not recommended.</p>
     * @param HeaderName <p>Authentication Header name for the api_key mode, for example, X-Audit-Key or Authorization. It must be a valid Header name. Reserved names such as Content-Type, Accept, or names with the x-cngw-audit- prefix cannot be used. Headers that affect HTTP protocol semantics, such as Host and Content-Length, are not recommended.</p>
     */
    public void setHeaderName(String HeaderName) {
        this.HeaderName = HeaderName;
    }

    /**
     * Get <p>Read-only: Whether the review engine authentication key has been saved. The key itself is not returned. This field does not need to be passed back when modifying.</p> 
     * @return HasApiKey <p>Read-only: Whether the review engine authentication key has been saved. The key itself is not returned. This field does not need to be passed back when modifying.</p>
     */
    public Boolean getHasApiKey() {
        return this.HasApiKey;
    }

    /**
     * Set <p>Read-only: Whether the review engine authentication key has been saved. The key itself is not returned. This field does not need to be passed back when modifying.</p>
     * @param HasApiKey <p>Read-only: Whether the review engine authentication key has been saved. The key itself is not returned. This field does not need to be passed back when modifying.</p>
     */
    public void setHasApiKey(Boolean HasApiKey) {
        this.HasApiKey = HasApiKey;
    }

    public CustomGuardrailAuthConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailAuthConfig(CustomGuardrailAuthConfig source) {
        if (source.AuthType != null) {
            this.AuthType = new String(source.AuthType);
        }
        if (source.HeaderName != null) {
            this.HeaderName = new String(source.HeaderName);
        }
        if (source.HasApiKey != null) {
            this.HasApiKey = new Boolean(source.HasApiKey);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AuthType", this.AuthType);
        this.setParamSimple(map, prefix + "HeaderName", this.HeaderName);
        this.setParamSimple(map, prefix + "HasApiKey", this.HasApiKey);

    }
}

