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
package com.tencentcloudapi.cynosdb.v20190107.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ServerlessQuotaConfig extends AbstractModel {

    /**
    * <p>Instance type.</p><p>Valid values:</p><ul><li>rw: read/write</li><li>ro: read-only</li></ul>
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>Maximum CCU.</p>
    */
    @SerializedName("MaxCcu")
    @Expose
    private Float MaxCcu;

    /**
    * <p>Switch.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
     * Get <p>Instance type.</p><p>Valid values:</p><ul><li>rw: read/write</li><li>ro: read-only</li></ul> 
     * @return InstanceType <p>Instance type.</p><p>Valid values:</p><ul><li>rw: read/write</li><li>ro: read-only</li></ul>
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>Instance type.</p><p>Valid values:</p><ul><li>rw: read/write</li><li>ro: read-only</li></ul>
     * @param InstanceType <p>Instance type.</p><p>Valid values:</p><ul><li>rw: read/write</li><li>ro: read-only</li></ul>
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>Maximum CCU.</p> 
     * @return MaxCcu <p>Maximum CCU.</p>
     */
    public Float getMaxCcu() {
        return this.MaxCcu;
    }

    /**
     * Set <p>Maximum CCU.</p>
     * @param MaxCcu <p>Maximum CCU.</p>
     */
    public void setMaxCcu(Float MaxCcu) {
        this.MaxCcu = MaxCcu;
    }

    /**
     * Get <p>Switch.</p> 
     * @return Enabled <p>Switch.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Switch.</p>
     * @param Enabled <p>Switch.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    public ServerlessQuotaConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ServerlessQuotaConfig(ServerlessQuotaConfig source) {
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.MaxCcu != null) {
            this.MaxCcu = new Float(source.MaxCcu);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "MaxCcu", this.MaxCcu);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);

    }
}

