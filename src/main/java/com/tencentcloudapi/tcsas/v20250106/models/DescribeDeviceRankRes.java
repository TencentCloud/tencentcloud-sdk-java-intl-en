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
package com.tencentcloudapi.tcsas.v20250106.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeDeviceRankRes extends AbstractModel {

    /**
    * <p>Rankings by number of active devices.</p>
    */
    @SerializedName("ActiveDeviceRank")
    @Expose
    private DescribeDeviceRankData [] ActiveDeviceRank;

    /**
    * <p>Rankings by number of new devices.</p>
    */
    @SerializedName("NewDeviceRank")
    @Expose
    private DescribeDeviceRankData [] NewDeviceRank;

    /**
     * Get <p>Rankings by number of active devices.</p> 
     * @return ActiveDeviceRank <p>Rankings by number of active devices.</p>
     */
    public DescribeDeviceRankData [] getActiveDeviceRank() {
        return this.ActiveDeviceRank;
    }

    /**
     * Set <p>Rankings by number of active devices.</p>
     * @param ActiveDeviceRank <p>Rankings by number of active devices.</p>
     */
    public void setActiveDeviceRank(DescribeDeviceRankData [] ActiveDeviceRank) {
        this.ActiveDeviceRank = ActiveDeviceRank;
    }

    /**
     * Get <p>Rankings by number of new devices.</p> 
     * @return NewDeviceRank <p>Rankings by number of new devices.</p>
     */
    public DescribeDeviceRankData [] getNewDeviceRank() {
        return this.NewDeviceRank;
    }

    /**
     * Set <p>Rankings by number of new devices.</p>
     * @param NewDeviceRank <p>Rankings by number of new devices.</p>
     */
    public void setNewDeviceRank(DescribeDeviceRankData [] NewDeviceRank) {
        this.NewDeviceRank = NewDeviceRank;
    }

    public DescribeDeviceRankRes() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeDeviceRankRes(DescribeDeviceRankRes source) {
        if (source.ActiveDeviceRank != null) {
            this.ActiveDeviceRank = new DescribeDeviceRankData[source.ActiveDeviceRank.length];
            for (int i = 0; i < source.ActiveDeviceRank.length; i++) {
                this.ActiveDeviceRank[i] = new DescribeDeviceRankData(source.ActiveDeviceRank[i]);
            }
        }
        if (source.NewDeviceRank != null) {
            this.NewDeviceRank = new DescribeDeviceRankData[source.NewDeviceRank.length];
            for (int i = 0; i < source.NewDeviceRank.length; i++) {
                this.NewDeviceRank[i] = new DescribeDeviceRankData(source.NewDeviceRank[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "ActiveDeviceRank.", this.ActiveDeviceRank);
        this.setParamArrayObj(map, prefix + "NewDeviceRank.", this.NewDeviceRank);

    }
}

