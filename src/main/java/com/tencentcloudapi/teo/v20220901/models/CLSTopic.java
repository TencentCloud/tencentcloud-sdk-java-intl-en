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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CLSTopic extends AbstractModel {

    /**
    * ID of the Tencent Cloud CLS logset.	
    */
    @SerializedName("LogSetId")
    @Expose
    private String LogSetId;

    /**
    * ID of the Tencent Cloud CLS log topic.
    */
    @SerializedName("TopicId")
    @Expose
    private String TopicId;

    /**
    * Region where the Tencent Cloud CLS logset resides.
    */
    @SerializedName("LogSetRegion")
    @Expose
    private String LogSetRegion;

    /**
     * Get ID of the Tencent Cloud CLS logset.	 
     * @return LogSetId ID of the Tencent Cloud CLS logset.	
     */
    public String getLogSetId() {
        return this.LogSetId;
    }

    /**
     * Set ID of the Tencent Cloud CLS logset.	
     * @param LogSetId ID of the Tencent Cloud CLS logset.	
     */
    public void setLogSetId(String LogSetId) {
        this.LogSetId = LogSetId;
    }

    /**
     * Get ID of the Tencent Cloud CLS log topic. 
     * @return TopicId ID of the Tencent Cloud CLS log topic.
     */
    public String getTopicId() {
        return this.TopicId;
    }

    /**
     * Set ID of the Tencent Cloud CLS log topic.
     * @param TopicId ID of the Tencent Cloud CLS log topic.
     */
    public void setTopicId(String TopicId) {
        this.TopicId = TopicId;
    }

    /**
     * Get Region where the Tencent Cloud CLS logset resides. 
     * @return LogSetRegion Region where the Tencent Cloud CLS logset resides.
     */
    public String getLogSetRegion() {
        return this.LogSetRegion;
    }

    /**
     * Set Region where the Tencent Cloud CLS logset resides.
     * @param LogSetRegion Region where the Tencent Cloud CLS logset resides.
     */
    public void setLogSetRegion(String LogSetRegion) {
        this.LogSetRegion = LogSetRegion;
    }

    public CLSTopic() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CLSTopic(CLSTopic source) {
        if (source.LogSetId != null) {
            this.LogSetId = new String(source.LogSetId);
        }
        if (source.TopicId != null) {
            this.TopicId = new String(source.TopicId);
        }
        if (source.LogSetRegion != null) {
            this.LogSetRegion = new String(source.LogSetRegion);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LogSetId", this.LogSetId);
        this.setParamSimple(map, prefix + "TopicId", this.TopicId);
        this.setParamSimple(map, prefix + "LogSetRegion", this.LogSetRegion);

    }
}

