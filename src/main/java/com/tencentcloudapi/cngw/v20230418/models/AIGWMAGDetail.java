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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWMAGDetail extends AbstractModel {

    /**
    * <p>MAG basic information.</p>
    */
    @SerializedName("MagInfo")
    @Expose
    private AIGWMAGInfo MagInfo;

    /**
    * <p>List of consumer group IDs that reference this MAG.</p>
    */
    @SerializedName("ReferencedByConsumerGroups")
    @Expose
    private String [] ReferencedByConsumerGroups;

    /**
     * Get <p>MAG basic information.</p> 
     * @return MagInfo <p>MAG basic information.</p>
     */
    public AIGWMAGInfo getMagInfo() {
        return this.MagInfo;
    }

    /**
     * Set <p>MAG basic information.</p>
     * @param MagInfo <p>MAG basic information.</p>
     */
    public void setMagInfo(AIGWMAGInfo MagInfo) {
        this.MagInfo = MagInfo;
    }

    /**
     * Get <p>List of consumer group IDs that reference this MAG.</p> 
     * @return ReferencedByConsumerGroups <p>List of consumer group IDs that reference this MAG.</p>
     */
    public String [] getReferencedByConsumerGroups() {
        return this.ReferencedByConsumerGroups;
    }

    /**
     * Set <p>List of consumer group IDs that reference this MAG.</p>
     * @param ReferencedByConsumerGroups <p>List of consumer group IDs that reference this MAG.</p>
     */
    public void setReferencedByConsumerGroups(String [] ReferencedByConsumerGroups) {
        this.ReferencedByConsumerGroups = ReferencedByConsumerGroups;
    }

    public AIGWMAGDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMAGDetail(AIGWMAGDetail source) {
        if (source.MagInfo != null) {
            this.MagInfo = new AIGWMAGInfo(source.MagInfo);
        }
        if (source.ReferencedByConsumerGroups != null) {
            this.ReferencedByConsumerGroups = new String[source.ReferencedByConsumerGroups.length];
            for (int i = 0; i < source.ReferencedByConsumerGroups.length; i++) {
                this.ReferencedByConsumerGroups[i] = new String(source.ReferencedByConsumerGroups[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "MagInfo.", this.MagInfo);
        this.setParamArraySimple(map, prefix + "ReferencedByConsumerGroups.", this.ReferencedByConsumerGroups);

    }
}

