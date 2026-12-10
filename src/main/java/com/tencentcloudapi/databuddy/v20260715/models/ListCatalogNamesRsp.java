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

public class ListCatalogNamesRsp extends AbstractModel {

    /**
    * List of data directory names.
    */
    @SerializedName("Items")
    @Expose
    private NameIdentifier [] Items;

    /**
    * Pagination token for the next page (Base64-encoded, containing offset, snapshotId, and other information).
    */
    @SerializedName("NextPageToken")
    @Expose
    private String NextPageToken;

    /**
     * Get List of data directory names. 
     * @return Items List of data directory names.
     */
    public NameIdentifier [] getItems() {
        return this.Items;
    }

    /**
     * Set List of data directory names.
     * @param Items List of data directory names.
     */
    public void setItems(NameIdentifier [] Items) {
        this.Items = Items;
    }

    /**
     * Get Pagination token for the next page (Base64-encoded, containing offset, snapshotId, and other information). 
     * @return NextPageToken Pagination token for the next page (Base64-encoded, containing offset, snapshotId, and other information).
     */
    public String getNextPageToken() {
        return this.NextPageToken;
    }

    /**
     * Set Pagination token for the next page (Base64-encoded, containing offset, snapshotId, and other information).
     * @param NextPageToken Pagination token for the next page (Base64-encoded, containing offset, snapshotId, and other information).
     */
    public void setNextPageToken(String NextPageToken) {
        this.NextPageToken = NextPageToken;
    }

    public ListCatalogNamesRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListCatalogNamesRsp(ListCatalogNamesRsp source) {
        if (source.Items != null) {
            this.Items = new NameIdentifier[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new NameIdentifier(source.Items[i]);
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

