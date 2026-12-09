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
package com.tencentcloudapi.dts.v20211206.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RateLimit extends AbstractModel {

    /**
    * 
    */
    @SerializedName("DumpThread")
    @Expose
    private Long DumpThread;

    /**
    * 
    */
    @SerializedName("DumpRps")
    @Expose
    private Long DumpRps;

    /**
    * 
    */
    @SerializedName("LoadThread")
    @Expose
    private Long LoadThread;

    /**
    * 
    */
    @SerializedName("LoadRps")
    @Expose
    private Long LoadRps;

    /**
    * 
    */
    @SerializedName("SinkerThread")
    @Expose
    private Long SinkerThread;

    /**
    * 
    */
    @SerializedName("LoadBps")
    @Expose
    private Long LoadBps;

    /**
    * 
    */
    @SerializedName("DstShardCount")
    @Expose
    private Long DstShardCount;

    /**
    * 
    */
    @SerializedName("DumpBps")
    @Expose
    private Long DumpBps;

    /**
    * 
    */
    @SerializedName("SinkerRps")
    @Expose
    private Long SinkerRps;

    /**
    * 
    */
    @SerializedName("SinkerBps")
    @Expose
    private Long SinkerBps;

    /**
     * Get  
     * @return DumpThread 
     */
    public Long getDumpThread() {
        return this.DumpThread;
    }

    /**
     * Set 
     * @param DumpThread 
     */
    public void setDumpThread(Long DumpThread) {
        this.DumpThread = DumpThread;
    }

    /**
     * Get  
     * @return DumpRps 
     */
    public Long getDumpRps() {
        return this.DumpRps;
    }

    /**
     * Set 
     * @param DumpRps 
     */
    public void setDumpRps(Long DumpRps) {
        this.DumpRps = DumpRps;
    }

    /**
     * Get  
     * @return LoadThread 
     */
    public Long getLoadThread() {
        return this.LoadThread;
    }

    /**
     * Set 
     * @param LoadThread 
     */
    public void setLoadThread(Long LoadThread) {
        this.LoadThread = LoadThread;
    }

    /**
     * Get  
     * @return LoadRps 
     */
    public Long getLoadRps() {
        return this.LoadRps;
    }

    /**
     * Set 
     * @param LoadRps 
     */
    public void setLoadRps(Long LoadRps) {
        this.LoadRps = LoadRps;
    }

    /**
     * Get  
     * @return SinkerThread 
     */
    public Long getSinkerThread() {
        return this.SinkerThread;
    }

    /**
     * Set 
     * @param SinkerThread 
     */
    public void setSinkerThread(Long SinkerThread) {
        this.SinkerThread = SinkerThread;
    }

    /**
     * Get  
     * @return LoadBps 
     */
    public Long getLoadBps() {
        return this.LoadBps;
    }

    /**
     * Set 
     * @param LoadBps 
     */
    public void setLoadBps(Long LoadBps) {
        this.LoadBps = LoadBps;
    }

    /**
     * Get  
     * @return DstShardCount 
     */
    public Long getDstShardCount() {
        return this.DstShardCount;
    }

    /**
     * Set 
     * @param DstShardCount 
     */
    public void setDstShardCount(Long DstShardCount) {
        this.DstShardCount = DstShardCount;
    }

    /**
     * Get  
     * @return DumpBps 
     */
    public Long getDumpBps() {
        return this.DumpBps;
    }

    /**
     * Set 
     * @param DumpBps 
     */
    public void setDumpBps(Long DumpBps) {
        this.DumpBps = DumpBps;
    }

    /**
     * Get  
     * @return SinkerRps 
     */
    public Long getSinkerRps() {
        return this.SinkerRps;
    }

    /**
     * Set 
     * @param SinkerRps 
     */
    public void setSinkerRps(Long SinkerRps) {
        this.SinkerRps = SinkerRps;
    }

    /**
     * Get  
     * @return SinkerBps 
     */
    public Long getSinkerBps() {
        return this.SinkerBps;
    }

    /**
     * Set 
     * @param SinkerBps 
     */
    public void setSinkerBps(Long SinkerBps) {
        this.SinkerBps = SinkerBps;
    }

    public RateLimit() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RateLimit(RateLimit source) {
        if (source.DumpThread != null) {
            this.DumpThread = new Long(source.DumpThread);
        }
        if (source.DumpRps != null) {
            this.DumpRps = new Long(source.DumpRps);
        }
        if (source.LoadThread != null) {
            this.LoadThread = new Long(source.LoadThread);
        }
        if (source.LoadRps != null) {
            this.LoadRps = new Long(source.LoadRps);
        }
        if (source.SinkerThread != null) {
            this.SinkerThread = new Long(source.SinkerThread);
        }
        if (source.LoadBps != null) {
            this.LoadBps = new Long(source.LoadBps);
        }
        if (source.DstShardCount != null) {
            this.DstShardCount = new Long(source.DstShardCount);
        }
        if (source.DumpBps != null) {
            this.DumpBps = new Long(source.DumpBps);
        }
        if (source.SinkerRps != null) {
            this.SinkerRps = new Long(source.SinkerRps);
        }
        if (source.SinkerBps != null) {
            this.SinkerBps = new Long(source.SinkerBps);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DumpThread", this.DumpThread);
        this.setParamSimple(map, prefix + "DumpRps", this.DumpRps);
        this.setParamSimple(map, prefix + "LoadThread", this.LoadThread);
        this.setParamSimple(map, prefix + "LoadRps", this.LoadRps);
        this.setParamSimple(map, prefix + "SinkerThread", this.SinkerThread);
        this.setParamSimple(map, prefix + "LoadBps", this.LoadBps);
        this.setParamSimple(map, prefix + "DstShardCount", this.DstShardCount);
        this.setParamSimple(map, prefix + "DumpBps", this.DumpBps);
        this.setParamSimple(map, prefix + "SinkerRps", this.SinkerRps);
        this.setParamSimple(map, prefix + "SinkerBps", this.SinkerBps);

    }
}

