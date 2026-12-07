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
package com.tencentcloudapi.vod.v20240718.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class IncrementalMigrationHttpOriginConfig extends AbstractModel {

    /**
    * Origin server information.
    */
    @SerializedName("OriginInfo")
    @Expose
    private IncrementalMigrationHttpOriginInfo OriginInfo;

    /**
    * Origin parameters.
    */
    @SerializedName("OriginParameter")
    @Expose
    private IncrementalMigrationHttpOriginParameter OriginParameter;

    /**
    * Origin-pull mode. Valid values:
<li>SYNC: Sync origin-pull;</li>
<li>ASYNC: asynchronous origin-pull.</li>If left blank, the default value is `SYNC` sync origin-pull.
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * Origin-pull condition.
    */
    @SerializedName("OriginCondition")
    @Expose
    private IncrementalMigrationHttpOriginCondition OriginCondition;

    /**
     * Get Origin server information. 
     * @return OriginInfo Origin server information.
     */
    public IncrementalMigrationHttpOriginInfo getOriginInfo() {
        return this.OriginInfo;
    }

    /**
     * Set Origin server information.
     * @param OriginInfo Origin server information.
     */
    public void setOriginInfo(IncrementalMigrationHttpOriginInfo OriginInfo) {
        this.OriginInfo = OriginInfo;
    }

    /**
     * Get Origin parameters. 
     * @return OriginParameter Origin parameters.
     */
    public IncrementalMigrationHttpOriginParameter getOriginParameter() {
        return this.OriginParameter;
    }

    /**
     * Set Origin parameters.
     * @param OriginParameter Origin parameters.
     */
    public void setOriginParameter(IncrementalMigrationHttpOriginParameter OriginParameter) {
        this.OriginParameter = OriginParameter;
    }

    /**
     * Get Origin-pull mode. Valid values:
<li>SYNC: Sync origin-pull;</li>
<li>ASYNC: asynchronous origin-pull.</li>If left blank, the default value is `SYNC` sync origin-pull. 
     * @return Mode Origin-pull mode. Valid values:
<li>SYNC: Sync origin-pull;</li>
<li>ASYNC: asynchronous origin-pull.</li>If left blank, the default value is `SYNC` sync origin-pull.
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set Origin-pull mode. Valid values:
<li>SYNC: Sync origin-pull;</li>
<li>ASYNC: asynchronous origin-pull.</li>If left blank, the default value is `SYNC` sync origin-pull.
     * @param Mode Origin-pull mode. Valid values:
<li>SYNC: Sync origin-pull;</li>
<li>ASYNC: asynchronous origin-pull.</li>If left blank, the default value is `SYNC` sync origin-pull.
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get Origin-pull condition. 
     * @return OriginCondition Origin-pull condition.
     */
    public IncrementalMigrationHttpOriginCondition getOriginCondition() {
        return this.OriginCondition;
    }

    /**
     * Set Origin-pull condition.
     * @param OriginCondition Origin-pull condition.
     */
    public void setOriginCondition(IncrementalMigrationHttpOriginCondition OriginCondition) {
        this.OriginCondition = OriginCondition;
    }

    public IncrementalMigrationHttpOriginConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public IncrementalMigrationHttpOriginConfig(IncrementalMigrationHttpOriginConfig source) {
        if (source.OriginInfo != null) {
            this.OriginInfo = new IncrementalMigrationHttpOriginInfo(source.OriginInfo);
        }
        if (source.OriginParameter != null) {
            this.OriginParameter = new IncrementalMigrationHttpOriginParameter(source.OriginParameter);
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.OriginCondition != null) {
            this.OriginCondition = new IncrementalMigrationHttpOriginCondition(source.OriginCondition);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "OriginInfo.", this.OriginInfo);
        this.setParamObj(map, prefix + "OriginParameter.", this.OriginParameter);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamObj(map, prefix + "OriginCondition.", this.OriginCondition);

    }
}

