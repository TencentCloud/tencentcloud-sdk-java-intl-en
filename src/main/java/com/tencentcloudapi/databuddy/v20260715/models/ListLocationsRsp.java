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

public class ListLocationsRsp extends AbstractModel {

    /**
    * List of storage location details
    */
    @SerializedName("Locations")
    @Expose
    private LocationInfo [] Locations;

    /**
    * Total number of results
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * Snapshot ID
    */
    @SerializedName("SnapshotId")
    @Expose
    private String SnapshotId;

    /**
    * Storage location + subscription flattened list (same order and length as Locations; Frontend prioritizes this field); Subscription status determination: FileEventSubscription not empty means enabled
    */
    @SerializedName("Items")
    @Expose
    private ListLocationItem [] Items;

    /**
     * Get List of storage location details 
     * @return Locations List of storage location details
     */
    public LocationInfo [] getLocations() {
        return this.Locations;
    }

    /**
     * Set List of storage location details
     * @param Locations List of storage location details
     */
    public void setLocations(LocationInfo [] Locations) {
        this.Locations = Locations;
    }

    /**
     * Get Total number of results 
     * @return TotalCount Total number of results
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set Total number of results
     * @param TotalCount Total number of results
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get Snapshot ID 
     * @return SnapshotId Snapshot ID
     */
    public String getSnapshotId() {
        return this.SnapshotId;
    }

    /**
     * Set Snapshot ID
     * @param SnapshotId Snapshot ID
     */
    public void setSnapshotId(String SnapshotId) {
        this.SnapshotId = SnapshotId;
    }

    /**
     * Get Storage location + subscription flattened list (same order and length as Locations; Frontend prioritizes this field); Subscription status determination: FileEventSubscription not empty means enabled 
     * @return Items Storage location + subscription flattened list (same order and length as Locations; Frontend prioritizes this field); Subscription status determination: FileEventSubscription not empty means enabled
     */
    public ListLocationItem [] getItems() {
        return this.Items;
    }

    /**
     * Set Storage location + subscription flattened list (same order and length as Locations; Frontend prioritizes this field); Subscription status determination: FileEventSubscription not empty means enabled
     * @param Items Storage location + subscription flattened list (same order and length as Locations; Frontend prioritizes this field); Subscription status determination: FileEventSubscription not empty means enabled
     */
    public void setItems(ListLocationItem [] Items) {
        this.Items = Items;
    }

    public ListLocationsRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListLocationsRsp(ListLocationsRsp source) {
        if (source.Locations != null) {
            this.Locations = new LocationInfo[source.Locations.length];
            for (int i = 0; i < source.Locations.length; i++) {
                this.Locations[i] = new LocationInfo(source.Locations[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.SnapshotId != null) {
            this.SnapshotId = new String(source.SnapshotId);
        }
        if (source.Items != null) {
            this.Items = new ListLocationItem[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new ListLocationItem(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Locations.", this.Locations);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "SnapshotId", this.SnapshotId);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}

