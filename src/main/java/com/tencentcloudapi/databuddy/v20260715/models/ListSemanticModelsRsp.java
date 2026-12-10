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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ListSemanticModelsRsp extends AbstractModel {

    /**
    * This API is used to obtain the model list.
    */
    @SerializedName("Models")
    @Expose
    private SemanticModelVO [] Models;

    /**
    * Total number.
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * Page number.
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * Page size
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * Total number of published items.
    */
    @SerializedName("PublishTotalCount")
    @Expose
    private Long PublishTotalCount;

    /**
    * Total number of offline items.
    */
    @SerializedName("DisableTotalCount")
    @Expose
    private Long DisableTotalCount;

    /**
    * Total number of pages that meet the query conditions.
    */
    @SerializedName("TotalPageNumber")
    @Expose
    private Long TotalPageNumber;

    /**
    * Model list, which is the same as the Models field.
    */
    @SerializedName("Items")
    @Expose
    private SemanticModelVO [] Items;

    /**
     * Get This API is used to obtain the model list. 
     * @return Models This API is used to obtain the model list.
     */
    public SemanticModelVO [] getModels() {
        return this.Models;
    }

    /**
     * Set This API is used to obtain the model list.
     * @param Models This API is used to obtain the model list.
     */
    public void setModels(SemanticModelVO [] Models) {
        this.Models = Models;
    }

    /**
     * Get Total number. 
     * @return TotalCount Total number.
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set Total number.
     * @param TotalCount Total number.
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get Page number. 
     * @return PageNumber Page number.
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set Page number.
     * @param PageNumber Page number.
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get Page size 
     * @return PageSize Page size
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set Page size
     * @param PageSize Page size
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get Total number of published items. 
     * @return PublishTotalCount Total number of published items.
     */
    public Long getPublishTotalCount() {
        return this.PublishTotalCount;
    }

    /**
     * Set Total number of published items.
     * @param PublishTotalCount Total number of published items.
     */
    public void setPublishTotalCount(Long PublishTotalCount) {
        this.PublishTotalCount = PublishTotalCount;
    }

    /**
     * Get Total number of offline items. 
     * @return DisableTotalCount Total number of offline items.
     */
    public Long getDisableTotalCount() {
        return this.DisableTotalCount;
    }

    /**
     * Set Total number of offline items.
     * @param DisableTotalCount Total number of offline items.
     */
    public void setDisableTotalCount(Long DisableTotalCount) {
        this.DisableTotalCount = DisableTotalCount;
    }

    /**
     * Get Total number of pages that meet the query conditions. 
     * @return TotalPageNumber Total number of pages that meet the query conditions.
     */
    public Long getTotalPageNumber() {
        return this.TotalPageNumber;
    }

    /**
     * Set Total number of pages that meet the query conditions.
     * @param TotalPageNumber Total number of pages that meet the query conditions.
     */
    public void setTotalPageNumber(Long TotalPageNumber) {
        this.TotalPageNumber = TotalPageNumber;
    }

    /**
     * Get Model list, which is the same as the Models field. 
     * @return Items Model list, which is the same as the Models field.
     */
    public SemanticModelVO [] getItems() {
        return this.Items;
    }

    /**
     * Set Model list, which is the same as the Models field.
     * @param Items Model list, which is the same as the Models field.
     */
    public void setItems(SemanticModelVO [] Items) {
        this.Items = Items;
    }

    public ListSemanticModelsRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListSemanticModelsRsp(ListSemanticModelsRsp source) {
        if (source.Models != null) {
            this.Models = new SemanticModelVO[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new SemanticModelVO(source.Models[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.PublishTotalCount != null) {
            this.PublishTotalCount = new Long(source.PublishTotalCount);
        }
        if (source.DisableTotalCount != null) {
            this.DisableTotalCount = new Long(source.DisableTotalCount);
        }
        if (source.TotalPageNumber != null) {
            this.TotalPageNumber = new Long(source.TotalPageNumber);
        }
        if (source.Items != null) {
            this.Items = new SemanticModelVO[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new SemanticModelVO(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "PublishTotalCount", this.PublishTotalCount);
        this.setParamSimple(map, prefix + "DisableTotalCount", this.DisableTotalCount);
        this.setParamSimple(map, prefix + "TotalPageNumber", this.TotalPageNumber);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}

