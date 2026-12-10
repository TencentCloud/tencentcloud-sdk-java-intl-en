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

public class ListTagsRsp extends AbstractModel {

    /**
    * Response message.
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * Tag list.
    */
    @SerializedName("Items")
    @Expose
    private TagItem [] Items;

    /**
    * Total number of data entries that meet the query criteria.
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * Number of data pages in the current request.
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * Number of data entries per page in the current request.
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * Total number of data pages that meet the query criteria.
    */
    @SerializedName("TotalPageNumber")
    @Expose
    private Long TotalPageNumber;

    /**
     * Get Response message. 
     * @return Message Response message.
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set Response message.
     * @param Message Response message.
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get Tag list. 
     * @return Items Tag list.
     */
    public TagItem [] getItems() {
        return this.Items;
    }

    /**
     * Set Tag list.
     * @param Items Tag list.
     */
    public void setItems(TagItem [] Items) {
        this.Items = Items;
    }

    /**
     * Get Total number of data entries that meet the query criteria. 
     * @return TotalCount Total number of data entries that meet the query criteria.
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set Total number of data entries that meet the query criteria.
     * @param TotalCount Total number of data entries that meet the query criteria.
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get Number of data pages in the current request. 
     * @return PageNumber Number of data pages in the current request.
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set Number of data pages in the current request.
     * @param PageNumber Number of data pages in the current request.
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get Number of data entries per page in the current request. 
     * @return PageSize Number of data entries per page in the current request.
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set Number of data entries per page in the current request.
     * @param PageSize Number of data entries per page in the current request.
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get Total number of data pages that meet the query criteria. 
     * @return TotalPageNumber Total number of data pages that meet the query criteria.
     */
    public Long getTotalPageNumber() {
        return this.TotalPageNumber;
    }

    /**
     * Set Total number of data pages that meet the query criteria.
     * @param TotalPageNumber Total number of data pages that meet the query criteria.
     */
    public void setTotalPageNumber(Long TotalPageNumber) {
        this.TotalPageNumber = TotalPageNumber;
    }

    public ListTagsRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListTagsRsp(ListTagsRsp source) {
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.Items != null) {
            this.Items = new TagItem[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new TagItem(source.Items[i]);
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
        if (source.TotalPageNumber != null) {
            this.TotalPageNumber = new Long(source.TotalPageNumber);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "TotalPageNumber", this.TotalPageNumber);

    }
}

