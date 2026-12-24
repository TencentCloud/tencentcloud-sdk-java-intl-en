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

public class DescribeAIGWLLMModelBillingCatalogsRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Provider type. The maximum length is 64 characters.</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>Up to 6 items: Embedding / Rerank / Video / ASR / TTS / Image.</p>
    */
    @SerializedName("SceneTypes")
    @Expose
    private String [] SceneTypes;

    /**
    * <p>Filters by catalog ID. The maximum length is 64 characters. The new ID is a 32-bit UUID without hyphens.</p>
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * <p>Matches model ID and catalog model display name. The maximum length is 128 characters.</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>Number of items per page. Default value: 20. Maximum value: 200.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Pagination offset. Default value: 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
     * Get <p>Gateway instance ID.</p> 
     * @return GatewayId <p>Gateway instance ID.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway instance ID.</p>
     * @param GatewayId <p>Gateway instance ID.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Provider type. The maximum length is 64 characters.</p> 
     * @return Provider <p>Provider type. The maximum length is 64 characters.</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>Provider type. The maximum length is 64 characters.</p>
     * @param Provider <p>Provider type. The maximum length is 64 characters.</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>Up to 6 items: Embedding / Rerank / Video / ASR / TTS / Image.</p> 
     * @return SceneTypes <p>Up to 6 items: Embedding / Rerank / Video / ASR / TTS / Image.</p>
     */
    public String [] getSceneTypes() {
        return this.SceneTypes;
    }

    /**
     * Set <p>Up to 6 items: Embedding / Rerank / Video / ASR / TTS / Image.</p>
     * @param SceneTypes <p>Up to 6 items: Embedding / Rerank / Video / ASR / TTS / Image.</p>
     */
    public void setSceneTypes(String [] SceneTypes) {
        this.SceneTypes = SceneTypes;
    }

    /**
     * Get <p>Filters by catalog ID. The maximum length is 64 characters. The new ID is a 32-bit UUID without hyphens.</p> 
     * @return CatalogId <p>Filters by catalog ID. The maximum length is 64 characters. The new ID is a 32-bit UUID without hyphens.</p>
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set <p>Filters by catalog ID. The maximum length is 64 characters. The new ID is a 32-bit UUID without hyphens.</p>
     * @param CatalogId <p>Filters by catalog ID. The maximum length is 64 characters. The new ID is a 32-bit UUID without hyphens.</p>
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get <p>Matches model ID and catalog model display name. The maximum length is 128 characters.</p> 
     * @return Keyword <p>Matches model ID and catalog model display name. The maximum length is 128 characters.</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>Matches model ID and catalog model display name. The maximum length is 128 characters.</p>
     * @param Keyword <p>Matches model ID and catalog model display name. The maximum length is 128 characters.</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>Number of items per page. Default value: 20. Maximum value: 200.</p> 
     * @return Limit <p>Number of items per page. Default value: 20. Maximum value: 200.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of items per page. Default value: 20. Maximum value: 200.</p>
     * @param Limit <p>Number of items per page. Default value: 20. Maximum value: 200.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Pagination offset. Default value: 0.</p> 
     * @return Offset <p>Pagination offset. Default value: 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Pagination offset. Default value: 0.</p>
     * @param Offset <p>Pagination offset. Default value: 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    public DescribeAIGWLLMModelBillingCatalogsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIGWLLMModelBillingCatalogsRequest(DescribeAIGWLLMModelBillingCatalogsRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.SceneTypes != null) {
            this.SceneTypes = new String[source.SceneTypes.length];
            for (int i = 0; i < source.SceneTypes.length; i++) {
                this.SceneTypes[i] = new String(source.SceneTypes[i]);
            }
        }
        if (source.CatalogId != null) {
            this.CatalogId = new String(source.CatalogId);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamArraySimple(map, prefix + "SceneTypes.", this.SceneTypes);
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);

    }
}

