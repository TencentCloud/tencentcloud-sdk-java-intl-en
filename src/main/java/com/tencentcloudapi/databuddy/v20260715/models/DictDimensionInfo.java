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

public class DictDimensionInfo extends AbstractModel {

    /**
    * Associated standard dictionary code ID.
    */
    @SerializedName("DictCodeId")
    @Expose
    private String DictCodeId;

    /**
    * List of dictionary items (key-value mapping).
    */
    @SerializedName("DictItems")
    @Expose
    private DictItem [] DictItems;

    /**
     * Get Associated standard dictionary code ID. 
     * @return DictCodeId Associated standard dictionary code ID.
     */
    public String getDictCodeId() {
        return this.DictCodeId;
    }

    /**
     * Set Associated standard dictionary code ID.
     * @param DictCodeId Associated standard dictionary code ID.
     */
    public void setDictCodeId(String DictCodeId) {
        this.DictCodeId = DictCodeId;
    }

    /**
     * Get List of dictionary items (key-value mapping). 
     * @return DictItems List of dictionary items (key-value mapping).
     */
    public DictItem [] getDictItems() {
        return this.DictItems;
    }

    /**
     * Set List of dictionary items (key-value mapping).
     * @param DictItems List of dictionary items (key-value mapping).
     */
    public void setDictItems(DictItem [] DictItems) {
        this.DictItems = DictItems;
    }

    public DictDimensionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DictDimensionInfo(DictDimensionInfo source) {
        if (source.DictCodeId != null) {
            this.DictCodeId = new String(source.DictCodeId);
        }
        if (source.DictItems != null) {
            this.DictItems = new DictItem[source.DictItems.length];
            for (int i = 0; i < source.DictItems.length; i++) {
                this.DictItems[i] = new DictItem(source.DictItems[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DictCodeId", this.DictCodeId);
        this.setParamArrayObj(map, prefix + "DictItems.", this.DictItems);

    }
}

