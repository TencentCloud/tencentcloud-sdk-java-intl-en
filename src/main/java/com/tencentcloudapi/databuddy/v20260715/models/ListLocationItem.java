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

public class ListLocationItem extends AbstractModel {

    /**
    * Storage location details
    */
    @SerializedName("Location")
    @Expose
    private LocationInfo Location;

    /**
    * COS file event subscription details (empty if not subscribed; non-empty means subscribed)
    */
    @SerializedName("FileEventSubscription")
    @Expose
    private CosEventSubscription FileEventSubscription;

    /**
     * Get Storage location details 
     * @return Location Storage location details
     */
    public LocationInfo getLocation() {
        return this.Location;
    }

    /**
     * Set Storage location details
     * @param Location Storage location details
     */
    public void setLocation(LocationInfo Location) {
        this.Location = Location;
    }

    /**
     * Get COS file event subscription details (empty if not subscribed; non-empty means subscribed) 
     * @return FileEventSubscription COS file event subscription details (empty if not subscribed; non-empty means subscribed)
     */
    public CosEventSubscription getFileEventSubscription() {
        return this.FileEventSubscription;
    }

    /**
     * Set COS file event subscription details (empty if not subscribed; non-empty means subscribed)
     * @param FileEventSubscription COS file event subscription details (empty if not subscribed; non-empty means subscribed)
     */
    public void setFileEventSubscription(CosEventSubscription FileEventSubscription) {
        this.FileEventSubscription = FileEventSubscription;
    }

    public ListLocationItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListLocationItem(ListLocationItem source) {
        if (source.Location != null) {
            this.Location = new LocationInfo(source.Location);
        }
        if (source.FileEventSubscription != null) {
            this.FileEventSubscription = new CosEventSubscription(source.FileEventSubscription);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Location.", this.Location);
        this.setParamObj(map, prefix + "FileEventSubscription.", this.FileEventSubscription);

    }
}

