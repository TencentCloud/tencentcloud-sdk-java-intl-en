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

public class SearchAssetRsp extends AbstractModel {

    /**
    * Result list.
    */
    @SerializedName("Items")
    @Expose
    private SearchResult [] Items;

    /**
    * Pagination token. If it is not empty, it indicates that there is data on the next page, and it is passed as the PageToken parameter.
    */
    @SerializedName("NextPageToken")
    @Expose
    private String NextPageToken;

    /**
     * Get Result list. 
     * @return Items Result list.
     */
    public SearchResult [] getItems() {
        return this.Items;
    }

    /**
     * Set Result list.
     * @param Items Result list.
     */
    public void setItems(SearchResult [] Items) {
        this.Items = Items;
    }

    /**
     * Get Pagination token. If it is not empty, it indicates that there is data on the next page, and it is passed as the PageToken parameter. 
     * @return NextPageToken Pagination token. If it is not empty, it indicates that there is data on the next page, and it is passed as the PageToken parameter.
     */
    public String getNextPageToken() {
        return this.NextPageToken;
    }

    /**
     * Set Pagination token. If it is not empty, it indicates that there is data on the next page, and it is passed as the PageToken parameter.
     * @param NextPageToken Pagination token. If it is not empty, it indicates that there is data on the next page, and it is passed as the PageToken parameter.
     */
    public void setNextPageToken(String NextPageToken) {
        this.NextPageToken = NextPageToken;
    }

    public SearchAssetRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SearchAssetRsp(SearchAssetRsp source) {
        if (source.Items != null) {
            this.Items = new SearchResult[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new SearchResult(source.Items[i]);
            }
        }
        if (source.NextPageToken != null) {
            this.NextPageToken = new String(source.NextPageToken);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Items.", this.Items);
        this.setParamSimple(map, prefix + "NextPageToken", this.NextPageToken);

    }
}

