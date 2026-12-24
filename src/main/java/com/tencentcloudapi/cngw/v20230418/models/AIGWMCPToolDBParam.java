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

public class AIGWMCPToolDBParam extends AbstractModel {

    /**
    * <p>Parameter name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Parameter data type.</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Parameter slot type.</p>
    */
    @SerializedName("Slot")
    @Expose
    private String Slot;

    /**
    * <p>Placeholder order.</p>
    */
    @SerializedName("Ordinal")
    @Expose
    private Long Ordinal;

    /**
    * <p>Default value of the limit slot.</p>
    */
    @SerializedName("Default")
    @Expose
    private Long Default;

    /**
     * Get <p>Parameter name.</p> 
     * @return Name <p>Parameter name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Parameter name.</p>
     * @param Name <p>Parameter name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Parameter data type.</p> 
     * @return Type <p>Parameter data type.</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Parameter data type.</p>
     * @param Type <p>Parameter data type.</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Parameter slot type.</p> 
     * @return Slot <p>Parameter slot type.</p>
     */
    public String getSlot() {
        return this.Slot;
    }

    /**
     * Set <p>Parameter slot type.</p>
     * @param Slot <p>Parameter slot type.</p>
     */
    public void setSlot(String Slot) {
        this.Slot = Slot;
    }

    /**
     * Get <p>Placeholder order.</p> 
     * @return Ordinal <p>Placeholder order.</p>
     */
    public Long getOrdinal() {
        return this.Ordinal;
    }

    /**
     * Set <p>Placeholder order.</p>
     * @param Ordinal <p>Placeholder order.</p>
     */
    public void setOrdinal(Long Ordinal) {
        this.Ordinal = Ordinal;
    }

    /**
     * Get <p>Default value of the limit slot.</p> 
     * @return Default <p>Default value of the limit slot.</p>
     */
    public Long getDefault() {
        return this.Default;
    }

    /**
     * Set <p>Default value of the limit slot.</p>
     * @param Default <p>Default value of the limit slot.</p>
     */
    public void setDefault(Long Default) {
        this.Default = Default;
    }

    public AIGWMCPToolDBParam() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMCPToolDBParam(AIGWMCPToolDBParam source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Slot != null) {
            this.Slot = new String(source.Slot);
        }
        if (source.Ordinal != null) {
            this.Ordinal = new Long(source.Ordinal);
        }
        if (source.Default != null) {
            this.Default = new Long(source.Default);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Slot", this.Slot);
        this.setParamSimple(map, prefix + "Ordinal", this.Ordinal);
        this.setParamSimple(map, prefix + "Default", this.Default);

    }
}

