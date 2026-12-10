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

public class ListFeatureTableResp extends AbstractModel {

    /**
    * Total number.
    */
    @SerializedName("TotalCount")
    @Expose
    private String TotalCount;

    /**
    * List of returned results.
    */
    @SerializedName("Items")
    @Expose
    private FeatureTable [] Items;

    /**
    * token for the next page. If it is empty, there is no more data.
    */
    @SerializedName("NextPageToken")
    @Expose
    private String NextPageToken;

    /**
     * Get Total number. 
     * @return TotalCount Total number.
     */
    public String getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set Total number.
     * @param TotalCount Total number.
     */
    public void setTotalCount(String TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get List of returned results. 
     * @return Items List of returned results.
     */
    public FeatureTable [] getItems() {
        return this.Items;
    }

    /**
     * Set List of returned results.
     * @param Items List of returned results.
     */
    public void setItems(FeatureTable [] Items) {
        this.Items = Items;
    }

    /**
     * Get token for the next page. If it is empty, there is no more data. 
     * @return NextPageToken token for the next page. If it is empty, there is no more data.
     */
    public String getNextPageToken() {
        return this.NextPageToken;
    }

    /**
     * Set token for the next page. If it is empty, there is no more data.
     * @param NextPageToken token for the next page. If it is empty, there is no more data.
     */
    public void setNextPageToken(String NextPageToken) {
        this.NextPageToken = NextPageToken;
    }

    public ListFeatureTableResp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListFeatureTableResp(ListFeatureTableResp source) {
        if (source.TotalCount != null) {
            this.TotalCount = new String(source.TotalCount);
        }
        if (source.Items != null) {
            this.Items = new FeatureTable[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new FeatureTable(source.Items[i]);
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
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);
        this.setParamSimple(map, prefix + "NextPageToken", this.NextPageToken);

    }
}

