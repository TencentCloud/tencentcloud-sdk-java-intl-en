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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AvailableRegion extends AbstractModel {

    /**
    * Zone name, for example, ap-beijing
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * Zone name, for example, bj
    */
    @SerializedName("RegionName")
    @Expose
    private String RegionName;

    /**
    * Zone availability. When at least one availability zone in the zone is available for sale, the value is Available. Otherwise, it is Unavailable.
    */
    @SerializedName("RegionStatus")
    @Expose
    private String RegionStatus;

    /**
    * Availability Zone Array
    */
    @SerializedName("Zones")
    @Expose
    private AvailableZone [] Zones;

    /**
    * Zone name (Chinese), for example, Guangzhou
    */
    @SerializedName("RegionCnName")
    @Expose
    private String RegionCnName;

    /**
     * Get Zone name, for example, ap-beijing 
     * @return Region Zone name, for example, ap-beijing
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set Zone name, for example, ap-beijing
     * @param Region Zone name, for example, ap-beijing
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get Zone name, for example, bj 
     * @return RegionName Zone name, for example, bj
     */
    public String getRegionName() {
        return this.RegionName;
    }

    /**
     * Set Zone name, for example, bj
     * @param RegionName Zone name, for example, bj
     */
    public void setRegionName(String RegionName) {
        this.RegionName = RegionName;
    }

    /**
     * Get Zone availability. When at least one availability zone in the zone is available for sale, the value is Available. Otherwise, it is Unavailable. 
     * @return RegionStatus Zone availability. When at least one availability zone in the zone is available for sale, the value is Available. Otherwise, it is Unavailable.
     */
    public String getRegionStatus() {
        return this.RegionStatus;
    }

    /**
     * Set Zone availability. When at least one availability zone in the zone is available for sale, the value is Available. Otherwise, it is Unavailable.
     * @param RegionStatus Zone availability. When at least one availability zone in the zone is available for sale, the value is Available. Otherwise, it is Unavailable.
     */
    public void setRegionStatus(String RegionStatus) {
        this.RegionStatus = RegionStatus;
    }

    /**
     * Get Availability Zone Array 
     * @return Zones Availability Zone Array
     */
    public AvailableZone [] getZones() {
        return this.Zones;
    }

    /**
     * Set Availability Zone Array
     * @param Zones Availability Zone Array
     */
    public void setZones(AvailableZone [] Zones) {
        this.Zones = Zones;
    }

    /**
     * Get Zone name (Chinese), for example, Guangzhou 
     * @return RegionCnName Zone name (Chinese), for example, Guangzhou
     */
    public String getRegionCnName() {
        return this.RegionCnName;
    }

    /**
     * Set Zone name (Chinese), for example, Guangzhou
     * @param RegionCnName Zone name (Chinese), for example, Guangzhou
     */
    public void setRegionCnName(String RegionCnName) {
        this.RegionCnName = RegionCnName;
    }

    public AvailableRegion() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AvailableRegion(AvailableRegion source) {
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.RegionName != null) {
            this.RegionName = new String(source.RegionName);
        }
        if (source.RegionStatus != null) {
            this.RegionStatus = new String(source.RegionStatus);
        }
        if (source.Zones != null) {
            this.Zones = new AvailableZone[source.Zones.length];
            for (int i = 0; i < source.Zones.length; i++) {
                this.Zones[i] = new AvailableZone(source.Zones[i]);
            }
        }
        if (source.RegionCnName != null) {
            this.RegionCnName = new String(source.RegionCnName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "RegionName", this.RegionName);
        this.setParamSimple(map, prefix + "RegionStatus", this.RegionStatus);
        this.setParamArrayObj(map, prefix + "Zones.", this.Zones);
        this.setParamSimple(map, prefix + "RegionCnName", this.RegionCnName);

    }
}

