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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyApiKeyBindingsRequest extends AbstractModel {

    /**
    * API Key ID.
    */
    @SerializedName("ApiKeyId")
    @Expose
    private String ApiKeyId;

    /**
    * Platform type. Value: maas.
    */
    @SerializedName("Platform")
    @Expose
    private String Platform;

    /**
    * Binding type. Valid values: all (all models and access points), model_all_endpoint_custom (all models + custom access points), model_custom_endpoint_all (custom models + all access points), model_custom_endpoint_custom (custom models + custom access points).
    */
    @SerializedName("BindType")
    @Expose
    private String BindType;

    /**
    * List of models or service bindings of the API key after modification
    */
    @SerializedName("Bindings")
    @Expose
    private BindingItem [] Bindings;

    /**
     * Get API Key ID. 
     * @return ApiKeyId API Key ID.
     */
    public String getApiKeyId() {
        return this.ApiKeyId;
    }

    /**
     * Set API Key ID.
     * @param ApiKeyId API Key ID.
     */
    public void setApiKeyId(String ApiKeyId) {
        this.ApiKeyId = ApiKeyId;
    }

    /**
     * Get Platform type. Value: maas. 
     * @return Platform Platform type. Value: maas.
     */
    public String getPlatform() {
        return this.Platform;
    }

    /**
     * Set Platform type. Value: maas.
     * @param Platform Platform type. Value: maas.
     */
    public void setPlatform(String Platform) {
        this.Platform = Platform;
    }

    /**
     * Get Binding type. Valid values: all (all models and access points), model_all_endpoint_custom (all models + custom access points), model_custom_endpoint_all (custom models + all access points), model_custom_endpoint_custom (custom models + custom access points). 
     * @return BindType Binding type. Valid values: all (all models and access points), model_all_endpoint_custom (all models + custom access points), model_custom_endpoint_all (custom models + all access points), model_custom_endpoint_custom (custom models + custom access points).
     */
    public String getBindType() {
        return this.BindType;
    }

    /**
     * Set Binding type. Valid values: all (all models and access points), model_all_endpoint_custom (all models + custom access points), model_custom_endpoint_all (custom models + all access points), model_custom_endpoint_custom (custom models + custom access points).
     * @param BindType Binding type. Valid values: all (all models and access points), model_all_endpoint_custom (all models + custom access points), model_custom_endpoint_all (custom models + all access points), model_custom_endpoint_custom (custom models + custom access points).
     */
    public void setBindType(String BindType) {
        this.BindType = BindType;
    }

    /**
     * Get List of models or service bindings of the API key after modification 
     * @return Bindings List of models or service bindings of the API key after modification
     */
    public BindingItem [] getBindings() {
        return this.Bindings;
    }

    /**
     * Set List of models or service bindings of the API key after modification
     * @param Bindings List of models or service bindings of the API key after modification
     */
    public void setBindings(BindingItem [] Bindings) {
        this.Bindings = Bindings;
    }

    public ModifyApiKeyBindingsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyApiKeyBindingsRequest(ModifyApiKeyBindingsRequest source) {
        if (source.ApiKeyId != null) {
            this.ApiKeyId = new String(source.ApiKeyId);
        }
        if (source.Platform != null) {
            this.Platform = new String(source.Platform);
        }
        if (source.BindType != null) {
            this.BindType = new String(source.BindType);
        }
        if (source.Bindings != null) {
            this.Bindings = new BindingItem[source.Bindings.length];
            for (int i = 0; i < source.Bindings.length; i++) {
                this.Bindings[i] = new BindingItem(source.Bindings[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ApiKeyId", this.ApiKeyId);
        this.setParamSimple(map, prefix + "Platform", this.Platform);
        this.setParamSimple(map, prefix + "BindType", this.BindType);
        this.setParamArrayObj(map, prefix + "Bindings.", this.Bindings);

    }
}

