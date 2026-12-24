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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Filter extends AbstractModel {

    /**
    * <p>Maximum number of results to return.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Query offset.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Whether to sort in ascending or descending order. asc: ascending, desc: descending.</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <p>Field to sort by.</p>
    */
    @SerializedName("By")
    @Expose
    private String By;

    /**
    * <p>Columns and content to filter.</p>
    */
    @SerializedName("Filters")
    @Expose
    private WhereFilter [] Filters;

    /**
    * <p>Can be left empty. The log query time is used.</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>Can be left empty. The log query time is used.</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
     * Get <p>Maximum number of results to return.</p> 
     * @return Limit <p>Maximum number of results to return.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Maximum number of results to return.</p>
     * @param Limit <p>Maximum number of results to return.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Query offset.</p> 
     * @return Offset <p>Query offset.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Query offset.</p>
     * @param Offset <p>Query offset.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Whether to sort in ascending or descending order. asc: ascending, desc: descending.</p> 
     * @return Order <p>Whether to sort in ascending or descending order. asc: ascending, desc: descending.</p>
     */
    public String getOrder() {
        return this.Order;
    }

    /**
     * Set <p>Whether to sort in ascending or descending order. asc: ascending, desc: descending.</p>
     * @param Order <p>Whether to sort in ascending or descending order. asc: ascending, desc: descending.</p>
     */
    public void setOrder(String Order) {
        this.Order = Order;
    }

    /**
     * Get <p>Field to sort by.</p> 
     * @return By <p>Field to sort by.</p>
     */
    public String getBy() {
        return this.By;
    }

    /**
     * Set <p>Field to sort by.</p>
     * @param By <p>Field to sort by.</p>
     */
    public void setBy(String By) {
        this.By = By;
    }

    /**
     * Get <p>Columns and content to filter.</p> 
     * @return Filters <p>Columns and content to filter.</p>
     */
    public WhereFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Columns and content to filter.</p>
     * @param Filters <p>Columns and content to filter.</p>
     */
    public void setFilters(WhereFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Can be left empty. The log query time is used.</p> 
     * @return StartTime <p>Can be left empty. The log query time is used.</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Can be left empty. The log query time is used.</p>
     * @param StartTime <p>Can be left empty. The log query time is used.</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>Can be left empty. The log query time is used.</p> 
     * @return EndTime <p>Can be left empty. The log query time is used.</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Can be left empty. The log query time is used.</p>
     * @param EndTime <p>Can be left empty. The log query time is used.</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    public Filter() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Filter(Filter source) {
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Order != null) {
            this.Order = new String(source.Order);
        }
        if (source.By != null) {
            this.By = new String(source.By);
        }
        if (source.Filters != null) {
            this.Filters = new WhereFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new WhereFilter(source.Filters[i]);
            }
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamSimple(map, prefix + "By", this.By);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);

    }
}

