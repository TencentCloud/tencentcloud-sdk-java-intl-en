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

public class DescribeCloudNativeAPIGatewayLLMModelPriceListRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * Filtering criteria. Name supports Provider, PriceType, PriceUnit, CustomProviderName, CustomProviderId, and SceneType. SceneType is used only for classification and does not change the unique identity of a price.
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>Fuzzy search by keyword for model service/model provider.</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>Pagination query limit.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Pagination query offset.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * Indicates whether to return only unit prices to which official prices can be applied. Optional, with no default value set. An explicitly passed value takes precedence over the legacy spelling OnlyAppliableOfficialPrice, including false.
    */
    @SerializedName("OnlyApplicableOfficialPrice")
    @Expose
    private Boolean OnlyApplicableOfficialPrice;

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
     * Get Filtering criteria. Name supports Provider, PriceType, PriceUnit, CustomProviderName, CustomProviderId, and SceneType. SceneType is used only for classification and does not change the unique identity of a price. 
     * @return Filters Filtering criteria. Name supports Provider, PriceType, PriceUnit, CustomProviderName, CustomProviderId, and SceneType. SceneType is used only for classification and does not change the unique identity of a price.
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set Filtering criteria. Name supports Provider, PriceType, PriceUnit, CustomProviderName, CustomProviderId, and SceneType. SceneType is used only for classification and does not change the unique identity of a price.
     * @param Filters Filtering criteria. Name supports Provider, PriceType, PriceUnit, CustomProviderName, CustomProviderId, and SceneType. SceneType is used only for classification and does not change the unique identity of a price.
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Fuzzy search by keyword for model service/model provider.</p> 
     * @return Keyword <p>Fuzzy search by keyword for model service/model provider.</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>Fuzzy search by keyword for model service/model provider.</p>
     * @param Keyword <p>Fuzzy search by keyword for model service/model provider.</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>Pagination query limit.</p> 
     * @return Limit <p>Pagination query limit.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Pagination query limit.</p>
     * @param Limit <p>Pagination query limit.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Pagination query offset.</p> 
     * @return Offset <p>Pagination query offset.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Pagination query offset.</p>
     * @param Offset <p>Pagination query offset.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get Indicates whether to return only unit prices to which official prices can be applied. Optional, with no default value set. An explicitly passed value takes precedence over the legacy spelling OnlyAppliableOfficialPrice, including false. 
     * @return OnlyApplicableOfficialPrice Indicates whether to return only unit prices to which official prices can be applied. Optional, with no default value set. An explicitly passed value takes precedence over the legacy spelling OnlyAppliableOfficialPrice, including false.
     */
    public Boolean getOnlyApplicableOfficialPrice() {
        return this.OnlyApplicableOfficialPrice;
    }

    /**
     * Set Indicates whether to return only unit prices to which official prices can be applied. Optional, with no default value set. An explicitly passed value takes precedence over the legacy spelling OnlyAppliableOfficialPrice, including false.
     * @param OnlyApplicableOfficialPrice Indicates whether to return only unit prices to which official prices can be applied. Optional, with no default value set. An explicitly passed value takes precedence over the legacy spelling OnlyAppliableOfficialPrice, including false.
     */
    public void setOnlyApplicableOfficialPrice(Boolean OnlyApplicableOfficialPrice) {
        this.OnlyApplicableOfficialPrice = OnlyApplicableOfficialPrice;
    }

    public DescribeCloudNativeAPIGatewayLLMModelPriceListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudNativeAPIGatewayLLMModelPriceListRequest(DescribeCloudNativeAPIGatewayLLMModelPriceListRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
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
        if (source.OnlyApplicableOfficialPrice != null) {
            this.OnlyApplicableOfficialPrice = new Boolean(source.OnlyApplicableOfficialPrice);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "OnlyApplicableOfficialPrice", this.OnlyApplicableOfficialPrice);

    }
}

