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

public class DescribeModelCapabilityListRequest extends AbstractModel {

    /**
    * <p>API source. Value: Model (model plaza), ApiKey (inference service). Default value: Model.</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>Model ID. If not passed, query all capabilities. If passed, query the capability of the specified model. You can obtain it through the DescribeModelList API.</p>
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
    * <p>Number of returned results. Default value: 20. Maximum value: 100.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Offset. Default value: 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Filter criteria list. Supported filter field: CapabilityName.</p>
    */
    @SerializedName("Filters")
    @Expose
    private RequestFilter [] Filters;

    /**
    * <p>Sorting criteria list.</p>
    */
    @SerializedName("Sorts")
    @Expose
    private RequestSort [] Sorts;

    /**
     * Get <p>API source. Value: Model (model plaza), ApiKey (inference service). Default value: Model.</p> 
     * @return Source <p>API source. Value: Model (model plaza), ApiKey (inference service). Default value: Model.</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>API source. Value: Model (model plaza), ApiKey (inference service). Default value: Model.</p>
     * @param Source <p>API source. Value: Model (model plaza), ApiKey (inference service). Default value: Model.</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get <p>Model ID. If not passed, query all capabilities. If passed, query the capability of the specified model. You can obtain it through the DescribeModelList API.</p> 
     * @return ModelId <p>Model ID. If not passed, query all capabilities. If passed, query the capability of the specified model. You can obtain it through the DescribeModelList API.</p>
     */
    public String getModelId() {
        return this.ModelId;
    }

    /**
     * Set <p>Model ID. If not passed, query all capabilities. If passed, query the capability of the specified model. You can obtain it through the DescribeModelList API.</p>
     * @param ModelId <p>Model ID. If not passed, query all capabilities. If passed, query the capability of the specified model. You can obtain it through the DescribeModelList API.</p>
     */
    public void setModelId(String ModelId) {
        this.ModelId = ModelId;
    }

    /**
     * Get <p>Number of returned results. Default value: 20. Maximum value: 100.</p> 
     * @return Limit <p>Number of returned results. Default value: 20. Maximum value: 100.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of returned results. Default value: 20. Maximum value: 100.</p>
     * @param Limit <p>Number of returned results. Default value: 20. Maximum value: 100.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Offset. Default value: 0.</p> 
     * @return Offset <p>Offset. Default value: 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Offset. Default value: 0.</p>
     * @param Offset <p>Offset. Default value: 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Filter criteria list. Supported filter field: CapabilityName.</p> 
     * @return Filters <p>Filter criteria list. Supported filter field: CapabilityName.</p>
     */
    public RequestFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter criteria list. Supported filter field: CapabilityName.</p>
     * @param Filters <p>Filter criteria list. Supported filter field: CapabilityName.</p>
     */
    public void setFilters(RequestFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Sorting criteria list.</p> 
     * @return Sorts <p>Sorting criteria list.</p>
     */
    public RequestSort [] getSorts() {
        return this.Sorts;
    }

    /**
     * Set <p>Sorting criteria list.</p>
     * @param Sorts <p>Sorting criteria list.</p>
     */
    public void setSorts(RequestSort [] Sorts) {
        this.Sorts = Sorts;
    }

    public DescribeModelCapabilityListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeModelCapabilityListRequest(DescribeModelCapabilityListRequest source) {
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Filters != null) {
            this.Filters = new RequestFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new RequestFilter(source.Filters[i]);
            }
        }
        if (source.Sorts != null) {
            this.Sorts = new RequestSort[source.Sorts.length];
            for (int i = 0; i < source.Sorts.length; i++) {
                this.Sorts[i] = new RequestSort(source.Sorts[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamArrayObj(map, prefix + "Sorts.", this.Sorts);

    }
}

